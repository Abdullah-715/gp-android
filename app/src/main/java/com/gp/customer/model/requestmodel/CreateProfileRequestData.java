package com.gp.customer.model.requestmodel;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;


public class CreateProfileRequestData {
    @SerializedName("user_data")
    @Expose
    private CreateProfileRequest userData;
    @SerializedName("lang_code")
    @Expose
    private String languageCode;

    public CreateProfileRequest getUserData() {
        return userData;
    }

    public void setUserData(CreateProfileRequest userData) {
        this.userData = userData;
    }

    public String getLanguageCode() {
        return languageCode;
    }

    public void setLanguageCode(String languageCode) {
        this.languageCode = languageCode;
    }
}
