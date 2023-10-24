package com.gp.customer.model.cart;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

/**
 * Created by ashwini.gupta on 24/8/17.
 */

public class AskGuestCheckoutResModel {
    @SerializedName("disable_checkout")
    @Expose
    private boolean disableCheckout;

    public boolean isDisableCheckout() {
        return disableCheckout;
    }

    public void setDisableCheckout(boolean disableCheckout) {
        this.disableCheckout = disableCheckout;
    }
}
