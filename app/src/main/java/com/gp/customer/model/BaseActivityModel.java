package com.gp.customer.model;

import androidx.databinding.BaseObservable;
import androidx.databinding.Bindable;

import com.gp.customer.BR;


public class BaseActivityModel extends BaseObservable {
    private String notificationCount = "";
    private boolean isLogin;
    private String customerName;
    private String customerProfileImage;
    private String customerEmail;
    private boolean walletEnable = false;
    private String walletFomatedAmount = "";

    @Bindable
    public String getNotificationCount() {
        return notificationCount;
    }

    public void setNotificationCount(String notificationCount) {
        if (!notificationCount.equalsIgnoreCase(this.notificationCount)) {
            this.notificationCount = notificationCount;
            notifyPropertyChanged(BR.notificationCount);
        }
    }

    @Bindable
    public boolean getIsLogin() {
        return isLogin;
    }

    public void setLogin(boolean login) {
        this.isLogin = login;
        notifyPropertyChanged(BR.isLogin);
    }

    @Bindable
    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
        notifyPropertyChanged(BR.customerName);
    }

    @Bindable
    public String getCustomerProfileImage() {
        return customerProfileImage;
    }

    public void setCustomerProfileImage(String customerProfileImage) {
        this.customerProfileImage = customerProfileImage;
        notifyPropertyChanged(BR.customerProfileImage);
    }

    @Bindable
    public String getCustomerEmail() {
        return customerEmail;
    }

    public void setCustomerEmail(String customerEmail) {
        this.customerEmail = customerEmail;
        notifyPropertyChanged(BR.customerEmail);
    }

    @Bindable
    public boolean isWalletEnable() {
        return walletEnable;
    }

    public void setWalletEnable(boolean walletEnable) {
        this.walletEnable = walletEnable;
        notifyPropertyChanged(BR.walletEnable);
    }

    @Bindable
    public String getWalletFomatedAmount() {
        return walletFomatedAmount;
    }

    public void setWalletFomatedAmount(String walletFomatedAmount) {
        this.walletFomatedAmount = walletFomatedAmount;
        notifyPropertyChanged(BR.walletFomatedAmount);
    }
}
