package com.gp.customer.model;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public class ReorderResponse {

    @SerializedName("stock_issue")
    private boolean stockIssue;

    @SerializedName("message")
    private String message;

    @SerializedName("items")
    private List<Item> items;

    public boolean isStockIssue() {
        return stockIssue;
    }

    public String getMessage() {
        return message;
    }

    public List<Item> getItems() {
        return items;
    }

    public static class Item {

        @SerializedName("product_id")
        private String productId;

        @SerializedName("product")
        private String product;

        @SerializedName("requested")
        private String requested;

        @SerializedName("available")
        private int available;

        public String getProductId() {
            return productId;
        }

        public String getProduct() {
            return product;
        }

        public String getRequested() {
            return requested;
        }

        public int getAvailable() {
            return available;
        }
    }
}