package com.clj.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.clj.domain.pojo.Admin;
import com.clj.service.AdminService;
import com.clj.mapper.AdminMapper;
import org.springframework.stereotype.Service;

/**
* @author j
* @description 针对表【admin】的数据库操作Service实现
* @createDate 2025-07-28 00:52:34
*/
@Service
public class AdminServiceImpl extends ServiceImpl<AdminMapper, Admin>
    implements AdminService{

}




