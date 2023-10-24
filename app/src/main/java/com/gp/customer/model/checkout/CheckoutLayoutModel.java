package com.gp.customer.model.checkout;

import androidx.databinding.BaseObservable;
import androidx.databinding.Bindable;

import com.gp.customer.BR;

public class CheckoutLayoutModel extends BaseObservable {
    private boolean shippingMethodClickable = false;
    private boolean paymentMethodClickable = false;
    private boolean orderReviewClickable = false;

    @Bindable
    public boolean isShippingMethodClickable() {
        return shippingMethodClickable;
    }

    public void setShippingMethodClickable(boolean shippingMethodClickable) {
        this.shippingMethodClickable = shippingMethodClickable;
        notifyPropertyChanged(BR.shippingMethodClickable);
    }

    @Bindable
    public boolean isPaymentMethodClickable() {
        return paymentMethodClickable;
    }

    public void setPaymentMethodClickable(boolean paymentMethodClickable) {
        this.paymentMethodClickable = paymentMethodClickable;
        notifyPropertyChanged(BR.paymentMethodClickable);
    }

    @Bindable
    public boolean isOrderReviewClickable() {
        return orderReviewClickable;
    }

    public void setOrderReviewClickable(boolean orderReviewClickable) {
        this.orderReviewClickable = orderReviewClickable;
        notifyPropertyChanged(BR.orderReviewClickable);
    }
}
