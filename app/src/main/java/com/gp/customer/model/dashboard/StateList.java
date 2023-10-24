package com.gp.customer.model.dashboard;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;


public class StateList {

    @SerializedName("state_code")
    @Expose
    private String stateCode;
    @SerializedName("state_name")
    @Expose
    private String stateName;

    public String getStateCode() {
        if (stateCode == null)
            stateCode = "";
        return stateCode;
    }

    public void setStateCode(String stateCode) {
        this.stateCode = stateCode;
    }

    public String getStateName() {
        if (stateName == null)
            stateName = "";
        return stateName;
    }

    public void setStateName(String stateName) {
        this.stateName = stateName;
    }

}