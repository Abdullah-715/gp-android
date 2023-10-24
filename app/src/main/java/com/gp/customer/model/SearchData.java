package com.gp.customer.model;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;


public class SearchData {
    @SerializedName("product_id")
    @Expose
    private String productId;
    @SerializedName("product")
    @Expose
    private String product;

    public String getProductId() {
        return productId;
    }

    public void setProductId(String productId) {
        this.productId = productId;
    }

    public String getProduct() {
        return product;
    }

    public void setProduct(String product) {
        this.product = product;
    }
}
