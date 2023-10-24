package com.gp.customer.model.cart;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class CartData implements Serializable {

    @SerializedName("products")
    @Expose
    private List<CartProduct> products = null;
    @SerializedName("user_data")
    @Expose
    private UserData userData;
    @SerializedName("tax_subtotal")
    @Expose
    private double taxSubtotal;
    @SerializedName("format_tax_subtotal")
    @Expose
    private String formatTaxSubtotal;
    @SerializedName("discount")
    @Expose
    private double discount = 0;
    @SerializedName("format_discount")
    @Expose
    private String formatDiscount;
    @SerializedName("gift_cert_discount")
    @Expose
    private String gift_cert_discount;
    @SerializedName("total")
    @Expose
    private double total = 0.0;
    @SerializedName("format_total")
    @Expose
    private String formatTotal;
    @SerializedName("amount")
    @Expose
    private int amount;
    @SerializedName("display_subtotal")
    @Expose
    private double displaySubtotal = 0.0;
    @SerializedName("format_display_subtotal")
    @Expose
    private String formatDisplaySubtotal;
    @SerializedName("display_shipping_cost")
    @Expose
    private double displayShippingCost;
    @SerializedName("format_display_shipping_cost")
    @Expose
    private String formatDisplayShippingCost;
    @SerializedName("applied_promotions")
    @Expose
    private List<AppliedPromotions> appliedPromotions = null;
    @SerializedName("pending_certificates")
    @Expose
    private List<String> pendingCertificates = null;
    @SerializedName("gift_cert_cost")
    @Expose
    private String giftCertCost = null;
    //    @SerializedName("tax_summary")
//    @Expose
//    private TaxSummary taxSummary;
    @SerializedName("format_tax")
    @Expose
    private String formatTax;

    public String getGift_cert_discount() {
        return gift_cert_discount;
    }

    public void setGift_cert_discount(String gift_cert_discount) {
        this.gift_cert_discount = gift_cert_discount;
    }

    public List<CartProduct> getProducts() {
        if (products == null)
            return new ArrayList<>();
        return products;
    }

    public void setProducts(List<CartProduct> products) {
        this.products = products;
    }

    public UserData getUserData() {
        return userData;
    }

    public void setUserData(UserData userData) {
        this.userData = userData;
    }

    public double getTaxSubtotal() {
        return taxSubtotal;
    }

    public void setTaxSubtotal(double taxSubtotal) {
        this.taxSubtotal = taxSubtotal;
    }

    public String getFormatTaxSubtotal() {
        if (formatTaxSubtotal == null)
            return "";
        return formatTaxSubtotal;
    }

    public void setFormatTaxSubtotal(String formatTaxSubtotal) {
        this.formatTaxSubtotal = formatTaxSubtotal;
    }

    public double getDiscount() {
        return discount;
    }

    public void setDiscount(double discount) {
        this.discount = discount;
    }

    public String getFormatDiscount() {
        if (formatDiscount == null)
            return "";
        return formatDiscount;
    }

    public void setFormatDiscount(String formatDiscount) {
        this.formatDiscount = formatDiscount;
    }

    public double getTotal() {
        return total;
    }

    public void setTotal(double total) {
        this.total = total;
    }

    public String getFormatTotal() {
        if (formatTotal == null)
            return "";
        return formatTotal;
    }

    public void setFormatTotal(String formatTotal) {
        this.formatTotal = formatTotal;
    }

    public int getAmount() {
        return amount;
    }

    public void setAmount(int amount) {
        this.amount = amount;
    }

    public double getDisplaySubtotal() {
        return displaySubtotal;
    }

    public void setDisplaySubtotal(double displaySubtotal) {
        this.displaySubtotal = displaySubtotal;
    }

    public String getFormatDisplaySubtotal() {
        if (formatDisplaySubtotal == null)
            return "";
        return formatDisplaySubtotal;
    }

    public void setFormatDisplaySubtotal(String formatDisplaySubtotal) {
        this.formatDisplaySubtotal = formatDisplaySubtotal;
    }

    public double getDisplayShippingCost() {
        return displayShippingCost;
    }

    public void setDisplayShippingCost(double displayShippingCost) {
        this.displayShippingCost = displayShippingCost;
    }

    public String getFormatDisplayShippingCost() {
        if (formatDisplayShippingCost == null)
            return "";
        return formatDisplayShippingCost;
    }

    public void setFormatDisplayShippingCost(String formatDisplayShippingCost) {
        this.formatDisplayShippingCost = formatDisplayShippingCost;
    }

    public List<AppliedPromotions> getAppliedPromotions() {
        return appliedPromotions;
    }

    public void setAppliedPromotions(List<AppliedPromotions> appliedPromotions) {
        this.appliedPromotions = appliedPromotions;
    }

//    public TaxSummary getTaxSummary() {
//        return taxSummary;
//    }
//
//    public void setTaxSummary(TaxSummary taxSummary) {
//        this.taxSummary = taxSummary;
//    }

    public String getFormatTax() {
        return formatTax;
    }

    public void setFormatTax(String formatTax) {
        this.formatTax = formatTax;
    }


    public List<String> getPendingCertificates() {
        return pendingCertificates;
    }

    public void setPendingCertificates(List<String> pendingCertificates) {
        this.pendingCertificates = pendingCertificates;
    }

    public String getGiftCertCost() {
        return giftCertCost;
    }

    public void setGiftCertCost(String giftCertCost) {
        this.giftCertCost = giftCertCost;
    }
}
