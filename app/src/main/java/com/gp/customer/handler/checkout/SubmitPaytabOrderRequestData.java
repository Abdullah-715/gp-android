package com.gp.customer.handler.checkout;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

/**
 * Created by shaileshkumar on 12,May,2020
 */
public class SubmitPaytabOrderRequestData {
    @SerializedName("order_id")
    @Expose
    private String orderId;
    @SerializedName("transaction_id")
    @Expose
    private String transactionId;
    @SerializedName("response_message")
    @Expose
    private String responseMessage;
    @SerializedName("response_code")
    @Expose
    private String responseCode;
    //    @SerializedName("lang_code")
//    @Expose
//    private String langCode;
    @SerializedName("user_id")
    @Expose
    private String userId;

    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public String getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(String transactionId) {
        this.transactionId = transactionId;
    }

    public String getResponseMessage() {
        return responseMessage;
    }

    public void setResponseMessage(String responseMessage) {
        this.responseMessage = responseMessage;
    }

//    public String getLangCode() {
//        return langCode;
//    }
//
//    public void setLangCode(String langCode) {
//        this.langCode = langCode;
//    }

    public String getResponseCode() {
        return responseCode;
    }

    public void setResponseCode(String responseCode) {
        this.responseCode = responseCode;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

}
