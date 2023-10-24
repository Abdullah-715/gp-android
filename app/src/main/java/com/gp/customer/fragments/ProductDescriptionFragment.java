package com.gp.customer.fragments;

import androidx.databinding.DataBindingUtil;

import android.os.Bundle;

import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.gp.customer.R;
import com.gp.customer.activity.BaseActivity;
import com.gp.customer.activity.ViewProductSimple1;
import com.gp.customer.databinding.ActivityDescriptionTabBinding;


public class ProductDescriptionFragment extends Fragment {

    private ActivityDescriptionTabBinding mBinding;
    private ActionBar actionBar;

    public static ProductDescriptionFragment newInstance(String description) {
        ProductDescriptionFragment productDescriptionFragment = new ProductDescriptionFragment();
        Bundle bundle = new Bundle();
        bundle.putString("description", description);
        productDescriptionFragment.setArguments(bundle);
        return productDescriptionFragment;
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        mBinding = DataBindingUtil.inflate(inflater, R.layout.activity_description_tab, container, false);
        mBinding.toolbar.setTitle(R.string.desciption);
        ((AppCompatActivity) getActivity()).setSupportActionBar(mBinding.toolbar);
        actionBar = ((AppCompatActivity) getActivity()).getSupportActionBar();
        if (actionBar != null) {
            actionBar.setDisplayHomeAsUpEnabled(true);
        }
        ((BaseActivity) getActivity()).setToolBarTitle(actionBar, getActivity().getResources().getString(R.string.desciption));
        return mBinding.getRoot();
    }

    @Override
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        String description = getArguments().getString("description");
        if (description == null || description.equalsIgnoreCase(""))
            description = getResources().getString(R.string.no_des_available);

        if (getResources().getBoolean(R.bool.is_right_to_left)) {
            String text;
            text = "<html><body dir=\"rtl\"; style=\"text-align:justify;\">";
            text += description;
            text += "</body></html>";
            mBinding.webView.loadData(text, "text/html; charset=UTF-8", "utf-8");
        } else {
            String text;
            text = "<html><body  style=\"text-align:justify;\">";
            text += description;
            text += "</body></html>";

            mBinding.webView.loadData(text, "text/html", "utf-8");
//            mBinding.webView.loadDataWithBaseURL(null,text , "text/html", "UTF-8", null);
        }
    }

    @Override
    public void onDetach() {
        // use for removing fragment Action Bar
        if (getActivity() instanceof ViewProductSimple1) {
            ViewProductSimple1 obj = (ViewProductSimple1) getActivity();
            ((ViewProductSimple1) getActivity()).setSupportActionBar(obj.toolbar);
            if (obj.actionBar != null) {
                obj.toolbar.setTitle("");
            }
            releaseWebView();
        }
        super.onDetach();
    }

    private void releaseWebView() {

        mBinding.webView.removeAllViews();
        if (mBinding.webView != null) {
            mBinding.webView.setTag(null);
            mBinding.webView.clearHistory();
            mBinding.webView.removeAllViews();
            mBinding.webView.clearView();
            mBinding.webView.destroy();
        }
    }
}
