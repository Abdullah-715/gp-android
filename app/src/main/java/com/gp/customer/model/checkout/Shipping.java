
package com.gp.customer.model.checkout;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

import java.util.List;

/// close by user
public class Shipping {

    @SerializedName("shipping_methods")
    @Expose
    private List<ShippingMethod> shippingMethods = null;
    @SerializedName("text")
    @Expose
    private List<String> text = null;

    @SerializedName("show_text")
    @Expose
    private boolean showText = false;

    @SerializedName("is_shipping_required")
    @Expose
    private boolean shippingRequired = true;

    @SerializedName("shipping_text")
    @Expose
    private String noShippingRequiredMSG = "";

    public List<ShippingMethod> getShippingMethods() {
        return shippingMethods;
    }

    public void setShippingMethods(List<ShippingMethod> shippingMethods) {
        this.shippingMethods = shippingMethods;
    }

    public List<String> getText() {
        return text;
    }

    public void setText(List<String> text) {
        this.text = text;
    }

    public boolean isShowText() {
        return showText;
    }

    public void setShowText(boolean showText) {
        this.showText = showText;
    }

    public boolean isShippingRequired() {
        return shippingRequired;
    }

    public void setShippingRequired(boolean shippingRequired) {
        this.shippingRequired = shippingRequired;
    }

    public String getNoShippingRequiredMSG() {
        return noShippingRequiredMSG;
    }

    public void setNoShippingRequiredMSG(String noShippingRequiredMSG) {
        this.noShippingRequiredMSG = noShippingRequiredMSG;
    }
}
