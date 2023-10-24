package com.gp.customer.model.requestmodel;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

import java.io.Serializable;
import java.util.List;


public class SubmitOrderRequestData implements Serializable {

    @SerializedName("user_id")
    @Expose
    private String userId;
    @SerializedName("order_id")
    @Expose
    private String orderId;
    @SerializedName("profile_id")
    @Expose
    private String profileId;
    @SerializedName("company_id")
    @Expose
    private String companyId;
    @SerializedName("payment_id")
    @Expose
    private String paymentId;
    @SerializedName("gc")
    @Expose
    private String gc;
    //    @SerializedName("after_coupon_code_total")
//    @Expose
//    private String afterCoupanCode;
//    @SerializedName("guest_checkout")
//    @Expose
//    private BillingShippingRequestModel guestData;
    @SerializedName("shipping_id")
    @Expose
    private List<String> shippingId;
    @SerializedName("lang_code")
    @Expose
    private String languageCode;
    @SerializedName("currency_code")
    @Expose
    private String currencyCode;

    //    @SerializedName("ship_to_another")
//    @Expose
//    private int shipToAnother;
//    // Wallet info Variable
//    @SerializedName("wallet_cart_id")
//    @Expose
//    private String walletCartId;
//    @SerializedName("recharge_amount")
//    @Expose
//    private String rechargeAmount;
//    @SerializedName("wallet_system")
//    @Expose
//    private int walletCartSystem;
//    @SerializedName("display_subtotal")
//    @Expose
//    private float walletCartSubTotal;
//    @SerializedName("total_cash")
//    @Expose
//    private String walletCartTotal;
//    @SerializedName("format_display_subtotal")
//    @Expose
//    private String walletCartFormatSubTotal;
//
//    @SerializedName("apply_wallet_cash")
//    @Expose
//    private boolean applyWalletCash;
//    @SerializedName("current_cash")
//    @Expose
//    private float currentCash;
//    @SerializedName("used_cash")
//    @Expose
//    private float usedCash;
    @SerializedName("notes")
    @Expose
    private String notes;
    @SerializedName("card_number")
    @Expose
    private String cardNumber;
    @SerializedName("month")
    @Expose
    private String month;
    @SerializedName("year")
    @Expose
    private String year;
    @SerializedName("cvv")
    @Expose
    private String cvv;
    @SerializedName("name")
    @Expose
    private String name;

    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getCompanyId() {
        return companyId;
    }

    public void setCompanyId(String companyId) {
        this.companyId = companyId;
    }

    public String getPaymentId() {
        return paymentId;
    }

    public void setPaymentId(String paymentId) {
        this.paymentId = paymentId;
    }

    public String getGc() {
        return gc;
    }

    public void setGc(String gc) {
        this.gc = gc;
    }

//    public BillingShippingRequestModel getGuestData() {
//        return guestData;
//    }
//
//    public void setGuestData(BillingShippingRequestModel guestData) {
//        this.guestData = guestData;
//    }

    public List<String> getShippingId() {
        return shippingId;
    }

    public void setShippingId(List<String> shippingId) {
        this.shippingId = shippingId;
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

    public String getCardNumber() {
        return cardNumber;
    }

    public void setCardNumber(String cardNumber) {
        this.cardNumber = cardNumber;
    }

    public String getMonth() {
        return month;
    }

    public void setMonth(String month) {
        this.month = month;
    }

    public String getYear() {
        return year;
    }

    public void setYear(String year) {
        this.year = year;
    }

    public String getCvv() {
        return cvv;
    }

    public void setCvv(String cvv) {
        this.cvv = cvv;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    //    public int getShipToAnother() {
//        return shipToAnother;
//    }
//
//    public void setShipToAnother(int shipToAnother) {
//        this.shipToAnother = shipToAnother;
//    }
//
//    public String getWalletCartId() {
//        return walletCartId;
//    }
//
//    public void setWalletCartId(String walletCartId) {
//        this.walletCartId = walletCartId;
//    }
//
//    public String getRechargeAmount() {
//        return rechargeAmount;
//    }
//
//    public void setRechargeAmount(String rechargeAmount) {
//        this.rechargeAmount = rechargeAmount;
//    }
//
//    public int getWalletCartSystem() {
//        return walletCartSystem;
//    }
//
//    public void setWalletCartSystem(int walletCartSystem) {
//        this.walletCartSystem = walletCartSystem;
//    }
//
//    public float getWalletCartSubTotal() {
//        return walletCartSubTotal;
//    }
//
//    public void setWalletCartSubTotal(float walletCartSubTotal) {
//        this.walletCartSubTotal = walletCartSubTotal;
//    }
//
//    public String getWalletCartTotal() {
//        return walletCartTotal;
//    }
//
//    public void setWalletCartTotal(String walletCartTotal) {
//        this.walletCartTotal = walletCartTotal;
//    }
//
//    public String getWalletCartFormatSubTotal() {
//        return walletCartFormatSubTotal;
//    }
//
//    public void setWalletCartFormatSubTotal(String walletCartFormatSubTotal) {
//        this.walletCartFormatSubTotal = walletCartFormatSubTotal;
//    }
//
//    public boolean isApplyWalletCash() {
//        return applyWalletCash;
//    }
//
//    public void setApplyWalletCash(boolean applyWalletCash) {
//        this.applyWalletCash = applyWalletCash;
//    }
//
//    public float getCurrentCash() {
//        return currentCash;
//    }
//
//    public void setCurrentCash(float currentCash) {
//        this.currentCash = currentCash;
//    }
//
//    public float getUsedCash() {
//        return usedCash;
//    }
//
//    public void setUsedCash(float usedCash) {
//        this.usedCash = usedCash;
//    }
//
//    public String getAfterCoupanCode() {
//        return afterCoupanCode;
//    }
//
//    public void setAfterCoupanCode(String afterCoupanCode) {
//        this.afterCoupanCode = afterCoupanCode;
//    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public String getProfileId() {
        return profileId;
    }

    public void setProfileId(String profileId) {
        this.profileId = profileId;
    }
}
