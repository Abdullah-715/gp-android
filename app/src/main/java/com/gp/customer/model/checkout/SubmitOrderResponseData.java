package com.gp.customer.model.checkout;

import com.google.gson.Gson;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

import java.util.Map;


public class SubmitOrderResponseData {
    @SerializedName("order_id")
    @Expose
    private String orderId;
    @SerializedName("payment_intent_secret")
    @Expose
    private String paymentIntentSecret;
    private boolean redirect_payment;
    private String redirect_url;
    private String success_url;
    private String fail_url;
    private Map redirect_content;
    @SerializedName("error")
    @Expose
    private boolean error;
    @SerializedName("msg")
    @Expose
    private String message;
    @SerializedName("html")
    @Expose
    private String html;

    public String getWebview_content() {
        if(redirect_content != null && redirect_content.get("html") != null){
            return (String) redirect_content.get("html");
        }
        return null;
    }

    public String getRedirect_url() {
        return redirect_url;
    }

    public void setRedirect_url(String redirect_url) {
        this.redirect_url = redirect_url;
    }

    public String getSuccess_url() {
        return success_url;
    }

    public void setSuccess_url(String success_url) {
        this.success_url = success_url;
    }

    public String getFail_url() {
        return fail_url;
    }

    public void setFail_url(String fail_url) {
        this.fail_url = fail_url;
    }

    public boolean isRedirect_payment() {
        return redirect_payment;
    }

    public void setRedirect_payment(boolean redirect_payment) {
        this.redirect_payment = redirect_payment;
    }

    public String getPaymentIntentSecret() {
        return paymentIntentSecret;
    }

    public void setPaymentIntentSecret(String paymentIntentSecret) {
        this.paymentIntentSecret = paymentIntentSecret;
    }

    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public boolean getError() {
        return error;
    }

    public void setError(boolean error) {
        this.error = error;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getHtml() {
        return html;
    }

    public void setHtml(String html) {
        this.html = html;
    }
}
