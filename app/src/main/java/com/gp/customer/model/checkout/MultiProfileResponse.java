package com.gp.customer.model.checkout;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;


public class MultiProfileResponse {
    @SerializedName("profile_id")
    @Expose
    private String profileId;
    @SerializedName("user_id")
    @Expose
    private String userId;

    public String getProfileId() {
        return profileId;
    }

    public void setProfileId(String profileId) {
        this.profileId = profileId;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }
}
