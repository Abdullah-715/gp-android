package com.gp.customer.model.requestmodel;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

import java.util.Map;


public class ProductData {
    @SerializedName("amount")
    @Expose
    private String amount;
    @SerializedName("product_options")
    @Expose
    private Map<String, String> productOptions;
    @SerializedName("extra")
    @Expose
    private Map<String, String> extra;
    @SerializedName("product_id")
    @Expose
    private String productId;
    @SerializedName("object_id")
    @Expose
    private String objectId;
    @SerializedName("lang_code")
    @Expose
    private String languageCode;
    @SerializedName("currency_code")
    @Expose
    private String currencyCode;

    public String getAmount() {
        return amount;
    }

    public void setAmount(String amount) {
        this.amount = amount;
    }

    public Map<String, String> getProductOptions() {
        return productOptions;
    }

    public void setProductOptions(Map<String, String> productOptions) {
        this.productOptions = productOptions;
    }

    public Map<String, String> getExtra() {
        return extra;
    }

    public void setExtra(Map<String, String> extra) {
        this.extra = extra;
    }

    public String getProductId() {
        return productId;
    }

    public void setProductId(String productId) {
        this.productId = productId;
    }

    public String getObjectId() {
        return objectId;
    }

    public void setObjectId(String objectId) {
        this.objectId = objectId;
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
}
