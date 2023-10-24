package com.gp.customer.adapters;

import android.content.Context;

import androidx.databinding.DataBindingUtil;
import androidx.recyclerview.widget.RecyclerView;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.gp.customer.R;
import com.gp.customer.databinding.ItemMethodLayoutBinding;
import com.gp.customer.model.checkout.ShippingMethod;

import java.util.List;

public class ShippingProductMethodAdapter extends RecyclerView.Adapter<ShippingProductMethodAdapter.MyViewholder> {

    private final Context mContext;
    private List<ShippingMethod> shippingMethodsList;

    public ShippingProductMethodAdapter(Context context, List<ShippingMethod> shippingMethods) {
        mContext = context;
        shippingMethodsList = shippingMethods;

    }

    @Override
    public MyViewholder onCreateViewHolder(ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(mContext);
        ItemMethodLayoutBinding binding = DataBindingUtil.inflate(inflater, R.layout.item_method_layout, parent, false);
        return new MyViewholder(binding);
    }

    @Override
    public void onBindViewHolder(MyViewholder holder, int position) {
        holder.mBinding.rbMethod.setChecked(shippingMethodsList.get(position).isSelected());
        holder.mBinding.tvMethod.setText(shippingMethodsList.get(position).getShipping() + (!TextUtils.isEmpty(shippingMethodsList.get(position).getDeliveryTime()) ? " (" + shippingMethodsList.get(position).getDeliveryTime() + ")" : "") + (!TextUtils.isEmpty(shippingMethodsList.get(position).getRate()) ? " -" + shippingMethodsList.get(position).getRate() : ""));


        holder.mBinding.llMethod.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                for (int i = 0; i < shippingMethodsList.size(); i++) {
                    shippingMethodsList.get(i).setSelected(false);
                }
                shippingMethodsList.get(holder.getAdapterPosition()).setSelected(true);
                notifyDataSetChanged();
            }
        });

        holder.mBinding.rbMethod.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                for (int i = 0; i < shippingMethodsList.size(); i++) {
                    shippingMethodsList.get(i).setSelected(false);
                }
                shippingMethodsList.get(holder.getAdapterPosition()).setSelected(true);
                notifyDataSetChanged();
            }
        });
    }

    @Override
    public int getItemCount() {
        return shippingMethodsList.size();
    }

    public class MyViewholder extends RecyclerView.ViewHolder {
        ItemMethodLayoutBinding mBinding;

        public MyViewholder(ItemMethodLayoutBinding binding) {
            super(binding.getRoot());
            this.mBinding = binding;
        }
    }
}
