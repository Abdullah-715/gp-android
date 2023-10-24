package com.gp.customer.handler.cart;

import android.app.Activity;
import android.content.Intent;

import com.google.android.material.bottomsheet.BottomSheetDialog;

import android.view.View;

import com.gp.customer.activity.Cart;
import com.gp.customer.activity.Checkout;
import com.gp.customer.activity.new_otp.MobileInputActivity;

import static com.gp.customer.ApplicationConstant.IS_FROM;

/**
 * Created by ashwini.gupta on 14/4/17.
 */

public class BottomSheetCartProceedToCheckoutHandler {

    private BottomSheetDialog mProceedToCheckoutBottomSheet;

    public BottomSheetCartProceedToCheckoutHandler(BottomSheetDialog proceedToCheckoutBottomSheet) {
        mProceedToCheckoutBottomSheet = proceedToCheckoutBottomSheet;
    }

    public void onClickLoginBtn(View view) {
        mProceedToCheckoutBottomSheet.dismiss();
        Intent intent = new Intent(view.getContext(), MobileInputActivity.class);
        intent.putExtra("proceed_to_checkout", true);
        ((Cart) view.getContext()).startActivityForResult(intent, 0);

    }

    public void onClickCheckoutAsGuestBtn(View view) {
        mProceedToCheckoutBottomSheet.dismiss();
        Intent intent = new Intent(view.getContext(), Checkout.class);
        intent.putExtra("proceed_to_checkout", "GuestCheckout");
        ((Cart) view.getContext()).setResult(Activity.RESULT_OK);
        Cart.cartObject = (Cart) view.getContext();
        view.getContext().startActivity(intent);
    }

    public void onClickRegisterAndCheckoutBtn(View view) {
        mProceedToCheckoutBottomSheet.dismiss();
        Intent intent = new Intent(view.getContext(), MobileInputActivity.class);
        intent.putExtra("proceed_to_checkout", true);
        intent.putExtra(IS_FROM, "sign_up");
        ((Cart) view.getContext()).startActivityForResult(intent, 0);
    }


}

