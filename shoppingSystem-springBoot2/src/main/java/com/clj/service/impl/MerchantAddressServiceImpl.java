package com.clj.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.clj.domain.pojo.MerchantAddress;
import com.clj.service.MerchantAddressService;
import com.clj.mapper.MerchantAddressMapper;
import org.springframework.stereotype.Service;

/**
* @author j
* @description 针对表【merchant_address】的数据库操作Service实现
* @createDate 2025-07-28 00:52:44
*/
@Service
public class MerchantAddressServiceImpl extends ServiceImpl<MerchantAddressMapper, MerchantAddress>
    implements MerchantAddressService{

}




