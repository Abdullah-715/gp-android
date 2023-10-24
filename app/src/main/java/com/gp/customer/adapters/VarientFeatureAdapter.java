package com.gp.customer.adapters;

import android.content.Context;

import androidx.databinding.DataBindingUtil;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;

import com.gp.customer.R;
import com.gp.customer.activity.ViewProductSimple1;
import com.gp.customer.databinding.ItemFeatureVarientBinding;
import com.gp.customer.model.product.VarientFeatureVarient;

import java.util.ArrayList;

public class VarientFeatureAdapter extends RecyclerView.Adapter<VarientFeatureAdapter.MyViewHolder> {


    private final Context mContext;
    private final ArrayList<VarientFeatureVarient> mFeatureVarientsList;
    private SpinnerItemClick mSpinnerItemClick;

    public VarientFeatureAdapter(Context context, ArrayList<VarientFeatureVarient> featureVarientsList, SpinnerItemClick spinnerItemClick) {
        mContext = context;
        mFeatureVarientsList = featureVarientsList;
        mSpinnerItemClick = spinnerItemClick;
    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        LayoutInflater inflater = LayoutInflater.from(mContext);
        ItemFeatureVarientBinding binding = DataBindingUtil.inflate(inflater, R.layout.item_feature_varient, viewGroup, false);
        return new VarientFeatureAdapter.MyViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder myViewHolder, int i) {
        myViewHolder.binding.tvFirstVarient.setText(mFeatureVarientsList.get(i).getDescription());
        CustomAdapter typeAdapter = new CustomAdapter(((ViewProductSimple1) mContext), R.layout.varient_spinner_list_item_layout, R.id.title, mFeatureVarientsList.get(i).getVariants());
        typeAdapter.setDropDownViewResource(R.layout.varient_spinner_list_item_layout);
        myViewHolder.binding.spinnerFirst.setAdapter(typeAdapter);

        for (int j = 0; j < mFeatureVarientsList.get(i).getVariants().size(); j++) {
            if (mFeatureVarientsList.get(i).getVariants().get(j).getVariant().equalsIgnoreCase(mFeatureVarientsList.get(i).getVariant())) {
                myViewHolder.binding.spinnerFirst.setSelection(j);

                break;
            }
        }
        myViewHolder.binding.spinnerFirst.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                if (mFeatureVarientsList.get(i).isSelected()) {
                    mSpinnerItemClick.onitemClickListner(mFeatureVarientsList.get(myViewHolder.getAdapterPosition()).getVariants().get(position));
                } else {
                    mFeatureVarientsList.get(i).setSelected(true);
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });
    }

    @Override
    public int getItemCount() {
        return mFeatureVarientsList.size();
    }

    public interface SpinnerItemClick {
        void onitemClickListner(VarientFeatureVarient.VariantsBean variantsBean);
    }

    public class MyViewHolder extends RecyclerView.ViewHolder {
        private ItemFeatureVarientBinding binding;

        public MyViewHolder(@NonNull ItemFeatureVarientBinding itemFeatureVarientBinding) {
            super(itemFeatureVarientBinding.getRoot());
            binding = itemFeatureVarientBinding;
        }
    }
}
