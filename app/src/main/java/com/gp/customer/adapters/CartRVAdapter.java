package com.gp.customer.adapters;

import android.content.Context;

import androidx.databinding.DataBindingUtil;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.ViewGroup;

import com.gp.customer.R;
import com.gp.customer.databinding.ItemCartBinding;
import com.gp.customer.databinding.TableRowBinding;
import com.gp.customer.handler.cart.CartItemsRecyclerHandler;
import com.gp.customer.model.cart.CartProduct;

import java.util.ArrayList;
import java.util.List;


public class CartRVAdapter extends RecyclerView.Adapter<CartRVAdapter.MyViewHolder> {
    public Context mContext;
    List<CartProduct> mProducts;
    boolean isWallet = false;
    ArrayList<String> typeList;

    public CartRVAdapter(Context context, List<CartProduct> products) {
        mProducts = products;
        mContext = context;
    }

    public CartRVAdapter(Context context, List<CartProduct> products, boolean isWallet) {
        mProducts = products;
        mContext = context;
        this.isWallet = isWallet;
    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemCartBinding itemCartBinding = DataBindingUtil.bind(LayoutInflater
                .from(parent.getContext()).inflate(R.layout.item_cart, parent, false));
        return new MyViewHolder(itemCartBinding);
    }

    @Override
    public void onBindViewHolder(MyViewHolder holder, int position) {
        holder.mItemCartBinding.setIsWallet(false);
        holder.mItemCartBinding.incrementQtyIv.setTag(position);
        holder.mItemCartBinding.decrementQtyIv.setTag(position);
        holder.mItemCartBinding.setHandler(new CartItemsRecyclerHandler(mContext, this));
        holder.mItemCartBinding.setData(mProducts.get(position));
        holder.mItemCartBinding.setIsWallet(isWallet);
        if (holder.mItemCartBinding.optionLl.getChildCount() > 0) {
            holder.mItemCartBinding.optionLl.removeAllViews();
        }
        if (mProducts.get(position).getProductOptions() != null)
            for (int i = 0; i < mProducts.get(position).getProductOptions().size(); i++) {
                LayoutInflater inflater = LayoutInflater.from(mContext);
                TableRowBinding binding = DataBindingUtil.inflate(inflater, R.layout.table_row, holder.mItemCartBinding.optionLl, true);
                binding.setHeading(mProducts.get(position).getProductOptions().get(i).getOptionValue());
                if (!mProducts.get(position).getProductOptions().get(i).getVariantValue().isEmpty())
                    binding.setValue(mProducts.get(position).getProductOptions().get(i).getVariantValue());
                else
                    binding.setValue(mContext.getString(R.string.yes));
            }
    }

    public CartProduct getCartItem(int position) {
        return mProducts.get(position);
    }

    @Override
    public int getItemCount() {
        return mProducts.size();
    }

    class MyViewHolder extends RecyclerView.ViewHolder {
        ItemCartBinding mItemCartBinding;

        public MyViewHolder(ItemCartBinding itemCartBinding) {
            super(itemCartBinding.getRoot());
            mItemCartBinding = itemCartBinding;
        }
    }

}
