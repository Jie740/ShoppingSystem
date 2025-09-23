package com.clj.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.clj.domain.pojo.ShoppingCart;
import com.clj.service.ShoppingCartService;
import com.clj.mapper.ShoppingCartMapper;
import org.springframework.stereotype.Service;

/**
* @author j
* @description 针对表【shopping_cart】的数据库操作Service实现
* @createDate 2025-07-28 00:16:53
*/
@Service
public class ShoppingCartServiceImpl extends ServiceImpl<ShoppingCartMapper, ShoppingCart>
    implements ShoppingCartService{

}




