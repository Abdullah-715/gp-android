package com.gp.customer;

import android.content.Context;

import androidx.databinding.DataBindingUtil;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.gp.customer.databinding.ListNavDrawerChildBinding;
import com.gp.customer.handler.main.LeftNavDrawerHandler;
import com.gp.customer.helper.AppSharedPref;
import com.gp.customer.model.main.ActiveCurrency;

import java.util.List;


public class NavDrawerCurrencyAdapter extends RecyclerView.Adapter<NavDrawerCurrencyAdapter.ViewHolder> {
    private final LayoutInflater mInflater;
    List<ActiveCurrency> currencyList;
    private Context mContext;

    public NavDrawerCurrencyAdapter(Context mContext, List<ActiveCurrency> activeCurrencies) {
        mInflater = LayoutInflater.from(mContext);
        this.mContext = mContext;
        currencyList = activeCurrencies;
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = mInflater.inflate(R.layout.list_nav_drawer_child, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {
        holder.mBinding.setCurrency(currencyList.get(position));
        LeftNavDrawerHandler myHandler;
        if (AppSharedPref.getCurrencyCode(mContext).equalsIgnoreCase(currencyList.get(position).getCurrencyCode())) {
            holder.mBinding.navDrawerChildTitle.setTextColor(ContextCompat.getColor(mContext, R.color.accent_color));
            myHandler = new LeftNavDrawerHandler(mContext, true, position);
        } else {
            holder.mBinding.navDrawerChildTitle.setTextColor(ContextCompat.getColor(mContext, R.color.gray));
            myHandler = new LeftNavDrawerHandler(mContext, false, position);
        }
        holder.mBinding.setMyHandler(myHandler);
    }

    @Override
    public int getItemCount() {
        return currencyList.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        ListNavDrawerChildBinding mBinding;

        public ViewHolder(View itemView) {
            super(itemView);
            mBinding = DataBindingUtil.bind(itemView);
        }
    }
}
