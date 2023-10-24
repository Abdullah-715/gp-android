package com.gp.customer.handler.login;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.Html;
import android.view.View;

import com.gp.customer.R;
import com.gp.customer.SweetAlertDialogUtil;
import com.gp.customer.activity.MainActivity;
import com.gp.customer.activity.NewLoginActivity;
import com.gp.customer.activity.NewSignUpActivity;
import com.gp.customer.connection.RetrofitCalls;
import com.gp.customer.helper.AppSharedPref;
import com.gp.customer.helper.Helper;
import com.gp.customer.model.login.LoginResponse;
import com.gp.customer.model.login.RegisterModel;
import com.gp.customer.model.requestmodel.RegisterAccountRequest;

import cn.pedant.SweetAlert.SweetAlertDialog;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/**
 * Created by ashwini.gupta on 8/7/17.
 */

public class RegisterHandler implements Callback<LoginResponse> {

    private final Context mContext;
    RegisterAccountRequest request;
    private SweetAlertDialogUtil progressDialog;

    public RegisterHandler(Context context) {
        this.mContext = context;
    }

    public void onClickSignUpButton(View view, RegisterModel signUpModel) {
        signUpModel.setErrorShow(true);

        boolean flag = true;
        if (signUpModel.getEmail().isEmpty() || !RegisterModel.EMAIL_PATTERN.matcher(signUpModel.getEmail()).matches()) {
            flag = false;
        }
        if (!signUpModel.getConfirmPasswordError().isEmpty() || !signUpModel.getPasswordError().isEmpty()) {
            flag = false;
        }
        if (!signUpModel.isGdprAggrement()) {
            Helper.showErrorToast(mContext, mContext.getString(R.string.specify_aggrement_error));
            flag = false;
        }
        if (flag) {
            progressDialog = new SweetAlertDialogUtil(mContext);
            progressDialog.loading(mContext.getString(R.string.please_wait));
            request = new RegisterAccountRequest();
            request.setEmail(signUpModel.getEmail());
            request.setPassword(signUpModel.getPassword());
            request.setConfirmPassword(signUpModel.getConfirmPassword());
            request.setCompanyId(AppSharedPref.getCompanyId(mContext));
            request.setCustomerType("C");
            request.setGuestId(AppSharedPref.getCustomerId(mContext));
            RetrofitCalls.registerAccount(mContext, this, request);
        }
    }

    @Override
    public void onResponse(Call<LoginResponse> call, Response<LoginResponse> response) {
        final LoginResponse loginResponse = response.body();
        if (progressDialog != null)
            progressDialog.dismiss();
        if (loginResponse.getError()) {
            progressDialog.errorType(null, loginResponse.getMessage());
        } else {
            SweetAlertDialog dialog = new SweetAlertDialog(mContext, SweetAlertDialog.SUCCESS_TYPE);
            dialog.setTitleText(mContext.getString(R.string.success))
                    .setContentText(String.valueOf(Html.fromHtml(loginResponse.getMessage())))
                    .setConfirmClickListener(new SweetAlertDialog.OnSweetClickListener() {
                        @Override
                        public void onClick(SweetAlertDialog sweetAlertDialog) {
                            AppSharedPref.setCustomerId(mContext, loginResponse.getUserId());
                            AppSharedPref.setLoggedIn(mContext, true);
                            AppSharedPref.setCustomerEmail(mContext, request.getEmail());
                            AppSharedPref.setCustomerName(mContext, request.getFirstname() + " " + request.getLastname());
//                    if(loginResponse.getWalletData() != null){
//                        Helper.setCustomerWalletInfo(mContext, loginResponse.getWalletData());
//                    }
                            Bundle extras = null;
                            if (((NewSignUpActivity) mContext).getIntent() != null)
                                extras = ((NewSignUpActivity) mContext).getIntent().getExtras();
                            if (extras != null && extras.containsKey("proceed_to_checkout")) {
                                ((NewSignUpActivity) mContext).setResult(Activity.RESULT_OK);
                            } else {
                                Intent intent_name = new Intent(mContext, MainActivity.class);
                                intent_name.putExtra("accountinfo", "accountinfo");
                                mContext.startActivity(intent_name);
                            }
                            sweetAlertDialog.dismiss();
                            ((NewSignUpActivity) mContext).finish();

                        }
                    });
            dialog.setCanceledOnTouchOutside(false);
            dialog.setCancelable(false);
            dialog.show();
        }

    }

    @Override
    public void onFailure(Call<LoginResponse> call, Throwable t) {
        t.printStackTrace();
        if (progressDialog != null)
            progressDialog.dismiss();
        Helper.showErrorToast(mContext, mContext.getResources().getString(R.string.sorry_server_error));
    }

    public void onClickLogin(View view) {
        mContext.startActivity(new Intent(mContext, NewLoginActivity.class).addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK));
        ((NewSignUpActivity) mContext).finish();

    }
}
