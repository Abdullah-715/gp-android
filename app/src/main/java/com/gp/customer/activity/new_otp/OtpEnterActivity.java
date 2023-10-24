package com.gp.customer.activity.new_otp;

import android.content.Context;
import android.content.Intent;

import androidx.databinding.DataBindingUtil;
import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Toast;

import com.gp.customer.R;
import com.gp.customer.SweetAlertDialogUtil;
import com.gp.customer.activity.BaseActivity;
import com.gp.customer.activity.Checkout;
import com.gp.customer.activity.MainActivity;
import com.gp.customer.connection.RetrofitCalls;
import com.gp.customer.databinding.ActivityOtpEnterBinding;
import com.gp.customer.helper.AppSharedPref;
import com.gp.customer.helper.Helper;
import com.gp.customer.model.LoginRequest;
import com.gp.customer.model.login.AdvanceOtpResponse;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

import static com.gp.customer.ApplicationConstant.IS_FROM;
import static com.gp.customer.ApplicationConstant.MOBILE_NUMBER;
import static com.gp.customer.ApplicationConstant.USER_ID;

public class OtpEnterActivity extends BaseActivity implements Callback<AdvanceOtpResponse> {
    public SweetAlertDialogUtil progressDialog;
    ActivityOtpEnterBinding binding;
    private Context mContext;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = DataBindingUtil.setContentView(this, R.layout.activity_otp_enter);
        if (!TextUtils.isEmpty(getIntent().getStringExtra(IS_FROM)) && getIntent().getStringExtra(IS_FROM).equalsIgnoreCase("sign_up")) {
            binding.toolbar.setTitle(getString(R.string.register));

        } else {
            binding.toolbar.setTitle(getString(R.string.login));

        }
        setSupportActionBar(binding.toolbar);
        mContext = this;
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setHomeButtonEnabled(true);
        progressDialog = new SweetAlertDialogUtil(mContext);
        binding.toolbar.setNavigationOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onBackPressed();
            }
        });

        binding.tvContinue.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (binding.etOtp.getText().length() < 4) {
                    showToast(getString(R.string.please_enter_otp));
                } else {
                    progressDialog.loading(mContext.getResources().getString(R.string.please_wait));
                    LoginRequest request = new LoginRequest();
                    request.setMobile_no(getIntent().getStringExtra(MOBILE_NUMBER));
                    request.setOtp(binding.etOtp.getText().toString());
                    request.setG_id(AppSharedPref.getCustomerId(mContext));
                    request.setCurrency_code(AppSharedPref.getCurrencyCode(mContext));
                    request.setLang_code(AppSharedPref.getLanguageCode(mContext));
                    RetrofitCalls.advanceLoginOtpNew(mContext, OtpEnterActivity.this, request);

                }
            }
        });

    }


    @Override
    public void onResponse(Call<AdvanceOtpResponse> call, Response<AdvanceOtpResponse> response) {
        progressDialog.dismiss();
        if (response != null && response.isSuccessful()) {
            if (response.body().isSuccess()) {

                if (response.body().isSign_up()) {
                    AppSharedPref.setCartCount(mContext, response.body().getProduct_total());
                    if (!response.body().getCompany_id().isEmpty())
                        AppSharedPref.setCompanyId(mContext, response.body().getCompany_id());
                    AppSharedPref.setCustomerName(mContext, response.body().getFirstname() + " " + response.body().getLastname());
                    AppSharedPref.setCustomerEmail(mContext, response.body().getEmail());
                    Intent intent = new Intent(mContext, NewRegisterActivity.class);
                    intent.putExtra(IS_FROM, getIntent().getStringExtra(IS_FROM));
                    intent.putExtra(USER_ID, response.body().getUser_id());
                    intent.putExtra("proceed_to_checkout", getIntent().getBooleanExtra("proceed_to_checkout", false));
                    startActivity(intent);
                } else {
                    AppSharedPref.setCartCount(mContext, response.body().getProduct_total());
                    AppSharedPref.setCustomerId(mContext, response.body().getUser_id());
                    AppSharedPref.setLoggedIn(mContext, true);
                    if (!response.body().getCompany_id().isEmpty())
                        AppSharedPref.setCompanyId(mContext, response.body().getCompany_id());
                    AppSharedPref.setCustomerName(mContext, response.body().getFirstname() + " " + response.body().getLastname());
                    AppSharedPref.setCustomerEmail(mContext, response.body().getEmail());

                    Helper.showSuccessToast(mContext, getString(R.string.login_msg));
                    if (getIntent().getBooleanExtra("proceed_to_checkout", false)) {
                        Intent i = new Intent(mContext, Checkout.class);
                        i.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
                        startActivity(i);
                        finish();
                    }
                    Intent i = new Intent(mContext, MainActivity.class);
                    i.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
                    startActivity(i);
                    finish();
                }
            } else {
                Toast.makeText(mContext, "" + response.body().getMessage(), Toast.LENGTH_SHORT).show();
            }
        }
    }

    @Override
    public void onFailure(Call<AdvanceOtpResponse> call, Throwable t) {
        progressDialog.dismiss();
    }
}