package com.gp.customer.model.requestmodel;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;


public class ReviewRequestData {
    @SerializedName("name")
    @Expose
    private String name;
    @SerializedName("message")
    @Expose
    private String message;
    @SerializedName("rating_value")
    @Expose
    private float ratingValue;

    @SerializedName("user_id")
    @Expose
    private String customerId;
    @SerializedName("select_gdpr_agreement")
    @Expose
    private String selectGdprAgreement = "Y";

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public float getRatingValue() {
        return ratingValue;
    }

    public void setRatingValue(float ratingValue) {
        this.ratingValue = ratingValue;
    }

    public String getCustomerId() {
        return customerId;
    }

    public void setCustomerId(String customerId) {
        this.customerId = customerId;
    }

    public String getSelectGdprAgreement() {
        return selectGdprAgreement;
    }

    public void setSelectGdprAgreement(String selectGdprAgreement) {
        this.selectGdprAgreement = selectGdprAgreement;
    }
}
