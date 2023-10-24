package com.gp.customer.fragments;


import android.app.Activity;
import android.content.Context;
import android.content.Intent;

import androidx.databinding.DataBindingUtil;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.core.content.ContextCompat;

import android.text.Html;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.TextView;

import com.gp.customer.R;
import com.gp.customer.SweetAlertDialogUtil;
import com.gp.customer.activity.MainActivity;
import com.gp.customer.activity.NewSignUpActivity;
import com.gp.customer.connection.RetrofitCalls;
import com.gp.customer.databinding.FragmentSignupThreeBinding;
import com.gp.customer.helper.AppSharedPref;
import com.gp.customer.helper.Helper;
import com.gp.customer.model.login.LoginResponse;
import com.gp.customer.model.requestmodel.RegisterAccountRequest;

import cn.pedant.SweetAlert.SweetAlertDialog;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/**
 * A simple {@link Fragment} subclass.
 */
public class SignupThreeFragment extends Fragment implements Callback<LoginResponse> {


    private Context mContext;
    private FragmentSignupThreeBinding binding;
    private FragmentManager fragmentManager;
    private SweetAlertDialogUtil progressDialog;
    private RegisterAccountRequest request;

    public SignupThreeFragment() {
        // Required empty public constructor
    }

    @Override
    public void onAttach(Context context) {
        super.onAttach(context);
        this.mContext = context;
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        binding = DataBindingUtil.inflate(inflater, R.layout.fragment_signup_three, container, false);
        binding.tvRegister.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (doValidation()) {
                    Bundle bundle = getArguments();
                    progressDialog = new SweetAlertDialogUtil(mContext);
                    progressDialog.loading(mContext.getString(R.string.please_wait));
                    request = new RegisterAccountRequest();
                    request.setEmail(bundle.getString("email"));
                    request.setPassword(bundle.getString("password"));
                    request.setConfirmPassword(bundle.getString("password"));
                    request.setFirstname(bundle.getString("firstname"));
                    request.setLastname(bundle.getString("lastname"));
                    request.setPhone(bundle.getString("mobile1"));
                    request.setS_address(binding.address.getText().toString());
                    request.setS_country(binding.country.getText().toString());
                    request.setS_city(binding.city.getText().toString());
                    request.setS_zipcode(binding.zipcode.getText().toString());
                    if (binding.swBilling.isChecked()) {
                        request.setShip_to_another("N");
                        request.setB_address(binding.address.getText().toString());
                        request.setB_country(binding.country.getText().toString());
                        request.setB_city(binding.city.getText().toString());
                        request.setB_zipcode(binding.zipcode.getText().toString());
                    } else {
                        request.setShip_to_another("Y");
                        request.setB_address(binding.baddress.getText().toString());
                        request.setB_country(binding.bcountry.getText().toString());
                        request.setB_city(binding.bcity.getText().toString());
                        request.setB_zipcode(binding.bzipcode.getText().toString());
                    }
                    request.setCompanyId(AppSharedPref.getCompanyId(mContext));
                    request.setCustomerType("C");
                    request.setGuestId(AppSharedPref.getCustomerId(mContext));
                    RetrofitCalls.registerAccount(mContext, SignupThreeFragment.this, request);
                }
            }
        });
        binding.swBilling.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                if (isChecked) {
                    binding.llBillingAddress.setVisibility(View.GONE);
                } else {
                    binding.llBillingAddress.setVisibility(View.VISIBLE);
                    setBillingAddressData();
                }
            }
        });
        setTermText();
        return binding.getRoot();
    }

    private void setBillingAddressData() {
        binding.baddress.setText(binding.address.getText());
        binding.bcity.setText(binding.city.getText());
        binding.bcountry.setText(binding.country.getText());
        binding.bzipcode.setText(binding.zipcode.getText());
    }

    private void setTermText() {

        SpannableString SpanString = new SpannableString(
                "I have read and accepted Juglo’s terms & conditions and I consent to Juglo’s privacy policy.");

        ClickableSpan teremsAndCondition = new ClickableSpan() {
            @Override
            public void onClick(View textView) {

/*
                Intent mIntent = new Intent(SignUp.this, CommonWebView.class);
                mIntent.putExtra("isTermsAndCondition", true);
                startActivity(mIntent);*/

            }

            @Override
            public void updateDrawState(@NonNull TextPaint ds) {
                ds.setUnderlineText(false);
            }
        };

        // Character starting from 32 - 45 is Terms and condition.
        // Character starting from 49 - 63 is privacy policy.

        ClickableSpan privacy = new ClickableSpan() {
            @Override
            public void onClick(View textView) {
/*
                Intent mIntent = new Intent(SignUp.this, CommonWebView.class);
                mIntent.putExtra("isPrivacyPolicy", true);
                startActivity(mIntent);*/

            }

            @Override
            public void updateDrawState(@NonNull TextPaint ds) {
                super.updateDrawState(ds);
                ds.setUnderlineText(false);
            }
        };

        SpanString.setSpan(teremsAndCondition, 33, 51, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
        SpanString.setSpan(privacy, 77, 91, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);

        SpanString.setSpan(new ForegroundColorSpan(ContextCompat.getColor(mContext, R.color.accent_color)), 33, 51, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
        SpanString.setSpan(new ForegroundColorSpan(ContextCompat.getColor(mContext, R.color.accent_color)), 77, 91, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
        binding.tvTerm.setMovementMethod(LinkMovementMethod.getInstance());
        binding.tvTerm.setText(SpanString, TextView.BufferType.SPANNABLE);
        binding.tvTerm.setSelected(true);
    }


    private void setFragment() {
        Fragment signupfourFragment = new SignupfourFragment();
        fragmentManager = getFragmentManager();
        fragmentManager.beginTransaction().replace(R.id.fragment, signupfourFragment).addToBackStack(null).commit();

    }

    private boolean doValidation() {
        if (binding.address.getText().length() < 1) {
            Helper.showErrorToast(mContext, "Enter valid address.");
            return false;
        } else if (binding.country.getText().length() < 1) {
            Helper.showErrorToast(mContext, "Enter your country.");
            return false;
        } else if (binding.city.getText().length() < 1) {
            Helper.showErrorToast(mContext, "Enter your city.");
            return false;
        } else if (binding.zipcode.getText().length() < 1) {
            Helper.showErrorToast(mContext, "Enter your zip code.");
            return false;
        } else if (!binding.swBilling.isChecked()) {
            if (binding.baddress.getText().length() < 1) {
                Helper.showErrorToast(mContext, "Enter valid billing address.");
                return false;
            } else if (binding.bcountry.getText().length() < 1) {
                Helper.showErrorToast(mContext, "Enter your billing country.");
                return false;
            } else if (binding.bcity.getText().length() < 1) {
                Helper.showErrorToast(mContext, "Enter your billing city.");
                return false;
            } else if (binding.bzipcode.getText().length() < 1) {
                Helper.showErrorToast(mContext, "Enter your billing zip code.");
                return false;
            } else if (!binding.cbTerm.isChecked()) {
                Helper.showErrorToast(mContext, "Please check our term and services.");
                return false;
            }
            return true;
        } else if (!binding.cbTerm.isChecked()) {
            Helper.showErrorToast(mContext, "Please check our term and services.");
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
