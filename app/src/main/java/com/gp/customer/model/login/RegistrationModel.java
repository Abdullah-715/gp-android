package com.gp.customer.model.login;

import com.gp.customer.model.dashboard.GDPR;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public class RegistrationModel {

    @SerializedName("gdpr")
    @Expose
    private GDPR gdpr;
    @SerializedName("error")
    @Expose
    private Boolean error;
    @SerializedName("msg")
    @Expose
    private String msg;

    public GDPR getGdpr() {
        return gdpr;
    }

    public void setGdpr(GDPR gdpr) {
        this.gdpr = gdpr;
    }

    public Boolean getError() {
        return error;
    }

    public void setError(Boolean error) {
        this.error = error;
    }

    public String getMsg() {
        return msg;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

}
