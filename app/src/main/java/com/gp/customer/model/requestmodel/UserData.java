package com.gp.customer.model.requestmodel;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;


public class UserData {
    @SerializedName("b_email")
    @Expose
    private String bEmail = "";
    @SerializedName("b_firstname")
    @Expose
    private String bFirstName = "";
    @SerializedName("b_lastname")
    @Expose
    private String bLastName = "";
    @SerializedName("b_phone")
    @Expose
    private String bPhone = "";
    @SerializedName("b_address")
    @Expose
    private String bAddress = "";
    @SerializedName("b_city")
    @Expose
    private String bCity = "";
    @SerializedName("b_state")
    @Expose
    private String bState = "";
    @SerializedName("b_zipcode")
    @Expose
    private String bZipCode = "";
    @SerializedName("b_country")
    @Expose
    private String bCountry = "";

    @SerializedName("s_firstname")
    @Expose
    private String sFirstName;
    @SerializedName("s_lastname")
    @Expose
    private String sLastName;
    @SerializedName("s_phone")
    @Expose
    private String sPhone;
    @SerializedName("s_address")
    @Expose
    private String sAddress;
    @SerializedName("s_city")
    @Expose
    private String sCity;
    @SerializedName("s_state")
    @Expose
    private String sState;
    @SerializedName("s_zipcode")
    @Expose
    private String sZipCode;
    @SerializedName("s_country")
    @Expose
    private String sCountry;

    // use for MultiProfile
    @SerializedName("ship_to_another")
    @Expose
    private int shipToAnother = 0;
    @SerializedName("user_id")
    @Expose
    private String userId;
    @SerializedName("profile_name")
    @Expose
    private String profileName;


    public String getbFirstName() {
        return bFirstName;
    }

    public void setbFirstName(String bFirstName) {
        this.bFirstName = bFirstName;
    }

    public String getbLastName() {
        return bLastName;
    }

    public void setbLastName(String bLastName) {
        this.bLastName = bLastName;
    }

    public String getbPhone() {
        return bPhone;
    }

    public void setbPhone(String bPhone) {
        this.bPhone = bPhone;
    }

    public String getbAddress() {
        return bAddress;
    }

    public void setbAddress(String bAddress) {
        this.bAddress = bAddress;
    }

    public String getbCity() {
        return bCity;
    }

    public void setbCity(String bCity) {
        this.bCity = bCity;
    }

    public String getbState() {
        return bState;
    }

    public void setbState(String bState) {
        this.bState = bState;
    }

    public String getbZipCode() {
        return bZipCode;
    }

    public void setbZipCode(String bZipCode) {
        this.bZipCode = bZipCode;
    }

    public String getbCountry() {
        return bCountry;
    }

    public void setbCountry(String bCountry) {
        this.bCountry = bCountry;
    }

    public String getsFirstName() {
        return sFirstName;
    }

    public void setsFirstName(String sFirstName) {
        this.sFirstName = sFirstName;
    }

    public String getsLastName() {
        return sLastName;
    }

    public void setsLastName(String sLastName) {
        this.sLastName = sLastName;
    }

    public String getsPhone() {
        return sPhone;
    }

    public void setsPhone(String sPhone) {
        this.sPhone = sPhone;
    }

    public String getsAddress() {
        return sAddress;
    }

    public void setsAddress(String sAddress) {
        this.sAddress = sAddress;
    }

    public String getsCity() {
        return sCity;
    }

    public void setsCity(String sCity) {
        this.sCity = sCity;
    }

    public String getsState() {
        return sState;
    }

    public void setsState(String sState) {
        this.sState = sState;
    }

    public String getsZipCode() {
        return sZipCode;
    }

    public void setsZipCode(String sZipCode) {
        this.sZipCode = sZipCode;
    }

    public String getsCountry() {
        return sCountry;
    }

    public void setsCountry(String sCountry) {
        this.sCountry = sCountry;
    }

    public String getbEmail() {
        return bEmail;
    }

    public void setbEmail(String bEmail) {
        this.bEmail = bEmail;
    }

    public int getShipToAnother() {
        return shipToAnother;
    }

    public void setShipToAnother(int shipToAnother) {
        this.shipToAnother = shipToAnother;
    }


    public String getProfileName() {
        return profileName;
    }

    public void setProfileName(String profileName) {
        this.profileName = profileName;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }
}
