
package com.gp.customer.model.checkout;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

import java.util.ArrayList;
import java.util.List;

public class CountryList {

    @SerializedName("country_code")
    @Expose
    private String countryCode;
    @SerializedName("country_name")
    @Expose
    private String countryName;
    @SerializedName("state_list")
    @Expose
    private List<StateList> stateList = null;

    public String getCountryCode() {
        if (countryCode == null)
            countryCode = "";
        return countryCode;
    }

    public void setCountryCode(String countryCode) {
        this.countryCode = countryCode;
    }

    public String getCountryName() {
        if (countryName == null)
            countryName = "";
        return countryName;
    }

    public void setCountryName(String countryName) {
        this.countryName = countryName;
    }


    public List<StateList> getStateList() {
        if (stateList == null) {
            stateList = new ArrayList<StateList>();
        }
        return stateList;
    }

    public void setStateList(List<StateList> stateList) {
        this.stateList = stateList;
    }

}
