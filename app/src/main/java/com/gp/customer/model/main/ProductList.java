
package com.gp.customer.model.main;

import android.text.Html;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.style.StrikethroughSpan;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

import java.util.List;

public class ProductList {

    @SerializedName("product_id")
    @Expose
    private String productId;
    @SerializedName("product")
    @Expose
    private String product;
    @SerializedName("price")
    @Expose
    private double price;
    @SerializedName("formatprice")
    @Expose
    private String formatprice;
    @SerializedName("list_price")
    @Expose
    private double listPrice;
    @SerializedName("formatlist_price")
    @Expose
    private String formatlistPrice = "";
    @SerializedName("discount")
    @Expose
    private double discount;
    @SerializedName("add_to_cart")
    @Expose
    private String addToCart;
    @SerializedName("product_in_wishlist")
    @Expose
    private boolean productInWishlist;
    @SerializedName("comments")
    @Expose
    private Comments comments;
    @SerializedName("product_code")
    @Expose
    private String productCode;
    @SerializedName("amount")
    @Expose
    private String amount;
    @SerializedName("currency_symbol")
    @Expose
    private String currencySymbol;
    @SerializedName("images")
    @Expose
    private List<String> images = null;
    @SerializedName("rating")
    @Expose
    private String rating = "0.0";

    public String getProductId() {
        return productId;
    }

    public void setProductId(String productId) {
        this.productId = productId;
    }

    public String getProduct() {

        return Html.fromHtml(product).toString();
    }

    public void setProduct(String product) {
        this.product = product;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getFormatprice() {
        return formatprice;
    }

    public void setFormatprice(String formatprice) {
        this.formatprice = formatprice;
    }

    public double getListPrice() {
        return listPrice;
    }

    public void setListPrice(double listPrice) {
        this.listPrice = listPrice;
    }

    public SpannableString getFormatlistPrice() {
        SpannableString formatListPrice = new SpannableString(this.formatlistPrice);
        formatListPrice.setSpan(new StrikethroughSpan(), 0, this.formatlistPrice.length(), Spanned.SPAN_INCLUSIVE_EXCLUSIVE);
        return formatListPrice;
    }

    public void setFormatlistPrice(String formatlistPrice) {
        this.formatlistPrice = formatlistPrice;
    }

    public String getDiscount() {
        String discount = this.discount + "%";
        return "-" + discount;
    }

    public void setDiscount(double discount) {
        this.discount = discount;
    }

    public String getAddToCart() {
        return addToCart;
    }

    public void setAddToCart(String addToCart) {
        this.addToCart = addToCart;
    }

//    public Comments getComments() {
//        return comments;
//    }
//
//    public void setComments(Comments comments) {
//        this.comments = comments;
//    }

    public String getProductCode() {
        return productCode;
    }

    public void setProductCode(String productCode) {
        this.productCode = productCode;
    }

    public String getAmount() {
        return amount;
    }

    public void setAmount(String amount) {
        this.amount = amount;
    }

    public String getCurrencySymbol() {
        return currencySymbol;
    }

    public void setCurrencySymbol(String currencySymbol) {
        this.currencySymbol = currencySymbol;
    }

    public List<String> getImages() {
        return images;
    }

    public void setImages(List<String> images) {
        this.images = images;
    }

    public String getRating() {
        return rating;
    }

    public void setRating(String rating) {
        this.rating = rating;
    }

    public Comments getComments() {
        return comments;
    }

    public void setComments(Comments comments) {
        this.comments = comments;
    }

    public boolean isProductInWishlist() {
        return productInWishlist;
    }

    public void setProductInWishlist(boolean productInWishlist) {
        this.productInWishlist = productInWishlist;
    }
}
