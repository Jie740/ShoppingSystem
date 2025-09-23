package com.clj.controller;


import com.clj.service.CouponService;
import io.swagger.annotations.Api;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

@Api(tags = "优惠券接口")
@RestController
@RequestMapping("/coupon")
public class CouponController {
    @Resource
    private CouponService couponService;

//    @ApiOperation("添加优惠券")
//    @PostMapping("add")
//    public Result add(@RequestBody Coupon coupon){
//        return couponService.add(couponDto);
//    }
//
//    @ApiOperation("删除优惠券")
//    @DeleteMapping("delete/{couponId}")
//    public Result delete(@PathVariable Long couponId){
//        return couponService.removeById(couponId) ? Result.ok() : Result.fail("删除失败");
//    }
//
//    @ApiOperation("修改优惠券")
//    @PutMapping("update/{couponId}")
//    public Result update(@PathVariable Long couponId,@RequestBody CouponDto couponDto){
//        Coupon coupon = BeanUtil.copyProperties(couponDto, Coupon.class);
//        coupon.setCouponId(couponId);
//        return couponService.updateById(coupon) ? Result.ok() : Result.fail("修改失败");
//    }
//
//    @ApiOperation("查询优惠券")
//    @GetMapping("get")
//    public Result get(){
//        return Result.ok(couponService.list());
//    }
}
