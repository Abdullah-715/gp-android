package com.gp.customer.model.main;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public class ActiveLanguage {

    @SerializedName("lang_id")
    @Expose
    private String langId;
    @SerializedName("lang_code")
    @Expose
    private String langCode;
    @SerializedName("name")
    @Expose
    private String name = "";
    @SerializedName("status")
    @Expose
    private String status;
    @SerializedName("country_code")
    @Expose
    private String countryCode;
    @SerializedName("direction")
    @Expose
    private String direction;

    public String getLangId() {
        return langId;
    }

    public void setLangId(String langId) {
        this.langId = langId;
    }

    public String getLangCode() {
        return langCode;
    }

    public void setLangCode(String langCode) {
        this.langCode = langCode;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getCountryCode() {
        return countryCode;
    }

    public void setCountryCode(String countryCode) {
        this.countryCode = countryCode;
    }

    public String getDirection() {
        return direction;
    }

    public void setDirection(String direction) {
        this.direction = direction;
    }

}
