package com.clj.controller;

import com.clj.domain.dto.UserRegisterDto;
import com.clj.service.UserService;
import com.clj.utils.Result;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.util.Map;


@Api(tags = "用户管理接口")
@RestController
@RequestMapping("/user")
public class UserController {
    @Resource
    private UserService userService;
    @ApiOperation("添加用户")
    @PostMapping("register")
    public Result add(@ApiParam("用户表单") @RequestBody UserRegisterDto userRegisterDto){
        return userService.register(userRegisterDto);
    }

    @ApiOperation("获取所有用户")
    @GetMapping("get")
    public Result get() {
        return Result.ok(userService.list());
    }
    @ApiOperation("获取用户信息")
    @GetMapping("info")
    public Result getUserInfo(@RequestHeader("Authorization") String token,HttpServletRequest request, HttpServletResponse response) {
        return userService.getUserInfo(request,response);
    }


    @ApiOperation("上传头像")
    @PostMapping("updateAvatar")
    public Result avatarUpload(@RequestHeader("Authorization") String token, @ApiParam("头像") MultipartFile avatar) {
        return userService.avatarUpload(avatar);
    }

    @ApiOperation("修改昵称")
    @PostMapping("updateNickname")
    public Result updateNickname(@RequestHeader("Authorization") String token, @ApiParam("昵称") @RequestBody Map<String,String> body) {
        String nickname = body.get("nickname");
        return userService.updateNickname(nickname);
    }

    @ApiOperation("修改手机号")
    @PostMapping("updatePhone")
    public Result updatePhone(@RequestHeader("Authorization") String token, @ApiParam("手机号") @RequestBody Map<String,String> body) {
        String phone = body.get("phone");
        return userService.updatePhone(phone);
    }

    @ApiOperation("修改邮箱")
    @PostMapping("updateEmail")
    public Result updateEmail(@RequestHeader("Authorization") String token, @ApiParam("邮箱") @RequestBody Map<String,String> body) {
        String email=body.get("email");
        return userService.updateEmail(email);
    }

}
