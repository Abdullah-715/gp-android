package com.gp.customer.model.product;

import androidx.databinding.BaseObservable;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.gp.customer.model.Image;

import java.util.List;


//        "list_price": 400,
//        "formatlist_price": "$400.00",
//        "min_qty": "0",
//        "max_qty": "0",
//        "variation_code": "148_216_222",
//        "price": 200,
//        "formatprice": "$200.00",


public class ProductCombinationData extends BaseObservable {

    @SerializedName("configured_id")
    @Expose
    private String configuredId;

    @SerializedName("product_code")
    @Expose
    private String productCode;

    @SerializedName("amount")
    @Expose
    private String quantityAvailable;

    @SerializedName("main_pair")
    @Expose
    private Image mainPairImage = null;

    @SerializedName("additional_images")
    @Expose
    private List<Image> additionalImages = null;

    @SerializedName("variation_options")
    @Expose
    private List<CombinationOptionVariant> optionsCombinationList = null;


    /*
     *Extra keys for Configurable products.
     */
    @SerializedName("list_price")
    @Expose
    private String listPrice;

    @SerializedName("formatlist_price")
    @Expose
    private String formatlistPrice;

    @SerializedName("min_qty")
    @Expose
    private String minQuantity;

    @SerializedName("max_qty")
    @Expose
    private String maxQuantity;

    @SerializedName("variation_code")
    @Expose
    private String variationCode;

    @SerializedName("price")
    @Expose
    private String price;

    @SerializedName("formatprice")
    @Expose
    private String formatPrice;


    public String getConfiguredId() {
        return configuredId;
    }

    public void setConfiguredId(String configuredId) {
        this.configuredId = configuredId;
    }

    public String getProductCode() {
        return productCode;
    }

    public void setProductCode(String productCode) {
        this.productCode = productCode;
    }

    public String getQuantityAvailable() {
        return quantityAvailable;
    }

    public void setQuantityAvailable(String quantityAvailable) {
        this.quantityAvailable = quantityAvailable;
    }

    public Image getMainPairImage() {
        return mainPairImage;
    }

    public void setMainPairImage(Image mainPairImage) {
        this.mainPairImage = mainPairImage;
    }

    public List<CombinationOptionVariant> getOptionsCombinationList() {
        return optionsCombinationList;
    }

    public void setOptionsCombinationList(List<CombinationOptionVariant> optionsCombinationList) {
        this.optionsCombinationList = optionsCombinationList;
    }

    public List<Image> getAdditionalImages() {
        return additionalImages;
    }

    public void setAdditionalImages(List<Image> additionalImages) {
        this.additionalImages = additionalImages;
    }

    public String getListPrice() {
        return listPrice;
    }

    public void setListPrice(String listPrice) {
        this.listPrice = listPrice;
    }

    public String getFormatlistPrice() {
        return formatlistPrice;
    }

    public void setFormatlistPrice(String formatlistPrice) {
        this.formatlistPrice = formatlistPrice;
    }

    public String getMinQuantity() {
        return minQuantity;
    }

    public void setMinQuantity(String minQuantity) {
        this.minQuantity = minQuantity;
    }

    public String getMaxQuantity() {
        return maxQuantity;
    }

    public void setMaxQuantity(String maxQuantity) {
        this.maxQuantity = maxQuantity;
    }

    public String getVariationCode() {
        return variationCode;
    }

    public void setVariationCode(String variationCode) {
        this.variationCode = variationCode;
    }

    public String getPrice() {
        return price;
    }

    public void setPrice(String price) {
        this.price = price;
    }

    public String getFormatPrice() {
        return formatPrice;
    }

    public void setFormatPrice(String formatPrice) {
        this.formatPrice = formatPrice;
    }
}
