
package com.gp.customer.model.category;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

import java.util.List;

public class Product {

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
    private String formatlistPrice;
    @SerializedName("discount")
    @Expose
    private double discount;
    @SerializedName("add_to_cart")
    @Expose
    private boolean addToCart;
    @SerializedName("old_price")
    @Expose
    private double oldPrice;
    @SerializedName("formatted_old_price")
    @Expose
    private String formattedOldPrice;
    @SerializedName("is_discount")
    @Expose
    private boolean isDiscount;

    @SerializedName("show_option")
    @Expose
    private boolean showOption;
    @SerializedName("short_description")
    @Expose
    private String shortDescription;
    @SerializedName("full_description")
    @Expose
    private String fullDescription;
    @SerializedName("product_code")
    @Expose
    private String productCode;
    @SerializedName("amount")
    @Expose
    private String amount;
    @SerializedName("currency_symbol")
    @Expose
    private String currencySymbol;
    @SerializedName("comments")
    @Expose
    private Comments comments;
    @SerializedName("company_address")
    @Expose
    private String companyAddress;
    @SerializedName("company_data")
    @Expose
    private CompanyData companyData;
    @SerializedName("images")
    @Expose
    private List<String> images = null;
    @SerializedName("product_in_wishlist")
    @Expose
    private boolean productInWishlist;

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

    public double getPrice() {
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

    public double getListPrice() {
        return listPrice;
    }

    public void setListPrice(double listPrice) {
        this.listPrice = listPrice;
    }

    public String getFormatlistPrice() {
        return formatlistPrice;
    }

    public void setFormatlistPrice(String formatlistPrice) {
        this.formatlistPrice = formatlistPrice;
    }

    public String getDiscount() {
        String discount = this.discount + "%";
        if (isDiscount) {
            discount = String.format("%.2f%%", (oldPrice - price) * 100 / oldPrice);
        }
        return "-" + discount;
    }

    public void setDiscount(double discount) {
        this.discount = discount;
    }

    public boolean getAddToCart() {
        return addToCart;
    }

    public void setAddToCart(boolean addToCart) {
        this.addToCart = addToCart;
    }

    public String getShortDescription() {
        return shortDescription;
    }

    public void setShortDescription(String shortDescription) {
        this.shortDescription = shortDescription;
    }

    public String getFullDescription() {
        return fullDescription;
    }

    public void setFullDescription(String fullDescription) {
        this.fullDescription = fullDescription;
    }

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

    public Comments getComments() {
        return comments;
    }

    public void setComments(Comments comments) {
        this.comments = comments;
    }

    public List<String> getImages() {
        return images;
    }

    public void setImages(List<String> images) {
        this.images = images;
    }

    public boolean isShowOption() {
        return showOption;
    }

    public void setShowOption(boolean showOption) {
        this.showOption = showOption;
    }

    public double getOldPrice() {
        return oldPrice;
    }

    public void setOldPrice(double oldPrice) {
        this.oldPrice = oldPrice;
    }

    public String getFormattedOldPrice() {
        return formattedOldPrice;
    }

    public void setFormattedOldPrice(String formattedOldPrice) {
        this.formattedOldPrice = formattedOldPrice;
    }

    public boolean getIsDiscount() {
        return isDiscount;
    }

    public void setIsDiscount(boolean isDiscount) {
        this.isDiscount = isDiscount;
    }

    public boolean isProductInWishlist() {
        return productInWishlist;
    }

    public void setProductInWishlist(boolean productInWishlist) {
        this.productInWishlist = productInWishlist;
    }

    public String getCompanyAddress() {
        return companyAddress;
    }

    public void setCompanyAddress(String companyAddress) {
        this.companyAddress = companyAddress;
    }

    public CompanyData getCompanyData() {
        return companyData;
    }

    public void setCompanyData(CompanyData companyData) {
        this.companyData = companyData;
    }
}
