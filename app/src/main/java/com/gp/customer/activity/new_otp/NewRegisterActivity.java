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
import com.gp.customer.activity.Cart;
import com.gp.customer.activity.MainActivity;
import com.gp.customer.connection.RetrofitCustomCallbackUpdateUserProfile;
import com.gp.customer.databinding.ActivityNewRegisterBinding;
import com.gp.customer.helper.AppSharedPref;
import com.gp.customer.helper.Helper;
import com.gp.customer.model.dashboard.Profiles;
import com.gp.customer.model.requestmodel.CreateProfileRequest;

import java.util.regex.Pattern;

import static com.gp.customer.ApplicationConstant.USER_ID;

public class NewRegisterActivity extends BaseActivity implements RetrofitCustomCallbackUpdateUserProfile.RetrofitCallback {

    public static final Pattern EMAIL_PATTERN = Pattern.compile("^[_A-Za-z0-9-\\+]+(\\.[_A-Za-z0-9-]+)*@" + "[A-Za-z0-9-]+(\\.[A-Za-z0-9]+)*(\\.[A-Za-z]{2,})$");
    public SweetAlertDialogUtil progressDialog;
    private ActivityNewRegisterBinding binding;
    private Context mContext;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = DataBindingUtil.setContentView(this, R.layout.activity_new_register);
        binding.toolbar.setTitle(getString(R.string.register));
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

        binding.tvNext.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (doValidation()) {
                    CreateProfileRequest request = new CreateProfileRequest();
                    progressDialog.loading(mContext.getResources().getString(R.string.please_wait));
                    request.setUserId(getIntent().getStringExtra(USER_ID));
                    if (!TextUtils.isEmpty(binding.username.getText().toString())) {
                        request.setEmail(binding.username.getText().toString());
                    }
                    request.setFirstName(binding.firstName.getText().toString());
                    request.setLastName(binding.lastName.getText().toString());
                    new RetrofitCustomCallbackUpdateUserProfile(mContext, NewRegisterActivity.this, request);
                }
            }
        });
    }

    private boolean doValidation() {
        if (binding.firstName.getText().length() < 1) {
            Helper.showErrorToast(mContext, mContext.getString(R.string.fname_is_required));
            return false;
        } else if (binding.lastName.getText().length() < 1) {
            Helper.showErrorToast(mContext, mContext.getString(R.string.lname_is_required));
            return false;
        } else if (!TextUtils.isEmpty(binding.username.getText().toString())) {
            if (binding.username.getText().length() < 1 || !EMAIL_PATTERN.matcher(binding.username.getText()).matches()) {
                Helper.showErrorToast(mContext, getString(R.string.enter_valid_email));
                return false;
            } else {
                return true;
            }
        }
        return true;
    }

    @Override
    public void onSuccessAddProfile(Profiles response) {
        progressDialog.dismiss();
        if (response != null && !response.isError()) {
            {
                AppSharedPref.setCustomerId(mContext, response.getUserId());
                AppSharedPref.setLoggedIn(mContext, true);
                AppSharedPref.setCustomerName(mContext, binding.firstName.getText().toString() + " " + binding.lastName.getText().toString());
                AppSharedPref.setCustomerEmail(mContext, binding.username.getText().toString());
                Helper.showSuccessToast(mContext, getString(R.string.login_msg));
                Intent i = new Intent(mContext, MainActivity.class);
                i.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
                startActivity(i);
                if (getIntent().getBooleanExtra("proceed_to_checkout", false)) {
                    Intent in = new Intent(mContext, Cart.class);
                    startActivity(in);
                    finish();
                }

            }

        } else {
            Toast.makeText(mContext, "" + response.getMsg(), Toast.LENGTH_SHORT).show();
        }
    }
}