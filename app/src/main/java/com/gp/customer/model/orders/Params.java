
package com.gp.customer.model.orders;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public class Params {

    @SerializedName("page")
    @Expose
    private Integer page;
    @SerializedName("items_per_page")
    @Expose
    private String itemsPerPage;
    @SerializedName("user_id")
    @Expose
    private String userId;
    @SerializedName("lang_code")
    @Expose
    private String langCode;
    @SerializedName("currency_code")
    @Expose
    private String currencyCode;
    @SerializedName("include_incompleted")
    @Expose
    private Boolean includeIncompleted;
    @SerializedName("sort_order")
    @Expose
    private String sortOrder;
    @SerializedName("sort_by")
    @Expose
    private String sortBy;
    @SerializedName("sort_order_rev")
    @Expose
    private String sortOrderRev;
    @SerializedName("total_items")
    @Expose
    private String totalItems;

    public Integer getPage() {
        return page;
    }

    public void setPage(Integer page) {
        this.page = page;
    }

    public String getItemsPerPage() {
        return itemsPerPage;
    }

    public void setItemsPerPage(String itemsPerPage) {
        this.itemsPerPage = itemsPerPage;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getLangCode() {
        return langCode;
    }

    public void setLangCode(String langCode) {
        this.langCode = langCode;
    }

    public String getCurrencyCode() {
        return currencyCode;
    }

    public void setCurrencyCode(String currencyCode) {
        this.currencyCode = currencyCode;
    }

    public Boolean getIncludeIncompleted() {
        return includeIncompleted;
    }

    public void setIncludeIncompleted(Boolean includeIncompleted) {
        this.includeIncompleted = includeIncompleted;
    }

    public String getSortOrder() {
        return sortOrder;
    }

    public void setSortOrder(String sortOrder) {
        this.sortOrder = sortOrder;
    }

    public String getSortBy() {
        return sortBy;
    }

    public void setSortBy(String sortBy) {
        this.sortBy = sortBy;
    }

    public String getSortOrderRev() {
        return sortOrderRev;
    }

    public void setSortOrderRev(String sortOrderRev) {
        this.sortOrderRev = sortOrderRev;
    }

    public String getTotalItems() {
        return totalItems;
    }

    public void setTotalItems(String totalItems) {
        this.totalItems = totalItems;
    }

}
