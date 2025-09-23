package com.clj.controller;

import cn.hutool.core.bean.BeanUtil;
import com.clj.domain.dto.ProductCategoryDto;
import com.clj.domain.pojo.ProductCategory;
import com.clj.service.ProductCategoryService;
import com.clj.utils.Result;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

@Api(tags = "商品类型接口")
@RestController
@RequestMapping("/productCategory")
public class ProductCategoryController {
    @Resource
    private ProductCategoryService productCategoryService;

    @ApiOperation("添加商品类型")
    @PostMapping("add")
    public Result add(@RequestBody ProductCategoryDto productCategoryDto){
        return productCategoryService.add(productCategoryDto);
    }

    @ApiOperation("删除商品类型")
    @DeleteMapping("delete/{categoryId}")
    public Result delete(@PathVariable Long categoryId){
        return productCategoryService.removeById(categoryId) ? Result.ok() : Result.fail("删除失败");
    }

    @ApiOperation("修改商品类型")
    @PutMapping("update/{categoryId}")
    public Result update(@PathVariable Long categoryId,@RequestBody ProductCategoryDto productCategoryDto){
        ProductCategory productCategory = BeanUtil.copyProperties(productCategoryDto, ProductCategory.class);
        productCategory.setCategoryId(categoryId);
        return productCategoryService.updateById(productCategory) ? Result.ok() : Result.fail("修改失败");
    }

    @ApiOperation("查询商品类型")
    @GetMapping("get")
    public Result get(){
        return Result.ok(productCategoryService.list());
    }
}
