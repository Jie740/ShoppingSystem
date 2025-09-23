package com.clj.domain.dto;

import lombok.Data;

@Data
public class MerchantRegisterDto {
    /**
     * 用户名
     */
    private String username;

    /**
     * 密码（加密后）
     */
    private String password;

    /**
     * 店铺名
     */
    private String shopName;

    /**
     * 联系方式
     */
    private String phone;

}
