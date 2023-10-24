package com.gp.customer.model.main;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;


public class PageDataModel {

    @SerializedName("page_id")
    @Expose
    private String pageId;
    @SerializedName("company_id")
    @Expose
    private String companyId;
    @SerializedName("parent_id")
    @Expose
    private String parentId;
    @SerializedName("id_path")
    @Expose
    private String idPath;
    @SerializedName("status")
    @Expose
    private String status;
    @SerializedName("page_type")
    @Expose
    private String pageType;
    @SerializedName("position")
    @Expose
    private String position;
    @SerializedName("timestamp")
    @Expose
    private String timestamp;
    @SerializedName("usergroup_ids")
    @Expose
    private String usergroupIds;
    @SerializedName("localization")
    @Expose
    private String localization;
    @SerializedName("new_window")
    @Expose
    private String newWindow;
    @SerializedName("use_avail_period")
    @Expose
    private String useAvailPeriod;
    @SerializedName("avail_from_timestamp")
    @Expose
    private String availFromTimestamp;
    @SerializedName("avail_till_timestamp")
    @Expose
    private String availTillTimestamp;
    @SerializedName("facebook_obj_type")
    @Expose
    private String facebookObjType;
    @SerializedName("lang_code")
    @Expose
    private String langCode;
    @SerializedName("page")
    @Expose
    private String page;
    @SerializedName("description")
    @Expose
    private String description;
    @SerializedName("meta_keywords")
    @Expose
    private String metaKeywords;
    @SerializedName("meta_description")
    @Expose
    private String metaDescription;
    @SerializedName("page_title")
    @Expose
    private String pageTitle;
    @SerializedName("link")
    @Expose
    private String link;

    public String getPageId() {
        return pageId;
    }

    public void setPageId(String pageId) {
        this.pageId = pageId;
    }

    public String getCompanyId() {
        return companyId;
    }

    public void setCompanyId(String companyId) {
        this.companyId = companyId;
    }

    public String getParentId() {
        return parentId;
    }

    public void setParentId(String parentId) {
        this.parentId = parentId;
    }

    public String getIdPath() {
        return idPath;
    }

    public void setIdPath(String idPath) {
        this.idPath = idPath;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getPageType() {
        return pageType;
    }

    public void setPageType(String pageType) {
        this.pageType = pageType;
    }

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    public String getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(String timestamp) {
        this.timestamp = timestamp;
    }

    public String getUsergroupIds() {
        return usergroupIds;
    }

    public void setUsergroupIds(String usergroupIds) {
        this.usergroupIds = usergroupIds;
    }

    public String getLocalization() {
        return localization;
    }

    public void setLocalization(String localization) {
        this.localization = localization;
    }

    public String getNewWindow() {
        return newWindow;
    }

    public void setNewWindow(String newWindow) {
        this.newWindow = newWindow;
    }

    public String getUseAvailPeriod() {
        return useAvailPeriod;
    }

    public void setUseAvailPeriod(String useAvailPeriod) {
        this.useAvailPeriod = useAvailPeriod;
    }

    public String getAvailFromTimestamp() {
        return availFromTimestamp;
    }

    public void setAvailFromTimestamp(String availFromTimestamp) {
        this.availFromTimestamp = availFromTimestamp;
    }

    public String getAvailTillTimestamp() {
        return availTillTimestamp;
    }

    public void setAvailTillTimestamp(String availTillTimestamp) {
        this.availTillTimestamp = availTillTimestamp;
    }

    public String getFacebookObjType() {
        return facebookObjType;
    }

    public void setFacebookObjType(String facebookObjType) {
        this.facebookObjType = facebookObjType;
    }

    public String getLangCode() {
        return langCode;
    }

    public void setLangCode(String langCode) {
        this.langCode = langCode;
    }

    public String getPage() {
        return page;
    }

    public void setPage(String page) {
        this.page = page;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getMetaKeywords() {
        return metaKeywords;
    }

    public void setMetaKeywords(String metaKeywords) {
        this.metaKeywords = metaKeywords;
    }

    public String getMetaDescription() {
        return metaDescription;
    }

    public void setMetaDescription(String metaDescription) {
        this.metaDescription = metaDescription;
    }

    public String getPageTitle() {
        return pageTitle;
    }

    public void setPageTitle(String pageTitle) {
        this.pageTitle = pageTitle;
    }

    public String getLink() {
        return link;
    }

    public void setLink(String link) {
        this.link = link;
    }

}
