package com.gp.customer.adapters;

import android.content.Context;

import androidx.databinding.DataBindingUtil;
import androidx.recyclerview.widget.RecyclerView;

import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.ViewGroup;

import com.gp.customer.R;
import com.gp.customer.databinding.ItemMyOrderBinding;
import com.gp.customer.handler.myaccount.MyOrderHandler;
import com.gp.customer.model.orders.Order;

import java.util.List;


public class MyOrderInfoAdapter extends RecyclerView.Adapter<MyOrderInfoAdapter.MyViewHolder> {

    private Context mContext;
    private List<Order> orderList;
    private ViewGroup mContainer;

    public MyOrderInfoAdapter(Context context, List<Order> orders, ViewGroup container) {
        mContext = context;
        orderList = orders;
        mContainer = container;
    }

    @Override
    public MyViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(mContext);
        ItemMyOrderBinding binding = DataBindingUtil.inflate(inflater, R.layout.item_my_order, parent, false);
        return new MyViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(MyViewHolder holder, int position) {
        holder.mBinding.setOrderInfo(orderList.get(position));
        holder.mBinding.setHandler(new MyOrderHandler(mContext, mContainer));
        holder.mBinding.executePendingBindings();
        int color = Color.parseColor(orderList.get(position).getColor());
        holder.mBinding.statusTextView.setBackground(new ColorDrawable(color));
    }

    @Override
    public int getItemCount() {
        return orderList.size();
    }

    public class MyViewHolder extends RecyclerView.ViewHolder {
        ItemMyOrderBinding mBinding;

        public MyViewHolder(ItemMyOrderBinding binding) {
            super(binding.getRoot());
            mBinding = binding;
        }
    }

}
