
package com.gp.customer.model.main;

import android.os.Parcel;
import android.os.Parcelable;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public class Brand implements Parcelable {

    public static final Creator<Brand> CREATOR = new Creator<Brand>() {
        @Override
        public Brand createFromParcel(Parcel in) {
            return new Brand(in);
        }

        @Override
        public Brand[] newArray(int size) {
            return new Brand[size];
        }
    };
    @SerializedName("variant_id")
    @Expose
    private String variantId;
    @SerializedName("variant")
    @Expose
    private String variant;
    @SerializedName("image_path")
    @Expose
    private String imagePath;

    protected Brand(Parcel in) {
        variantId = in.readString();
        variant = in.readString();
        imagePath = in.readString();
    }

    public String getVariantId() {
        return variantId;
    }

    public void setVariantId(String variantId) {
        this.variantId = variantId;
    }

    public String getVariant() {
        return variant;
    }

    public void setVariant(String variant) {
        this.variant = variant;
    }

    public String getImagePath() {
        return imagePath;
    }

    public void setImagePath(String imagePath) {
        this.imagePath = imagePath;
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(variantId);
        dest.writeString(variant);
        dest.writeString(imagePath);
    }
}
