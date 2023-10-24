package com.gp.customer.model.cart;

import android.text.Html;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

import java.io.Serializable;

public class CartModel implements Serializable {

    @SerializedName("cart")
    @Expose
    private CartData cart;
    @SerializedName("error")
    @Expose
    private boolean error;
    @SerializedName("success")
    @Expose
    private boolean success;
    @SerializedName("message")
    @Expose
    private String message;
    @SerializedName("product_total")
    @Expose
    private int productTotal;

    @SerializedName("msg")
    @Expose
    private String msg;


    private double garndTotal;

    private boolean emptyCartView;

    private String coupanCode = "";

    public CartData getCart() {
        return cart;
    }

    public void setCart(CartData cart) {
        this.cart = cart;
    }

    public boolean getError() {
        return error;
    }

    public void setError(boolean error) {
        this.error = error;
    }

    public boolean getSuccess() {
        return success;
    }

    public void setSuccess(boolean success) {
        this.success = success;
    }

    public String getMessage() {
        if (message != null)
            return message;
        else
            return Html.fromHtml(msg).toString();
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public int getProductTotal() {
        return productTotal;
    }

    public void setProductTotal(int productTotal) {
        this.productTotal = productTotal;
    }

    public double getGarndTotal() {
        return garndTotal;
    }

    public void setGarndTotal(double garndTotal) {
        this.garndTotal = garndTotal;
    }

    public boolean isEmptyCartView() {
        return emptyCartView;
    }

    public void setEmptyCartView(boolean emptyCartView) {
        this.emptyCartView = emptyCartView;
    }

    public String getMsg() {
        return Html.fromHtml(msg).toString();
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

    public String getCoupanCode() {
        if (coupanCode == null)
            coupanCode = "";
        return coupanCode.trim();
    }

    public void setCoupanCode(String coupanCode) {
        this.coupanCode = coupanCode;
    }
}
