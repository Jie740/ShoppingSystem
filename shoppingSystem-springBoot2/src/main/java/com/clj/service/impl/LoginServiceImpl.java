package com.clj.service.impl;

import com.baomidou.mybatisplus.extension.toolkit.Db;
import com.clj.domain.dto.LoginDto;
import com.clj.domain.pojo.Admin;
import com.clj.domain.pojo.Merchant;
import com.clj.domain.pojo.User;
import com.clj.service.LoginService;
import com.clj.utils.JwtUtils;
import com.clj.utils.LoginResult;
import com.clj.utils.Result;
import com.clj.utils.RoleUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import java.util.Date;
import java.util.concurrent.TimeUnit;

import static com.clj.domain.constants.JwtConstants.*;

@Slf4j
@Service
public class LoginServiceImpl implements LoginService {
    @Resource
    private StringRedisTemplate stringRedisTemplate;
    @Override
    public Result login(LoginDto loginDto) {
        String role = loginDto.getRole();
        if(!RoleUtil.roleCheck(role)){
            return Result.fail("角色不存在");
        }
        Object user;
        long userId;
        switch (role) {
            case "user" -> {
                // 1. 查询用户
                user = Db.lambdaQuery(User.class)
                        .eq(User::getUsername, loginDto.getUsername())
                        .eq(User::getPassword, loginDto.getPassword())
                        .one();
                if (user == null) {
                    return Result.fail("用户名或密码错误");
                }
                userId = ((User) user).getUserId();
            }
            case "merchant" -> {
                // 1. 查询商家
                user = Db.lambdaQuery(Merchant.class)
                        .eq(Merchant::getUsername, loginDto.getUsername())
                        .eq(Merchant::getPassword, loginDto.getPassword())
                        .one();
                if (user == null) {
                    return Result.fail("用户名或密码错误");
                }
                userId = ((Merchant) user).getMerchantId();
            }
            case "admin" -> {
                // 1. 查询管理员
                user = Db.lambdaQuery(Admin.class)
                        .eq(Admin::getUsername, loginDto.getUsername())
                        .eq(Admin::getPassword, loginDto.getPassword())
                        .one();
                if (user == null) {
                    return Result.fail("用户名或密码错误");
                }
                userId = ((Admin) user).getAdminId();
            }
            default -> {
                return Result.fail("角色不存在");
            }
        }


        // 2. 生成 token
        String token = JwtUtils.createToken(userId,loginDto.getRole());

        // 3. 保存 token 到 Redis，有效期 2 小时
        String key=TOKEN_KEY_PREFIX + role+":"+userId;
        stringRedisTemplate.opsForValue().set(key, token, TOKEN_TTL, TimeUnit.HOURS);

        // 4. 返回 token和role
        return Result.ok(new LoginResult(token,role));
    }

    @Override
    public Result loginOut(HttpServletRequest request) {
        // 从请求头获取 Token
        String token = request.getHeader("Authorization").replace("Bearer ", "");
        // 解析 Token 获取过期时间（以 JWT 为例）
        Date expiration = null;
        try {
            expiration = JwtUtils.getExpiration(token);
            if(expiration==null){
                return Result.fail("token已过期");
            }
        } catch (NullPointerException e) {
            log.debug("token:{},过期时间:{}",token,expiration);
        }
        // 计算 Token 剩余有效期（秒）
        long currentTime = System.currentTimeMillis();
        long remaining = (expiration.getTime() - currentTime)/1000;
        // 将 Token 存入 Redis 黑名单，设置过期时间
        stringRedisTemplate.opsForValue().set(TOKEN_BLACKLIST_KEY_PREFIX + token, "invalid", remaining, TimeUnit.SECONDS);
        return Result.ok();
    }

}
