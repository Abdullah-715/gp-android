package com.gp.customer.activity;

import androidx.databinding.DataBindingUtil;

import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;

import com.gp.customer.R;
import com.gp.customer.databinding.ActivityNewSignUpBinding;
import com.gp.customer.fragments.SignupTwoFragment;

public class NewSignUpActivity extends BaseActivity {


    public ActivityNewSignUpBinding binding;
    private FragmentManager fragmentManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = DataBindingUtil.setContentView(this, R.layout.activity_new_sign_up);
        setSupportActionBar(binding.toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setHomeButtonEnabled(true);
        getFragment();
    }

    private void getFragment() {
        SignupTwoFragment fragment = new SignupTwoFragment();
        fragmentManager = getSupportFragmentManager();
        fragmentManager.beginTransaction().replace(R.id.fragment, fragment).addToBackStack(null).commit();
    }

    @Override
    public void onBackPressed() {
        Fragment fragment = getSupportFragmentManager().findFragmentById(R.id.fragment);

        if (!(fragment instanceof SignupTwoFragment)) {
            if (fragment instanceof SignupTwoFragment) {
                finish();
            } else {
                getSupportFragmentManager().popBackStack();
            }
        } else {
            finish();
        }
    }

}
