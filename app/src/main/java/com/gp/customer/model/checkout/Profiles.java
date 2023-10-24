package com.gp.customer.model.checkout;

import android.content.Context;

import androidx.databinding.BaseObservable;
import androidx.databinding.Bindable;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.gp.customer.BR;
import com.gp.customer.R;
import com.gp.customer.model.dashboard.GDPR;

import java.util.List;
import java.util.regex.Pattern;

public class Profiles extends BaseObservable implements Cloneable {
    public static final Pattern EMAIL_PATTERN = Pattern.compile("^[_A-Za-z0-9-\\+]+(\\.[_A-Za-z0-9-]+)*@" + "[A-Za-z0-9-]+(\\.[A-Za-z0-9]+)*(\\.[A-Za-z]{2,})$");
    private Context mContext;
    @SerializedName("profile_id")
    @Expose
    private String profileId = "";
    @SerializedName("user_id")
    @Expose
    private String userId = "";
    @SerializedName("profile_type")
    @Expose
    private String profileType = "";
    @SerializedName("b_firstname")
    @Expose
    private String bFirstname = "";
    @SerializedName("b_lastname")
    @Expose
    private String bLastname = "";
    @SerializedName("b_address")
    @Expose
    private String bAddress = "";
    @SerializedName("b_address_2")
    @Expose
    private String bAddress2 = "";
    @SerializedName("b_city")
    @Expose
    private String bCity = "";
    @SerializedName("b_county")
    @Expose
    private String bCounty = "";
    @SerializedName("b_state")
    @Expose
    private String bState = "";
    @SerializedName("b_country")
    @Expose
    private String bCountry = "";
    @SerializedName("b_zipcode")
    @Expose
    private String bZipcode = "";
    @SerializedName("b_phone")
    @Expose
    private String bPhone = "";
    @SerializedName("b_country_descr")
    @Expose
    private String bCountryDescr = "";
    @SerializedName("b_state_descr")
    @Expose
    private String bStateDescr = "";
    @SerializedName("s_firstname")
    @Expose
    private String sFirstname = "";
    @SerializedName("s_lastname")
    @Expose
    private String sLastname = "";
    @SerializedName("s_address")
    @Expose
    private String sAddress = "";
    @SerializedName("s_address_2")
    @Expose
    private String sAddress2 = "";
    @SerializedName("s_city")
    @Expose
    private String sCity = "";
    @SerializedName("s_county")
    @Expose
    private String sCounty = "";
    @SerializedName("s_state")
    @Expose
    private String sState = "";
    @SerializedName("s_country")
    @Expose
    private String sCountry = "";
    @SerializedName("s_zipcode")
    @Expose
    private String sZipcode = "";
    @SerializedName("s_country_descr")
    @Expose
    private String sCountryDescr = "";
    @SerializedName("s_state_descr")
    @Expose
    private String sStateDescr = "";
    @SerializedName("s_phone")
    @Expose
    private String sPhone = "";
    @SerializedName("s_address_type")
    @Expose
    private String sAddressType = "";
    @SerializedName("profile_name")
    @Expose
    private String profileName = "";
    @SerializedName("message")
    @Expose
    private String message;
    @SerializedName("country_list")
    @Expose
    private List<CountryList> countryList = null;
    // Multiprofile data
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
    private boolean mutipleProfileEnable;

    @SerializedName("gdpr")
    @Expose
    private GDPR gdpr;

    @SerializedName("select_gdpr_agreement")
    @Expose
    private boolean selectGdprAgreement = false;
    // Guest Require Field
    @SerializedName("extra")
    @Expose
    private Extra extra = null;
    private String bEmail = "";
    private String sEmail = "";
    private boolean errorShow = false;
    private String sEmailError = "";
    private String bEmailError = "";
    // Country And State Required.
    private boolean showBStateField = false;
    private boolean showCStateField = false;

    private String billingAddress;
    private String shippingAddress;

    public Profiles() {
    }

    public Profiles(Context context) {
        mContext = context;
    }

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

    /////////////////////////////////////////////// Form Validation/////////////////////////////////////////////////////

    public boolean isFormValidated(boolean shippingAddressVisible, boolean guestCheckout) {
        /*in case of new billing address*/
        if (guestCheckout && getBEmailError() != null && !getBEmailError().isEmpty())
            return false;

        if (bFirstname == null || bFirstname.isEmpty()) {
//            addressBinding.billingAddressForm.addBookfirstnameValue.requestFocus(View.FOCUS_UP);
//            addressBinding.billingAddressForm.addBookfirstnameValue.requestFocus();
            return false;
        } else if (bLastname == null || bLastname.isEmpty()) {
            return false;
//        } else if (bPhone == null || bPhone.isEmpty()) {
//            return false;
        } else if (bAddress == null || bAddress.isEmpty()) {
            return false;
        } else if (bZipcode == null || bZipcode.isEmpty()) {
            return false;
        } else if (bCountry == null || bCountry.isEmpty()) {
            return false;
        } else if (bState == null || bState.isEmpty()) {
            return false;
        }
        if (!shippingAddressVisible) {
            if (guestCheckout && getSEmailError() != null && !getSEmailError().isEmpty())
                return false;

            if (sFirstname == null || sFirstname.isEmpty()) {
                return false;
            } else if (sLastname == null || sLastname.isEmpty()) {
                return false;
//            } else if (sPhone == null || sPhone.isEmpty()) {
//                return false;
            } else if (sAddress == null || sAddress.isEmpty()) {
                return false;
            } else if (sZipcode == null || sZipcode.isEmpty()) {
                return false;
            } else if (sCountry == null || sCountry.isEmpty()) {
                return false;
            } else return sState != null && !sState.isEmpty();

        }
        return true;
    }

    //  Guest Checkout Getter & Setter
    @Bindable
    public String getBEmail() {
        return bEmail;
    }

    public void setBEmail(String bEmail) {
        this.bEmail = bEmail;
        notifyPropertyChanged(BR.bEmailError);
    }

    @Bindable
    public String getSEmail() {
        return sEmail;
    }

    public void setSEmail(String sEmail) {
        this.sEmail = sEmail;
        notifyPropertyChanged(BR.sEmailError);
    }

    @Bindable
    public boolean isErrorShow() {
        return errorShow;
    }

    public void setErrorShow(boolean errorShow) {
        this.errorShow = errorShow;
        notifyPropertyChanged(BR.errorShow);
        notifyPropertyChanged(BR.sEmailError);
        notifyPropertyChanged(BR.bEmailError);
    }

    @Bindable
    public String getSEmailError() {
        if (!errorShow)
            return null;
        if (sEmail == null || sEmail.isEmpty())
            sEmailError = mContext.getString(R.string.email) + " " + mContext.getString(R.string.is_require_text);
        else if (!EMAIL_PATTERN.matcher(sEmail).matches())
            sEmailError = mContext.getString(R.string.enter_valid_email);
        else
            sEmailError = null;
        return sEmailError;
    }

    public void setSEmailError(String sEmailError) {
        this.sEmailError = sEmailError;

    }

    @Bindable
    public String getBEmailError() {
        if (!errorShow)
            return null;
        if (bEmail == null || bEmail.isEmpty())
            bEmailError = mContext.getString(R.string.email) + " " + mContext.getString(R.string.is_require_text);
        else if (!EMAIL_PATTERN.matcher(bEmail).matches())
            bEmailError = mContext.getString(R.string.enter_valid_email);
        else
            bEmailError = null;
        return bEmailError;
    }

    public void setBEmailError(String bEmailError) {
        this.bEmailError = bEmailError;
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

    public void setContext(Context mContext) {
        this.mContext = mContext;
    }

    public String getBCountryDescr() {
        return bCountryDescr;
    }

    public void setBCountryDescr(String bCountryDescr) {
        this.bCountryDescr = bCountryDescr;
    }

    public String getBStateDescr() {
        return bStateDescr;
    }

    public void setBStateDescr(String bStateDescr) {
        this.bStateDescr = bStateDescr;
    }

    public String getSCountryDescr() {
        return sCountryDescr;
    }

    public void setSCountryDescr(String sCountryDescr) {
        this.sCountryDescr = sCountryDescr;
    }

    public String getSStateDescr() {
        return sStateDescr;
    }

    public void setSStateDescr(String sStateDescr) {
        this.sStateDescr = sStateDescr;
    }

    public String getBillingAddress() {
        if (getBFirstname().equalsIgnoreCase("") || getBAddress().equalsIgnoreCase("")) {
            return "No Address Found";
        }
        billingAddress = String.format("%s  %s\nPhone No. - %s \nAddress - %s\n%s, %s, %s, ( %s ) ."
                , getBFirstname(), getBLastname(), getBPhone(), getBAddress(), getBCity(), getBStateDescr(), getBCountryDescr(), getBZipcode());
        return billingAddress;
    }

    public String getShippingAddress() {
        if (getSFirstname().equalsIgnoreCase("") || getSAddress().equalsIgnoreCase("")) {
            return getBillingAddress();
        }
        shippingAddress = String.format("%s  %s\nPhone No. - %s \nAddress - %s\n%s, %s, %s, ( %s ) ."
                , getSFirstname(), getSLastname(), getSPhone(), getSAddress(), getSCity(), getSStateDescr(), getSCountryDescr(), getSZipcode());
        return shippingAddress;
    }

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

    public boolean isMutipleProfileEnable() {
        return mutipleProfileEnable;
    }

    public void setMutipleProfileEnable(boolean mutipleProfileEnable) {
        this.mutipleProfileEnable = mutipleProfileEnable;
    }

    // use for update profile
    public void setProfileData(Profiles profileData) {
        setProfileId(profileData.getProfileId());
        setBEmail(profileData.getBEmail());
        setUserId(profileData.getUserId());
        setProfileName(profileData.getProfileName());
        setProfileType(profileData.getProfileType());

        setBFirstname(profileData.getBFirstname());
        setBLastname(profileData.getBLastname());
        setBCity(profileData.getBCity());
        setBPhone(profileData.getBPhone());
        setBAddress(profileData.getBAddress());
        setBState(profileData.getBState());
        setBZipcode(profileData.getBZipcode());
        setBStateDescr(profileData.getBStateDescr());
        setBCountryDescr(profileData.getBCountryDescr());
        if (profileData.getBCountry() != null && !profileData.getBCountry().isEmpty()) {
            setBCountry(profileData.getBCountry());
        } else {
            setBCountry(getCountryList().get(0).getCountryCode());
            if (getCountryList().get(0).getStateList() != null && getCountryList().get(0).getStateList().size() != 0)
                setBState(getCountryList().get(0).getStateList().get(0).getStateCode());
        }

        setSFirstname(profileData.getSFirstname());
        setSLastname(profileData.getSLastname());
        setSCity(profileData.getSCity());
        setSPhone(profileData.getSPhone());
        setSAddress(profileData.getSAddress());
        setSState(profileData.getSState());
        setSZipcode(profileData.getSZipcode());
        if (profileData.getSCountry() != null && !profileData.getSCountry().isEmpty()) {
            setSCountry(profileData.getSCountry());
        } else {
            setSCountry(getCountryList().get(0).getCountryCode());
            if (getCountryList().get(0).getStateList() != null && getCountryList().get(0).getStateList().size() != 0)
                setSState(getCountryList().get(0).getStateList().get(0).getStateCode());
        }

        setSCountryDescr(profileData.getSCountryDescr());
        setSStateDescr(profileData.getSStateDescr());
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

    public Extra getExtra() {
        return extra;
    }

    public void setExtra(Extra extra) {
        this.extra = extra;
    }
}
