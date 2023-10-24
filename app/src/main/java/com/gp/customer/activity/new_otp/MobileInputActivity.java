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
import com.gp.customer.connection.RetrofitCalls;
import com.gp.customer.databinding.ActivityMobileInputBinding;
import com.gp.customer.helper.AppSharedPref;
import com.gp.customer.model.AdvanceLoginResponse;
import com.gp.customer.model.LoginRequest;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

import static com.gp.customer.ApplicationConstant.IS_FROM;
import static com.gp.customer.ApplicationConstant.MOBILE_NUMBER;

public class MobileInputActivity extends BaseActivity implements Callback<AdvanceLoginResponse> {

    public SweetAlertDialogUtil progressDialog;
    ActivityMobileInputBinding binding;
    private Context mContext;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = DataBindingUtil.setContentView(this, R.layout.activity_mobile_input);
        if (!TextUtils.isEmpty(getIntent().getStringExtra(IS_FROM)) && getIntent().getStringExtra(IS_FROM).equalsIgnoreCase("sign_up")) {
            binding.toolbar.setTitle(getString(R.string.register));

        } else {
            binding.toolbar.setTitle(getString(R.string.login));

        }
        setSupportActionBar(binding.toolbar);
        mContext = this;
        progressDialog = new SweetAlertDialogUtil(mContext);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setHomeButtonEnabled(true);
        binding.toolbar.setNavigationOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onBackPressed();
            }
        });

        binding.tvContinue.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (binding.etMobileNo.getText().toString().length() < 8) {
                    showToast(getString(R.string.telephone_is_required));
                } else {
                    progressDialog.loading(mContext.getResources().getString(R.string.please_wait));
                    LoginRequest request = new LoginRequest();
                    request.setMobile_no(binding.etMobileNo.getText().toString());
                    request.setCurrency_code(AppSharedPref.getCurrencyCode(mContext));
                    request.setLang_code(AppSharedPref.getLanguageCode(mContext));
                    RetrofitCalls.advanceLoginNew(mContext, MobileInputActivity.this, request);
                }
            }
        });
    }

    @Override
    public void onResponse(Call<AdvanceLoginResponse> call, Response<AdvanceLoginResponse> response) {
        progressDialog.dismiss();
        if (response != null && response.isSuccessful()) {
            if (response.body().isSuccess()) {
                Toast.makeText(mContext, "" + response.body().getMessage(), Toast.LENGTH_SHORT).show();
                Intent intent = new Intent(mContext, OtpEnterActivity.class);
                intent.putExtra(IS_FROM, getIntent().getStringExtra(IS_FROM));
                intent.putExtra("proceed_to_checkout", getIntent().getBooleanExtra("proceed_to_checkout", false));
                intent.putExtra(MOBILE_NUMBER, binding.etMobileNo.getText().toString());
                startActivity(intent);
            } else {
                Toast.makeText(mContext, "" + response.body().getMessage(), Toast.LENGTH_SHORT).show();
            }
        }
    }

    @Override
    public void onFailure(Call<AdvanceLoginResponse> call, Throwable t) {

    }
}