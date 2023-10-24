
package com.gp.customer.model.orders;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public class Product {

    @SerializedName("product_id")
    @Expose
    private String productId;
    @SerializedName("product_code")
    @Expose
    private String productCode;
    @SerializedName("product")
    @Expose
    private String product;
    @SerializedName("amount")
    @Expose
    private String amount;
    //    @SerializedName("product_options")
//    @Expose
//    private List<Object> productOptions = null;
    @SerializedName("price")
    @Expose
    private Double price;
    @SerializedName("formatprice")
    @Expose
    private String formatprice;
    @SerializedName("subtotal")
    @Expose
    private String subtotal;

    @SerializedName("price_in_points")
    @Expose
    private String priceInPoints;
    @SerializedName("image_path")
    @Expose
    private String imagePath;

    public String getProductId() {
        return productId;
    }

    public void setProductId(String productId) {
        this.productId = productId;
    }

    public String getProductCode() {
        return productCode;
    }

    public void setProductCode(String productCode) {
        this.productCode = productCode;
    }

    public String getProduct() {
        return product;
    }

    public void setProduct(String product) {
        this.product = product;
    }

    public String getAmount() {
        return amount;
    }

    public void setAmount(String amount) {
        this.amount = amount;
    }

//    public List<Object> getProductOptions() {
//        return productOptions;
//    }
//
//    public void setProductOptions(List<Object> productOptions) {
//        this.productOptions = productOptions;
//    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public String getFormatprice() {
        return formatprice;
    }

    public void setFormatprice(String formatprice) {
        this.formatprice = formatprice;
    }

    public String getSubtotal() {
        return subtotal;
    }

    public void setSubtotal(String subtotal) {
        this.subtotal = subtotal;
    }

    public String getPriceInPoints() {
        return priceInPoints;
    }

    public void setPriceInPoints(String priceInPoints) {
        this.priceInPoints = priceInPoints;
    }

    public String getImagePath() {
        return imagePath;
    }

    public void setImagePath(String imagePath) {
        this.imagePath = imagePath;
    }
}
