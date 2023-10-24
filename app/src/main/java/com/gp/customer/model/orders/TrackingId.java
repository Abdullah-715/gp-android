package com.gp.customer.model.orders;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

import java.io.Serializable;

public class TrackingId implements Serializable {
    @SerializedName("id")
    @Expose
    private String id;
    @SerializedName("carrier_info")
    @Expose
    private CarrierInfo carrierInfo;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public CarrierInfo getCarrierInfo() {
        return carrierInfo;
    }

    public void setCarrierInfo(CarrierInfo carrierInfo) {
        this.carrierInfo = carrierInfo;
    }
}
