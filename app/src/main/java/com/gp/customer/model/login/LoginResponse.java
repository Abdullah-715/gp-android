
package com.gp.customer.model.login;

import android.text.Html;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
//import com.bressentials.smartapp.model.wallet.WalletData;

public class LoginResponse {
    //    {"error":"1","message":"The username or password you have entered is invalid. please try again."}
    @SerializedName("company_id")
    @Expose
    private String companyId = "";
    @SerializedName("user_id")
    @Expose
    private String userId;
    @SerializedName("user_type")
    @Expose
    private String userType;
    @SerializedName("is_vendor")
    @Expose
    private boolean isVendor;
    @SerializedName("firstname")
    @Expose
    private String firstname = "";
    @SerializedName("lastname")
    @Expose
    private String lastname = "";
    @SerializedName("email")
    @Expose
    private String email = "";
    @SerializedName("product_total")
    @Expose
    private String productTotal = "";


    @SerializedName("msg")
    @Expose
    private String message = "";
    @SerializedName("error")
    @Expose
    private boolean error = false;

    public String getUserId() {
        if (userId == null)
            return "";
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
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

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getProductTotal() {
        if (productTotal == null || productTotal.isEmpty())
            return "0";
        return productTotal;
    }

    public void setProductTotal(String productTotal) {
        this.productTotal = productTotal;
    }


    public String getMessage() {
        return Html.fromHtml(message).toString();
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public boolean getError() {
        return error;
    }

    public void setError(boolean error) {
        this.error = error;
    }

    public String getCompanyId() {
        if (companyId == null)
            return "";
        return companyId;
    }

    public void setCompanyId(String companyId) {
        this.companyId = companyId;
    }

    public String getUserType() {
        return userType;
    }

    public void setUserType(String userType) {
        this.userType = userType;
    }

    public boolean isVendor() {
        return isVendor;
    }

    public void setVendor(boolean vendor) {
        isVendor = vendor;
    }
}
