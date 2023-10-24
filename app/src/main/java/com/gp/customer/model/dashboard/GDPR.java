package com.gp.customer.model.dashboard;

import android.os.Parcel;
import android.os.Parcelable;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public class GDPR implements Parcelable {
    public static final Creator<GDPR> CREATOR = new Creator<GDPR>() {
        @Override
        public GDPR createFromParcel(Parcel in) {
            return new GDPR(in);
        }

        @Override
        public GDPR[] newArray(int size) {
            return new GDPR[size];
        }
    };
    @SerializedName("short_agreement")
    @Expose
    private String shortAgreement;
    @SerializedName("full_agreement")
    @Expose
    private String fullAgreement;

    protected GDPR(Parcel in) {
        shortAgreement = in.readString();
        fullAgreement = in.readString();
    }

    public String getShortAgreement() {
        return shortAgreement;
    }

    public void setShortAgreement(String shortAgreement) {
        this.shortAgreement = shortAgreement;
    }

    public String getFullAgreement() {
        if (fullAgreement == null)
            return "";
        return fullAgreement;
    }

    public void setFullAgreement(String fullAgreement) {
        this.fullAgreement = fullAgreement;
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(shortAgreement);
        parcel.writeString(fullAgreement);
    }
}
