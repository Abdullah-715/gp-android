package com.gp.customer.model.main;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;


public class Page {
    @SerializedName("page_id")
    @Expose
    private String pageId;
    @SerializedName("page_name")
    @Expose
    private String pageName;

    public String getPageId() {
        return pageId;
    }

    public void setPageId(String pageId) {
        this.pageId = pageId;
    }

    public String getPageName() {
        return pageName;
    }

    public void setPageName(String pageName) {
        this.pageName = pageName;
    }
}
