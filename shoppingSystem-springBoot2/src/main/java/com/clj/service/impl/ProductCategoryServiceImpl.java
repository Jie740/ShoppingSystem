package com.clj.service.impl;

import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.clj.domain.dto.ProductCategoryDto;
import com.clj.domain.pojo.ProductCategory;
import com.clj.mapper.ProductCategoryMapper;
import com.clj.service.ProductCategoryService;
import com.clj.utils.Result;
import org.springframework.stereotype.Service;

/**
* @author j
* @description 针对表【product_category】的数据库操作Service实现
* @createDate 2025-07-28 00:16:48
*/
@Service
public class ProductCategoryServiceImpl extends ServiceImpl<ProductCategoryMapper, ProductCategory>
    implements ProductCategoryService{
    @Override
    public Result add(ProductCategoryDto productCategoryDto) {
        //查询是否存在
        ProductCategory one = this.lambdaQuery()
                .eq(ProductCategory::getCategoryName, productCategoryDto.getCategoryName())
                .one();
        if (one != null) {
            return Result.fail("商品类型已存在");
        }
        ProductCategory productCategory = BeanUtil.copyProperties(productCategoryDto, ProductCategory.class);
        return save(productCategory)?Result.ok():Result.fail("添加失败");
    }
}




