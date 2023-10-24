package com.gp.customer.adapters;

import android.content.Context;

import androidx.databinding.DataBindingUtil;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.ViewGroup;

import com.gp.customer.R;
import com.gp.customer.databinding.ItemShippingAddressLayoutBinding;

public class ShippingAddressListAdapter extends RecyclerView.Adapter<ShippingAddressListAdapter.MyViewholder> {

    private final Context mContext;

    public ShippingAddressListAdapter(Context context) {
        mContext = context;

    }

    @Override
    public MyViewholder onCreateViewHolder(ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(mContext);
        ItemShippingAddressLayoutBinding binding = DataBindingUtil.inflate(inflater, R.layout.item_shipping_address_layout, parent, false);
        return new MyViewholder(binding);
    }

    @Override
    public void onBindViewHolder(MyViewholder holder, int position) {

    }

    @Override
    public int getItemCount() {
        return 10;
    }

    public class MyViewholder extends RecyclerView.ViewHolder {
        ItemShippingAddressLayoutBinding mBinding;

        public MyViewholder(ItemShippingAddressLayoutBinding binding) {
            super(binding.getRoot());
            this.mBinding = binding;
        }
    }
}
