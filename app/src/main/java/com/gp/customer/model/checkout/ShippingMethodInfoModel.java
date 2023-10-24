
package com.gp.customer.model.checkout;

import android.os.Parcel;
import android.os.Parcelable;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public class ShippingMethodInfoModel implements Parcelable {


    public static final Creator<ShippingMethodInfoModel> CREATOR = new Creator<ShippingMethodInfoModel>() {
        @Override
        public ShippingMethodInfoModel createFromParcel(Parcel in) {
            return new ShippingMethodInfoModel(in);
        }

        @Override
        public ShippingMethodInfoModel[] newArray(int size) {
            return new ShippingMethodInfoModel[size];
        }
    };
    @SerializedName("all_shippings")
    @Expose
    private AllShippings allShippings;
    @SerializedName("user_id")
    @Expose
    private String userId;
    @SerializedName("profile_id")
    @Expose
    private String profileId;
    @SerializedName("shipping")
    @Expose
    private ShippingInfo shipping1;
    @SerializedName("error")
    @Expose
    private boolean error;
    @SerializedName("message")
    @Expose
    private String message;
    @SerializedName("shipping_required")
    @Expose
    private String shippingRequired;
    @SerializedName("global")
    @Expose
    private boolean shippingMethodError;
    @SerializedName("global_text")
    @Expose
    private String noShippingMethodErrorMSG;

    protected ShippingMethodInfoModel(Parcel in) {
        userId = in.readString();
        profileId = in.readString();
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getProfileId() {
        return profileId;
    }

    public void setProfileId(String profileId) {
        this.profileId = profileId;
    }

    public ShippingInfo getShipping() {
        if (shipping1 == null)
            return new ShippingInfo();
        return shipping1;
    }

    public void setShipping(ShippingInfo shipping) {
        this.shipping1 = shipping;
    }

    public Boolean getError() {
        return error;
    }

    public void setError(Boolean error) {
        this.error = error;
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(userId);
        parcel.writeString(profileId);
    }

    public String getShippingRequired() {
        return shippingRequired;
    }

    public void setShippingRequired(String shippingRequired) {
        this.shippingRequired = shippingRequired;
    }

    public AllShippings getAllShippings() {
        return allShippings;
    }

    public void setAllShippings(AllShippings allShippings) {
        this.allShippings = allShippings;
    }

    public boolean isShippingMethodError() {
        return shippingMethodError;
    }

    public void setShippingMethodError(boolean shippingMethodError) {
        this.shippingMethodError = shippingMethodError;
    }

    public String getNoShippingMethodErrorMSG() {
        return noShippingMethodErrorMSG;
    }

    public void setNoShippingMethodErrorMSG(String noShippingMethodErrorMSG) {
        this.noShippingMethodErrorMSG = noShippingMethodErrorMSG;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
