package com.clj.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.clj.domain.pojo.UserAddress;
import com.clj.service.UserAddressService;
import com.clj.mapper.UserAddressMapper;
import org.springframework.stereotype.Service;

/**
* @author j
* @description 针对表【user_address】的数据库操作Service实现
* @createDate 2025-07-28 00:16:56
*/
@Service
public class UserAddressServiceImpl extends ServiceImpl<UserAddressMapper, UserAddress>
    implements UserAddressService{

}




