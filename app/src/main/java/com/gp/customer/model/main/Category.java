package com.gp.customer.model.main;

import android.os.Parcel;
import android.os.Parcelable;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

import java.util.ArrayList;
import java.util.List;

public class Category implements Parcelable {


    public static final Creator<Category> CREATOR = new Creator<Category>() {
        @Override
        public Category createFromParcel(Parcel in) {
            return new Category(in);
        }

        @Override
        public Category[] newArray(int size) {
            return new Category[size];
        }
    };
    @SerializedName("category_id")
    @Expose
    private String categoryId;
    @SerializedName("parent_id")
    @Expose
    private String parentId;
    @SerializedName("id_path")
    @Expose
    private String idPath;
    @SerializedName("category")
    @Expose
    private String category;
    @SerializedName("position")
    @Expose
    private String position;
    @SerializedName("status")
    @Expose
    private String status = "";
    @SerializedName("level")
    @Expose
    private Integer level;
    @SerializedName("has_children")
    @Expose
    private String hasChildren;
    @SerializedName("subcategories")
    @Expose
    private List<Category> subcategories = null;
    @SerializedName("images")
    @Expose
    private String images;
    @SerializedName("thumbnail")
    @Expose
    private String thumbnail;
    @SerializedName("icon_images")
    @Expose
    private String iconImages;

    public Category() {

    }

    protected Category(Parcel in) {
        categoryId = in.readString();
        parentId = in.readString();
        idPath = in.readString();
        category = in.readString();
        position = in.readString();
        status = in.readString();
        hasChildren = in.readString();
        images = in.readString();
        thumbnail = in.readString();
        iconImages = in.readString();
    }

    public String getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(String categoryId) {
        this.categoryId = categoryId;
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

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Integer getLevel() {
        return level;
    }

    public void setLevel(Integer level) {
        this.level = level;
    }

    public String getHasChildren() {
        return hasChildren;
    }

    public void setHasChildren(String hasChildren) {
        this.hasChildren = hasChildren;
    }

    public List<Category> getSubcategories() {
        if (subcategories == null) {
            return new ArrayList<>();
        }
        return subcategories;
    }

    public void setSubcategories(List<Category> subcategories) {
        if (subcategories == null) {
            this.subcategories = new ArrayList<>();
        } else {
            this.subcategories = subcategories;
        }
    }

    public String getImages() {
        return images;
    }

    public void setImages(String images) {
        this.images = images;
    }

    public String getThumbnail() {
        return thumbnail;
    }

    public void setThumbnail(String thumbnail) {
        this.thumbnail = thumbnail;
    }


    public String getIconImages() {
        return iconImages;
    }

    public void setIconImages(String iconImages) {
        this.iconImages = iconImages;
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(categoryId);
        parcel.writeString(parentId);
        parcel.writeString(idPath);
        parcel.writeString(category);
        parcel.writeString(position);
        parcel.writeString(status);
        parcel.writeString(hasChildren);
        parcel.writeTypedList(subcategories);
        parcel.writeString(images);
        parcel.writeString(thumbnail);
        parcel.writeString(iconImages);
    }
}
