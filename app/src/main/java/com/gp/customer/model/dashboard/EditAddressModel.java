package com.gp.customer.model.dashboard;

import androidx.databinding.BaseObservable;
import androidx.databinding.Bindable;

import android.os.Parcel;
import android.os.Parcelable;

import com.gp.customer.BR;


public class EditAddressModel extends BaseObservable implements Parcelable {
    public static final Creator<EditAddressModel> CREATOR = new Creator<EditAddressModel>() {
        @Override
        public EditAddressModel createFromParcel(Parcel in) {
            return new EditAddressModel(in);
        }

        @Override
        public EditAddressModel[] newArray(int size) {
            return new EditAddressModel[size];
        }
    };
    private String shippingAddress;
    private String billingAddress;

    public EditAddressModel() {
    }

    public EditAddressModel(Parcel in) {
        shippingAddress = in.readString();
        billingAddress = in.readString();
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(shippingAddress);
        dest.writeString(billingAddress);
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Bindable
    public String getShippingAddress() {
        return shippingAddress;
    }

    public void setShippingAddress(String shippingAddress) {
        this.shippingAddress = shippingAddress;
        notifyPropertyChanged(BR.shippingAddress);
    }

    @Bindable
    public String getBillingAddress() {
        return billingAddress;
    }

    public void setBillingAddress(String billingAddress) {
        this.billingAddress = billingAddress;
        notifyPropertyChanged(BR.billingAddress);
    }
}
