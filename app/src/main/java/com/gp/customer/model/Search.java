package com.gp.customer.model;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public class Search {
    @SerializedName("page")
    @Expose
    private int page;
    @SerializedName("thread_id")
    @Expose
    private String threadId;
    @SerializedName("avail_only")
    @Expose
    private boolean availOnly;
    @SerializedName("random")
    @Expose
    private boolean random;
    @SerializedName("items_per_page")
    @Expose
    private int itemsPerPage;
    @SerializedName("total_items")
    @Expose
    private int totalItems;

    @SerializedName("search")
    @Expose
    private Search search;

    public int getPage() {
        return page;
    }

    public void setPage(int page) {
        this.page = page;
    }

    public String getThreadId() {
        return threadId;
    }

    public void setThreadId(String threadId) {
        this.threadId = threadId;
    }

    public boolean getAvailOnly() {
        return availOnly;
    }

    public void setAvailOnly(boolean availOnly) {
        this.availOnly = availOnly;
    }

    public boolean getRandom() {
        return random;
    }

    public void setRandom(boolean random) {
        this.random = random;
    }

    public int getItemsPerPage() {
        return itemsPerPage;
    }

    public void setItemsPerPage(int itemsPerPage) {
        this.itemsPerPage = itemsPerPage;
    }

    public int getTotalItems() {
        return totalItems;
    }

    public void setTotalItems(int totalItems) {
        this.totalItems = totalItems;
    }

    public Search getSearch() {
        return search;
    }

    public void setSearch(Search search) {
        this.search = search;
    }
}
