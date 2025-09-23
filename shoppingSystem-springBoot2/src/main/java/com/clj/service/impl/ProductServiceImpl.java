package com.clj.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.clj.domain.pojo.Product;
import com.clj.service.ProductService;
import com.clj.mapper.ProductMapper;
import org.springframework.stereotype.Service;

/**
* @author j
* @description 针对表【product】的数据库操作Service实现
* @createDate 2025-07-28 00:16:45
*/
@Service
public class ProductServiceImpl extends ServiceImpl<ProductMapper, Product>
    implements ProductService{

}




