package com.gp.customer.model;

public class AdvanceLoginResponse {

    /**
     * success : true
     * message : Message send to your mobile number
     * for_dev_otp : 43239
     */

    private boolean success;
    private String message;
    private int for_dev_otp;

    public boolean isSuccess() {
        return success;
    }

    public void setSuccess(boolean success) {
        this.success = success;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public int getFor_dev_otp() {
        return for_dev_otp;
    }

    public void setFor_dev_otp(int for_dev_otp) {
        this.for_dev_otp = for_dev_otp;
    }
}
