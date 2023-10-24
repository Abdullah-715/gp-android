package com.gp.customer.model.cart;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

import java.io.Serializable;

/**
 * Created by aman.gupta on 11/8/17.
 */

public class AppliedPromotions implements Serializable {

    @SerializedName("promotion_id")
    @Expose
    String promotion_id = null;
    @SerializedName("name")
    @Expose
    private String name;

    @SerializedName("cancel_coupon")
    @Expose
    private boolean cancelCoupan = false;
    @SerializedName("coupon_code")
    @Expose
    private String couponCode;

    public String getPromotion_id() {
        return promotion_id;
    }

    public void setPromotion_id(String promotion_id) {
        this.promotion_id = promotion_id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCouponCode() {
        return couponCode;
    }

    public void setCouponCode(String couponCode) {
        this.couponCode = couponCode;
    }

    public boolean isCancelCoupan() {
        return cancelCoupan;
    }

    public void setCancelCoupan(boolean cancelCoupan) {
        this.cancelCoupan = cancelCoupan;
    }
}
