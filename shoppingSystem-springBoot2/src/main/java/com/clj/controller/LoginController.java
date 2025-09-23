package com.clj.controller;

import com.clj.domain.dto.LoginDto;
import com.clj.service.LoginService;
import com.clj.utils.Result;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;

@Api(tags = "登录接口")
@RestController
public class LoginController {
    @Resource
    private LoginService loginService;
    @ApiOperation("登录")
    @PostMapping("/login")
    public Result login(@RequestBody LoginDto loginDto) {
        return loginService.login(loginDto);
    }

    @ApiOperation("退出登录")
    @PostMapping("loginOut")
    public Result logout(@RequestHeader("Authorization") String token, HttpServletRequest request) {
        return loginService.loginOut(request);
    }
}
