package com.gp.customer.model.checkout;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

/**
 * Created by shaileshkumar on 12,May,2020
 */
public class PaytabPaymentData {
    @SerializedName("MERCHANT_EMAIL")
    @Expose
    private String merchantEmail;
    @SerializedName("SECRET_KEY")
    @Expose
    private String secretKey;
    @SerializedName("TRANSACTION_TITLE")
    @Expose
    private String transactionTitle;
    @SerializedName("AMOUNT")
    @Expose
    private double amount;
    @SerializedName("CURRENCY_CODE")
    @Expose
    private String currencyCode;
    @SerializedName("CUSTOMER_PHONE_NUMBER")
    @Expose
    private String customerPhoneNumber;
    @SerializedName("CUSTOMER_EMAIL")
    @Expose
    private String customerEmail;
    @SerializedName("ORDER_ID")
    @Expose
    private String orderId;
    @SerializedName("PRODUCT_NAME")
    @Expose
    private String productName;
    @SerializedName("ADDRESS_BILLING")
    @Expose
    private String bAddress;
    @SerializedName("CITY_BILLING")
    @Expose
    private String bCity;
    @SerializedName("STATE_BILLING")
    @Expose
    private String bState;
    @SerializedName("COUNTRY_BILLING")
    @Expose
    private String bCountry;
    @SerializedName("POSTAL_CODE_BILLING")
    @Expose
    private String bCode;
    @SerializedName("ADDRESS_SHIPPING")
    @Expose
    private String sAddress;
    @SerializedName("CITY_SHIPPING")
    @Expose
    private String sCity;
    @SerializedName("STATE_SHIPPING")
    @Expose
    private String sState;
    @SerializedName("COUNTRY_SHIPPING")
    @Expose
    private String sCountry;
    @SerializedName("POSTAL_CODE_SHIPPING")
    @Expose
    private String sCode;

    public String getbCode() {
        return bCode;
    }

    public void setbCode(String bCode) {
        this.bCode = bCode;
    }

    public String getsAddress() {
        return sAddress;
    }

    public void setsAddress(String sAddress) {
        this.sAddress = sAddress;
    }

    public String getsCity() {
        return sCity;
    }

    public void setsCity(String sCity) {
        this.sCity = sCity;
    }

    public String getsState() {
        return sState;
    }

    public void setsState(String sState) {
        this.sState = sState;
    }

    public String getsCountry() {
        return sCountry;
    }

    public void setsCountry(String sCountry) {
        this.sCountry = sCountry;
    }

    public String getsCode() {
        return sCode;
    }

    public void setsCode(String sCode) {
        this.sCode = sCode;
    }

    public String getMerchantEmail() {
        return merchantEmail;
    }

    public void setMerchantEmail(String merchantEmail) {
        this.merchantEmail = merchantEmail;
    }

    public String getSecretKey() {
        return secretKey;
    }

    public void setSecretKey(String secretKey) {
        this.secretKey = secretKey;
    }

    public String getTransactionTitle() {
        return transactionTitle;
    }

    public void setTransactionTitle(String transactionTitle) {
        this.transactionTitle = transactionTitle;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public String getCurrencyCode() {
        return currencyCode;
    }

    public void setCurrencyCode(String currencyCode) {
        this.currencyCode = currencyCode;
    }

    public String getCustomerPhoneNumber() {
        return customerPhoneNumber;
    }

    public void setCustomerPhoneNumber(String customerPhoneNumber) {
        this.customerPhoneNumber = customerPhoneNumber;
    }

    public String getCustomerEmail() {
        return customerEmail;
    }

    public void setCustomerEmail(String customerEmail) {
        this.customerEmail = customerEmail;
    }

    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public String getbAddress() {
        return bAddress;
    }

    public void setbAddress(String bAddress) {
        this.bAddress = bAddress;
    }

    public String getbCity() {
        return bCity;
    }

    public void setbCity(String bCity) {
        this.bCity = bCity;
    }

    public String getbState() {
        return bState;
    }

    public void setbState(String bState) {
        this.bState = bState;
    }

    public String getbCountry() {
        return bCountry;
    }

    public void setbCountry(String bCountry) {
        this.bCountry = bCountry;
    }
}
