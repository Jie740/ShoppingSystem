package com.clj.controller;

import io.swagger.annotations.Api;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Api(tags = "商品接口")
@RestController
@RequestMapping("/product")
public class ProductController {
//    @Resource
//    private ProductService productService;
//    @ApiOperation("添加商品")
//    @PostMapping("add")
//    public Result add(@RequestBody Product product) {
//        return productService.add(product);
//    }
//
//    @ApiOperation("删除商品")
//    @DeleteMapping("delete/{productId}")
//    public Result delete(@PathVariable Long productId) {
//        return productService.removeById(productId) ? Result.ok() : Result.fail("删除失败");
//    }
//
//    @ApiOperation("修改商品")
//    @PutMapping("update/{productId}")
//    public Result update(@PathVariable Long productId,@RequestBody Product productDto) {
//        Product product = BeanUtil.copyProperties(productDto, Product.class);
//        product.setProductId(productId);
//        return productService.updateById(product) ? Result.ok() : Result.fail("修改失败");
//    }
//
//    @ApiOperation("查询商品")
//    @GetMapping("get")
//    public Result get() {
//        return Result.ok(productService.list());
//    }
}
