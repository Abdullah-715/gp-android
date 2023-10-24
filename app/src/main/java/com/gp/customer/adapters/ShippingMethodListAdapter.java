package com.gp.customer.adapters;

import android.content.Context;

import androidx.databinding.DataBindingUtil;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.ViewGroup;

import com.gp.customer.R;
import com.gp.customer.databinding.ItemShippingMethodLayoutBinding;
import com.gp.customer.model.checkout.ShippingInfo;

import java.util.List;

public class ShippingMethodListAdapter extends RecyclerView.Adapter<ShippingMethodListAdapter.MyViewholder> {

    private final Context mContext;
    private List<ShippingInfo> mShippingInfo;


    public ShippingMethodListAdapter(Context context, List<ShippingInfo> shippingInfo) {
        mContext = context;
        mShippingInfo = shippingInfo;

    }

    @Override
    public MyViewholder onCreateViewHolder(ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(mContext);
        ItemShippingMethodLayoutBinding binding = DataBindingUtil.inflate(inflater, R.layout.item_shipping_method_layout, parent, false);
        return new MyViewholder(binding);
    }

    @Override
    public void onBindViewHolder(MyViewholder holder, int position) {
        holder.mBinding.companyName.setText(mShippingInfo.get(position).getCompany());
        holder.mBinding.rvProducts.setLayoutManager(new LinearLayoutManager(mContext));
        holder.mBinding.rvProducts.setAdapter(new ShippingProductListAdapter(mContext, mShippingInfo.get(position).getProducts()));
        holder.mBinding.rvShippingMethods.setLayoutManager(new LinearLayoutManager(mContext));
        holder.mBinding.rvShippingMethods.setAdapter(new ShippingProductMethodAdapter(mContext, mShippingInfo.get(position).getShippingMethods()));

    }

    @Override
    public int getItemCount() {
        return mShippingInfo.size();
    }

    public class MyViewholder extends RecyclerView.ViewHolder {
        ItemShippingMethodLayoutBinding mBinding;

        public MyViewholder(ItemShippingMethodLayoutBinding binding) {
            super(binding.getRoot());
            this.mBinding = binding;
        }
    }
}
