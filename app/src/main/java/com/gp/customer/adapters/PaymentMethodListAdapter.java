package com.gp.customer.adapters;

import android.content.Context;

import androidx.databinding.DataBindingUtil;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.ViewGroup;

import com.gp.customer.R;
import com.gp.customer.databinding.ItemSelectPaymentMethodLayoutBinding;

public class PaymentMethodListAdapter extends RecyclerView.Adapter<PaymentMethodListAdapter.MyViewholder> {

    private final Context mContext;

    public PaymentMethodListAdapter(Context context) {
        mContext = context;

    }

    @Override
    public MyViewholder onCreateViewHolder(ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(mContext);
        ItemSelectPaymentMethodLayoutBinding binding = DataBindingUtil.inflate(inflater, R.layout.item_select_payment_method_layout, parent, false);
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
        ItemSelectPaymentMethodLayoutBinding mBinding;

        public MyViewholder(ItemSelectPaymentMethodLayoutBinding binding) {
            super(binding.getRoot());
            this.mBinding = binding;
        }
    }
}
