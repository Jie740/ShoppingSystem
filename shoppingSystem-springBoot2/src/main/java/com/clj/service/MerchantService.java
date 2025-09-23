package com.clj.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.clj.domain.dto.MerchantRegisterDto;
import com.clj.domain.pojo.Merchant;
import com.clj.utils.Result;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
* @author j
* @description 针对表【merchant】的数据库操作Service
* @createDate 2025-07-28 00:16:22
*/
public interface MerchantService extends IService<Merchant> {
    Result add(MerchantRegisterDto merchantRegisterDto);

    Result getUserInfo(HttpServletRequest request, HttpServletResponse response);

    //    修改头像
    Result avatarUpload(MultipartFile avatar);

    //    修改店铺名
    Result updateShopName(String shopName);

    //    修改手机号
    Result updatePhone(String phone);

}
