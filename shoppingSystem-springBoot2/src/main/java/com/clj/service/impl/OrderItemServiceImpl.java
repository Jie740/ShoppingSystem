package com.clj.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.clj.domain.pojo.OrderItem;
import com.clj.service.OrderItemService;
import com.clj.mapper.OrderItemMapper;
import org.springframework.stereotype.Service;

/**
* @author j
* @description 针对表【order_item】的数据库操作Service实现
* @createDate 2025-07-28 00:16:38
*/
@Service
public class OrderItemServiceImpl extends ServiceImpl<OrderItemMapper, OrderItem>
    implements OrderItemService{

}




