package com.gp.customer.fragments;


import android.content.Context;
import android.content.Intent;

import androidx.databinding.DataBindingUtil;

import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.gp.customer.R;
import com.gp.customer.activity.MainActivity;
import com.gp.customer.activity.NewSignUpActivity;
import com.gp.customer.databinding.FragmentSignupfourBinding;

/**
 * A simple {@link Fragment} subclass.
 */
public class SignupfourFragment extends Fragment {

    private FragmentSignupfourBinding binding;
    private Context mContext;
    private FragmentManager fragmentManager;

    public SignupfourFragment() {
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
        binding = DataBindingUtil.inflate(inflater, R.layout.fragment_signupfour, container, false);
        binding.tvVerify.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(mContext, MainActivity.class);
//        intent.putExtra("homePageResponse", response);
                intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TASK | Intent.FLAG_ACTIVITY_NEW_TASK);
                startActivity(intent);
                ((NewSignUpActivity) mContext).finish();
            }
        });
        return binding.getRoot();
    }


}
