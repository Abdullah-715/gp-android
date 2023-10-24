package com.gp.customer.model.checkout;

public class PaymentDataResponse {

    /**
     * is_stripe_connect : Y
     * client_id : ca_GlQjPLTyU1CZmNwYdc4vBExfTgezAgnQ
     * publishable_key : pk_live_08Wu9kYw8SRwnjZvWCy39sPE00z1UA4j84
     * secret_key : sk_live_U3XqnSAdF5BEwt4uMkVqKWWP00gAF7YAJi
     * currency : GBP
     * payment_type : card
     */

    private String is_stripe_connect;
    private String client_id;
    private String publishable_key;
    private String secret_key;
    private String currency;
    private String payment_type;

    public String getIs_stripe_connect() {
        return is_stripe_connect;
    }

    public void setIs_stripe_connect(String is_stripe_connect) {
        this.is_stripe_connect = is_stripe_connect;
    }

    public String getClient_id() {
        return client_id;
    }

    public void setClient_id(String client_id) {
        this.client_id = client_id;
    }

    public String getPublishable_key() {
        return publishable_key;
    }

    public void setPublishable_key(String publishable_key) {
        this.publishable_key = publishable_key;
    }

    public String getSecret_key() {
        return secret_key;
    }

    public void setSecret_key(String secret_key) {
        this.secret_key = secret_key;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public String getPayment_type() {
        return payment_type;
    }

    public void setPayment_type(String payment_type) {
        this.payment_type = payment_type;
    }
}
