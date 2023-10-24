package com.gp.customer.model.requestmodel;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;


public class CreateProfileRequest {
    @SerializedName("profile_id")
    @Expose
    private String profileId;
    @SerializedName("email")
    @Expose
    private String email;
    @SerializedName("password1")
    @Expose
    private String password;
    @SerializedName("password2")
    @Expose
    private String confirmPassword;
    @SerializedName("user_type")
    @Expose
    private String userType;
    @SerializedName("company_id")
    @Expose
    private String companyId;
    @SerializedName("user_id")
    @Expose
    private String userId;
    @SerializedName("profile_name")
    @Expose
    private String profileName;
    @SerializedName("firstname")
    @Expose
    private String firstName;
    @SerializedName("lastname")
    @Expose
    private String lastName;
    @SerializedName("phone")
    @Expose
    private String phone;
    @SerializedName("b_firstname")
    @Expose
    private String bFirstName;
    @SerializedName("b_lastname")
    @Expose
    private String bLastName;
    @SerializedName("b_phone")
    @Expose
    private String bPhone;
    @SerializedName("b_address")
    @Expose
    private String BAddress;
    @SerializedName("b_city")
    @Expose
    private String bCity;
    @SerializedName("b_state")
    @Expose
    private String bState;
    @SerializedName("b_zipcode")
    @Expose
    private String bZipCode;
    @SerializedName("b_country")
    @Expose
    private String BCountry;

    @SerializedName("profile_mailing_list_1")
    @Expose
    private boolean mailingList;
    @SerializedName("ship_to_another")
    @Expose
    private int shipToAnother;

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
    @SerializedName("s_address_2")
    @Expose
    private String sAddress2;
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
    @SerializedName("lang_code")
    @Expose
    private String languageCode;
    @SerializedName("select_gdpr_agreement")
    @Expose
    private String selectGdprAgreement;

    public String getsAddress2() {
        return sAddress2;
    }

    public void setsAddress2(String sAddress2) {
        this.sAddress2 = sAddress2;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getProfileName() {
        return profileName;
    }

    public void setProfileName(String profileName) {
        this.profileName = profileName;
    }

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

    public String getBAddress() {
        return BAddress;
    }

    public void setBAddress(String BAddress) {
        this.BAddress = BAddress;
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

    public String getBCountry() {
        return BCountry;
    }

    public void setBCountry(String BCountry) {
        this.BCountry = BCountry;
    }

    public boolean isMailingList() {
        return mailingList;
    }

    public void setMailingList(boolean mailingList) {
        this.mailingList = mailingList;
    }

    public int getShipToAnother() {
        return shipToAnother;
    }

    public void setShipToAnother(int shipToAnother) {
        this.shipToAnother = shipToAnother;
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

    public String getProfileId() {
        return profileId;
    }

    public void setProfileId(String profileId) {
        this.profileId = profileId;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getConfirmPassword() {
        return confirmPassword;
    }

    public void setConfirmPassword(String confirmPassword) {
        this.confirmPassword = confirmPassword;
    }

    public String getUserType() {
        return userType;
    }

    public void setUserType(String userType) {
        this.userType = userType;
    }

    public String getCompanyId() {
        return companyId;
    }

    public void setCompanyId(String companyId) {
        this.companyId = companyId;
    }

    public String getLanguageCode() {
        return languageCode;
    }

    public void setLanguageCode(String languageCode) {
        this.languageCode = languageCode;
    }

    public String getSelectGdprAgreement() {
        return selectGdprAgreement;
    }

    public void setSelectGdprAgreement(String selectGdprAgreement) {
        this.selectGdprAgreement = selectGdprAgreement;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }
}
