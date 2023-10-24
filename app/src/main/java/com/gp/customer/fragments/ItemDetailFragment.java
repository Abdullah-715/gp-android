package com.gp.customer.fragments;

import android.app.Fragment;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.CompoundButton.OnCheckedChangeListener;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.gp.customer.FilterData;
import com.gp.customer.R;
import com.gp.customer.activity.CategoryActivity;
import com.gp.customer.model.category.Filter;
import com.gp.customer.model.category.Range;
import com.gp.customer.model.category.Variant;
import com.yahoo.mobile.client.android.util.rangeseekbar.RangeSeekBar;

import java.util.List;


public class ItemDetailFragment extends Fragment {
    /**
     * The fragment argument representing the item ID that this fragment
     * represents.
     */
    public static final String ARG_ITEM_ID = "item_id";

    /**
     * The dummy content this fragment is presenting.
     */
    private Integer mItem;
    private String filterId;


    /**
     * Mandatory empty constructor for the fragment manager to instantiate the
     * fragment (e.g. upon screen orientation changes).
     */
    public ItemDetailFragment() {
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        if (getArguments().containsKey(ARG_ITEM_ID)) {
            // Load the dummy content specified by the fragment
            // arguments. In a real-world scenario, use a Loader
            // to load content from a content provider.
            mItem = FilterData.ITEM_MAP.get(getArguments().getString(ARG_ITEM_ID));
        }
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View rootView = inflater.inflate(R.layout.fragment_item_detail, container, false);

        LinearLayout layout = rootView.findViewById(R.id.item_detail_layout);
        // Show the dummy content as text in a TextView.
        if (mItem != null) {
            final Filter mainlabel;
//            try {
            mainlabel = CategoryActivity.layernavigation.get(mItem);
            List<Variant> option = mainlabel.getVariants();
            filterId = mainlabel.getFilterId();

            if (option.size() == 0) {

                View priceView = inflater.inflate(R.layout.price_range, layout, false);

                final RangeSeekBar<Integer> seekBar = new RangeSeekBar<Integer>(getActivity());
                Range rangeOption = mainlabel.getRange();
                final EditText min = priceView.findViewById(R.id.minValue);
                final EditText max = priceView.findViewById(R.id.maxValue);
                ((TextView) priceView.findViewById(R.id.currencySymbol_min)).setText(CategoryActivity.currencySymbol);
                ((TextView) priceView.findViewById(R.id.currencySymbol_max)).setText(CategoryActivity.currencySymbol);

                min.setFocusable(true);
                min.setFocusableInTouchMode(true); // user touches widget on phone with touch screen
                min.setClickable(true);
                min.setPressed(true);
                //min.setKeyListener(null);

                max.setFocusable(true);
                max.setFocusableInTouchMode(true); // user touches widget on phone with touch screen
                max.setClickable(true);
                max.setPressed(true);
                //  max.setKeyListener(null);
                min.addTextChangedListener(new TextWatcher() {
                    @Override
                    public void beforeTextChanged(CharSequence s, int start, int count, int after) {

                    }

                    @Override
                    public void onTextChanged(CharSequence s, int start, int before, int count) {

                    }

                    @Override
                    public void afterTextChanged(Editable s) {
                        Integer minValue = (int) (rangeOption.getMin());
                        if (!min.getText().toString().isEmpty()) {
                            minValue = Integer.parseInt(min.getText().toString());
                        }
                        Integer maxValue = (int) (rangeOption.getMax());
                        if (!max.getText().toString().isEmpty()) {
                            maxValue = Integer.parseInt(max.getText().toString());
                        }
                        if (minValue < (int) (rangeOption.getMin())) {
                            minValue = (int) (rangeOption.getMin());
                            min.setText(rangeOption.getMin() + "");
                        }
                        if (maxValue < minValue) {
                            minValue = maxValue;
                            min.setText(minValue + "");
                        }
                        String hashSet = filterId + "-" + minValue + "-" + maxValue + "-" + CategoryActivity.currencyCode;
                        CategoryActivity.filterDataHashMap.put(filterId, hashSet);
                        seekBar.setSelectedMinValue(minValue);
                        seekBar.setSelectedMaxValue(maxValue);
                    }
                });
                max.addTextChangedListener(new TextWatcher() {
                    @Override
                    public void beforeTextChanged(CharSequence s, int start, int count, int after) {

                    }

                    @Override
                    public void onTextChanged(CharSequence s, int start, int before, int count) {

                    }

                    @Override
                    public void afterTextChanged(Editable s) {
                        Integer minValue = (int) (rangeOption.getMin());
                        if (!min.getText().toString().isEmpty()) {
                            minValue = Integer.parseInt(min.getText().toString());
                        }
                        Integer maxValue = (int) (rangeOption.getMax());
                        if (!max.getText().toString().isEmpty()) {
                            maxValue = Integer.parseInt(max.getText().toString());
                        }
                        if (maxValue > (int) (rangeOption.getMax())) {
                            maxValue = (int) (rangeOption.getMax());
                            max.setText(rangeOption.getMax() + "");
                        }
                        if (maxValue < minValue) {
                            maxValue = minValue;
                            max.setText(maxValue + "");
                        }
                        String hashSet = filterId + "-" + minValue + "-" + maxValue + "-" + CategoryActivity.currencyCode;
                        CategoryActivity.filterDataHashMap.put(filterId, hashSet);
                        seekBar.setSelectedMinValue(minValue);
                        seekBar.setSelectedMaxValue(maxValue);
                    }
                });


                seekBar.setRangeValues((int) (rangeOption.getMin()), (int) (rangeOption.getMax()));

                if (!CategoryActivity.filterDataHashMap.isEmpty() && CategoryActivity.filterDataHashMap.containsKey(filterId)) {
                    String[] priceValues = CategoryActivity.filterDataHashMap.get(filterId).split("-");
                    min.setText(priceValues[1]);
                    max.setText(priceValues[2]);
                    seekBar.setSelectedMaxValue(Integer.parseInt(priceValues[2]));
                    seekBar.setSelectedMinValue(Integer.parseInt(priceValues[1]));
                } else {
                    min.setText((int) rangeOption.getMin() + "");
                    max.setText((int) rangeOption.getMax() + "");
                }
                seekBar.setOnRangeSeekBarChangeListener(new RangeSeekBar.OnRangeSeekBarChangeListener<Integer>() {
                    @Override
                    public void onRangeSeekBarValuesChanged(RangeSeekBar<?> bar, Integer minValue, Integer maxValue) {
                        min.setText(minValue + "");
                        max.setText(maxValue + "");
                        String hashSet = filterId + "-" + minValue + "-" + maxValue + "-" + CategoryActivity.currencyCode;
                        CategoryActivity.filterDataHashMap.put(filterId, hashSet);
                        Log.d("filter data", CategoryActivity.filterDataHashMap + "");

                    }
                });

                seekBar.setNotifyWhileDragging(true);
                ((LinearLayout) priceView.findViewById(R.id.price_container)).addView(seekBar);
                layout.addView(priceView);
            } else
                for (int j = 0; j < option.size(); j++) {
                    Variant suboption = option.get(j);
                    final CheckBox filterBox = new CheckBox(this.getActivity());
                    filterBox.setTextColor(Color.parseColor("#000000"));
                    filterBox.setText(suboption.getVariant());
                    filterBox.setTag(suboption.getVariantId());
                    if (!CategoryActivity.filterDataHashMap.isEmpty() && CategoryActivity.filterDataHashMap.containsKey(filterId)) {
                        if (CategoryActivity.filterDataHashMap.get(filterId).contains("-" + suboption.getVariantId())) {
                            filterBox.setChecked(true);
                            filterBox.setTypeface(null, Typeface.BOLD);
                        }
                    }
                    filterBox.setOnCheckedChangeListener(new OnCheckedChangeListener() {

                        @Override
                        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {

                            String filter_id = (String) buttonView.getTag();

                            String hashSet = filterId;

                            if (!CategoryActivity.filterDataHashMap.isEmpty() && CategoryActivity.filterDataHashMap.containsKey(filterId)) {
                                hashSet = CategoryActivity.filterDataHashMap.get(filterId);
                            }

                            if (isChecked) {
                                filterBox.setTypeface(null, Typeface.BOLD);
                                hashSet = hashSet + "-" + filter_id;

                            } else {
                                filterBox.setTypeface(null, Typeface.NORMAL);
                                hashSet = hashSet.replace("-" + filter_id, "");
                            }

                            if (!hashSet.contains("-"))
                                CategoryActivity.filterDataHashMap.remove(filterId);
                            else
                                CategoryActivity.filterDataHashMap.put(filterId + "", hashSet + "");

                            Log.d("filter data", CategoryActivity.filterDataHashMap + "");
                        }
                    });
                    layout.addView(filterBox);
                    layout.addView(line(R.color.line_color));
                }
//            } catch (JSONException e) {
//                e.printStackTrace();
//                BaseActivity.trackerObject.trackException(e, getActivity());
//            }

        }

        return rootView;
    }

    public View line(int color) {

        View v = new View(getActivity());
        v.setBackgroundColor(color);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, 1);

        layoutParams.setMargins(0, 5, 0, 5);
        v.setLayoutParams(layoutParams);
//        v.setPadding(0, 10, 0, 20);
        return v;

    }

}
