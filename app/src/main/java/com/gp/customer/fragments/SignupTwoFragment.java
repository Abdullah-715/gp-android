package com.gp.customer.fragments;


import android.app.Activity;
import android.content.Context;
import android.content.Intent;

import androidx.databinding.DataBindingUtil;

import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.core.content.ContextCompat;

import android.text.Html;
import android.text.method.HideReturnsTransformationMethod;
import android.text.method.PasswordTransformationMethod;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.gp.customer.R;
import com.gp.customer.SweetAlertDialogUtil;
import com.gp.customer.activity.MainActivity;
import com.gp.customer.activity.NewLoginActivity;
import com.gp.customer.activity.NewSignUpActivity;
import com.gp.customer.connection.RetrofitCalls;
import com.gp.customer.databinding.FragmentSignupTwoBinding;
import com.gp.customer.helper.AppSharedPref;
import com.gp.customer.helper.Helper;
import com.gp.customer.model.login.LoginResponse;
import com.gp.customer.model.requestmodel.RegisterAccountRequest;

import java.util.regex.Pattern;

import cn.pedant.SweetAlert.SweetAlertDialog;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/**
 * A simple {@link Fragment} subclass.
 */
public class SignupTwoFragment extends Fragment implements Callback<LoginResponse> {

    public static final Pattern EMAIL_PATTERN = Pattern.compile("^[_A-Za-z0-9-\\+]+(\\.[_A-Za-z0-9-]+)*@" + "[A-Za-z0-9-]+(\\.[A-Za-z0-9]+)*(\\.[A-Za-z]{2,})$");
    private FragmentSignupTwoBinding binding;
    private Context mContext;
    private FragmentManager fragmentManager;
    private SweetAlertDialogUtil progressDialog;
    private RegisterAccountRequest request;
    private boolean isPassword = true, isConfirmPassword = true;

    public SignupTwoFragment() {
        // Required empty public constructor
    }


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        binding = DataBindingUtil.inflate(inflater, R.layout.fragment_signup_two, container, false);
        setPasswordVisbleListners();
        binding.loginPage.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                mContext.startActivity(new Intent(mContext, NewLoginActivity.class).addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK));
                ((NewSignUpActivity) mContext).finish();
            }
        });

        binding.tvNext.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (doValidation()) {
                    Bundle bundle = getArguments();
                    progressDialog = new SweetAlertDialogUtil(mContext);
                    progressDialog.loading(mContext.getString(R.string.please_wait));
                    request = new RegisterAccountRequest();
                    request.setEmail(binding.username.getText().toString());
                    request.setPassword(binding.password.getText().toString());
                    request.setConfirmPassword(binding.confirmPassword.getText().toString());
                    request.setFirstname(binding.firstName.getText().toString());
                    request.setLastname(binding.lastName.getText().toString());
                    request.setPhone(binding.mobile.getText().toString());
//                    request.setS_address(binding.address.getText().toString());
//                    request.setS_country(binding.country.getText().toString());
//                    request.setS_city(binding.city.getText().toString());
//                    request.setS_zipcode(binding.zipcode.getText().toString());
//                    if (binding.swBilling.isChecked()) {
//                        request.setShip_to_another("N");
//                        request.setB_address(binding.address.getText().toString());
//                        request.setB_country(binding.country.getText().toString());
//                        request.setB_city(binding.city.getText().toString());
//                        request.setB_zipcode(binding.zipcode.getText().toString());
//                    } else {
//                        request.setShip_to_another("Y");
//                        request.setB_address(binding.baddress.getText().toString());
//                        request.setB_country(binding.bcountry.getText().toString());
//                        request.setB_city(binding.bcity.getText().toString());
//                        request.setB_zipcode(binding.bzipcode.getText().toString());
//                    }
//                    request.setCompanyId(AppSharedPref.getCompanyId(mContext));
                    request.setCustomerType("C");
                    request.setGuestId(AppSharedPref.getCustomerId(mContext));
                    RetrofitCalls.registerAccount(mContext, SignupTwoFragment.this, request);
                }

//                setFragment();
            }
        });
        return binding.getRoot();
    }

    private void setFragment() {
        Fragment signupThreeFragment = new SignupThreeFragment();
        fragmentManager = getFragmentManager();
        Bundle bundle = getArguments();
        bundle.putString("firstname", binding.firstName.getText().toString());
        bundle.putString("lastname", binding.lastName.getText().toString());
        bundle.putString("mobile1", binding.mobile.getText().toString());
        signupThreeFragment.setArguments(bundle);
        fragmentManager.beginTransaction().add(R.id.fragment, signupThreeFragment).addToBackStack(null).commit();

    }

    @Override
    public void onAttach(Context context) {
        super.onAttach(context);
        this.mContext = context;
    }

    private void setPasswordVisbleListners() {
        binding.ivPassword.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (isPassword) {
                    binding.password.setTransformationMethod(HideReturnsTransformationMethod.getInstance());
                    isPassword = false;
                    binding.ivPassword.setImageDrawable(ContextCompat.getDrawable(mContext, R.drawable.ic_visibility_off_password));
                } else {
                    binding.password.setTransformationMethod(PasswordTransformationMethod.getInstance());
                    isPassword = true;
                    binding.ivPassword.setImageDrawable(ContextCompat.getDrawable(mContext, R.drawable.ic_visibility_password));

                }
            }
        });
        binding.ivConfirmPassword.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (isConfirmPassword) {
                    binding.confirmPassword.setTransformationMethod(HideReturnsTransformationMethod.getInstance());
                    isConfirmPassword = false;
                    binding.ivConfirmPassword.setImageDrawable(ContextCompat.getDrawable(mContext, R.drawable.ic_visibility_off_password));
                } else {
                    binding.confirmPassword.setTransformationMethod(PasswordTransformationMethod.getInstance());
                    isConfirmPassword = true;
                    binding.ivConfirmPassword.setImageDrawable(ContextCompat.getDrawable(mContext, R.drawable.ic_visibility_password));

                }
            }
        });

    }


    private boolean doValidation() {
        if (binding.username.getText().length() < 1 || !EMAIL_PATTERN.matcher(binding.username.getText()).matches()) {
            Helper.showErrorToast(mContext, getString(R.string.enter_valid_email));
            return false;
        } else if (binding.password.getText().length() < 1) {
            Helper.showErrorToast(mContext, getString(R.string.password_error));
            return false;
        } else if (!binding.password.getText().toString().equalsIgnoreCase(binding.confirmPassword.getText().toString())) {
            Helper.showErrorToast(mContext, getString(R.string.confirm_password_does_not));
            return false;
        } else if (binding.firstName.getText().length() < 1) {
            Helper.showErrorToast(mContext, mContext.getString(R.string.fname_is_required));
            return false;
        } else if (binding.lastName.getText().length() < 1) {
            Helper.showErrorToast(mContext, mContext.getString(R.string.lname_is_required));
            return false;
        } else if (binding.mobile.getText().length() < 1) {
            Helper.showErrorToast(mContext, mContext.getString(R.string.telephone_is_required));
            return false;
        }
        return true;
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
}
