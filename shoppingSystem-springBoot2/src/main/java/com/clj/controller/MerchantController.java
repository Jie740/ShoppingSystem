package com.clj.controller;

import com.clj.domain.dto.MerchantRegisterDto;
import com.clj.service.MerchantService;
import com.clj.utils.Result;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@Api(tags = "商家接口")
@RestController
@RequestMapping("/merchant")
public class MerchantController {
    @Resource
    private MerchantService merchantService;
    @ApiOperation("添加商家")
    @PostMapping("register")
    public Result register(@RequestBody MerchantRegisterDto merchant){
        return merchantService.add(merchant);
    }

    @ApiOperation("删除商家")
    @DeleteMapping("delete/{merchantId}")
    public Result delete(@PathVariable Long merchantId){
        return merchantService.removeById(merchantId)?Result.ok():Result.fail("删除失败");
    }

    @ApiOperation("查询商家")
    @GetMapping("get")
    public Result get(){
        return Result.ok(merchantService.list());
    }

    @ApiOperation("商家信息")
    @GetMapping("info")
    public Result getUserInfo(@RequestHeader("Authorization") String token, HttpServletRequest request, HttpServletResponse response) {
        return merchantService.getUserInfo(request, response);
    }

    @ApiOperation("上传头像")
    @PostMapping("updateAvatar")
    public Result avatarUpload(@RequestHeader("Authorization") String token, @ApiParam("头像") @RequestParam("avatar") MultipartFile avatar) {
        return merchantService.avatarUpload(avatar);
    }

    @ApiOperation("修改店铺名")
    @PostMapping("updateShopName")
    public Result updateNickname(@RequestHeader("Authorization") String token, @ApiParam("昵称") @RequestParam("nickname") String shopName) {
        return merchantService.updateShopName(shopName);
    }

    @ApiOperation("修改手机号")
    @PostMapping("updatePhone")
    public Result updatePhone(@RequestHeader("Authorization") String token, @ApiParam("手机号") @RequestParam("phone") String phone) {
        return merchantService.updatePhone(phone);
    }
}
