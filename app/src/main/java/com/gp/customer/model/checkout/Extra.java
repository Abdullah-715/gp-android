package com.gp.customer.model.checkout;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public class Extra {
    @SerializedName("default_country")
    @Expose
    private String defaultCountry = "";
    @SerializedName("default_state")
    @Expose
    private String defaultState = "";

    public String getDefaultCountry() {
        return defaultCountry;
    }

    public void setDefaultCountry(String defaultCountry) {
        this.defaultCountry = defaultCountry;
    }

    public String getDefaultState() {
        return defaultState;
    }

    public void setDefaultState(String defaultState) {
        this.defaultState = defaultState;
    }
}
