package com.gp.customer.model.requestmodel;


import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

import java.io.Serializable;


public class BillingShippingRequestModel implements Serializable {
    @SerializedName("company_id")
    @Expose
    private String companyId = "";
    @SerializedName("user_type")
    @Expose
    private String userType = "";
    @SerializedName("view")
    @Expose
    private String view = "";
    @SerializedName("gc")
    @Expose
    private String gc = "";
    @SerializedName("profile_id")
    @Expose
    private String profileId = "";
    @SerializedName("update_user_data")
    @Expose
    private String updateUserData = "";
    @SerializedName("guest_checkout")
    @Expose
    private String guestCheckout = "";
    @SerializedName("ship_to_another")
    @Expose
    private int shipToAnother = 0;
    @SerializedName("user_data")
    @Expose
    private UserData userData;

    @SerializedName("lang_code")
    @Expose
    private String languageCode;
    @SerializedName("currency_code")
    @Expose
    private String currencyCode;

    // Wallet info Variable
    @SerializedName("wallet_cart_id")
    @Expose
    private String walletCartId;
    @SerializedName("recharge_amount")
    @Expose
    private String rechargeAmount;
    @SerializedName("wallet_system")
    @Expose
    private int walletCartSystem;
    @SerializedName("display_subtotal")
    @Expose
    private float walletCartSubTotal;
    @SerializedName("total_cash")
    @Expose
    private String walletCartTotal;
    @SerializedName("format_display_subtotal")
    @Expose
    private String walletCartFormatSubTotal;
    @SerializedName("select_gdpr_agreement")
    @Expose
    private String selectGdprAgreement;

    /*

        protected BillingShippingRequestModel(Parcel in) {
           companyId=in.readString();
           userType=in.readString();
           view=in.readString();
           gc=in.readString();
           profileId=in.readString();
           updateUserData=in.readString();
           guestCheckout=in.readString();
           shipToAnother=in.readInt();
           languageCode=in.readString();
           currencyCode=in.readString();
           walletCartId=in.readString();
           rechargeAmount=in.readString();
           walletCartSystem=in.readInt();
           walletCartSubTotal=in.readFloat();
           walletCartTotal=in.readString();
           walletCartFormatSubTotal=in.readString();
           selectGdprAgreement=in.readString();
        }

        public static final Creator<BillingShippingRequestModel> CREATOR = new Creator<BillingShippingRequestModel>() {
            @Override
            public BillingShippingRequestModel createFromParcel(Parcel in) {
                return new BillingShippingRequestModel(in);
            }

            @Override
            public BillingShippingRequestModel[] newArray(int size) {
                return new BillingShippingRequestModel[size];
            }
        };

        @Override
        public int describeContents() {
            return 0;
        }

        @Override
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeString(companyId);
            parcel.writeString(userType);
            parcel.writeString(view);
            parcel.writeString(gc);
            parcel.writeString(profileId);
            parcel.writeString(updateUserData);
            parcel.writeString(guestCheckout);
            parcel.writeInt(shipToAnother);
            parcel.writeString(languageCode);
            parcel.writeString(currencyCode);
            parcel.writeString(walletCartId);
            parcel.writeString(rechargeAmount);
            parcel.writeInt(walletCartSystem);
            parcel.writeFloat(walletCartSubTotal);
            parcel.writeString(walletCartTotal);
            parcel.writeString(walletCartFormatSubTotal);
            parcel.writeString(selectGdprAgreement);
        }*/
    public String getCompanyId() {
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

    public String getView() {
        return view;
    }

    public void setView(String view) {
        this.view = view;
    }

    public String getGc() {
        return gc;
    }

    public void setGc(String gc) {
        this.gc = gc;
    }

    public String getProfileId() {
        return profileId;
    }

    public void setProfileId(String profileId) {
        this.profileId = profileId;
    }

    public String getUpdateUserData() {
        return updateUserData;
    }

    public void setUpdateUserData(String updateUserData) {
        this.updateUserData = updateUserData;
    }

    public String getGuestCheckout() {
        return guestCheckout;
    }

    public void setGuestCheckout(String guestCheckout) {
        this.guestCheckout = guestCheckout;
    }

    public int getShipToAnother() {
        return shipToAnother;
    }

    public void setShipToAnother(int shipToAnother) {
        this.shipToAnother = shipToAnother;
    }

    public UserData getUserData() {
        return userData;
    }

    public void setUserData(UserData userData) {
        this.userData = userData;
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

    public String getWalletCartId() {
        return walletCartId;
    }

    public void setWalletCartId(String walletCartId) {
        this.walletCartId = walletCartId;
    }

    public String getRechargeAmount() {
        return rechargeAmount;
    }

    public void setRechargeAmount(String rechargeAmount) {
        this.rechargeAmount = rechargeAmount;
    }

    public int getWalletCartSystem() {
        return walletCartSystem;
    }

    public void setWalletCartSystem(int walletCartSystem) {
        this.walletCartSystem = walletCartSystem;
    }

    public float getWalletCartSubTotal() {
        return walletCartSubTotal;
    }

    public void setWalletCartSubTotal(float walletCartSubTotal) {
        this.walletCartSubTotal = walletCartSubTotal;
    }

    public String getWalletCartTotal() {
        return walletCartTotal;
    }

    public void setWalletCartTotal(String walletCartTotal) {
        this.walletCartTotal = walletCartTotal;
    }

    public String getWalletCartFormatSubTotal() {
        return walletCartFormatSubTotal;
    }

    public void setWalletCartFormatSubTotal(String walletCartFormatSubTotal) {
        this.walletCartFormatSubTotal = walletCartFormatSubTotal;
    }

    public String getSelectGdprAgreement() {
        return selectGdprAgreement;
    }

    public void setSelectGdprAgreement(String selectGdprAgreement) {
        this.selectGdprAgreement = selectGdprAgreement;
    }
}
