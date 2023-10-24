package com.gp.customer.model.requestmodel;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;


public class RegisterAccountRequest {
    @SerializedName("email")
    @Expose
    private String email;
    @SerializedName("g_id")
    @Expose
    private String guestId;
    @SerializedName("password1")
    @Expose
    private String password;
    @SerializedName("password2")
    @Expose
    private String confirmPassword;
    @SerializedName("firstname")
    @Expose
    private String firstname;
    @SerializedName("lastname")
    @Expose
    private String lastname;
    @SerializedName("phone")
    @Expose
    private String phone;
    @SerializedName("s_address")
    @Expose
    private String s_address;
    @SerializedName("s_city")
    @Expose
    private String s_city;
    @SerializedName("s_zipcode")
    @Expose
    private String s_zipcode;
    @SerializedName("s_country")
    @Expose
    private String s_country;
    @SerializedName("b_address")
    @Expose
    private String b_address;
    @SerializedName("b_city")
    @Expose
    private String b_city;
    @SerializedName("b_zipcode")
    @Expose
    private String b_zipcode;
    @SerializedName("b_country")
    @Expose
    private String b_country;
    @SerializedName("ship_to_another")
    @Expose
    private String ship_to_another;
    @SerializedName("lang_code")
    @Expose
    private String languageCode;
    @SerializedName("currency_code")
    @Expose
    private String currencyCode;
    @SerializedName("user_type")
    @Expose
    private String customerType;
    @SerializedName("company_id")
    @Expose
    private String companyId;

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

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getS_address() {
        return s_address;
    }

    public void setS_address(String s_address) {
        this.s_address = s_address;
    }

    public String getS_city() {
        return s_city;
    }

    public void setS_city(String s_city) {
        this.s_city = s_city;
    }

    public String getS_zipcode() {
        return s_zipcode;
    }

    public void setS_zipcode(String s_zipcode) {
        this.s_zipcode = s_zipcode;
    }

    public String getS_country() {
        return s_country;
    }

    public void setS_country(String s_country) {
        this.s_country = s_country;
    }

    public String getB_address() {
        return b_address;
    }

    public void setB_address(String b_address) {
        this.b_address = b_address;
    }

    public String getB_city() {
        return b_city;
    }

    public void setB_city(String b_city) {
        this.b_city = b_city;
    }

    public String getB_zipcode() {
        return b_zipcode;
    }

    public void setB_zipcode(String b_zipcode) {
        this.b_zipcode = b_zipcode;
    }

    public String getB_country() {
        return b_country;
    }

    public void setB_country(String b_country) {
        this.b_country = b_country;
    }

    public String getShip_to_another() {
        return ship_to_another;
    }

    public void setShip_to_another(String ship_to_another) {
        this.ship_to_another = ship_to_another;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getGuestId() {
        return guestId;
    }

    public void setGuestId(String guestId) {
        this.guestId = guestId;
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

    public String getCustomerType() {
        return customerType;
    }

    public void setCustomerType(String customerType) {
        this.customerType = customerType;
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

    public String getCurrencyCode() {
        return currencyCode;
    }

    public void setCurrencyCode(String currencyCode) {
        this.currencyCode = currencyCode;
    }
}
