package com.gp.customer.model.requestmodel;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

import java.util.List;


public class OfflineCartRequestData {
    @SerializedName("user_id")
    @Expose
    private String urserId;
    @SerializedName("addtocart")
    @Expose
    private List<AddToCartRequest> offlineCArtData;
    @SerializedName("lang_code")
    @Expose
    private String languageCode;
    @SerializedName("currency_code")
    @Expose
    private String currencyCode;


    public List<AddToCartRequest> getOfflineCArtData() {
        return offlineCArtData;
    }

    public void setOfflineCArtData(List<AddToCartRequest> offlineCArtData) {
        this.offlineCArtData = offlineCArtData;
    }

    public String getUrserId() {
        return urserId;
    }

    public void setUrserId(String urserId) {
        this.urserId = urserId;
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
