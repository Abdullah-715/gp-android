package com.gp.customer.model.dashboard;


import android.content.Context;

import androidx.databinding.BaseObservable;
import androidx.databinding.Bindable;

import com.gp.customer.BR;
import com.gp.customer.R;
import com.gp.customer.model.requestmodel.CreateProfileRequest;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

import java.util.List;
import java.util.regex.Pattern;

public class Profiles extends BaseObservable {

    public static final Pattern EMAIL_PATTERN = Pattern.compile("^[_A-Za-z0-9-\\+]+(\\.[_A-Za-z0-9-]+)*@" + "[A-Za-z0-9-]+(\\.[A-Za-z0-9]+)*(\\.[A-Za-z]{2,})$");
    public Context mContext = null;
    // Observable Data
    public boolean shippingAddressVisible = true;
    public boolean billingAddressValidation = true;
    public boolean shippingAddressValidation = false;
    public boolean billingShowError = false;
    public boolean showEditAddress = false;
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
    private String oldPassword;
    private String confirmPassword;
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
    @SerializedName("points")
    @Expose
    private Integer points;
    @SerializedName("country_list")
    @Expose
    private List<CountryList> countryList = null;
    // MultiVendor Property
    @SerializedName("profile_ids")
    @Expose
    private List<String> profileIds = null;
    @SerializedName("profile_names")
    @Expose
    private List<String> profileNames = null;
    @SerializedName("profile_types")
    @Expose
    private List<String> profileTypes = null;
    @SerializedName("multiple_profile_enable")
    @Expose
    private boolean multipleProfileEnable;
    private String shippingAddress;
    private String billingAddress;
    @SerializedName("error")
    @Expose
    private boolean error = false;
    @SerializedName("msg")
    @Expose
    private String msg = "";
    @SerializedName("gdpr")
    @Expose
    private GDPR gdpr;
    @SerializedName("select_gdpr_agreement")
    @Expose
    private boolean selectGdprAgreement = false;
    private String product_total;
    private boolean malingEnable = false;
    private boolean newProfile;
    private String emailError = null;
    private String passwordError = null;
    private String confPasswordError = null;
    // Country And State Required.
    private boolean showBStateField = false;
    private boolean showCStateField = false;

    public Profiles() {
    }

    public Profiles(Context context) {
        mContext = context;
    }

    // end Observable Data

    public String getProduct_total() {
        return product_total;
    }

    public void setProduct_total(String product_total) {
        this.product_total = product_total;
    }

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
        if (password == null)
            return "     ";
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

    public String getBFirstname() {
        return bFirstname;
    }

    public void setBFirstname(String bFirstname) {
        this.bFirstname = bFirstname;
    }

    public String getBLastname() {
        return bLastname;
    }

    public void setBLastname(String bLastname) {
        this.bLastname = bLastname;
    }

    public String getBAddress() {
        return bAddress;
    }

    public void setBAddress(String bAddress) {
        this.bAddress = bAddress;
    }

    public String getBAddress2() {
        return bAddress2;
    }

    public void setBAddress2(String bAddress2) {
        this.bAddress2 = bAddress2;
    }

    public String getBCity() {
        return bCity;
    }

    public void setBCity(String bCity) {
        this.bCity = bCity;
    }

    public String getBCounty() {
        return bCounty;
    }

    public void setBCounty(String bCounty) {
        this.bCounty = bCounty;
    }

    @Bindable
    public String getBState() {
        return bState;
    }

    public void setBState(String bState) {
        this.bState = bState;
        notifyPropertyChanged(BR.bState);
    }

    public String getBCountry() {
        return bCountry;
    }

    public void setBCountry(String bCountry) {
        this.bCountry = bCountry;
    }

    public String getBZipcode() {
        return bZipcode;
    }

    public void setBZipcode(String bZipcode) {
        this.bZipcode = bZipcode;
    }

    public String getBPhone() {
        return bPhone;
    }

    public void setBPhone(String bPhone) {
        this.bPhone = bPhone;
    }

    public String getSFirstname() {
        return sFirstname;
    }

    public void setSFirstname(String sFirstname) {
        this.sFirstname = sFirstname;
    }

    public String getSLastname() {
        return sLastname;
    }

    public void setSLastname(String sLastname) {
        this.sLastname = sLastname;
    }

    public String getSAddress() {
        return sAddress;
    }

    public void setSAddress(String sAddress) {
        this.sAddress = sAddress;
    }

    public String getSAddress2() {
        return sAddress2;
    }

    public void setSAddress2(String sAddress2) {
        this.sAddress2 = sAddress2;
    }

    public String getSCity() {
        return sCity;
    }

    public void setSCity(String sCity) {
        this.sCity = sCity;
    }

    public String getSCounty() {
        return sCounty;
    }

    public void setSCounty(String sCounty) {
        this.sCounty = sCounty;
    }

    @Bindable
    public String getSState() {
        return sState;
    }

    public void setSState(String sState) {
        this.sState = sState;
        notifyPropertyChanged(BR.sState);
    }

    public String getSCountry() {
        return sCountry;
    }

    public void setSCountry(String sCountry) {
        this.sCountry = sCountry;
    }

    public String getSZipcode() {
        return sZipcode;
    }

    public void setSZipcode(String sZipcode) {
        this.sZipcode = sZipcode;
    }

    public String getSPhone() {
        return sPhone;
    }

    public void setSPhone(String sPhone) {
        this.sPhone = sPhone;
    }

    public String getSAddressType() {
        return sAddressType;
    }

    public void setSAddressType(String sAddressType) {
        this.sAddressType = sAddressType;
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

    public Integer getPoints() {
        return points;
    }

    public void setPoints(Integer points) {
        this.points = points;
    }


    // multiprofile Getter & Setter
    public List<String> getProfileIds() {
        return profileIds;
    }

    public void setProfileIds(List<String> profileIds) {
        this.profileIds = profileIds;
    }

    public List<String> getProfileNames() {
        return profileNames;
    }

    public void setProfileNames(List<String> profileNames) {
        this.profileNames = profileNames;
    }

    public List<String> getProfileTypes() {
        return profileTypes;
    }

    public void setProfileTypes(List<String> profileTypes) {
        this.profileTypes = profileTypes;
    }

    public boolean getMultipleProfileEnable() {
        return multipleProfileEnable;
    }

    public void setMultipleProfileEnable(boolean multipleProfileEnable) {
        this.multipleProfileEnable = multipleProfileEnable;
    }

    //Oservable Getter & Setter

    @Bindable
    public boolean isShippingAddressVisible() {
        return shippingAddressVisible;
    }

    public void setShippingAddressVisible(boolean shippingAddressVisible) {
        this.shippingAddressVisible = shippingAddressVisible;
        notifyPropertyChanged(BR.shippingAddressVisible);
    }

    @Bindable
    public boolean isBillingAddressValidation() {
        return billingAddressValidation;
    }

    public void setBillingAddressValidation(boolean billingAddressValidation) {
        this.billingAddressValidation = billingAddressValidation;
        notifyPropertyChanged(BR.billingAddressValidation);
    }

    @Bindable
    public boolean isShippingAddressValidation() {
        return shippingAddressValidation;
    }

    public void setShippingAddressValidation(boolean shippingAddressValidation) {
        this.shippingAddressValidation = shippingAddressValidation;
        notifyPropertyChanged(BR.shippingAddressValidation);
    }

    @Bindable
    public boolean isBillingShowError() {
        return billingShowError;
    }

    public void setBillingShowError(boolean billingShowError) {
        this.billingShowError = billingShowError;
        notifyPropertyChanged(BR.billingShowError);
    }

    @Bindable
    public boolean isShowEditAddress() {
        return showEditAddress;
    }

    public void setShowEditAddress(boolean editAddress) {
        this.showEditAddress = editAddress;
        notifyPropertyChanged(BR.showEditAddress);
    }

//    public boolean isFormValidated() {
//        if (getEmailError() != null || getPasswordError() != null || getConfPasswordError() != null) {
//            Log.d("Test", "isFormValidated: " + getEmailError());
//            Log.d("Test", "isFormValidated: " + getPasswordError());
//            Log.d("Test", "isFormValidated: " + getConfirmPassword());
//            return false;
//        }
//
//        if (bFirstname.isEmpty()) {
//            return false;
//        }else if (bLastname.isEmpty()) {
//            return false;
//        }else if (bPhone.isEmpty()) {
//            return false;
//        } else if (bAddress.isEmpty()) {
//            return false;
//        } else if (bCity.isEmpty()) {
//        } else if (bZipcode.isEmpty()) {
//            return false;
//        }else if(bCountry == null || bCountry.isEmpty()){
//            return  false;
//        }else if(bState == null || bState.isEmpty()){
//            return false;
//        }
//        if(!shippingAddressVisible) {
//
//            if (sFirstname.isEmpty()) {
////            fragmentBillingShippingBinding.billingAddressForm.addBookfirstnamelayout.requestFocus();
//                return false;
//            } else if (sLastname.isEmpty()) {
//                return false;
//            } else if (sPhone.isEmpty()) {
//                return false;
//            } else if (sAddress.isEmpty()) {
//                return false;
//            } else if (sCity.isEmpty()) {
//            } else if (sZipcode.isEmpty()) {
//                return false;
//            }else if(sCountry == null || sCountry.isEmpty()){
//                return  false;
//            }else if(sState == null || sState.isEmpty()){
//                return false;
//            }
//        }
//
//        return true;
//    }

    public boolean isMalingEnable() {
        return malingEnable;
    }

    public void setMalingEnable(boolean malingEnable) {
        this.malingEnable = malingEnable;
    }

    @Bindable
    public boolean isShowBStateField() {
        return showBStateField;
    }

    public void setShowBStateField(boolean showBStateField) {
        this.showBStateField = showBStateField;
        notifyPropertyChanged(BR.showBStateField);
    }

    @Bindable
    public boolean isShowCStateField() {
        return showCStateField;
    }

    public void setShowCStateField(boolean showCStateField) {
        this.showCStateField = showCStateField;
        notifyPropertyChanged(BR.showCStateField);
    }

    public List<CountryList> getCountryList() {
        return countryList;
    }

    public void setCountryList(List<CountryList> countryList) {
        this.countryList = countryList;
    }

    public String getBillingAddress() {
        if (getFirstname() == null || getFirstname().equalsIgnoreCase("") || getBAddress() == null || getBAddress().equalsIgnoreCase("")) {
            return "No Address Found";
        }
        billingAddress = String.format("%s  %s\nPhone No. - %s \nAddress - %s\n%s, %s, %s, ( %s ) ."
                , getBFirstname(), getBLastname(), getBPhone(), getBAddress(), getBCity(), getBStateDescr(), getBCountryDescr(), getBZipcode());
        return billingAddress;
    }

    public void setBillingAddress(String billingAddress) {
        this.billingAddress = billingAddress;
    }

    public String getShippingAddress() {
        if (getFirstname() == null || getFirstname().equalsIgnoreCase("") || getSAddress() == null || getSAddress().isEmpty())
            return "No Address Found";
        shippingAddress = String.format("%s  %s\nPhone No. - %s \nAddress - %s\n%s, %s, %s, ( %s ) ."
                , getSFirstname(), getSLastname(), getSPhone(), getSAddress(), getSCity(), getSStateDescr(), getSCountryDescr(), getSZipcode());
        return shippingAddress;
    }

    public void setShippingAddress(String shippingAddress) {
        this.shippingAddress = shippingAddress;
    }

    public void setShippingAddressAsBilling(Profiles profileData) {
        setSFirstname(profileData.getBFirstname());
        setSLastname(profileData.getBLastname());
        setSCity(profileData.getBCity());
        setSPhone(profileData.getBPhone());
        setSAddress(profileData.getBAddress());
        setSState(profileData.getBState());
        setSCountry(profileData.getBCountry());
        setSZipcode(profileData.getBZipcode());
    }

    @Bindable
    public boolean isNewProfile() {
        return newProfile;
    }

    public void setNewProfile(boolean newProfile) {
        this.newProfile = newProfile;
        notifyPropertyChanged(BR.newProfile);
    }

    public void setProfileData(Profiles profileData) {
        setProfileId(profileData.getProfileId());
        setEmail(profileData.getEmail());
//        setPassword(profileData.getPassword());
        setUserId(profileData.getUserId());
        setProfileName(profileData.getProfileName());

        setBFirstname(profileData.getBFirstname());
        setBLastname(profileData.getBLastname());
        setBCity(profileData.getBCity());
        setBPhone(profileData.getBPhone());
        setBAddress(profileData.getBAddress());
        setBState(profileData.getBState());
        setBStateDescr(profileData.getBStateDescr());
        if (profileData.getBCountry() != null && !profileData.getBCountry().isEmpty()) {
            setBCountry(profileData.getBCountry());
        } else {
            setBCountry(getCountryList().get(0).getCountryCode());
            if (getCountryList().get(0).getStateList() != null && getCountryList().get(0).getStateList().size() != 0)
                setBState(getCountryList().get(0).getStateList().get(0).getStateCode());
        }
        setBZipcode(profileData.getBZipcode());

        setSFirstname(profileData.getSFirstname());
        setSLastname(profileData.getSLastname());
        setSCity(profileData.getSCity());
        setSPhone(profileData.getSPhone());
        setSAddress(profileData.getSAddress());
        setSState(profileData.getSState());
        setSStateDescr(profileData.getSStateDescr());
        if (profileData.getSCountry() != null && !profileData.getSCountry().isEmpty()) {
            setSCountry(profileData.getSCountry());
        } else {
            setSCountry(getCountryList().get(0).getCountryCode());
            if (getCountryList().get(0).getStateList() != null && getCountryList().get(0).getStateList().size() != 0)
                setSState(getCountryList().get(0).getStateList().get(0).getStateCode());
        }
        setSZipcode(profileData.getSZipcode());
        setShippingAddressVisible(true);
    }

    public void setShippingAddData(CreateProfileRequest profileData) {
        setSFirstname(profileData.getbFirstName());
        setSLastname(profileData.getbLastName());
        setSCity(profileData.getbCity());
        setSPhone(profileData.getbPhone());
        setSAddress(profileData.getBAddress());
        setSState(profileData.getbState());
        setSStateDescr(profileData.getbState());
        setSCountry(profileData.getBCountry());
        setSZipcode(profileData.getbZipCode());
    }

    public String getConfirmPassword() {
        if (confirmPassword == null)
            return "     ";

        return confirmPassword;
    }

    public void setConfirmPassword(String confirmPassword) {
        this.confirmPassword = confirmPassword;
    }

    public boolean isError() {
        return error;
    }

    public void setError(boolean error) {
        this.error = error;
    }

    public String getMsg() {
        return msg;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }


    @Bindable
    public String getEmailError() {
        if (!billingShowError)
            return null;
        if (getEmail() == null || getEmail().isEmpty()) {
//            myProfileBinding.accinfoemailValueai.requestFocus();
            setEmailError(mContext.getString(R.string.email) + " " + mContext.getString(R.string.is_require_text));
        } else if (!EMAIL_PATTERN.matcher(email).matches()) {
//            myProfileBinding.accinfoemailValueai.requestFocus();
            setEmailError(mContext.getString(R.string.enter_valid_email));
        } else
            emailError = null;
        return emailError;
    }

    public void setEmailError(String emailError) {
        this.emailError = emailError;
        notifyPropertyChanged(BR.emailError);
    }

    @Bindable
    public String getPasswordError() {
        if (!billingShowError)
            return null;
        if (getPassword().length() < 4) {
//            myProfileBinding.accinfonewpasswordValueai.requestFocus();
            setPasswordError(mContext.getString(R.string.password_error));
        } else
            setPasswordError(null);
        return passwordError;
    }

    public void setPasswordError(String passwordError) {
        this.passwordError = passwordError;
        notifyPropertyChanged(BR.passwordError);
        notifyPropertyChanged(BR.confPasswordError);
    }

    @Bindable
    public String getConfPasswordError() {
        if (!billingShowError)
            return null;
        if (!getPassword().equalsIgnoreCase(getConfirmPassword())) {
//            myProfileBinding.accinfonewconfirmpasswordValueai.requestFocus();
            setConfPasswordError("Password must be match");
        } else
            setConfPasswordError(null);
        return confPasswordError;
    }

    public void setConfPasswordError(String confPasswordError) {
        this.confPasswordError = confPasswordError;
        notifyPropertyChanged(BR.confPasswordError);
    }

    public GDPR getGdpr() {
        return gdpr;
    }

    public void setGdpr(GDPR gdpr) {
        this.gdpr = gdpr;
    }

    public boolean isSelectGdprAgreement() {
        return selectGdprAgreement;
    }

    public void setSelectGdprAgreement(boolean selectGdprAgreement) {
        this.selectGdprAgreement = selectGdprAgreement;
    }

    public String getOldPassword() {
        return oldPassword;
    }

    public void setOldPassword(String oldPassword) {
        this.oldPassword = oldPassword;
    }
}
