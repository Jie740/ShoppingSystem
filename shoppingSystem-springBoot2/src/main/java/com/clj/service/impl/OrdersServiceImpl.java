package com.clj.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.clj.domain.pojo.Orders;
import com.clj.service.OrdersService;
import com.clj.mapper.OrdersMapper;
import org.springframework.stereotype.Service;

/**
* @author j
* @description 针对表【orders】的数据库操作Service实现
* @createDate 2025-07-28 00:16:41
*/
@Service
public class OrdersServiceImpl extends ServiceImpl<OrdersMapper, Orders>
    implements OrdersService{

}




