
package com.gp.customer.model.checkout;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

import java.util.List;

public class AllShippings {

    @SerializedName("shipping_info")
    @Expose
    private List<ShippingInfo> shippingInfo = null;
    @SerializedName("total_shipping_cost")
    @Expose
    private String totalShippingCost;
    @SerializedName("text")
    @Expose
    private List<String> text = null;

    public List<ShippingInfo> getShippingInfo() {
        return shippingInfo;
    }

    public void setShippingInfo(List<ShippingInfo> shippingInfo) {
        this.shippingInfo = shippingInfo;
    }

    public String getTotalShippingCost() {
        return totalShippingCost;
    }

    public void setTotalShippingCost(String totalShippingCost) {
        this.totalShippingCost = totalShippingCost;
    }

    public List<String> getText() {
        return text;
    }

    public void setText(List<String> text) {
        this.text = text;
    }

}
