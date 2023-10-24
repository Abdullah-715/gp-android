package com.gp.customer.adapters;

import android.content.Context;

import androidx.databinding.DataBindingUtil;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.ViewGroup;

import com.gp.customer.R;
import com.gp.customer.databinding.CommonVendorProductLayoutBinding;
import com.gp.customer.handler.ViewProductSimpleHandler;
import com.gp.customer.model.category.Product;

import java.util.List;

/**
 * Created by shaileshkumar on 24,May,2020
 */
public class CommonProductsAdapter extends RecyclerView.Adapter<CommonProductsAdapter.MyViewHolder> {
    public Context mContext;
    List<Product> mProducts;

    public CommonProductsAdapter(Context context, List<Product> products) {
        mProducts = products;
        mContext = context;
    }


    @NonNull
    @Override
    public CommonProductsAdapter.MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        CommonVendorProductLayoutBinding itemCartBinding = DataBindingUtil.bind(LayoutInflater
                .from(parent.getContext()).inflate(R.layout.common_vendor_product_layout, parent, false));
        return new CommonProductsAdapter.MyViewHolder(itemCartBinding);
    }

    @Override
    public void onBindViewHolder(CommonProductsAdapter.MyViewHolder holder, int position) {
        holder.mItemCartBinding.setHandler(new ViewProductSimpleHandler(mContext));
        holder.mItemCartBinding.setData(mProducts.get(position));

    }

    public Product getCartItem(int position) {
        return mProducts.get(position);
    }

    @Override
    public int getItemCount() {
        return mProducts.size();
    }

    class MyViewHolder extends RecyclerView.ViewHolder {
        CommonVendorProductLayoutBinding mItemCartBinding;

        public MyViewHolder(CommonVendorProductLayoutBinding itemCartBinding) {
            super(itemCartBinding.getRoot());
            mItemCartBinding = itemCartBinding;
        }
    }

}

