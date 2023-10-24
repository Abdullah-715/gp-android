
package com.gp.customer.model.checkout;

import android.os.Parcel;
import android.os.Parcelable;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.gp.customer.model.cart.CartData;
import com.gp.customer.model.dashboard.GDPR;

import java.util.List;

public class PaymentMethodFragModel implements Parcelable {
    public static final Creator<PaymentMethodFragModel> CREATOR = new Creator<PaymentMethodFragModel>() {
        @Override
        public PaymentMethodFragModel createFromParcel(Parcel in) {
            return new PaymentMethodFragModel(in);
        }

        @Override
        public PaymentMethodFragModel[] newArray(int size) {
            return new PaymentMethodFragModel[size];
        }
    };
    @SerializedName("paymentMethod")
    @Expose
    private List<PaymentMethod> paymentMethod = null;
    @SerializedName("payment_method") // use this
    @Expose
    private List<PaymentMethod> paymentMethod1 = null;
    @SerializedName("order_total")
    @Expose
    private double orderTotal;
    @SerializedName("formated_order_total")
    @Expose
    private String formatedOrderTotal;
    @SerializedName("currency_code")
    @Expose
    private String currencyCode;
    @SerializedName("error")
    @Expose
    private boolean error;
    @SerializedName("msg")
    @Expose
    private String message = "";
    @SerializedName("gdpr")
    @Expose
    private GDPR gdpr;
    @SerializedName("cart")
    @Expose
    private CartData cart;

    protected PaymentMethodFragModel(Parcel in) {
    }

    public CartData getCart() {
        return cart;
    }

    public void setCart(CartData cart) {
        this.cart = cart;
    }

    public List<PaymentMethod> getPaymentMethod() {
        if (paymentMethod == null)
            return paymentMethod1;
        return paymentMethod;
    }

    public void setPaymentMethod(List<PaymentMethod> paymentMethod) {
        this.paymentMethod = paymentMethod;
    }


    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel parcel, int i) {
    }

    public List<PaymentMethod> getPaymentMethod1() {

        return paymentMethod1;
    }

    public void setPaymentMethod1(List<PaymentMethod> paymentMethod1) {
        //  use solving error from Server

        this.paymentMethod1 = paymentMethod1;
    }

    public double getOrderTotal() {
        return orderTotal;
    }

    public void setOrderTotal(Double orderTotal) {
        this.orderTotal = orderTotal;
    }

    public String getCurrencyCode() {
        return currencyCode;
    }

    public void setCurrencyCode(String currencyCode) {
        this.currencyCode = currencyCode;
    }

    public boolean getError() {
        return error;
    }

    public void setError(Boolean error) {
        this.error = error;
    }

    public String getMessage() {
        if (message == null)
            return "Something Wrong";
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public GDPR getGdpr() {
        return gdpr;
    }

    public void setGdpr(GDPR gdpr) {
        this.gdpr = gdpr;
    }

    public String getFormatedOrderTotal() {
        return formatedOrderTotal;
    }

    public void setFormatedOrderTotal(String formatedOrderTotal) {
        this.formatedOrderTotal = formatedOrderTotal;
    }
}
