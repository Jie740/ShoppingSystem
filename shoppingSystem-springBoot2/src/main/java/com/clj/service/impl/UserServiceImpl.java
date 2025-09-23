package com.clj.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.lang.UUID;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.baomidou.mybatisplus.extension.toolkit.Db;
import com.clj.domain.dto.UserRegisterDto;
import com.clj.domain.pojo.User;
import com.clj.mapper.UserMapper;
import com.clj.service.UserService;
import com.clj.utils.Result;
import com.clj.utils.UserHolder;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.File;

import static com.clj.domain.constants.AvatarPathConstants.USER_AVATAR_PATH;

/**
* @author j
* @description 针对表【user】的数据库操作Service实现
* @createDate 2025-07-28 00:15:58
*/
@Slf4j
@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User>
        implements UserService{
    @Override
    public Result register(UserRegisterDto userRegisterDto) {
        User one = lambdaQuery()
                .eq(User::getUsername, userRegisterDto.getUsername())
                .one();
        if(one!=null){
            return Result.fail("注册失败,该用户名已存在");
        }
        User user = BeanUtil.copyProperties(userRegisterDto, User.class);
        user.setNickname(getRandomNickname());
        //保存到用户表
       if(save(user)){
           return Result.ok();
       }
       return Result.fail("注册失败");
    }
    public String getRandomNickname(){
        return "user_"+ UUID.randomUUID().toString(true).substring(0,4);
    }
    public Result getUserInfo(HttpServletRequest request, HttpServletResponse response) {
        Long userId = UserHolder.getUserId();
//        获取用户信息
        User user = lambdaQuery()
                .eq(User::getUserId, userId)
                .one();
        // 检查是否有新 token
        String newToken = (String) request.getAttribute("newToken");
        if (newToken != null) {
            response.setHeader("New-Token", newToken); // 让前端知道需要替换 token
            log.debug("生成新的token:{}",newToken);
        }
        return Result.ok(user);
    }

    @Override
    public Result avatarUpload(MultipartFile avatar){
        String destinationDir=USER_AVATAR_PATH;
        String originalFilename = avatar.getOriginalFilename();
        File destinationPath = new File(destinationDir, originalFilename);
        try{
//             确保上传目录存在
            File destinationDirFile = new File(destinationDir);
            if(!destinationDirFile.exists()){
                destinationDirFile.mkdirs();
            }
            avatar.transferTo(destinationPath);
            Long userId = UserHolder.getUserId();
            boolean result = lambdaUpdate()
                    .eq(User::getUserId, userId)
                    .set(User::getAvatar, originalFilename)
                    .update();
            if(result){
                return Result.ok(originalFilename);
            }
        }catch (Exception e){
            e.printStackTrace();
        }
        return Result.fail("上传失败");
    }

    @Override
    public Result updateNickname(String nickname) {
        boolean result = lambdaUpdate()
                .eq(User::getUserId, UserHolder.getUserId())
                .set(User::getNickname, nickname)
                .update();
        if(result){
            return Result.ok(nickname);
        }
        return Result.fail("修改失败");
    }

    @Override
    public Result updatePhone(String phone) {
        boolean result = Db.lambdaUpdate(User.class)
                .eq(User::getUserId, UserHolder.getUserId())
                .set(User::getPhone, phone)
                .update();
        if(result){
            return Result.ok(phone);
        }
        return Result.fail("修改失败");
    }

    @Override
    public Result updateEmail(String email) {
        boolean result = lambdaUpdate()
                .eq(User::getUserId, UserHolder.getUserId())
                .set(User::getEmail,email)
                .update();
        if(result){
            return Result.ok(email);
        }
        return Result.fail("修改失败");
    }

}









