
package com.gp.customer.model.orders;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

import java.util.List;

public class Summary {

    @SerializedName("total")
    @Expose
    private String total;
    @SerializedName("formattotal")
    @Expose
    private String formattotal;
    @SerializedName("subtotal")
    @Expose
    private Double subtotal;
    @SerializedName("formatsubtotal")
    @Expose
    private String formatsubtotal;
    @SerializedName("discount")
    @Expose
    private String discount;
    @SerializedName("formatdiscount")
    @Expose
    private String formatdiscount;
    @SerializedName("payment_surcharge")
    @Expose
    private String paymentSurcharge;
    @SerializedName("formatpayment_surcharge")
    @Expose
    private String formatpaymentSurcharge;
    @SerializedName("taxes")
    @Expose
    private List<Taxes> taxes = null;
    @SerializedName("shipping_cost")
    @Expose
    private String shippingCost;
    @SerializedName("formatshipping_cost")
    @Expose
    private String formatshippingCost;

    public String getTotal() {
        return total;
    }

    public void setTotal(String total) {
        this.total = total;
    }

    public String getFormattotal() {
        return formattotal;
    }

    public void setFormattotal(String formattotal) {
        this.formattotal = formattotal;
    }

    public Double getSubtotal() {
        return subtotal;
    }

    public void setSubtotal(Double subtotal) {
        this.subtotal = subtotal;
    }

    public String getFormatsubtotal() {
        return formatsubtotal;
    }

    public void setFormatsubtotal(String formatsubtotal) {
        this.formatsubtotal = formatsubtotal;
    }

    public String getDiscount() {
        return discount;
    }

    public void setDiscount(String discount) {
        this.discount = discount;
    }

    public String getFormatdiscount() {
        return formatdiscount;
    }

    public void setFormatdiscount(String formatdiscount) {
        this.formatdiscount = formatdiscount;
    }

    public String getPaymentSurcharge() {
        return paymentSurcharge;
    }

    public void setPaymentSurcharge(String paymentSurcharge) {
        this.paymentSurcharge = paymentSurcharge;
    }

    public String getFormatpaymentSurcharge() {
        return formatpaymentSurcharge;
    }

    public void setFormatpaymentSurcharge(String formatpaymentSurcharge) {
        this.formatpaymentSurcharge = formatpaymentSurcharge;
    }

    public List<Taxes> getTaxes() {
        return taxes;
    }

    public void setTaxes(List<Taxes> taxes) {
        this.taxes = taxes;
    }

    public String getShippingCost() {
        return shippingCost;
    }

    public void setShippingCost(String shippingCost) {
        this.shippingCost = shippingCost;
    }

    public String getFormatshippingCost() {
        return formatshippingCost;
    }

    public void setFormatshippingCost(String formatshippingCost) {
        this.formatshippingCost = formatshippingCost;
    }

}
