package com.gp.customer.model;

import androidx.databinding.BaseObservable;
import androidx.databinding.Bindable;

import android.text.Html;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.style.StrikethroughSpan;

import com.google.gson.Gson;
import com.gp.customer.model.category.Product;
import com.gp.customer.model.product.Attachments;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.gp.customer.ApplicationConstant;
import com.gp.customer.BR;
import com.gp.customer.model.dashboard.GDPR;
import com.gp.customer.model.product.ProductOptions;
import com.gp.customer.model.product.SpecialVarientFeature;
import com.gp.customer.model.product.VarientFeatureVarient;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;

public class ViewProductSimpleModel extends BaseObservable {
    @SerializedName("cartCount")
    @Expose
    private String cartCount;
    @SerializedName("product_id")
    @Expose
    private int productId;
    @SerializedName("product_code")
    @Expose
    private String productCode;
    @SerializedName("company_id")
    @Expose
    private String companyId;
    @SerializedName("company")
    @Expose
    private String company;
    @SerializedName("company_address")
    @Expose
    private String companyAddress;
    @SerializedName("currency_symbol")
    @Expose
    private String currencySymbol;
    @SerializedName("list_price")
    @Expose
    private double listPrice;
    @SerializedName("formatlist_price")
    @Expose
    private String formatlistPrice;
    @SerializedName("price")
    @Expose
    private double price;
    @SerializedName("formatprice")
    @Expose
    private String formatprice;
    @SerializedName("base_price")
    @Expose
    private double basePrice;
    @SerializedName("base_list_price")
    @Expose
    private double baseListPrice;
    @SerializedName("discount")
    @Expose
    private float discount;
    @SerializedName("amount")
    @Expose
    private int amount;
    @SerializedName("is_returnable")
    @Expose
    private String isReturnable;
    @SerializedName("return_period")
    @Expose
    private String returnPeriod;
    @SerializedName("min_qty")
    @Expose
    private int minQty;
    @SerializedName("max_qty")
    @Expose
    private String maxQty;
    @SerializedName("qty_step")
    @Expose
    private int qtyStep;
    @SerializedName("tax_ids")
    @Expose
    private List<Object> taxIds = null;
    @SerializedName("product")
    @Expose
    private String product;
    @SerializedName("short_description")
    @Expose
    private String shortDescription;
    @SerializedName("full_description")
    @Expose
    private String fullDescription;
    @SerializedName("promo_text")
    @Expose
    private String promoText;
    @SerializedName("free_shipping")
    @Expose
    private String freeShipping;
    @SerializedName("shipping_freight")
    @Expose
    private String shippingFreight;
    @SerializedName("comments")
    @Expose
    private Comments comments;
    @SerializedName("reviews")
    @Expose
    private boolean reviews;
    @SerializedName("allow_add_to_cart")
    @Expose
    private boolean allowAddtoCart = true;
    @SerializedName("main_pair")
    @Expose
    private Image image = null;

    @SerializedName("additional_images")
    @Expose
    private List<Image> additionalImages = null;

    @SerializedName("productUrl")
    @Expose
    private String productUrl;
    @SerializedName("cod_check")
    @Expose
    private int codCheck;
    @SerializedName("brand")
    @Expose
    private Brand brand;
    @SerializedName("product_features")
    @Expose
    private List<ProductFeature> productFeatures = null;
    @SerializedName("header_features")
    @Expose
    private List<ProductFeature> headerFeatures = null;
    @SerializedName("attachments")
    @Expose
    private List<Attachments> attachments = null;
    @SerializedName("common_products")
    @Expose
    private List<Product> commonProducts = null;
    @SerializedName("gdpr")
    @Expose
    private GDPR gdpr;

    @SerializedName("old_price")
    @Expose
    private double oldPrice;
    @SerializedName("formatted_old_price")
    @Expose
    private String formattedOldPrice;
    @SerializedName("is_discount")
    @Expose
    private boolean isDiscount;

    private String specialPrice;
    private PriceFormat priceFormat;
    private int quantity = 1;

    @SerializedName("product_type")
    @Expose
    private String productType;

    @SerializedName("product_options")
    @Expose
    private Object productOption;

    @SerializedName("tracking")
    @Expose
    private String stockTracking;
    @SerializedName("product_in_wishlist")
    @Expose
    private boolean productInWishlist;

    /***** New feature "Product Variants" implementation *****/
    @SerializedName("variation_features_variants")
    @Expose
    private ArrayList<VarientFeatureVarient> variationFeaturesVariants = null;

    @SerializedName("special_varient_feature")
    @Expose
    private List<SpecialVarientFeature> specialVarientFeature = null;

    @SerializedName("otc_message")
    @Expose
    private String otcMessage;

    public int getProductId() {
        return productId;
    }

    public void setProductId(int productId) {
        this.productId = productId;
    }

    public String getProductCode() {
        return productCode;
    }

    public void setProductCode(String productCode) {
        this.productCode = productCode;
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

    public String getCurrencySymbol() {
        return currencySymbol;
    }

    public void setCurrencySymbol(String currencySymbol) {
        this.currencySymbol = currencySymbol;
    }

    @Bindable
    public double getListPrice() {
        return listPrice;
    }

    public void setListPrice(double listPrice) {
        this.listPrice = listPrice;
        notifyPropertyChanged(BR.listPrice);
    }

    @Bindable
    public SpannableString getFormatlistPrice() {
//        String formatListPrice = this.formatlistPrice;
        SpannableString formatListPrice = new SpannableString(this.formatlistPrice);
        formatListPrice.setSpan(new StrikethroughSpan(), 0, this.formatlistPrice.length(), Spanned.SPAN_INCLUSIVE_EXCLUSIVE);
        return formatListPrice;
    }

    public void setFormatlistPrice(String formatlistPrice) {
        this.formatlistPrice = formatlistPrice;
        notifyPropertyChanged(BR.formatlistPrice);
    }

    @Bindable
    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
        notifyPropertyChanged(BR.price);
    }

    @Bindable
    public String getFormatprice() {
        return formatprice;
    }

    public void setFormatprice(String formatprice) {
        this.formatprice = formatprice;
        notifyPropertyChanged(BR.formatprice);
    }

    @Bindable
    public String getDiscount() {
        String discount = this.discount + "%";
        if (isDiscount) {
            discount = String.format("%.2f%%", (oldPrice - price) * 100 / oldPrice);
        }
        return "-" + discount;
    }

    public void setDiscount(float discount) {
        this.discount = discount;
    }

    public int getAmount() {
        return amount;
    }

    public void setAmount(int amount) {
        this.amount = amount;
    }

    public String getIsReturnable() {
        return isReturnable;
    }

    public void setIsReturnable(String isReturnable) {
        this.isReturnable = isReturnable;
    }

    public String getReturnPeriod() {
        return returnPeriod;
    }

    public void setReturnPeriod(String returnPeriod) {
        this.returnPeriod = returnPeriod;
    }

    public int getMinQty() {
        if (minQty < 1) {
            return 1;
        }
        return minQty;
    }

    public void setMinQty(int minQty) {
        this.minQty = minQty;
    }

    public String getMaxQty() {
        return maxQty;
    }

    public void setMaxQty(String maxQty) {
        this.maxQty = maxQty;
    }

    public int getQtyStep() {
        if (qtyStep > 1)
            return qtyStep;
        else {
            return 1;
        }
    }

    public void setQtyStep(int qtyStep) {
        this.qtyStep = qtyStep;
    }

    public List<Object> getTaxIds() {
        return taxIds;
    }

    public void setTaxIds(List<Object> taxIds) {
        this.taxIds = taxIds;
    }

    public String getProduct() {
        return product;
    }

    public void setProduct(String product) {
        this.product = product;
    }

    public String getShortDescription() {
        return shortDescription;
    }

    public void setShortDescription(String shortDescription) {
        shortDescription = Html.fromHtml(Html.fromHtml(shortDescription).toString()).toString();
        this.shortDescription = shortDescription;
    }

    public String getFullDescription() {
        return fullDescription;
    }

    public void setFullDescription(String fullDescription) {
        fullDescription = Html.fromHtml(fullDescription).toString();
        this.fullDescription = fullDescription;
    }

    public String getPromoText() {
        return promoText;
    }

    public void setPromoText(String promoText) {
        this.promoText = promoText;
    }

    public String getFreeShipping() {
        return freeShipping;
    }

    public void setFreeShipping(String freeShipping) {
        this.freeShipping = freeShipping;
    }

    public String getShippingFreight() {
        return shippingFreight;
    }

    public void setShippingFreight(String shippingFreight) {
        this.shippingFreight = shippingFreight;
    }

    public Comments getComments() {
        return comments;
    }

    public void setComments(Comments comments) {
        this.comments = comments;
    }

    public Image getImage() {
        return image;
    }

    public void setImage(Image image) {
        this.image = image;
    }

    public String getProductUrl() {
        return productUrl;
    }

    public void setProductUrl(String productUrl) {
        this.productUrl = productUrl;
    }

    public int getCodCheck() {
        return codCheck;
    }

    public void setCodCheck(int codCheck) {
        this.codCheck = codCheck;
    }

    @Override
    public String toString() {
        return product + " ashwini " + company;
    }

    public Brand getBrand() {
        return brand;
    }

    public void setBrand(Brand brand) {
        this.brand = brand;
    }

    public String getSpecialPrice() {

        specialPrice = currencySymbol + String.format("%.2f", listPrice - price);
        if (isDiscount) {
            specialPrice = currencySymbol + String.format("%.2f", oldPrice - price);
        }
        return specialPrice;
    }

    public List<ProductFeature> getProductFeatures() {
        return productFeatures;
    }

    public void setProductFeatures(List<ProductFeature> productFeatures) {
        this.productFeatures = productFeatures;
    }

    public ProductOptions getProductOption() {
        if(!Objects.equals(productOption, new ArrayList<>())){
            Gson gson = new Gson();
            final String gsonProductOption = gson.toJson(productOption);
            return (new Gson()).fromJson(gsonProductOption, ProductOptions.class);
        }
        else return null;
    }

    public void setProductOption(ProductOptions productoption) {
        this.productOption = productoption;
    }

    public PriceFormat getPriceFormat() {
        return priceFormat;
    }

    public void setPriceFormat(PriceFormat priceFormat) {
        this.priceFormat = priceFormat;
    }

    public String getCartCount() {
        return cartCount;
    }

    public void setCartCount(String cartCount) {
        this.cartCount = cartCount;
    }

    @Bindable
    public String getQuantity() {
        return quantity + "";
    }

    public void setQuantity(int quantity) {

        this.quantity = quantity;
        notifyPropertyChanged(BR.quantity);
    }

    public double getBasePrice() {
        return basePrice;
    }

    public void setBasePrice(double basePrice) {
        this.basePrice = basePrice;
    }

    public double getBaseListPrice() {
        return baseListPrice;
    }

    public void setBaseListPrice(double baseListPrice) {
        this.baseListPrice = baseListPrice;
    }

    public boolean isReviews() {
        return reviews;
    }

    public void setReviews(boolean reviews) {
        this.reviews = reviews;
    }

    public boolean isAllowAddtoCart() {
        return allowAddtoCart;
    }

    public void setAllowAddtoCart(boolean allowAddtoCart) {
        this.allowAddtoCart = allowAddtoCart;
    }

    public GDPR getGdpr() {
        return gdpr;
    }

    public void setGdpr(GDPR gdpr) {
        this.gdpr = gdpr;
    }

    public String getProductType() {
        return productType;
    }

    public void setProductType(String productType) {
        this.productType = productType;
    }

    public ApplicationConstant.StockTracking getStockTracking() {

        if (stockTracking != null && !stockTracking.isEmpty()) {
            switch (stockTracking) {
                case "O":
                    return ApplicationConstant.StockTracking.TRACK_WITH_OPTION; //Track product stock according to the product options selected.
                case "B":
                    return ApplicationConstant.StockTracking.TRACK_WITHOUT_OPTION;  //Track product stock according to the product's default stock.
                case "D":
                    return ApplicationConstant.StockTracking.DO_NOT_TRACK;  //Do not track product stock.
            }
        }
        return ApplicationConstant.StockTracking.TRACK_WITHOUT_OPTION;  //If the key is empty. DEFAULT - Track product stock according to the product's default stock.
    }

    public void setStockTracking(String stockTracking) {
        this.stockTracking = stockTracking;
    }

    public List<Image> getAdditionalImages() {
        return additionalImages;
    }

    public void setAdditionalImages(List<Image> additionalImages) {
        this.additionalImages = additionalImages;
    }

    public boolean isProductInWishlist() {
        return productInWishlist;
    }

    public void setProductInWishlist(boolean productInWishlist) {
        this.productInWishlist = productInWishlist;
    }

    public List<ProductFeature> getHeaderFeatures() {
        return headerFeatures;
    }

    public void setHeaderFeatures(List<ProductFeature> headerFeatures) {
        this.headerFeatures = headerFeatures;
    }

    public String getOtcMessage() {
        return otcMessage;
    }

    public void setOtcMessage(String otcMessage) {
        this.otcMessage = otcMessage;
    }

    public List<Attachments> getAttachments() {
        return attachments;
    }

    public void setAttachments(List<Attachments> attachments) {
        this.attachments = attachments;
    }

    public String getCompanyAddress() {
        return companyAddress;
    }

    public void setCompanyAddress(String companyAddress) {
        this.companyAddress = companyAddress;
    }

    public List<Product> getCommonProducts() {
        return commonProducts;
    }

    public void setCommonProducts(List<Product> commonProducts) {
        this.commonProducts = commonProducts;
    }

    @Bindable
    public double getOldPrice() {
        return oldPrice;
    }

    public void setOldPrice(double oldPrice) {
        this.oldPrice = oldPrice;
    }

    @Bindable
    public SpannableString getFormattedOldPrice() {
        SpannableString formatListPrice = new SpannableString(this.formattedOldPrice);
        formatListPrice.setSpan(new StrikethroughSpan(), 0, this.formattedOldPrice.length(), Spanned.SPAN_INCLUSIVE_EXCLUSIVE);
        return formatListPrice;
    }

    public void setFormattedOldPrice(String formattedOldPrice) {
        this.formattedOldPrice = formattedOldPrice;
//        notifyPropertyChanged(BR.formattedOldPrice);
    }

    public boolean getIsDiscount() {
        return isDiscount;
    }

    public void setIsDiscount(boolean isDiscount) {
        this.isDiscount = isDiscount;
    }

    public ArrayList<VarientFeatureVarient> getVariationFeaturesVariants() {
        return variationFeaturesVariants;
    }

    public void setVariationFeaturesVariants(ArrayList<VarientFeatureVarient> variationFeaturesVariants) {
        this.variationFeaturesVariants = variationFeaturesVariants;
    }

    public List<SpecialVarientFeature> getSpecialVarientFeature() {
        return specialVarientFeature;
    }

    public void setSpecialVarientFeature(List<SpecialVarientFeature> specialVarientFeature) {
        this.specialVarientFeature = specialVarientFeature;
    }

    public class PriceFormat {
        String pattern;
        int precision;

        public PriceFormat(String pattern, int precision) {
            super();
            this.pattern = pattern;
            this.precision = precision;
        }

        public String getPattern() {
            return pattern;
        }

        public void setPattern(String pattern) {
            this.pattern = pattern;
        }

        public int getPrecision() {
            return precision;
        }

        public void setPrecision(int precision) {
            this.precision = precision;
        }

    }
}
