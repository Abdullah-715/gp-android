package com.gp.customer.model.main;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

import java.util.ArrayList;
import java.util.List;

public class HomepageData implements Parcelable {

    public static final Creator<HomepageData> CREATOR = new Creator<HomepageData>() {
        @Override
        public HomepageData createFromParcel(Parcel in) {
            return new HomepageData(in);
        }

        @Override
        public HomepageData[] newArray(int size) {
            return new HomepageData[size];
        }
    };
    @SerializedName("product_total")
    @Expose
    private String productTotal;
    @SerializedName("theme_type")
    @Expose
    private String themeType;
    @SerializedName("app_version")
    @Expose
    private String appVersion;
    @SerializedName("default_language")
    @Expose
    private String defaultLanguage;
    @SerializedName("default_currency")
    @Expose
    private String defaultCurrency;
    @SerializedName("active_languages")
    @Expose
    private List<ActiveLanguage> activeLanguages = null;
    @SerializedName("active_currencies")
    @Expose
    private List<ActiveCurrency> activeCurrencies = null;
    @SerializedName("company_id")
    @Expose
    private String companyId;
    @SerializedName("categories")
    @Expose
    private List<Category> categories = null;
    @SerializedName("banner")
    @Expose
    private List<Banner> banner = null;
    @SerializedName("products")
    @Expose
    private List<Product> products = null;
    @SerializedName("brand")
    @Expose
    private ArrayList<Brand> brand = null;

    @SerializedName("pages")
    @Expose
    private List<Page> pages = null;

    private String newsLetterEmail;
    private double api_version;
    private String app_update_message;
    private boolean mandatory_to_update;

    protected HomepageData(Parcel in) {
        themeType = in.readString();
        appVersion = in.readString();
        defaultLanguage = in.readString();
        companyId = in.readString();
    }

    public double getApi_version() {
        return api_version;
    }

    public void setApi_version(double api_version) {
        this.api_version = api_version;
    }

    public String getApp_update_message() {
        return app_update_message;
    }

    public void setApp_update_message(String app_update_message) {
        this.app_update_message = app_update_message;
    }

    public boolean isMandatory_to_update() {
        return mandatory_to_update;
    }


//    @SerializedName("wallet_data")
//    @Expose
//    private WalletData walletData = null;

    public void setMandatory_to_update(boolean mandatory_to_update) {
        this.mandatory_to_update = mandatory_to_update;
    }

    public String getProductTotal() {
        if (productTotal == null)
            return "0";
        else
            return productTotal;
    }

    public void setProductTotal(String productTotal) {
        this.productTotal = productTotal;
    }

    public String getThemeType() {
        return themeType;
    }

    public void setThemeType(String themeType) {
        this.themeType = themeType;
    }

    public String getAppVersion() {
        return appVersion;
    }

    public void setAppVersion(String appVersion) {
        this.appVersion = appVersion;
    }

    public String getDefaultLanguage() {
        return defaultLanguage;
    }

    public void setDefaultLanguage(String defaultLanguage) {
        this.defaultLanguage = defaultLanguage;
    }

    public List<ActiveLanguage> getActiveLanguages() {
        return activeLanguages;
    }

    public void setActiveLanguages(List<ActiveLanguage> activeLanguages) {
        this.activeLanguages = activeLanguages;
    }

    public List<ActiveCurrency> getActiveCurrencies() {
        return activeCurrencies;
    }

    public void setActiveCurrencies(List<ActiveCurrency> activeCurrencies) {
        this.activeCurrencies = activeCurrencies;
    }

    public String getCompanyId() {
        return companyId;
    }

    public void setCompanyId(String companyId) {
        this.companyId = companyId;
    }

    public List<Category> getCategories() {
        List<Category> categoryList = new ArrayList<>();
        for (int i = 0; i < categories.size(); i++) {
            if (!TextUtils.isEmpty(categories.get(i).getIconImages())) {
                categoryList.add(categories.get(i));
            }
        }
        return  categoryList;
    }

    public void setCategories(List<Category> categories) {
        this.categories = categories;
    }

    public List<Banner> getBanner() {
        return banner;
    }

    public void setBanner(List<Banner> banner) {
        this.banner = banner;
    }

    public List<Product> getProducts() {
        return products;
    }

    public void setProducts(List<Product> products) {
        this.products = products;
    }

    public ArrayList<Brand> getBrand() {
        return brand;
    }

    public void setBrand(ArrayList<Brand> brand) {
        this.brand = brand;
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(themeType);
        dest.writeString(appVersion);
        dest.writeString(defaultLanguage);
        dest.writeString(companyId);
    }

    public String getNewsLetterEmail() {
        return newsLetterEmail;
    }

    public void setNewsLetterEmail(String newsLetterEmail) {
        this.newsLetterEmail = newsLetterEmail;
    }
//
//    public WalletData getWalletData() {
//        return walletData;
//    }
//
//    public void setWalletData(WalletData walletData) {
//        this.walletData = walletData;
//    }

    public List<Page> getPages() {
        return pages;
    }

    public void setPages(List<Page> pages) {
        this.pages = pages;
    }

    public String getDefaultCurrency() {
        return defaultCurrency;
    }

    public void setDefaultCurrency(String defaultCurrency) {
        this.defaultCurrency = defaultCurrency;
    }
}
