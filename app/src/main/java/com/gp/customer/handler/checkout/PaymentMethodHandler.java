package com.gp.customer.handler.checkout;

import android.content.Context;
import android.view.View;

import com.gp.customer.SweetAlertDialogUtil;
import com.gp.customer.databinding.FragmentPaymentMethodBinding;
import com.gp.customer.model.checkout.PaymentMethodFragModel;

public class PaymentMethodHandler {
    private final FragmentPaymentMethodBinding paymentMethodBinder;
    private Context mContext;
    private String code, paymentName, paymentProcessor;
    private SweetAlertDialogUtil dialog;
    private PaymentMethodFragModel paymentMethodModel;
    private View view;
    private String paytabOrderId;

    public PaymentMethodHandler(Context context, PaymentMethodFragModel paymentMethodModel, FragmentPaymentMethodBinding paymentMethodBinder) {
        mContext = context;
        dialog = new SweetAlertDialogUtil(mContext);
        this.paymentMethodModel = paymentMethodModel;
        this.paymentMethodBinder = paymentMethodBinder;
    }

}
