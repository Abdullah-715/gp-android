package com.gp.customer.model.requestmodel;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

import java.util.Map;


public class UpdateCartRequest {
    @SerializedName("scope")
    @Expose
    private String scope;
    @SerializedName("width")
    @Expose
    private String width;
    @SerializedName("gc")
    @Expose
    private String gc;
    @SerializedName("lang_code")
    @Expose
    private String languageCode;
    @SerializedName("currency_code")
    @Expose
    private String currencyCode;
    @SerializedName("cart_products")
    @Expose
    private Map<String, ProductData> cartProducts;

    public String getScope() {
        return scope;
    }

    public void setScope(String scope) {
        this.scope = scope;
    }

    public String getWidth() {
        return width;
    }

    public void setWidth(String width) {
        this.width = width;
    }

    public String getGc() {
        return gc;
    }

    public void setGc(String gc) {
        this.gc = gc;
    }

    public String getLanguageCode() {
        return languageCode;
    }

    public void setLanguageCode(String languageCode) {
        this.languageCode = languageCode;
    }

    public String getCurrencyCode() {
        return currencyCode;
    }

    public void setCurrencyCode(String currencyCode) {
        this.currencyCode = currencyCode;
    }

    public Map<String, ProductData> getCartProducts() {
        return cartProducts;
    }

    public void setCartProducts(Map<String, ProductData> cartProducts) {
        this.cartProducts = cartProducts;
    }
}
