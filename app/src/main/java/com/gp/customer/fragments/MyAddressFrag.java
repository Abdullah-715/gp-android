package com.gp.customer.fragments;

import android.content.Context;

import androidx.databinding.DataBindingUtil;

import android.net.Uri;
import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.gp.customer.R;
import com.gp.customer.connection.RetrofitCalls;
import com.gp.customer.databinding.FragmentMyAddressBinding;
import com.gp.customer.handler.dashboard.DashbordHandler;
import com.gp.customer.model.dashboard.EditAddressModel;
import com.gp.customer.model.dashboard.Profiles;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;


public class MyAddressFrag extends Fragment implements Callback<Profiles> {
    private static final String ARG_PARAM1 = "param1";
    private static final String ARG_PARAM2 = "param2";

    private String mParam1;
    private String mParam2;

    private FragmentMyAddressBinding fragmentBinding;
    private Context myFragmentContext;
    private Profiles addressModel;

    public MyAddressFrag() {
    }

    public static MyAddressFrag newInstance(String param1, String param2) {
        MyAddressFrag fragment = new MyAddressFrag();
        Bundle args = new Bundle();
        args.putString(ARG_PARAM1, param1);
        args.putString(ARG_PARAM2, param2);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            mParam1 = getArguments().getString(ARG_PARAM1);
            mParam2 = getArguments().getString(ARG_PARAM2);
        }
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        fragmentBinding = DataBindingUtil.inflate(inflater, R.layout.fragment_my_address, container, false);
        myFragmentContext = getActivity();
        fragmentBinding.setIsGetResponse(false);
        getActivity().setTitle(getString(R.string.myaddress));
        RetrofitCalls.getAccountAndAddressInfo(myFragmentContext, this);
        return fragmentBinding.getRoot();
    }

    public void onButtonPressed(Uri uri) {
        fragmentBinding.setIsGetResponse(false);
        RetrofitCalls.getAccountAndAddressInfo(myFragmentContext, this);
    }

    @Override
    public void onResume() {
        fragmentBinding.setIsGetResponse(false);
        RetrofitCalls.getAccountAndAddressInfo(myFragmentContext, this);
        super.onResume();
    }

    @Override
    public void onAttach(Context context) {
        super.onAttach(context);
        getActivity().setTitle(getString(R.string.myaddress));
    }

    @Override
    public void onDetach() {
        super.onDetach();
    }

    @Override
    public void onResponse(Call<Profiles> call, Response<Profiles> response) {
        addressModel = response.body();
        EditAddressModel editAddressModel = new EditAddressModel();
        editAddressModel.setBillingAddress(addressModel.getBillingAddress());
        editAddressModel.setShippingAddress(addressModel.getShippingAddress());
        fragmentBinding.setAddressModel(editAddressModel);
        fragmentBinding.setIsGetResponse(true);
        fragmentBinding.setHandler(new DashbordHandler(myFragmentContext));
    }

    @Override
    public void onFailure(Call<Profiles> call, Throwable t) {
        t.printStackTrace();
    }
}
