package com.gp.customer.model.requestmodel;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;


public class OrderCommunicationMSGRequest {
    @SerializedName("message")
    @Expose
    private String message;
    @SerializedName("thread_id")
    @Expose
    private String threadId;
    @SerializedName("order_id")
    @Expose
    private String orderId;
    @SerializedName("name")
    @Expose
    private String name;
    @SerializedName("select_gdpr_agreement")
    @Expose
    private String selectGdprAgreement = "Y";

    private boolean gdprAggrement = false;

    @SerializedName("user_id")
    @Expose
    private String userId;

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getThreadId() {
        return threadId;
    }

    public void setThreadId(String threadId) {
        this.threadId = threadId;
    }

    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSelectGdprAgreement() {
        return selectGdprAgreement;
    }

    public void setSelectGdprAgreement(String selectGdprAgreement) {
        this.selectGdprAgreement = selectGdprAgreement;
    }

    public boolean isGdprAggrement() {
        return gdprAggrement;
    }

    public void setGdprAggrement(boolean gdprAggrement) {
        this.gdprAggrement = gdprAggrement;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }
}
