package com.gp.customer.activity;

import android.content.Context;
import android.content.Intent;

import androidx.databinding.DataBindingUtil;

import android.os.Bundle;

import androidx.annotation.NonNull;

import android.util.Log;
import android.view.View;

import com.gp.customer.R;
import com.gp.customer.SweetAlertDialogUtil;
import com.gp.customer.activity.new_otp.OtpEnterActivity;
import com.gp.customer.connection.RetrofitCalls;
import com.gp.customer.databinding.ActivityNewLoginBinding;
import com.gp.customer.handler.SocialLoginHandler;
import com.gp.customer.handler.login.LoginHandler;
import com.gp.customer.helper.AppSharedPref;
import com.gp.customer.helper.Helper;
import com.gp.customer.model.login.LoginModel;
import com.gp.customer.model.login.LoginResponse;
import com.google.android.gms.auth.api.Auth;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class NewLoginActivity extends BaseActivity implements Callback<LoginResponse>, GoogleApiClient.OnConnectionFailedListener {

    public ActivityNewLoginBinding mainBinding;
    public SweetAlertDialogUtil progressDialog;
    //    public ActivityNewLoginBinding binding;
//    private CallbackManager callbackManager;
    private GoogleApiClient mGoogleApiClient;
    private SocialLoginHandler socialLoginHandler;
    private int RC_SIGN_IN = 9001;
    private Context fragContext;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
//        FacebookSdk.sdkInitialize(this.getApplicationContext());
        super.onCreate(savedInstanceState);
        mainBinding = DataBindingUtil.setContentView(this, R.layout.activity_new_login);
//        callbackManager = CallbackManager.Factory.create();
        setSupportActionBar(mainBinding.toolbar);
        fragContext = this;
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setHomeButtonEnabled(true);
        Bundle bundle = getIntent().getExtras();
        // Gmail Login
        GoogleSignInOptions gso = new GoogleSignInOptions.Builder(GoogleSignInOptions.DEFAULT_SIGN_IN)
                .requestEmail()
                .build();

        mGoogleApiClient = new GoogleApiClient.Builder(this)
                .enableAutoManage(this /* FragmentActivity */, this /* OnConnectionFailedListener */)
                .addApi(Auth.GOOGLE_SIGN_IN_API, gso)
                .build();
        mainBinding.setLoginHandler(new LoginHandler(this, this));
        mainBinding.setLoginObj(this);
        mainBinding.setLoginModel(new LoginModel(this));
        mainBinding.setSocialLoginHandler(new SocialLoginHandler(this,  mGoogleApiClient));

        mainBinding.tvNewUser.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i = new Intent(NewLoginActivity.this, OtpEnterActivity.class);
                startActivity(i);
            }
        });
    }

    public void callWebService(final String q, final String p) {
        RetrofitCalls.customerLogin(this, this, q, p);
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        Log.d("Token", "result find after callback");
//        callbackManager.onActivityResult(requestCode, resultCode, data);
        // Result returned from launching the Intent from GoogleSignInApi.getSignInIntent(...);
//        if (requestCode == RC_SIGN_IN) {
//            GoogleSignInResult result = Auth.GoogleSignInApi.getSignInResultFromIntent(data);
//            socialLoginHandler.handleSignInResult(result);
//        }
    }

    @Override
    public void onResponse(Call<LoginResponse> call, Response<LoginResponse> response) {
        LoginResponse loginResponseData = response.body();
        if (progressDialog != null)
            progressDialog.dismiss();
        if (loginResponseData.getError()) {
            Helper.showErrorToast(fragContext, loginResponseData.getMessage());
        } else {
            AppSharedPref.setCartCount(fragContext, loginResponseData.getProductTotal());
            AppSharedPref.setCustomerId(fragContext, loginResponseData.getUserId());
            AppSharedPref.setLoggedIn(fragContext, true);
            if (!loginResponseData.getCompanyId().isEmpty())
                AppSharedPref.setCompanyId(fragContext, loginResponseData.getCompanyId());
            AppSharedPref.setCustomerName(fragContext, loginResponseData.getFirstname() + " " + loginResponseData.getLastname());
            AppSharedPref.setCustomerEmail(fragContext, loginResponseData.getEmail());

            Helper.showSuccessToast(fragContext, getString(R.string.login_msg));
            if (getIntent().getBooleanExtra("proceed_to_checkout", false)) {
                Intent i = new Intent(fragContext, Checkout.class);
                i.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
                startActivity(i);
                finish();
            }
            Intent i = new Intent(fragContext, MainActivity.class);
            i.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
            fragContext.startActivity(i);
            finish();
        }
    }

    @Override
    public void onFailure(Call<LoginResponse> call, Throwable t) {
        t.printStackTrace();
        if (progressDialog != null)
            progressDialog.dismiss();
        Helper.showErrorToast(fragContext, getString(R.string.sorry_server_error));
    }


    @Override
    public void onConnectionFailed(@NonNull ConnectionResult connectionResult) {

    }
}
