package com.gp.customer.fragments;


import androidx.databinding.DataBindingUtil;

import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.GridLayoutManager;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.gp.customer.activity.MainActivity;
import com.gp.customer.adapters.GridNavDrawerCategoryAdapter;
import com.google.gson.Gson;
import com.gp.customer.R;
import com.gp.customer.connection.RetrofitCalls;
import com.gp.customer.connection.RetrofitCustomCallback;
import com.gp.customer.databinding.FragmentCategoriesBinding;
import com.gp.customer.model.main.HomepageData;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/**
 * A simple {@link Fragment} subclass.
 */
public class CategoriesFragment extends Fragment implements Callback<HomepageData>, RetrofitCustomCallback.RetrofitCallback {


    public HomepageData mainData;
    private FragmentActivity mContext;
    private FragmentCategoriesBinding mainBinding;
    private Call<HomepageData> call;


    public CategoriesFragment() {
        // Required empty public constructor
    }


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        mainBinding = DataBindingUtil.inflate(inflater, R.layout.fragment_categories, container, false);
        mContext = getActivity();
        mainBinding.setIsLoading(true);
        if (((MainActivity) mContext).categoriesList != null && ((MainActivity) mContext).categoriesList.size() > 0)
            setAdapter();
        else
            getHomepageData();
        getActivity().setTitle(getString(R.string.categories));

        return mainBinding.getRoot();
    }

    public void getHomepageData() {
        call = RetrofitCalls.getHomePage(mContext, CategoriesFragment.this, CategoriesFragment.this);
    }

    private void setAdapter() {
        mainBinding.setIsLoading(false);
        mainBinding.rvCategories.setLayoutManager(new GridLayoutManager(mContext, 2));
        mainBinding.rvCategories.setAdapter(new GridNavDrawerCategoryAdapter(mContext, ((MainActivity) mContext).categoriesList));

    }

    private void afterAPIResponse(String result) {
        mainBinding.setIsLoading(false);
        mainData = (new Gson()).fromJson(result, HomepageData.class);
        if (mainData != null) {
            setAdapter();
        }
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        if (call != null) {
            call.cancel();
        }
    }


    @Override
    public void onResponse(Call<HomepageData> call, Response<HomepageData> response) {
        if (response.isSuccessful() && response.body() != null) {
            Gson gson = new Gson();
            afterAPIResponse(gson.toJson(response.body()));
        }
    }

    @Override
    public void onFailure(Call<HomepageData> call, Throwable t) {

    }

    @Override
    public void onSuccess(String response) {
        afterAPIResponse(response);

    }
}
