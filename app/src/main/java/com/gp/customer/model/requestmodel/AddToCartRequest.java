package com.gp.customer.model.requestmodel;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;


public class AddToCartRequest {
    @SerializedName("product_data")
    @Expose
    private ProductData productData;
    @SerializedName("lang_code")
    @Expose
    private String languageCode;
    @SerializedName("currency_code")
    @Expose
    private String currencyCode;


    public ProductData getProductData() {
        return productData;
    }

    public void setProductData(ProductData productData) {
        this.productData = productData;
    }

    public String getCurrencyCode() {
        return currencyCode;
    }

    public void setCurrencyCode(String currencyCode) {
        this.currencyCode = currencyCode;
    }

    public String getLanguageCode() {
        return languageCode;
    }

    public void setLanguageCode(String languageCode) {
        this.languageCode = languageCode;
    }
}
