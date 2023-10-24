package com.gp.customer.adapters;

import android.content.Context;

import androidx.databinding.DataBindingUtil;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.ViewGroup;

import com.gp.customer.R;
import com.gp.customer.databinding.AppliedCoupanLayoutBinding;
import com.gp.customer.handler.cart.CartActivityHandler;
import com.gp.customer.model.cart.AppliedPromotions;

import java.util.List;


public class AppliedPromotionsRVAdapter extends RecyclerView.Adapter<AppliedPromotionsRVAdapter.ViewHolder> {
    private final List<AppliedPromotions> mPromotions;
    private final Context mContext;

    public AppliedPromotionsRVAdapter(Context context, List<AppliedPromotions> promotions) {
        mContext = context;
        mPromotions = promotions;
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(mContext);
        AppliedCoupanLayoutBinding layoutBinding = DataBindingUtil.inflate(inflater, R.layout.applied_coupan_layout, parent, false);
        return new ViewHolder(layoutBinding);
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {
        holder.mLayoutBinding.setAppliedPromotions(mPromotions.get(position));
        holder.mLayoutBinding.setHandler(new CartActivityHandler(mContext));
    }

    @Override
    public int getItemCount() {
        return mPromotions.size();
    }

    class ViewHolder extends RecyclerView.ViewHolder {
        AppliedCoupanLayoutBinding mLayoutBinding;

        public ViewHolder(AppliedCoupanLayoutBinding layoutBinding) {
            super(layoutBinding.getRoot());
            mLayoutBinding = layoutBinding;
        }
    }
}
