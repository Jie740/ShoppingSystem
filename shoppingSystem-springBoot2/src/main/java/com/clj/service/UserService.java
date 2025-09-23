package com.clj.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.clj.domain.dto.UserRegisterDto;
import com.clj.domain.pojo.User;
import com.clj.utils.Result;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
* @author j
* @description 针对表【user】的数据库操作Service
* @createDate 2025-07-28 00:15:58
*/
public interface UserService extends IService<User> {
    Result register(UserRegisterDto userRegisterDto);

    Result getUserInfo(HttpServletRequest request, HttpServletResponse response);

    //    修改头像
    Result avatarUpload(MultipartFile avatar);

    //    修改昵称
    Result updateNickname(String nickname);

    //    修改手机号
    Result updatePhone(String phone);

    //    修改邮箱
    Result updateEmail(String email);
}
