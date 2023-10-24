package com.gp.customer.fragments;


import android.content.Context;
import android.content.Intent;

import androidx.databinding.DataBindingUtil;

import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.core.content.ContextCompat;

import android.text.method.HideReturnsTransformationMethod;
import android.text.method.PasswordTransformationMethod;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.gp.customer.R;
import com.gp.customer.activity.NewLoginActivity;
import com.gp.customer.activity.NewSignUpActivity;
import com.gp.customer.databinding.FragmentSignupOneBinding;
import com.gp.customer.helper.Helper;

import java.util.regex.Pattern;

/**
 * A simple {@link Fragment} subclass.
 */
public class SignupOneFragment extends Fragment {

    public static final Pattern EMAIL_PATTERN = Pattern.compile("^[_A-Za-z0-9-\\+]+(\\.[_A-Za-z0-9-]+)*@" + "[A-Za-z0-9-]+(\\.[A-Za-z0-9]+)*(\\.[A-Za-z]{2,})$");
    private FragmentSignupOneBinding binding;
    private Context mContext;
    private Fragment fragment;
    private FragmentManager fragmentManager;
    private boolean isPassword = true, isConfirmPassword = true;

    public SignupOneFragment() {
        // Required empty public constructor
    }


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        binding = DataBindingUtil.inflate(inflater, R.layout.fragment_signup_one, container, false);

        setPasswordVisbleListners();
        binding.tvNext.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (doValidation())
                    setFragment();
            }
        });

        binding.loginPage.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                mContext.startActivity(new Intent(mContext, NewLoginActivity.class).addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK));
                ((NewSignUpActivity) mContext).finish();
            }
        });

        return binding.getRoot();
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
            Helper.showErrorToast(mContext, "Enter valid email address.");
            return false;
        } else if (binding.password.getText().length() < 1) {
            Helper.showErrorToast(mContext, "Enter valid password.");
            return false;
        } else if (!binding.password.getText().toString().equalsIgnoreCase(binding.confirmPassword.getText().toString())) {
            Helper.showErrorToast(mContext, "Enter password and confirm password same.");
            return false;
        }
        return true;
    }

    private void setFragment() {
        Fragment signupTwoFragment = new SignupTwoFragment();
        fragmentManager = getFragmentManager();
        Bundle bundle = new Bundle();
        bundle.putString("email", binding.username.getText().toString());
        bundle.putString("password", binding.confirmPassword.getText().toString());
        signupTwoFragment.setArguments(bundle);
        fragmentManager.beginTransaction().add(R.id.fragment, signupTwoFragment).addToBackStack(null).commit();

    }

    @Override
    public void onAttach(Context context) {
        super.onAttach(context);
        this.mContext = context;
    }
}
