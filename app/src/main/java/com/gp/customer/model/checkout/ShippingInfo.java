
package com.gp.customer.model.checkout;

import android.text.Html;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

import java.util.List;

public class ShippingInfo {

    @SerializedName("company_id")
    @Expose
    private Integer companyId;
    @SerializedName("company")
    @Expose
    private String company;
    @SerializedName("products")
    @Expose
    private List<Product> products = null;
    @SerializedName("shipping_methods")
    @Expose
    private List<ShippingMethod> shippingMethods = null;

    @SerializedName("show_text")
    @Expose
    private boolean showText = false;

    @SerializedName("is_shipping_required")
    @Expose
    private boolean shippingRequired = true;

    @SerializedName("shipping_text")
    @Expose
    private String noShippingRequiredMSG = "";

    public Integer getCompanyId() {
        return companyId;
    }

    public void setCompanyId(Integer companyId) {
        this.companyId = companyId;
    }

    public String getCompany() {
        return company;
    }

    public void setCompany(String company) {
        this.company = company;
    }

    public List<Product> getProducts() {
        return products;
    }

    public void setProducts(List<Product> products) {
        this.products = products;
    }

    public List<ShippingMethod> getShippingMethods() {
        return shippingMethods;
    }

    public void setShippingMethods(List<ShippingMethod> shippingMethods) {
        this.shippingMethods = shippingMethods;
    }

    public boolean getShippingRequired() {
        return shippingRequired;
    }

    public void setShippingRequired(boolean shippingRequired) {
        this.shippingRequired = shippingRequired;
    }

    public String getNoShippingRequiredMSG() {
        return noShippingRequiredMSG;
    }

    public void setNoShippingRequiredMSG(String noShippingRequiredMSG) {
        noShippingRequiredMSG = Html.fromHtml(Html.fromHtml(noShippingRequiredMSG).toString()).toString();
        this.noShippingRequiredMSG = noShippingRequiredMSG;
    }

    public boolean isShowText() {
        return showText;
    }

    public void setShowText(boolean showText) {
        this.showText = showText;
    }
}
