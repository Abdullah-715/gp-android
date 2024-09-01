package com.gp.customer.handler.order;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public class ReorderRequestData {

    @SerializedName("currency_code")
    @Expose
    private String currencyCode;

    @SerializedName("lang_code")
    @Expose
    private String langCode;

    @SerializedName("user_id")
    @Expose
    private String userId;

    public String getCurrencyCode() {
        return currencyCode;
    }

    public void setCurrencyCode(String currencyCode) {
        this.currencyCode = currencyCode;
    }

    public String getLangCode() {return  langCode;}

    public void setLangCode(String langCode) {this.langCode = langCode;}

    public String getUserId() {return userId;}

    public void setUserId(String userId) {this.userId = userId;}
}
