package com.clj.domain.dto;


import lombok.Data;

@Data
public class ProductCategoryDto {
    /**
     * 商品类型名
     */
    private String categoryName;

    /**
     * 商品类型状态
     */

    private Integer status;
    /**
     * 排序字段
     */
    private Integer sort;
}
