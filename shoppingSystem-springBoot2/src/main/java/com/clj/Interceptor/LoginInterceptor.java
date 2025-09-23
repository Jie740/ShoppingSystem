package com.clj.Interceptor;

import com.clj.utils.JwtUtils;
import com.clj.utils.UserHolder;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.Date;
import java.util.concurrent.TimeUnit;

import static com.clj.domain.constants.JwtConstants.*;

@Component
public class LoginInterceptor implements HandlerInterceptor {

    private StringRedisTemplate stringRedisTemplate;
    public LoginInterceptor(StringRedisTemplate stringRedisTemplate) {
        this.stringRedisTemplate = stringRedisTemplate;
    }

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws IOException {
        // 1. 预检请求直接放行
        if ("OPTIONS".equalsIgnoreCase(request.getMethod())) {
            return true;
        }
        String header = request.getHeader("Authorization");
        if (header == null || !header.startsWith("Bearer ")) {
            response.setStatus(401);
            return false;
        }
        String token = header.substring(7); // 去除 "Bearer "


        // 2. 解析 token
        Long userId = JwtUtils.getUserId(token);
        if (userId == null) {
            // 设置响应类型为文本，并指定编码为 UTF-8
            response.setContentType("text/plain;charset=UTF-8");
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            response.getWriter().write("Token已失效，请重新登录");
            return false;
        }

        // 3. 验证 token 是否和 Redis 中一致
        String role=JwtUtils.getClaim(token, "role");
        String redisKey = TOKEN_KEY_PREFIX + role + ":" + userId;
        String redisToken = stringRedisTemplate.opsForValue().get(redisKey);
        if (redisToken == null || !redisToken.equals(token)) {
            // 设置响应类型为文本，并指定编码为 UTF-8
            response.setContentType("text/plain;charset=UTF-8");
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            response.getWriter().write("Token已失效，请重新登录");
            return false;
        }

        // ✅ 4. 判断 token 是否快过期（剩余 < 15分钟）
        Date expiration = JwtUtils.getExpiration(token);
        long currentTime = System.currentTimeMillis();
        assert expiration != null;
        long remaining = (expiration.getTime() - currentTime)/1000;

        if (remaining < 15 * 60) { // 剩余少于15分钟
            // 生成新 token
            String newToken = JwtUtils.createToken(userId,role);

            // 替换 Redis 中 token
            stringRedisTemplate.opsForValue().set(redisKey, newToken, TOKEN_TTL, TimeUnit.HOURS);

            // 将新 token 暂存到 request 供 controller 使用
            request.setAttribute("newToken", newToken);

            // 将旧Token 存入 Redis 黑名单，设置过期时间
            stringRedisTemplate.opsForValue().set(TOKEN_BLACKLIST_KEY_PREFIX + token, "invalid", remaining, TimeUnit.SECONDS);
        } else {
            // 刷新 Redis token 有效期（滑动过期）
            stringRedisTemplate.expire(redisKey, TOKEN_TTL, TimeUnit.HOURS);
        }

        // 5. 保存用户ID
        UserHolder.setUserId(userId);
        return true;
    }

    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex) {
        // 请求完成清理 ThreadLocal，防内存泄漏
        UserHolder.remove();
    }
}
