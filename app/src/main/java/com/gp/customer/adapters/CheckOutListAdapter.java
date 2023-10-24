package com.gp.customer.adapters;

import android.content.Context;

import androidx.databinding.DataBindingUtil;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.ViewGroup;

import com.gp.customer.R;
import com.gp.customer.databinding.ItemCheckoutLayoutBinding;

public class CheckOutListAdapter extends RecyclerView.Adapter<CheckOutListAdapter.MyViewholder> {

    private final Context mContext;

    public CheckOutListAdapter(Context context) {
        mContext = context;

    }

    @Override
    public MyViewholder onCreateViewHolder(ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(mContext);
        ItemCheckoutLayoutBinding binding = DataBindingUtil.inflate(inflater, R.layout.item_checkout_layout, parent, false);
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
        ItemCheckoutLayoutBinding mBinding;

        public MyViewholder(ItemCheckoutLayoutBinding binding) {
            super(binding.getRoot());
            this.mBinding = binding;
        }
    }
}
