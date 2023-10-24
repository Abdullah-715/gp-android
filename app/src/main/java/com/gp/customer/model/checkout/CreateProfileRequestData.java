package com.gp.customer.model.checkout;

import com.gp.customer.model.requestmodel.UserData;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;


public class CreateProfileRequestData {
    @SerializedName("user_data")
    @Expose
    private UserData userData;
    @SerializedName("lang_code")
    @Expose
    private String languageCode;

    public UserData getUserData() {
        return userData;
    }

    public void setUserData(UserData userData) {
        this.userData = userData;
    }

    public String getLanguageCode() {
        return languageCode;
    }

    public void setLanguageCode(String languageCode) {
        this.languageCode = languageCode;
    }
}
