package com.clj.controller;

import com.clj.domain.pojo.Admin;
import com.clj.service.AdminService;
import com.clj.utils.Result;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

@Api(tags = "管理员接口")
@CrossOrigin
@RestController
@RequestMapping("/admin")
public class AdminController {
    @Resource
    private AdminService adminService;

    @ApiOperation("添加管理员")
    @PostMapping("register")
    public Result add(@RequestBody Admin admin) {
        return adminService.save(admin)?Result.ok():Result.fail("添加失败");
    }

    //TODO:获取用户列表
    @ApiOperation("获取用户信息列表")
    @GetMapping("/getUserList")
    private Result getUserList() {
        return null;
    }
}
