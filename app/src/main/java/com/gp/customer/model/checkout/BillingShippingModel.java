
package com.gp.customer.model.checkout;

import androidx.databinding.BaseObservable;
import androidx.databinding.Bindable;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.gp.customer.BR;

import java.util.List;

public class BillingShippingModel extends BaseObservable {

    @SerializedName("user_id")
    @Expose
    private String userId;
    @SerializedName("status")
    @Expose
    private String status;
    @SerializedName("user_type")
    @Expose
    private String userType;
    @SerializedName("user_login")
    @Expose
    private String userLogin;
    @SerializedName("referer")
    @Expose
    private String referer;
    @SerializedName("is_root")
    @Expose
    private String isRoot;
    @SerializedName("company_id")
    @Expose
    private String companyId;
    @SerializedName("last_login")
    @Expose
    private String lastLogin;
    @SerializedName("timestamp")
    @Expose
    private String timestamp;
    @SerializedName("password")
    @Expose
    private String password;
    @SerializedName("salt")
    @Expose
    private String salt;
    @SerializedName("firstname")
    @Expose
    private String firstname;
    @SerializedName("lastname")
    @Expose
    private String lastname;
    @SerializedName("company")
    @Expose
    private String company;
    @SerializedName("email")
    @Expose
    private String email;
    @SerializedName("phone")
    @Expose
    private String phone;
    @SerializedName("fax")
    @Expose
    private String fax;
    @SerializedName("url")
    @Expose
    private String url;
    @SerializedName("tax_exempt")
    @Expose
    private String taxExempt;
    @SerializedName("lang_code")
    @Expose
    private String langCode;
    @SerializedName("birthday")
    @Expose
    private String birthday;
    @SerializedName("purchase_timestamp_from")
    @Expose
    private String purchaseTimestampFrom;
    @SerializedName("purchase_timestamp_to")
    @Expose
    private String purchaseTimestampTo;
    @SerializedName("responsible_email")
    @Expose
    private String responsibleEmail;
    @SerializedName("last_passwords")
    @Expose
    private String lastPasswords;
    @SerializedName("password_change_timestamp")
    @Expose
    private String passwordChangeTimestamp;
    @SerializedName("api_key")
    @Expose
    private String apiKey;
    @SerializedName("janrain_identifier")
    @Expose
    private String janrainIdentifier;
    @SerializedName("usergroups")
    @Expose
    private List<Object> usergroups = null;
    @SerializedName("profile_id")
    @Expose
    private String profileId;
    @SerializedName("profile_type")
    @Expose
    private String profileType;
    @SerializedName("b_firstname")
    @Expose
    private String bFirstname;
    @SerializedName("b_lastname")
    @Expose
    private String bLastname;
    @SerializedName("b_address")
    @Expose
    private String bAddress;
    @SerializedName("b_address_2")
    @Expose
    private String bAddress2;
    @SerializedName("b_city")
    @Expose
    private String bCity;
    @SerializedName("b_county")
    @Expose
    private String bCounty;
    @SerializedName("b_state")
    @Expose
    private String bState;
    @SerializedName("b_country")
    @Expose
    private String bCountry;
    @SerializedName("b_zipcode")
    @Expose
    private String bZipcode;
    @SerializedName("b_phone")
    @Expose
    private String bPhone;
    @SerializedName("s_firstname")
    @Expose
    private String sFirstname;
    @SerializedName("s_lastname")
    @Expose
    private String sLastname;
    @SerializedName("s_address")
    @Expose
    private String sAddress;
    @SerializedName("s_address_2")
    @Expose
    private String sAddress2;
    @SerializedName("s_city")
    @Expose
    private String sCity;
    @SerializedName("s_county")
    @Expose
    private String sCounty;
    @SerializedName("s_state")
    @Expose
    private String sState;
    @SerializedName("s_country")
    @Expose
    private String sCountry;
    @SerializedName("s_zipcode")
    @Expose
    private String sZipcode;
    @SerializedName("s_phone")
    @Expose
    private String sPhone;
    @SerializedName("s_address_type")
    @Expose
    private String sAddressType;
    @SerializedName("profile_name")
    @Expose
    private String profileName;
    @SerializedName("fields")
    @Expose
    private List<Object> fields = null;
    @SerializedName("b_country_descr")
    @Expose
    private String bCountryDescr;
    @SerializedName("s_country_descr")
    @Expose
    private String sCountryDescr;
    @SerializedName("b_state_descr")
    @Expose
    private String bStateDescr;
    @SerializedName("s_state_descr")
    @Expose
    private String sStateDescr;
    private BillingShippingBinder billingShippingBinder;

//    @SerializedName("country_list")
//    @Expose
//    private List<CountryList> countryList = null;

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getUserType() {
        return userType;
    }

    public void setUserType(String userType) {
        this.userType = userType;
    }

    public String getUserLogin() {
        return userLogin;
    }

    public void setUserLogin(String userLogin) {
        this.userLogin = userLogin;
    }

    public String getReferer() {
        return referer;
    }

    public void setReferer(String referer) {
        this.referer = referer;
    }

    public String getIsRoot() {
        return isRoot;
    }

    public void setIsRoot(String isRoot) {
        this.isRoot = isRoot;
    }

    public String getCompanyId() {
        return companyId;
    }

    public void setCompanyId(String companyId) {
        this.companyId = companyId;
    }

    public String getLastLogin() {
        return lastLogin;
    }

    public void setLastLogin(String lastLogin) {
        this.lastLogin = lastLogin;
    }

    public String getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(String timestamp) {
        this.timestamp = timestamp;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getSalt() {
        return salt;
    }

    public void setSalt(String salt) {
        this.salt = salt;
    }

    public String getFirstname() {
        return firstname;
    }

    public void setFirstname(String firstname) {
        this.firstname = firstname;
    }

    public String getLastname() {
        return lastname;
    }

    public void setLastname(String lastname) {
        this.lastname = lastname;
    }

    public String getCompany() {
        return company;
    }

    public void setCompany(String company) {
        this.company = company;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getFax() {
        return fax;
    }

    public void setFax(String fax) {
        this.fax = fax;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public String getTaxExempt() {
        return taxExempt;
    }

    public void setTaxExempt(String taxExempt) {
        this.taxExempt = taxExempt;
    }

    public String getLangCode() {
        return langCode;
    }

    public void setLangCode(String langCode) {
        this.langCode = langCode;
    }

    public String getBirthday() {
        return birthday;
    }

    public void setBirthday(String birthday) {
        this.birthday = birthday;
    }

    public String getPurchaseTimestampFrom() {
        return purchaseTimestampFrom;
    }

    public void setPurchaseTimestampFrom(String purchaseTimestampFrom) {
        this.purchaseTimestampFrom = purchaseTimestampFrom;
    }

    public String getPurchaseTimestampTo() {
        return purchaseTimestampTo;
    }

    public void setPurchaseTimestampTo(String purchaseTimestampTo) {
        this.purchaseTimestampTo = purchaseTimestampTo;
    }

    public String getResponsibleEmail() {
        return responsibleEmail;
    }

    public void setResponsibleEmail(String responsibleEmail) {
        this.responsibleEmail = responsibleEmail;
    }

    public String getLastPasswords() {
        return lastPasswords;
    }

    public void setLastPasswords(String lastPasswords) {
        this.lastPasswords = lastPasswords;
    }

    public String getPasswordChangeTimestamp() {
        return passwordChangeTimestamp;
    }

    public void setPasswordChangeTimestamp(String passwordChangeTimestamp) {
        this.passwordChangeTimestamp = passwordChangeTimestamp;
    }

    public String getApiKey() {
        return apiKey;
    }

    public void setApiKey(String apiKey) {
        this.apiKey = apiKey;
    }

    public String getJanrainIdentifier() {
        return janrainIdentifier;
    }

    public void setJanrainIdentifier(String janrainIdentifier) {
        this.janrainIdentifier = janrainIdentifier;
    }

    public List<Object> getUsergroups() {
        return usergroups;
    }

    public void setUsergroups(List<Object> usergroups) {
        this.usergroups = usergroups;
    }

    public String getProfileId() {
        return profileId;
    }

    public void setProfileId(String profileId) {
        this.profileId = profileId;
    }

    public String getProfileType() {
        return profileType;
    }

    public void setProfileType(String profileType) {
        this.profileType = profileType;
    }

    @Bindable
    public String getBFirstname() {
        return bFirstname;
    }

    public void setBFirstname(String bFirstname) {
        this.bFirstname = bFirstname;
        notifyPropertyChanged(BR.bFirstname);
        if (bAddress.equalsIgnoreCase(""))
            getBillingShippingBinder().setBillingAddressValidation(false);
    }

    @Bindable
    public String getBLastname() {
        return bLastname;
    }

    public void setBLastname(String bLastname) {
        this.bLastname = bLastname;
        notifyPropertyChanged(BR.bLastname);
        if (bAddress.equalsIgnoreCase(""))
            getBillingShippingBinder().setBillingAddressValidation(false);
    }

    @Bindable
    public String getBAddress() {
        return bAddress;
    }

    public void setBAddress(String bAddress) {
        this.bAddress = bAddress;
        notifyPropertyChanged(BR.bAddress);
        if (bAddress.equalsIgnoreCase(""))
            getBillingShippingBinder().setBillingAddressValidation(false);
    }

    @Bindable
    public String getBAddress2() {
        return bAddress2;
    }

    public void setBAddress2(String bAddress2) {
        this.bAddress2 = bAddress2;
        notifyPropertyChanged(BR.bAddress2);

    }

    @Bindable
    public String getBCity() {
        return bCity;
    }

    public void setBCity(String bCity) {
        this.bCity = bCity;
        notifyPropertyChanged(BR.bCity);
        if (bCity.equalsIgnoreCase(""))
            getBillingShippingBinder().setBillingAddressValidation(false);
    }

    @Bindable
    public String getBCounty() {
        return bCounty;
    }

    public void setBCounty(String bCounty) {
        this.bCounty = bCounty;
        this.bCounty = "India";
        notifyPropertyChanged(BR.bCounty);
//        if(bCounty.equalsIgnoreCase(""))
//            getBillingShippingBinder().setBillingAddressValidation(false);
    }

    @Bindable
    public String getBState() {
        return bState;
    }

    public void setBState(String bState) {
        this.bState = bState;
        this.bState = "Delhi";
        notifyPropertyChanged(BR.bState);
//        if(this.bState.equalsIgnoreCase(""))
//            getBillingShippingBinder().setBillingAddressValidation(false);
    }

    @Bindable
    public String getBCountry() {
        return bCountry;
    }

    public void setBCountry(String bCountry) {
        this.bCountry = bCountry;
//        notifyPropertyChanged(BR.bCountry);
//        if(this.bCountry.equalsIgnoreCase(""))
//            getBillingShippingBinder().setBillingAddressValidation(false);
    }

    @Bindable
    public String getBZipcode() {
        return bZipcode;
    }

    public void setBZipcode(String bZipcode) {
        this.bZipcode = bZipcode;
        notifyPropertyChanged(BR.bZipcode);
        if (this.bZipcode.equalsIgnoreCase(""))
            getBillingShippingBinder().setBillingAddressValidation(false);
    }

    @Bindable
    public String getBPhone() {
        return bPhone;
    }

    public void setBPhone(String bPhone) {
        this.bPhone = bPhone;
        notifyPropertyChanged(BR.bPhone);
        if (this.bPhone.equalsIgnoreCase(""))
            getBillingShippingBinder().setBillingAddressValidation(false);
    }

    @Bindable
    public String getSFirstname() {
        return sFirstname;
    }

    public void setSFirstname(String sFirstname) {
        this.sFirstname = sFirstname;
        notifyPropertyChanged(BR.sFirstname);
        if (!this.sFirstname.equalsIgnoreCase(""))
            getBillingShippingBinder().setShippingAddressValidation(true);
        else
            getBillingShippingBinder().setShippingAddressValidation(false);
    }

    @Bindable
    public String getSLastname() {
        return sLastname;
    }

    public void setSLastname(String sLastname) {
        this.sLastname = sLastname;
        notifyPropertyChanged(BR.sLastname);
    }

    @Bindable
    public String getSAddress() {
        return sAddress;
    }

    public void setSAddress(String sAddress) {
        this.sAddress = sAddress;
        notifyPropertyChanged(BR.sAddress);
        if (!this.sAddress.equalsIgnoreCase(""))
            getBillingShippingBinder().setShippingAddressValidation(true);
        else
            getBillingShippingBinder().setShippingAddressValidation(false);
    }

    @Bindable
    public String getSAddress2() {
        return sAddress2;
    }

    public void setSAddress2(String sAddress2) {
        this.sAddress2 = sAddress2;
        notifyPropertyChanged(BR.sAddress2);
    }

    @Bindable
    public String getSCity() {
        return sCity;
    }

    public void setSCity(String sCity) {
        this.sCity = sCity;
        notifyPropertyChanged(BR.sCity);
        if (!this.sCity.equalsIgnoreCase(""))
            getBillingShippingBinder().setShippingAddressValidation(true);
        else
            getBillingShippingBinder().setShippingAddressValidation(false);
    }

    @Bindable
    public String getSCounty() {
        return sCounty;
    }

    public void setSCounty(String sCounty) {
        this.sCounty = sCounty;
        notifyPropertyChanged(BR.sCounty);
        if (!this.sCountry.equalsIgnoreCase(""))
            getBillingShippingBinder().setShippingAddressValidation(true);
        else
            getBillingShippingBinder().setShippingAddressValidation(false);
    }

    @Bindable
    public String getSState() {
        return sState;
    }

    public void setSState(String sState) {
        this.sState = sState;
        notifyPropertyChanged(BR.sState);
        if (!this.sState.equalsIgnoreCase(""))
            getBillingShippingBinder().setShippingAddressValidation(true);
        else
            getBillingShippingBinder().setShippingAddressValidation(false);
    }

    @Bindable
    public String getSCountry() {
        return sCountry;
    }

    public void setSCountry(String sCountry) {
        this.sCountry = sCountry;
        notifyPropertyChanged(BR.sCountry);
        if (!this.sCountry.equalsIgnoreCase(""))
            getBillingShippingBinder().setShippingAddressValidation(true);
        else
            getBillingShippingBinder().setShippingAddressValidation(false);
    }

    @Bindable
    public String getSZipcode() {
        return sZipcode;
    }

    public void setSZipcode(String sZipcode) {
        this.sZipcode = sZipcode;
        notifyPropertyChanged(BR.sZipcode);
        if (!this.sZipcode.equalsIgnoreCase(""))
            getBillingShippingBinder().setShippingAddressValidation(true);
        else
            getBillingShippingBinder().setBillingAddressValidation(false);
    }

    @Bindable
    public String getSPhone() {
        return sPhone;
    }

    public void setSPhone(String sPhone) {
        this.sPhone = sPhone;
        notifyPropertyChanged(BR.sPhone);
        if (!this.sPhone.equalsIgnoreCase(""))
            getBillingShippingBinder().setShippingAddressValidation(true);
        else
            getBillingShippingBinder().setBillingAddressValidation(false);
    }

    @Bindable
    public String getSAddressType() {
        return sAddressType;
    }

    public void setSAddressType(String sAddressType) {
        this.sAddressType = sAddressType;
        notifyPropertyChanged(BR.sAddressType);

    }

    @Bindable
    public BillingShippingBinder getBillingShippingBinder() {
        return billingShippingBinder;
    }

    public void setBillingShippingBinder(BillingShippingBinder billingShippingBinder) {
        this.billingShippingBinder = billingShippingBinder;
        notifyPropertyChanged(BR.billingShippingBinder);
    }

    public String getProfileName() {
        return profileName;
    }

    public void setProfileName(String profileName) {
        this.profileName = profileName;
    }

    public List<Object> getFields() {
        return fields;
    }

    public void setFields(List<Object> fields) {
        this.fields = fields;
    }

    public String getBCountryDescr() {
        return bCountryDescr;
    }

    public void setBCountryDescr(String bCountryDescr) {
        this.bCountryDescr = bCountryDescr;
    }

    public String getSCountryDescr() {
        return sCountryDescr;
    }

    public void setSCountryDescr(String sCountryDescr) {
        this.sCountryDescr = sCountryDescr;
    }

    public String getBStateDescr() {
        return bStateDescr;
    }

    public void setBStateDescr(String bStateDescr) {
        this.bStateDescr = bStateDescr;
    }

    public String getSStateDescr() {
        return sStateDescr;
    }

    public void setSStateDescr(String sStateDescr) {
        this.sStateDescr = sStateDescr;
    }

//    public List<CountryList> getCountryList() {
//        return countryList;
//    }
//
//    public void setCountryList(List<CountryList> countryList) {
//        this.countryList = countryList;
//    }

}
