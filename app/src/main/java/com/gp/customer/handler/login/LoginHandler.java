package com.gp.customer.handler.login;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;

import androidx.databinding.DataBindingUtil;

import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;

import com.gp.customer.R;
import com.gp.customer.SweetAlertDialogUtil;
import com.gp.customer.activity.NewLoginActivity;
import com.gp.customer.activity.NewSignUpActivity;
import com.gp.customer.connection.RetrofitCalls;
import com.gp.customer.databinding.ForgotPasswordDialogLayoutBinding;
import com.gp.customer.model.login.LoginModel;
import com.gp.customer.model.login.LoginResponse;
import com.gp.customer.model.requestmodel.ForgotPasswordRequest;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;


// callback model is use for Forgot Password
public class LoginHandler implements Callback<LoginResponse> {
    Context mContext;
    private NewLoginActivity loginFrag;
    //    DialogInterface onCancelDialog = new DialogInterface() {
//        @Override
//        public void cancel() {
//            loginFrag.callWebService(loginFrag.mainBinding.username12.getText().toString(), loginFrag.mainBinding.password.getText().toString());
//        }
//
//        @Override
//        public void dismiss() {
//            loginFrag.callWebService(loginFrag.mainBinding.username12.getText().toString(), loginFrag.mainBinding.password.getText().toString());
//        }
//    };
    private AlertDialog forgotPasswordDialog;

    public LoginHandler(Context context, NewLoginActivity loginFrag) {
        mContext = context;
        this.loginFrag = loginFrag;
    }

    public void onClickLoginHandler(View view, final LoginModel loginModel) {
        loginModel.setErrorShow(true);
        boolean flag = true;
        if (loginModel.getEmail().isEmpty() || !LoginModel.EMAIL_PATTERN.matcher(loginModel.getEmail()).matches()) {
            flag = false;
        } else if (loginModel.getPassword().isEmpty()) {
            flag = false;
        }

        if (flag) {
            loginFrag.progressDialog = new SweetAlertDialogUtil(mContext);
            loginFrag.progressDialog.loading(mContext.getString(R.string.please_wait));
//            if ((Build.VERSION.SDK_INT >= Build.VERSION_CODES.M && loginFrag.fingerprintsupported)) {
//                if (AppSharedPref.isCustomerFingerEnable(mContext)) {
//                    if (!AppSharedPref.getCustomerFingerUserName(mContext).equals(loginModel.getEmail()) || !AppSharedPref.getCustomerFingerPassword(mContext).equals(loginModel.getPassword())) {
//                        AlertDialog fingerprintDialog = new AlertDialog.Builder(mContext)
//                                .setMessage("Do you want to replace previous credentials with these ones, for Fingerprint authentication?").setCancelable(false)
//                                .setPositiveButton(android.R.string.ok, new DialogInterface.OnClickListener() {
//                                    @Override
//                                    public void onClick(DialogInterface dialog, int which) {
//                                        dialog.dismiss();
////                                        AppSharedPref.setCustomerFingreUserName(mContext, loginModel.getEmail());
////                                        AppSharedPref.setCustomerFingrePassword(mContext, loginModel.getPassword());
//                                        FingerprintDemoFragment fragment = FingerprintDemoFragment.newInstance(0, loginFrag.CHANGE_REQUEST, loginFrag);
//                                        fragment.show(loginFrag.getActivity().getSupportFragmentManager(), "tag");
//                                        fragment.onCancel(onCancelDialog);
//                                    }
//                                }).setNegativeButton(android.R.string.cancel, new DialogInterface.OnClickListener() {
//                                    @Override
//                                    public void onClick(DialogInterface dialog, int which) {
//                                        dialog.dismiss();
//                                        loginFrag.callWebService(loginModel.getEmail(), loginModel.getPassword());
//                                    }
//                                }).create();
//                        fingerprintDialog.show();
//                    } else {
//                        loginFrag.callWebService(loginModel.getEmail(), loginModel.getPassword());
//                    }
//                } else {
//                    loginFrag.progressDialog.dismiss();
//                    AlertDialog fingerprintDialog = new AlertDialog.Builder(mContext)
//                            .setMessage("Do you want to add your Fingerprint for login?")
//                            .setPositiveButton(android.R.string.ok, new DialogInterface.OnClickListener() {
//                                @Override
//                                public void onClick(DialogInterface dialogInterface, int i) {
//                                    FingerprintDemoFragment fragment = FingerprintDemoFragment.newInstance(0, loginFrag.NORMAL_REQUEST, loginFrag);
//                                    fragment.show(loginFrag.getActivity().getSupportFragmentManager(), "tag");
//                                    fragment.onCancel(onCancelDialog);
//                                }
//                            }).setNegativeButton(android.R.string.cancel, new DialogInterface.OnClickListener() {
//                                @Override
//                                public void onClick(DialogInterface dialog, int which) {
//                                    dialog.dismiss();
//                                    loginFrag.callWebService(loginModel.getEmail(), loginModel.getPassword());
//                                }
//                            }).create();
//                    fingerprintDialog.show();
//                }
//            } else {
            loginFrag.callWebService(loginModel.getEmail(), loginModel.getPassword());
//            }
        }
    }


//    public void onClickFingerPrintButton(View v) {
//        FingerprintDemoFragment fragment = FingerprintDemoFragment.newInstance(1, loginFrag.NORMAL_REQUEST, loginFrag);
//        fragment.show(loginFrag.getActivity().getSupportFragmentManager(), "tag");
//    }

    public void onClickForgotPassword(View view) {
        ForgotPasswordDialogLayoutBinding dialogView = DataBindingUtil.inflate(LayoutInflater.from(mContext), R.layout.forgot_password_dialog_layout, null, false);
        final LoginModel loginModel = new LoginModel(mContext);
        dialogView.setForgotPasswordData(loginModel);
        forgotPasswordDialog = new AlertDialog.Builder(mContext)
                .setView(dialogView.getRoot())
                .setPositiveButton(mContext.getString(R.string.submit), null) //Set to null. We override the onclick
                .setNegativeButton(android.R.string.cancel, null)
                .create();
        forgotPasswordDialog.setOnShowListener(new DialogInterface.OnShowListener() {
            @Override
            public void onShow(DialogInterface dialog) {

                Button b = forgotPasswordDialog.getButton(AlertDialog.BUTTON_POSITIVE);
                b.setOnClickListener(new View.OnClickListener() {

                    @Override
                    public void onClick(View view) {
                        loginModel.setErrorShow(true);
                        if (!loginModel.getEmail().isEmpty() && LoginModel.EMAIL_PATTERN.matcher(loginModel.getEmail()).matches()) {
                            loginFrag.progressDialog = new SweetAlertDialogUtil(mContext);
                            loginFrag.progressDialog.loading(mContext.getString(R.string.please_wait));
                            ForgotPasswordRequest request = new ForgotPasswordRequest();
                            request.setEmail(loginModel.getEmail());
                            request.setForgotPassword(true);
                            RetrofitCalls.forgotCustomerPassword(mContext, LoginHandler.this, request);
//                            forgetPasswordSubmitEmails(loginModel.getEmail(), forgotPasswordDialog);
                        }
                    }
                });
            }
        });
        forgotPasswordDialog.show();
    }


    public void onClickCreateAnAccount(View view) {
        mContext.startActivity(new Intent(mContext, NewSignUpActivity.class));

    }

    @Override
    public void onResponse(Call<LoginResponse> call, Response<LoginResponse> response) {
        forgotPasswordDialog.dismiss();
        loginFrag.progressDialog.dismiss();
        if (response.isSuccessful()) {
            if (response.body().getError())
                loginFrag.progressDialog.errorType(null, response.body().getMessage());
            else
                loginFrag.progressDialog.successType(null, response.body().getMessage());
        }
    }

    @Override
    public void onFailure(Call<LoginResponse> call, Throwable t) {
        t.printStackTrace();
    }
}