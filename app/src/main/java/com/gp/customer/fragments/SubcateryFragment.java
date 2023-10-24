package com.gp.customer.fragments;

import android.content.Context;

import androidx.databinding.DataBindingUtil;

import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.google.gson.Gson;
import com.gp.customer.MyLinearLayoutManager;
import com.gp.customer.R;
import com.gp.customer.adapters.SubCategoryExpandableRecyclerAdapter;
import com.gp.customer.connection.RetrofitCalls;
import com.gp.customer.connection.RetrofitCustomCallback;
import com.gp.customer.databinding.SubcategoryFragmentListBinding;
import com.gp.customer.helper.Helper;
import com.gp.customer.model.main.Category;
import com.gp.customer.model.main.SubCategoryModel;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/**
 * Created by aman.gupta on 15/1/16.
 */

public class SubcateryFragment extends Fragment implements Callback<SubCategoryModel>, RetrofitCustomCallback.RetrofitCallback {

    Category category;
    private Context mContext;
    private String categoryId;
    private SubcategoryFragmentListBinding fragmentLayout;

    public static SubcateryFragment newInstance(int index, String categoryList) {

        SubcateryFragment myFragment = new SubcateryFragment();
        Bundle args = new Bundle();
        args.putInt("index", index);
        args.putString("categoryList", categoryList);
        myFragment.setArguments(args);
        return myFragment;
    }

    public static SubcateryFragment newInstance(Category category) {
        SubcateryFragment myFragment = new SubcateryFragment();
        Bundle args = new Bundle();
        args.putParcelable("category", category);
        myFragment.setArguments(args);
        return myFragment;
    }

    @Override
    public void onAttach(Context context) {
        super.onAttach(context);
        mContext = context;
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        fragmentLayout = DataBindingUtil.inflate(inflater, R.layout.subcategory_fragment_list, container, false);
        return fragmentLayout.getRoot();
    }

    @Override
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        category = getArguments().getParcelable("category");
        categoryId = category.getCategoryId();
        RetrofitCalls.getCategoryById(mContext, this, this, categoryId);
    }

    @Override
    public void onSuccess(String response) {
        SubCategoryModel subcategory = new Gson().fromJson(response, SubCategoryModel.class);
        if (getContext() != null)
            setRecyclerData(subcategory);
    }

    @Override
    public void onResponse(Call<SubCategoryModel> call, Response<SubCategoryModel> response) {
        SubCategoryModel subcategory = response.body();
        if (getContext() != null)
            setRecyclerData(subcategory);
    }

    @Override
    public void onFailure(Call<SubCategoryModel> call, Throwable t) {
        if (getContext() != null)
            Helper.showErrorToast(mContext, getString(R.string.sorry_server_error));
        t.printStackTrace();
    }

    public void setRecyclerData(SubCategoryModel subcategory) {
        Category category = new Category();
        category.setCategory(getString(R.string.all) + " " + this.category.getCategory());
        category.setCategoryId(this.category.getCategoryId());
        category.setImages(this.category.getImages());
        category.setThumbnail(this.category.getThumbnail());
        List<Category> subcategories = new ArrayList<>();
        subcategories.add(category);
        if (subcategory != null) {
            Log.d("TAG", "setRecyclerData: id=" + this.category.getCategoryId() + " size =" + subcategory.getCategories().size());
            subcategories.addAll(subcategory.getCategories());
        }
        RecyclerView.LayoutManager layoutManager = new MyLinearLayoutManager(getActivity());
        fragmentLayout.progressBar.setVisibility(View.GONE);
//        fragmentLayout.recyclerview.setLayoutManager(layoutManager);
        fragmentLayout.recyclerview.setLayoutManager(new GridLayoutManager(mContext, 2));
//        fragmentLayout.recyclerview.setAdapter(new GridNavDrawerCategoryAdapter(mContext, subcategories));
        fragmentLayout.recyclerview.setAdapter(new SubCategoryExpandableRecyclerAdapter(mContext, subcategories));
        fragmentLayout.recyclerview.setSelected(true);
    }
}
