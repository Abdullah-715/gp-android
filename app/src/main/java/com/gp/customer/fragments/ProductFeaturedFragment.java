package com.gp.customer.fragments;

import android.annotation.SuppressLint;

import androidx.databinding.DataBindingUtil;

import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Bundle;

import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import android.widget.TableLayout;
import android.widget.TableRow;
import android.widget.TextView;

import com.gp.customer.R;
import com.gp.customer.activity.BaseActivity;
import com.gp.customer.activity.ViewProductSimple1;
import com.gp.customer.databinding.ActivityFeaturedTabBinding;
import com.gp.customer.model.FeatureValue;
import com.gp.customer.model.ProductFeature;

import java.util.ArrayList;
import java.util.List;

/**
 * Created by ashwini.gupta on 18/2/17.
 */

public class ProductFeaturedFragment extends Fragment {
    ArrayList<ProductFeature> feature;
    ActivityFeaturedTabBinding featureTabBinder;
    private ActionBar actionBar;

    @SuppressLint("ValidFragment")
//    public ProductFeaturedFragment(List<ProductFeature> feature) {
//
//        this.feature = (ArrayList<ProductFeature>) feature;
//    }
    public static ProductFeaturedFragment newInstance(List<ProductFeature> feature) {
        ProductFeaturedFragment featuredFragment = new ProductFeaturedFragment();
        featuredFragment.feature = (ArrayList<ProductFeature>) feature;
        return featuredFragment;
    }

    @Override
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {

        featureTabBinder = DataBindingUtil.inflate(inflater, R.layout.activity_featured_tab, container, false);
        ((AppCompatActivity) getActivity()).setSupportActionBar(featureTabBinder.toolbar);
        actionBar = ((AppCompatActivity) getActivity()).getSupportActionBar();
        if (actionBar != null) {
            actionBar.setDisplayHomeAsUpEnabled(true);
        }
        ((BaseActivity) getActivity()).setToolBarTitle(actionBar, getString(R.string.product_feature_title));
        return featureTabBinder.getRoot();
    }

    @Override
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);

        if (feature != null) {
            Log.d("feature", feature.size() + "");
            for (int noOfCategoriesFeature = 0; noOfCategoriesFeature < feature.size(); noOfCategoriesFeature++) {

                List<FeatureValue> featureValues = feature.get(noOfCategoriesFeature).getValues();
                List<String> multiTypeValues = feature.get(noOfCategoriesFeature).getValueMultiple();
                if (featureValues != null && feature.get(noOfCategoriesFeature).getFeatureType().equalsIgnoreCase("G")) {
                    TextView category = new TextView(getActivity());
                    category.setText(feature.get(noOfCategoriesFeature).getDescription());
                    category.setTextSize(16f);
                    category.setTypeface(category.getTypeface(), Typeface.BOLD);

                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                        category.setTextColor(getActivity().getColor(R.color.accent_color));
                    } else {
                        category.setTextColor(Color.parseColor("#26c6da"));
                    }
                    featureTabBinder.featureLayout.addView(category);

                    for (int noOfLabelValuePair = 0; noOfLabelValuePair < featureValues.size(); noOfLabelValuePair++) {
                        TableRow row1 = new TableRow(getActivity());
                        row1.setLayoutParams(new TableLayout.LayoutParams(TableLayout.LayoutParams.MATCH_PARENT,
                                TableLayout.LayoutParams.WRAP_CONTENT));
                        TextView tv = new TextView(getActivity());
                        tv.setLayoutParams(new TableRow.LayoutParams(TableRow.LayoutParams.WRAP_CONTENT,
                                TableRow.LayoutParams.WRAP_CONTENT));
                        tv.setPadding(10, 5, 5, 5);
                        tv.setTextSize(14);
                        tv.setText(featureValues.get(noOfLabelValuePair).getName());
                        row1.addView(tv);

                        if (featureValues.get(noOfLabelValuePair).getValues() == null) {

                            if (!featureValues.get(noOfLabelValuePair).getFeatureType().equalsIgnoreCase("C")) {
                                TextView tv1 = new TextView(getActivity());
                                tv1.setLayoutParams(new TableRow.LayoutParams(TableRow.LayoutParams.WRAP_CONTENT,
                                        TableRow.LayoutParams.WRAP_CONTENT));
                                tv1.setPadding(5, 5, 5, 5);
                                tv1.setTextSize(14);
                                tv1.setText(featureValues.get(noOfLabelValuePair).getValue());
                                row1.addView(tv1);
                            } else {
                                CheckBox chk = new CheckBox(getActivity());
                                chk.setLayoutParams(new TableRow.LayoutParams(TableRow.LayoutParams.WRAP_CONTENT,
                                        TableRow.LayoutParams.WRAP_CONTENT));
                                if (featureValues.get(noOfLabelValuePair).getValue().equalsIgnoreCase("Y")) {
                                    chk.setChecked(true);
                                } else {
                                    chk.setChecked(false);
                                }
                                chk.setClickable(false);
                                row1.addView(chk);
                            }
                        } else {
                            LinearLayout ll = new LinearLayout(getActivity());
                            ll.setLayoutParams(new TableRow.LayoutParams(TableRow.LayoutParams.WRAP_CONTENT,
                                    TableRow.LayoutParams.WRAP_CONTENT));
                            row1.addView(ll);
                            ll.setOrientation(LinearLayout.VERTICAL);
                            for (int i = 0; i < featureValues.get(noOfLabelValuePair).getValues().size(); i++) {

                                CheckBox chk = new CheckBox(getActivity());
                                chk.setLayoutParams(new LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT,
                                        LinearLayout.LayoutParams.WRAP_CONTENT));
                                chk.setChecked(true);
                                chk.setClickable(false);
                                chk.setTextSize(14);
                                chk.setText(featureValues.get(noOfLabelValuePair).getValues().get(i));
                                ll.addView(chk);
                            }
                        }
                        featureTabBinder.featureLayout.addView(row1);
                    }
                    LinearLayout line = new LinearLayout(getActivity());
                    line.setMinimumHeight(1);
                    line.setBackgroundColor(Color.GRAY);
                    TableLayout.LayoutParams params1 = new TableLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.MATCH_PARENT);
                    params1.setMargins(1, 10, 1, 20);
                    line.setLayoutParams(params1);
                    featureTabBinder.featureLayout.addView(line);
                } else if (multiTypeValues != null && feature.get(noOfCategoriesFeature).getFeatureType().equalsIgnoreCase("M")) {
                    TableRow row1 = new TableRow(getActivity());
                    row1.setLayoutParams(new TableLayout.LayoutParams(TableLayout.LayoutParams.MATCH_PARENT,
                            TableLayout.LayoutParams.WRAP_CONTENT));
                    TextView tv = new TextView(getActivity());
                    tv.setLayoutParams(new TableRow.LayoutParams(TableRow.LayoutParams.WRAP_CONTENT,
                            TableRow.LayoutParams.WRAP_CONTENT));
                    tv.setPadding(10, 5, 5, 5);
                    tv.setTextSize(14);
                    tv.setText(feature.get(noOfCategoriesFeature).getDescription());
                    row1.addView(tv);


                    LinearLayout ll = new LinearLayout(getActivity());
                    ll.setLayoutParams(new TableRow.LayoutParams(TableRow.LayoutParams.WRAP_CONTENT,
                            TableRow.LayoutParams.WRAP_CONTENT));
                    row1.addView(ll);
                    ll.setOrientation(LinearLayout.VERTICAL);
                    for (int i = 0; i < multiTypeValues.size(); i++) {

                        CheckBox chk = new CheckBox(getActivity());
                        chk.setLayoutParams(new LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT,
                                LinearLayout.LayoutParams.WRAP_CONTENT));
                        chk.setChecked(true);
                        chk.setClickable(false);
                        chk.setTextSize(14);
                        chk.setText(multiTypeValues.get(i));
                        ll.addView(chk);
                    }
                    featureTabBinder.featureLayout.addView(row1);

                } else {
                    TableRow row1 = new TableRow(getActivity());
                    row1.setLayoutParams(new TableLayout.LayoutParams(TableLayout.LayoutParams.MATCH_PARENT,
                            TableLayout.LayoutParams.WRAP_CONTENT));
                    TextView tv = new TextView(getActivity());
                    tv.setLayoutParams(new TableRow.LayoutParams(TableRow.LayoutParams.WRAP_CONTENT,
                            TableRow.LayoutParams.WRAP_CONTENT));
                    tv.setPadding(10, 5, 5, 5);
                    tv.setTextSize(14);
                    tv.setText(feature.get(noOfCategoriesFeature).getDescription());
                    row1.addView(tv);

                    if (!feature.get(noOfCategoriesFeature).getFeatureType().equalsIgnoreCase("C")) {
                        TextView tv1 = new TextView(getActivity());
                        tv1.setLayoutParams(new TableRow.LayoutParams(TableRow.LayoutParams.WRAP_CONTENT,
                                TableRow.LayoutParams.WRAP_CONTENT));
                        tv1.setPadding(5, 5, 5, 5);
                        tv1.setTextSize(14);
                        tv1.setText(feature.get(noOfCategoriesFeature).getValue());
                        row1.addView(tv1);
                    } else {
                        CheckBox chk = new CheckBox(getActivity());
                        chk.setLayoutParams(new TableRow.LayoutParams(TableRow.LayoutParams.WRAP_CONTENT,
                                TableRow.LayoutParams.WRAP_CONTENT));
                        if (feature.get(noOfCategoriesFeature).getValue().equalsIgnoreCase("Y")) {
                            chk.setChecked(true);
                        } else {
                            chk.setChecked(false);
                        }
                        chk.setClickable(false);
                        row1.addView(chk);
                    }
                    featureTabBinder.featureLayout.addView(row1);
                }
            }
        } else {
            featureTabBinder.noFeaturedList.setVisibility(View.VISIBLE);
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
        }
        super.onDetach();
    }
}

