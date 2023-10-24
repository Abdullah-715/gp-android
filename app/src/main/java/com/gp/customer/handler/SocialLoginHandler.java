package com.gp.customer.handler;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;

import com.gp.customer.activity.NewLoginActivity;
import com.google.android.gms.auth.api.Auth;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInResult;
import com.google.android.gms.common.api.GoogleApiClient;
import com.gp.customer.R;
import com.gp.customer.SweetAlertDialogUtil;
import com.gp.customer.activity.MainActivity;
import com.gp.customer.connection.RetrofitCalls;
import com.gp.customer.helper.AppSharedPref;
import com.gp.customer.model.login.LoginResponse;
import com.gp.customer.model.requestmodel.SocialLoginRequest;

import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

import cn.pedant.SweetAlert.SweetAlertDialog;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;


public class SocialLoginHandler implements Callback<LoginResponse> {

    protected final int INTENT_LOGIN = 0;
    private final Context mContext;
    private final GoogleApiClient mGoogleApiClient;
    public int RC_SIGN_IN = 9001;
//    CallbackManager mCallbackManager;
    private String TAG = "SocialLoginHandler";
    private String firstName = "", lastName = "", email = "";
    private SweetAlertDialogUtil progressDialog;

/*    public SocialLoginHandler(Context context, CallbackManager callbackManager, GoogleApiClient googleApiClient) {
        mContext = context;
        mCallbackManager = callbackManager;
        mGoogleApiClient = googleApiClient;
    }*/

    public SocialLoginHandler(Context context, GoogleApiClient googleApiClient) {
        mContext = context;
        mGoogleApiClient = googleApiClient;
    }


    // Gmail Login -------------------------------------------------
    public void onClickGoogleLogin(View v) {
        Intent signInIntent = Auth.GoogleSignInApi.getSignInIntent(mGoogleApiClient);
        ((NewLoginActivity) mContext).startActivityForResult(signInIntent, RC_SIGN_IN);
    }

    public void handleSignInResult(GoogleSignInResult result) {
        Log.d(TAG, "handleSignInResult:" + result.isSuccess());
        if (result.isSuccess()) {
            GoogleSignInAccount acct = result.getSignInAccount();
            email = acct.getEmail();
            firstName = acct.getDisplayName();
            progressDialog = new SweetAlertDialogUtil(mContext);
            progressDialog.loading(mContext.getString(R.string.please_wait), mContext.getString(R.string.processing_request_response));
            callSocialLoginApi();
        } else {
        }

    }

   /* // Facebook login -------------------------------------------------
    public void onClickFacebookLogin(View v, NewLoginActivity obj) {
        List<String> list = new ArrayList<String>();
        list.add("email");
        LoginManager.getInstance().logInWithReadPermissions((NewLoginActivity) mContext, list);

        LoginManager.getInstance().registerCallback(mCallbackManager, new FacebookCallback<LoginResult>() {
            @Override
            public void onSuccess(LoginResult loginResult) {
                Log.d("Login", "userid==" + loginResult.getAccessToken().getUserId());
                requestData();
            }

            @Override
            public void onCancel() {
                Log.d("Token", "cancel");
            }

            @Override
            public void onError(FacebookException exception) {
                Log.d("Login", "onError: ");
                exception.printStackTrace();
            }
        });

    }

    // Facebook login -------------------------------------------------
    public void onClickFacebookLogin(View v, MainActivity obj) {
        List<String> list = new ArrayList<String>();
        list.add("email");
        LoginManager.getInstance().logInWithReadPermissions((NewLoginActivity) mContext, list);

        LoginManager.getInstance().registerCallback(mCallbackManager, new FacebookCallback<LoginResult>() {
            @Override
            public void onSuccess(LoginResult loginResult) {
                Log.d("Login", "userid==" + loginResult.getAccessToken().getUserId());
                requestData();
            }

            @Override
            public void onCancel() {
                Log.d("Token", "cancel");
            }

            @Override
            public void onError(FacebookException exception) {
                Log.d("Login", "onError: ");
                exception.printStackTrace();
            }
        });

    }*/

/*    public void requestData() {
        progressDialog = new SweetAlertDialogUtil(mContext);
        progressDialog.loading(mContext.getString(R.string.please_wait), mContext.getString(R.string.processing_request_response));
        GraphRequest request = GraphRequest.newMeRequest(AccessToken.getCurrentAccessToken(), new GraphRequest.GraphJSONObjectCallback() {
            @Override
            public void onCompleted(JSONObject object, GraphResponse response) {
                JSONObject json = response.getJSONObject();
                try {
//                    personPhoto = Uri.parse(json.getJSONObject("picture").getJSONObject("data").getString("url"));
                    firstName = json.getString("first_name");
                    lastName = json.getString("last_name");
                    email = json.getString("email");
                } catch (JSONException e) {
                    e.printStackTrace();
                }
                callSocialLoginApi();
            }
        });

        Bundle parameters = new Bundle();
        parameters.putString("fields", "id,first_name,last_name,link,email,picture");
        request.setParameters(parameters);
        request.executeAsync();
    }*/

    public void callSocialLoginApi() {
        SocialLoginRequest request = new SocialLoginRequest();
        request.setCompanyId(AppSharedPref.getCompanyId(mContext));
        request.setEmail(email);
        request.setFirstName(firstName);
        request.setLastName(lastName);
        request.setGuestId(AppSharedPref.getCustomerId(mContext));
        RetrofitCalls.customerSocialLogin(mContext, this, request);
    }

    @Override
    public void onResponse(Call<LoginResponse> call, Response<LoginResponse> response) {
        progressDialog.dismiss();
//        LoginManager.getInstance().logOut();
        final LoginResponse loginResponse = response.body();

        if (!loginResponse.getError()) {
            SweetAlertDialog successDialog = new SweetAlertDialog(mContext, SweetAlertDialog.SUCCESS_TYPE);
            successDialog.setTitleText("Welcome " + loginResponse.getFirstname());
            successDialog.setContentText(mContext.getString(R.string.login_msg));
            successDialog.setConfirmText(mContext.getString(R.string.dialog_ok));
            successDialog.setConfirmClickListener(new SweetAlertDialog.OnSweetClickListener() {
                @Override
                public void onClick(SweetAlertDialog sweetAlertDialog) {
                    sweetAlertDialog.dismiss();
                    AppSharedPref.setCustomerId(mContext, loginResponse.getUserId());
                    if (!loginResponse.getProductTotal().equalsIgnoreCase("0"))
                        AppSharedPref.setCartCount(mContext, loginResponse.getProductTotal());
                    AppSharedPref.setLoggedIn(mContext, true);
                    AppSharedPref.setCustomerType(mContext, loginResponse.getUserType());
                    AppSharedPref.setIsSeller(mContext, loginResponse.isVendor());
                    if (!loginResponse.getCompanyId().isEmpty())
                        AppSharedPref.setCompanyId(mContext, loginResponse.getCompanyId());
                    AppSharedPref.setCustomerName(mContext, firstName + " " + lastName);
                    AppSharedPref.setCustomerEmail(mContext, loginResponse.getEmail());

                    Intent intent = new Intent(mContext, MainActivity.class);
                    intent.putExtra("facebookLogin", "facebookLogin");
                    mContext.startActivity(intent);
                }
            });

            successDialog.setCanceledOnTouchOutside(false);
            successDialog.setCancelable(false);
            successDialog.show();
        } else {
            progressDialog.errorType(null, loginResponse.getMessage());
        }
    }

    @Override
    public void onFailure(Call<LoginResponse> call, Throwable t) {
        t.printStackTrace();
    }
}

