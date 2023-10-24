package com.gp.customer.fragments;

import android.annotation.SuppressLint;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Bundle;

import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TableLayout;
import android.widget.TableRow;
import android.widget.TextView;

import com.gp.customer.R;
import com.gp.customer.activity.BaseActivity;
import com.gp.customer.model.FeatureValue;
import com.gp.customer.model.ProductFeature;

import java.util.ArrayList;
import java.util.List;

@SuppressLint("ValidFragment")
public class FeaturedTab extends Fragment {

    ArrayList<ProductFeature> feature;

    @SuppressLint("ValidFragment")
    public FeaturedTab(List<ProductFeature> feature) {

        this.feature = (ArrayList<ProductFeature>) feature;
    }

    @Override
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View v = null;
        TableLayout convertView = null;
        try {
            v = inflater.inflate(R.layout.activity_featured_tab, null);
            convertView = v.findViewById(R.id.feature_layout);
            Log.d("feature", feature + "");

            if (feature != null) {
                Log.d("feature", feature.size() + "");
                for (int noOfCategoriesFeature = 0; noOfCategoriesFeature < feature.size(); noOfCategoriesFeature++) {

                    List<FeatureValue> featureValues = feature.get(noOfCategoriesFeature).getValues();
                    TextView category = new TextView(getActivity());
                    category.setText(feature.get(noOfCategoriesFeature).getDescription());
                    category.setTextSize(16f);
                    category.setTypeface(category.getTypeface(), Typeface.BOLD);

                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                        category.setTextColor(getActivity().getColor(R.color.accent_color));
                    } else {
                        category.setTextColor(Color.parseColor("#26c6da"));
                    }
                    convertView.addView(category);

                    for (int noOfLabelValuePair = 0; noOfLabelValuePair < featureValues.size(); noOfLabelValuePair++) {
                        TableRow row1 = new TableRow(getActivity());
                        row1.setLayoutParams(new TableLayout.LayoutParams(TableLayout.LayoutParams.MATCH_PARENT,
                                TableLayout.LayoutParams.WRAP_CONTENT));
                        TextView tv = new TextView(getActivity());
                        tv.setLayoutParams(new TableRow.LayoutParams(TableRow.LayoutParams.WRAP_CONTENT,
                                TableRow.LayoutParams.WRAP_CONTENT));
                        tv.setPadding(10, 5, 5, 5);
                        TextView tv1 = new TextView(getActivity());
                        tv1.setLayoutParams(new TableRow.LayoutParams(TableRow.LayoutParams.WRAP_CONTENT,
                                TableRow.LayoutParams.WRAP_CONTENT));
                        tv1.setPadding(5, 5, 5, 5);
                        tv.setTextSize(14);
                        tv1.setTextSize(14);
                        tv.setText(featureValues.get(noOfLabelValuePair).getName());
                        tv1.setText(featureValues.get(noOfLabelValuePair).getValue());
                        row1.addView(tv);
                        row1.addView(tv1);
                        convertView.addView(row1);
                    }
                    LinearLayout line = new LinearLayout(getActivity());
                    line.setMinimumHeight(1);
                    line.setBackgroundColor(Color.GRAY);
                    TableLayout.LayoutParams params1 = new TableLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.MATCH_PARENT);
                    params1.setMargins(1, 10, 1, 20);
                    line.setLayoutParams(params1);
                    convertView.addView(line);
                }
            } else {
                convertView.setVisibility(View.VISIBLE);
            }
        } catch (Exception e) {
            e.printStackTrace();
            BaseActivity.trackerObject.trackException(e, getActivity());
        }

        return v;
    }
}
