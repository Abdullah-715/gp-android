package com.gp.customer.model;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public class Brand {
    @SerializedName("name")
    @Expose
    private String name;
    @SerializedName("value")
    @Expose
    private String value;
    @SerializedName("images")
    @Expose
    private Image images;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getValue() {
        return name;
    }

    public void setValue(String value) {
        this.value = value;
    }

    public Image getImage() {
        return images;
    }

    public void setImage(Image image) {
        this.images = image;
    }

}
