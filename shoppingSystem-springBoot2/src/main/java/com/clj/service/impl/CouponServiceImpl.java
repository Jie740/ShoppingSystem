package com.clj.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.clj.domain.pojo.Coupon;
import com.clj.service.CouponService;
import com.clj.mapper.CouponMapper;
import org.springframework.stereotype.Service;

/**
* @author j
* @description 针对表【coupon】的数据库操作Service实现
* @createDate 2025-07-28 00:52:40
*/
@Service
public class CouponServiceImpl extends ServiceImpl<CouponMapper, Coupon>
    implements CouponService{

}




