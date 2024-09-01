
package com.gp.customer.model.orders;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.gp.customer.model.dashboard.GDPR;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class OrderDetailsModel implements Serializable {

    @SerializedName("order_id")
    @Expose
    private String orderId;
    @SerializedName("company_id")
    @Expose
    private String companyId;
    @SerializedName("user_id")
    @Expose
    private String userId;
    @SerializedName("summary")
    @Expose
    private Summary summary;
    @SerializedName("wallet_payment")
    @Expose
    private String walletPayment;
    @SerializedName("timestamp")
    @Expose
    private String timestamp;
    @SerializedName("status")
    @Expose
    private String status;
    @SerializedName("status_color")
    @Expose
    private String statusColor;
    @SerializedName("user_name")
    @Expose
    private String userName;
    @SerializedName("email")
    @Expose
    private String email;
    @SerializedName("phone")
    @Expose
    private String phone;
    @SerializedName("fax")
    @Expose
    private String fax;
    @SerializedName("payment_method")
    @Expose
    private String paymentMethod;
    @SerializedName("secondary_currency")
    @Expose
    private String secondaryCurrency;
    @SerializedName("shipping_address")
    @Expose
    private ShippingAddress shippingAddress;
    @SerializedName("billing_address")
    @Expose
    private BillingAddress billingAddress;
    @SerializedName("products")
    @Expose
    private List<Product> products = null;
    @SerializedName("use_gift_certificates")
    @Expose
    private List<GiftCertificate> giftCertficates = null;
    @SerializedName("applied_coupons")
    @Expose
    private List<String> appliedCoupons = null;
    @SerializedName("promotions")
    @Expose
    private List<String> promotions = null;
    @SerializedName("shipping_method")
    @Expose
    private List<String> shippingMethod = null;

    @SerializedName("tracking_ids")
    @Expose
    private List<TrackingId> trackingIds = null;

    @SerializedName("rma")
    @Expose
    private Integer rma;

    @SerializedName("is_discussion_initiate")
    @Expose
    private int isDiscussionInitiate;
    @SerializedName("thread_id")
    @Expose
    private String threadId;
    @SerializedName("posts")
    @Expose
    private ArrayList<Post> posts = null;

    @SerializedName("error")
    @Expose
    private boolean error = false;

    @SerializedName("msg")
    @Expose
    private String msg;


    private StringBuilder allShippingMethod;

    @SerializedName("gdpr")
    @Expose
    private GDPR gdpr;


    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public String getCompanyId() {
        return companyId;
    }

    public void setCompanyId(String companyId) {
        this.companyId = companyId;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public Summary getSummary() {
        return summary;
    }

    public void setSummary(Summary summary) {
        this.summary = summary;
    }

    public String getWalletPayment() {
        return walletPayment;
    }

    public void setWalletPayment(String walletPayment) {
        this.walletPayment = walletPayment;
    }

    public String getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(String timestamp) {
        this.timestamp = timestamp;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getFax() {
        return fax;
    }

    public void setFax(String fax) {
        this.fax = fax;
    }

    public String getPaymentMethod() {

        return paymentMethod;
    }

    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public String getSecondaryCurrency() {
        return secondaryCurrency;
    }

    public void setSecondaryCurrency(String secondaryCurrency) {
        this.secondaryCurrency = secondaryCurrency;
    }

    public ShippingAddress getShippingAddress() {
        return shippingAddress;
    }

    public void setShippingAddress(ShippingAddress shippingAddress) {
        this.shippingAddress = shippingAddress;
    }

    public BillingAddress getBillingAddress() {
        return billingAddress;
    }

    public void setBillingAddress(BillingAddress billingAddress) {
        this.billingAddress = billingAddress;
    }

    public List<Product> getProducts() {
        return products;
    }

    public void setProducts(List<Product> products) {
        this.products = products;
    }

    public List<String> getShippingMethod() {
        return shippingMethod;
    }

    public void setShippingMethod(List<String> shippingMethod) {
        this.shippingMethod = shippingMethod;
    }

    public Integer getRma() {
        return rma;
    }

    public void setRma(Integer rma) {
        this.rma = rma;
    }

    public String getAllShippingMethod() {
        allShippingMethod = new StringBuilder();
        if (shippingMethod != null)
            for (int i = 0; i < shippingMethod.size(); i++) {
                allShippingMethod.append(shippingMethod.get(i) + "\n");
            }
        return allShippingMethod.toString();
    }

    public String getMsg() {
        return msg;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

    public boolean isError() {
        return error;
    }

    public void setError(boolean error) {
        this.error = error;
    }

    public int getIsDiscussionInitiate() {
        return isDiscussionInitiate;
    }

    public void setIsDiscussionInitiate(int isDiscussionInitiate) {
        this.isDiscussionInitiate = isDiscussionInitiate;
    }

    public String getThreadId() {
        return threadId;
    }

    public void setThreadId(String threadId) {
        this.threadId = threadId;
    }

    public ArrayList<Post> getPosts() {
        return posts;
    }

    public void setPosts(ArrayList<Post> posts) {
        this.posts = posts;
    }

    public List<GiftCertificate> getGiftCertficates() {
        return giftCertficates;
    }

    public void setGiftCertficates(List<GiftCertificate> giftCertficates) {
        this.giftCertficates = giftCertficates;
    }

    public List<String> getPromotions() {
        return promotions;
    }

    public void setPromotions(List<String> promotions) {
        this.promotions = promotions;
    }

    public List<String> getAppliedCoupons() {
        return appliedCoupons;
    }

    public void setAppliedCoupons(List<String> appliedCoupons) {
        this.appliedCoupons = appliedCoupons;
    }

    public List<TrackingId> getTrackingIds() {
        return trackingIds;
    }

    public void setTrackingIds(List<TrackingId> trackingIds) {
        this.trackingIds = trackingIds;
    }

    public GDPR getGdpr() {
        return gdpr;
    }

    public void setGdpr(GDPR gdpr) {
        this.gdpr = gdpr;
    }

    public String getStatusColor() {return statusColor;}
}
