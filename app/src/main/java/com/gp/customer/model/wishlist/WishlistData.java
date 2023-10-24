
package com.gp.customer.model.wishlist;

import android.text.SpannableString;
import android.text.Spanned;
import android.text.style.StrikethroughSpan;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public class WishlistData {

    @SerializedName("product_id")
    @Expose
    private String productId;
    @SerializedName("item_id")
    @Expose
    private String itemId;
    @SerializedName("product")
    @Expose
    private String product;
    @SerializedName("price")
    @Expose
    private double price;
    @SerializedName("format_price")
    @Expose
    private String formatPrice;
    @SerializedName("list_price")
    @Expose
    private double listPrice;
    @SerializedName("format_list_price")
    @Expose
    private String formatListPrice = "";
    @SerializedName("image_path")
    @Expose
    private String imagePath;

    public String getProductId() {
        return productId;
    }

    public void setProductId(String productId) {
        this.productId = productId;
    }

    public String getItemId() {
        return itemId;
    }

    public void setItemId(String itemId) {
        this.itemId = itemId;
    }

    public String getProduct() {
        return product;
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

    public String getFormatPrice() {
        return formatPrice;
    }

    public void setFormatPrice(String formatPrice) {
        this.formatPrice = formatPrice;
    }

    public double getListPrice() {
        return listPrice;
    }

    public void setListPrice(double listPrice) {
        this.listPrice = listPrice;
    }

    public SpannableString getFormatListPrice() {
        SpannableString formatListPrice = new SpannableString(this.formatListPrice);
        formatListPrice.setSpan(new StrikethroughSpan(), 0, this.formatListPrice.length(), Spanned.SPAN_INCLUSIVE_EXCLUSIVE);
        return formatListPrice;
    }

    public void setFormatListPrice(String formatListPrice) {
        this.formatListPrice = formatListPrice;
    }

    public String getImagePath() {
        return imagePath;
    }

    public void setImagePath(String imagePath) {
        this.imagePath = imagePath;
    }

}
