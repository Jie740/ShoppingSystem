package com.clj.controller;

import com.clj.service.OrdersService;
import com.clj.utils.Result;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

@Api(tags = "订单接口")
@RestController
@RequestMapping("/orderInfo")
public class OrdersController {
    @Resource
    private OrdersService ordersService;

    @ApiOperation("删除订单")
    @DeleteMapping("delete/{orderId}")
    public Result delete(@PathVariable Long orderId) {
        return  ordersService.removeById(orderId)?Result.ok():Result.fail("删除失败");
    }


    @ApiOperation("查询订单")
    @GetMapping("get")
    public Result get() {
        return Result.ok(ordersService.list());
    }
}
