package com.gp.customer.model.checkout;

import androidx.databinding.BaseObservable;
import androidx.databinding.Bindable;

import com.gp.customer.BR;


public class BillingShippingBinder extends BaseObservable {
    public boolean shippingAddressVisible = true;
    public boolean billingAddressValidation = true;
    public boolean shippingAddressValidation = false;
    public boolean billingShowError = false;
    public boolean showEditAddress = false;
    public boolean showEditAddresChecker = false;
    private boolean isGuestCheckout = false;

    // use for MV
    private boolean isnewProfile = false;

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

    public boolean isGuestCheckout() {
        return isGuestCheckout;
    }

    public void setGuestCheckout(boolean guestCheckout) {
        isGuestCheckout = guestCheckout;
    }

    public boolean isnewProfile() {
        return isnewProfile;
    }

    public void setIsnewProfile(boolean isnewProfile) {
        this.isnewProfile = isnewProfile;
    }
}
