
package com.gp.customer.model.checkout;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

import java.util.List;

public class BillingShippingFragModel implements Cloneable {

    @SerializedName("profiles")
    @Expose
    private Profiles profiles;
    @SerializedName("message")
    @Expose
    private String message;
    @SerializedName("country_list")
    @Expose
    private List<CountryList> countryList = null;

    public Profiles getProfiles() {
        return profiles;
    }

    public void setProfiles(Profiles profiles) {
        this.profiles = profiles;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public List<CountryList> getCountryList() {
        return countryList;
    }

    public void setCountryList(List<CountryList> countryList) {
        this.countryList = countryList;
    }

    // Overriding clone() method of Object class
    public Object clone() throws CloneNotSupportedException {
        return super.clone();
    }

}
