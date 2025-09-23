package com.clj.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.clj.domain.dto.ProductCategoryDto;
import com.clj.domain.pojo.ProductCategory;
import com.clj.utils.Result;

/**
* @author j
* @description 针对表【product_category】的数据库操作Service
* @createDate 2025-07-28 00:16:48
*/
public interface ProductCategoryService extends IService<ProductCategory> {
    Result add(ProductCategoryDto productCategoryDto);

}
