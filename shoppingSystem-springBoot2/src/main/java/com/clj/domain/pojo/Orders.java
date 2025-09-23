package com.clj.domain.pojo;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.math.BigDecimal;
import java.util.Date;
import lombok.Data;

/**
 * 
 * @TableName orders
 */
@TableName(value ="orders")
@Data
public class Orders {
    /**
     * 订单ID
     */
    @TableId(type = IdType.AUTO)
    private Long orderId;

    /**
     * 订单编号
     */
    private String orderNo;

    /**
     * 用户ID
     */
    private Long userId;

    /**
     * 商家ID
     */
    private Long merchantId;

    /**
     * 订单总价
     */
    private BigDecimal totalPrice;

    /**
     * 状态：0待支付，1已支付，2待发货，3已发货，4已完成，5已取消
     */
    private Integer status;

    /**
     * 收货人姓名
     */
    private String receiverName;

    /**
     * 收货人电话
     */
    private String receiverPhone;

    /**
     * 
     */
    private String userProvince;

    /**
     * 
     */
    private String userCity;

    /**
     * 
     */
    private String userDistrict;

    /**
     * 
     */
    private String userDetailAddress;

    /**
     * 
     */
    private String merchantProvince;

    /**
     * 
     */
    private String merchantCity;

    /**
     * 
     */
    private String merchantDistrict;

    /**
     * 
     */
    private String merchantDetailAddress;

    /**
     * 创建时间
     */
    private Date createTime;

    @Override
    public boolean equals(Object that) {
        if (this == that) {
            return true;
        }
        if (that == null) {
            return false;
        }
        if (getClass() != that.getClass()) {
            return false;
        }
        Orders other = (Orders) that;
        return (this.getOrderId() == null ? other.getOrderId() == null : this.getOrderId().equals(other.getOrderId()))
            && (this.getOrderNo() == null ? other.getOrderNo() == null : this.getOrderNo().equals(other.getOrderNo()))
            && (this.getUserId() == null ? other.getUserId() == null : this.getUserId().equals(other.getUserId()))
            && (this.getMerchantId() == null ? other.getMerchantId() == null : this.getMerchantId().equals(other.getMerchantId()))
            && (this.getTotalPrice() == null ? other.getTotalPrice() == null : this.getTotalPrice().equals(other.getTotalPrice()))
            && (this.getStatus() == null ? other.getStatus() == null : this.getStatus().equals(other.getStatus()))
            && (this.getReceiverName() == null ? other.getReceiverName() == null : this.getReceiverName().equals(other.getReceiverName()))
            && (this.getReceiverPhone() == null ? other.getReceiverPhone() == null : this.getReceiverPhone().equals(other.getReceiverPhone()))
            && (this.getUserProvince() == null ? other.getUserProvince() == null : this.getUserProvince().equals(other.getUserProvince()))
            && (this.getUserCity() == null ? other.getUserCity() == null : this.getUserCity().equals(other.getUserCity()))
            && (this.getUserDistrict() == null ? other.getUserDistrict() == null : this.getUserDistrict().equals(other.getUserDistrict()))
            && (this.getUserDetailAddress() == null ? other.getUserDetailAddress() == null : this.getUserDetailAddress().equals(other.getUserDetailAddress()))
            && (this.getMerchantProvince() == null ? other.getMerchantProvince() == null : this.getMerchantProvince().equals(other.getMerchantProvince()))
            && (this.getMerchantCity() == null ? other.getMerchantCity() == null : this.getMerchantCity().equals(other.getMerchantCity()))
            && (this.getMerchantDistrict() == null ? other.getMerchantDistrict() == null : this.getMerchantDistrict().equals(other.getMerchantDistrict()))
            && (this.getMerchantDetailAddress() == null ? other.getMerchantDetailAddress() == null : this.getMerchantDetailAddress().equals(other.getMerchantDetailAddress()))
            && (this.getCreateTime() == null ? other.getCreateTime() == null : this.getCreateTime().equals(other.getCreateTime()));
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((getOrderId() == null) ? 0 : getOrderId().hashCode());
        result = prime * result + ((getOrderNo() == null) ? 0 : getOrderNo().hashCode());
        result = prime * result + ((getUserId() == null) ? 0 : getUserId().hashCode());
        result = prime * result + ((getMerchantId() == null) ? 0 : getMerchantId().hashCode());
        result = prime * result + ((getTotalPrice() == null) ? 0 : getTotalPrice().hashCode());
        result = prime * result + ((getStatus() == null) ? 0 : getStatus().hashCode());
        result = prime * result + ((getReceiverName() == null) ? 0 : getReceiverName().hashCode());
        result = prime * result + ((getReceiverPhone() == null) ? 0 : getReceiverPhone().hashCode());
        result = prime * result + ((getUserProvince() == null) ? 0 : getUserProvince().hashCode());
        result = prime * result + ((getUserCity() == null) ? 0 : getUserCity().hashCode());
        result = prime * result + ((getUserDistrict() == null) ? 0 : getUserDistrict().hashCode());
        result = prime * result + ((getUserDetailAddress() == null) ? 0 : getUserDetailAddress().hashCode());
        result = prime * result + ((getMerchantProvince() == null) ? 0 : getMerchantProvince().hashCode());
        result = prime * result + ((getMerchantCity() == null) ? 0 : getMerchantCity().hashCode());
        result = prime * result + ((getMerchantDistrict() == null) ? 0 : getMerchantDistrict().hashCode());
        result = prime * result + ((getMerchantDetailAddress() == null) ? 0 : getMerchantDetailAddress().hashCode());
        result = prime * result + ((getCreateTime() == null) ? 0 : getCreateTime().hashCode());
        return result;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", orderId=").append(orderId);
        sb.append(", orderNo=").append(orderNo);
        sb.append(", userId=").append(userId);
        sb.append(", merchantId=").append(merchantId);
        sb.append(", totalPrice=").append(totalPrice);
        sb.append(", status=").append(status);
        sb.append(", receiverName=").append(receiverName);
        sb.append(", receiverPhone=").append(receiverPhone);
        sb.append(", userProvince=").append(userProvince);
        sb.append(", userCity=").append(userCity);
        sb.append(", userDistrict=").append(userDistrict);
        sb.append(", userDetailAddress=").append(userDetailAddress);
        sb.append(", merchantProvince=").append(merchantProvince);
        sb.append(", merchantCity=").append(merchantCity);
        sb.append(", merchantDistrict=").append(merchantDistrict);
        sb.append(", merchantDetailAddress=").append(merchantDetailAddress);
        sb.append(", createTime=").append(createTime);
        sb.append("]");
        return sb.toString();
    }
}