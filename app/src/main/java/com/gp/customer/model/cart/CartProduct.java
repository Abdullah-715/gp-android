
package com.gp.customer.model.cart;

import androidx.databinding.BaseObservable;
import androidx.databinding.Bindable;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.gp.customer.BR;

import java.io.Serializable;
import java.util.List;

public class CartProduct extends BaseObservable implements Serializable {

    private final int DEFAULT_MAX_QTY = 20;
    @SerializedName("company_id")
    @Expose
    private String companyId;
    @SerializedName("company")
    @Expose
    private String company;
    @SerializedName("product_id")
    @Expose
    private String productId;
    @SerializedName("product")
    @Expose
    private String product;
    @SerializedName("product_code")
    @Expose
    private String productCode;
    @SerializedName("product_options")
    @Expose
    private List<ProductOption> productOptions = null;
    @SerializedName("amount")
    @Expose
    private int qty;
    @SerializedName("item_id")
    @Expose
    private String itemId;
    @SerializedName("is_update_allow")
    @Expose
    private boolean isUpdateAllow = true;
    @SerializedName("image_path")
    @Expose
    private String imagePath;
    @SerializedName("display_price")
    @Expose
    private Double displayPrice;
    @SerializedName("format_display_price")
    @Expose
    private String formatDisplayPrice;
    @SerializedName("subtotal")
    @Expose
    private Double subtotal;
    @SerializedName("format_subtotal")
    @Expose
    private String formatSubtotal;
    private boolean isDiscount;
    private float discountPercent;
    private boolean cartItemQtyChanged;

    public String getDiscountPercent() {
        String discount = "0%";
        if (isDiscount()) {
            discount = String.format("%.2f%%", (subtotal - displayPrice) * 100 / subtotal);
        }
        return "-" + discount;
    }

    public void setDiscountPercent(float discountPercent) {
        this.discountPercent = discountPercent;
    }

    public boolean isDiscount() {
        return displayPrice != subtotal;
    }

    public void setDiscount(boolean discount) {
        isDiscount = discount;
    }

    public String getCompanyId() {
        return companyId;
    }

    public void setCompanyId(String companyId) {
        this.companyId = companyId;
    }

    public String getCompany() {
        return company;
    }

    public void setCompany(String company) {
        this.company = company;
    }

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

    public String getProductCode() {
        return productCode;
    }

    public void setProductCode(String productCode) {
        this.productCode = productCode;
    }

    public List<ProductOption> getProductOptions() {
        return productOptions;
    }

    public void setProductOptions(List<ProductOption> productOptions) {
        this.productOptions = productOptions;
    }

    public String getItemId() {
        return itemId;
    }

    public void setItemId(String itemId) {
        this.itemId = itemId;
    }

    public String getImagePath() {
        return imagePath;
    }

    public void setImagePath(String imagePath) {
        this.imagePath = imagePath;
    }

    public Double getDisplayPrice() {
        return displayPrice;
    }

    public void setDisplayPrice(Double displayPrice) {
        this.displayPrice = displayPrice;
    }

    public String getFormatDisplayPrice() {
        return formatDisplayPrice;
    }

    public void setFormatDisplayPrice(String formatDisplayPrice) {
        this.formatDisplayPrice = formatDisplayPrice;
    }

    public Double getSubtotal() {
        return subtotal;
    }

    public void setSubtotal(Double subtotal) {
        this.subtotal = subtotal;
    }

    public String getFormatSubtotal() {
        return formatSubtotal;
    }

    public void setFormatSubtotal(String formatSubtotal) {
        this.formatSubtotal = formatSubtotal;
    }

    @Bindable
    public int getQty() {
        return qty;
    }

    public void setQty(int qty) {
        cartItemQtyChanged = true;
//        if (qty < 1) {
//            this.qty = 1;
//            return;
//        }
//        if (qty > DEFAULT_MAX_QTY) {
//            this.qty = DEFAULT_MAX_QTY;
//            return;
//        }
        this.qty = qty;
        notifyPropertyChanged(BR.qty);
    }

    public boolean isCartItemQtyChanged() {
        return cartItemQtyChanged;
    }

    public boolean isUpdateAllow() {
        return isUpdateAllow;
    }

    public void setUpdateAllow(boolean updateAllow) {
        isUpdateAllow = updateAllow;
    }
}
