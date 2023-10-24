package com.gp.customer.model.category;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

import java.util.ArrayList;
import java.util.List;

public class CategoryModel {

    @SerializedName("products")
    @Expose
    private List<Product> products = null;
    @SerializedName("params")
    @Expose
    private Params params;
    @SerializedName("sorting")
    @Expose
    private ArrayList<Sorting> sorting = null;
    @SerializedName("items_per_page")
    @Expose
    private String itemsPerPage;

    @SerializedName("filters")
    @Expose
    private ArrayList<Filter> filters = null;
    @SerializedName(value = "currency", alternate = {"currency_symbol"})
    @Expose
    private String currency;
    @SerializedName("error")
    @Expose
    private boolean error;
    @SerializedName("msg")
    @Expose
    private String msg;
    @SerializedName("message")
    @Expose
    private String message;

    // Vendor Application Data
    @SerializedName("company_data")
    @Expose
    private CompanyData companyData;
    @SerializedName("homepage_products")
    @Expose
    private HomepageProducts homepageProducts;

    private String company_Id = null;

    public String getCompany_Id() {
        return company_Id;
    }

    public void setCompany_Id(String company_Id) {
        this.company_Id = company_Id;
    }

//    private String company_Id;

    public ArrayList<Filter> getFilters() {
        return filters;
    }

    public void setFilters(ArrayList<Filter> filters) {
        this.filters = filters;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }


    public List<Product> getProducts() {
        return products;
    }

    public void setProducts(List<Product> products) {
        this.products = products;
    }

    public Params getParams() {
        return params;
    }

    public void setParams(Params params) {
        this.params = params;
    }

    public ArrayList<Sorting> getSorting() {
        return sorting;
    }

    public void setSorting(ArrayList<Sorting> sorting) {
        this.sorting = sorting;
    }

    public String getItemsPerPage() {
        return itemsPerPage;
    }

    public void setItemsPerPage(String itemsPerPage) {
        this.itemsPerPage = itemsPerPage;
    }

    public boolean getError() {
        return error;
    }

    public void setError(boolean error) {
        this.error = error;
    }

    public String getMessage() {
        if (message == null)
            return msg;
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public CompanyData getCompanyData() {
//        if(companyData != null && companyData.size() > 0) //
//            return companyData.get(0);
        return companyData;
    }

    public void setCompanyData(CompanyData companyData) {
        this.companyData = companyData;
    }

    public HomepageProducts getHomepageProducts() {
        return homepageProducts;
    }

    public void setHomepageProducts(HomepageProducts homepageProducts) {
        this.homepageProducts = homepageProducts;
    }
}
