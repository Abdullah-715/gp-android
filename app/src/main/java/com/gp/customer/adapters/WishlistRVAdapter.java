package com.gp.customer.adapters;

import android.content.Context;

import androidx.databinding.DataBindingUtil;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.gp.customer.R;
import com.gp.customer.databinding.ItemMyWishlistBinding;
import com.gp.customer.handler.dashboard.WishListHandler;
import com.gp.customer.model.wishlist.WishlistData;
import com.gp.customer.model.wishlist.WishlistModel;

import java.util.List;

public class WishlistRVAdapter extends RecyclerView.Adapter<WishlistRVAdapter.MyViewholder> {

    private final List<WishlistData> mWishlistDataList;
    private final Context mContext;
    private final WishlistModel wishlistModel;

    public WishlistRVAdapter(Context context, WishlistModel wishlistModel) {
        mContext = context;
        mWishlistDataList = wishlistModel.getWishlistData();
        this.wishlistModel = wishlistModel;
    }

    @Override
    public MyViewholder onCreateViewHolder(ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(mContext);
        ItemMyWishlistBinding binding = DataBindingUtil.inflate(inflater, R.layout.item_my_wishlist, parent, false);
        return new MyViewholder(binding);
    }

    @Override
    public void onBindViewHolder(MyViewholder holder, int position) {
        holder.wishlistBinding.setWishlistData(mWishlistDataList.get(position));
        holder.wishlistBinding.setWishlistHandler(new WishListHandler(mContext, this, wishlistModel));
        holder.wishlistBinding.setPosition(position);
        holder.wishlistBinding.tvAddCart.setVisibility(View.VISIBLE);
//        if (mWishlistDataList.get(position).getListPrice() != 0) {
//            holder.wishlistBinding.newPrice.setTextColor(ContextCompat.getColor(mContext, R.color.gray));
//            holder.wishlistBinding.newPrice.setPaintFlags(Paint.STRIKE_THRU_TEXT_FLAG);
//        } else {
//            holder.wishlistBinding.newPrice.setTextColor(ContextCompat.getColor(mContext, R.color.price_color));
//            holder.wishlistBinding.newPrice.setPaintFlags(holder.wishlistBinding.newPrice.getPaintFlags() & (~Paint.STRIKE_THRU_TEXT_FLAG));
//        }
    }

    @Override
    public int getItemCount() {
        return mWishlistDataList.size();
    }

    public class MyViewholder extends RecyclerView.ViewHolder {
        ItemMyWishlistBinding wishlistBinding;

        public MyViewholder(ItemMyWishlistBinding wishlistBinding) {
            super(wishlistBinding.getRoot());
            this.wishlistBinding = wishlistBinding;
        }
    }
}
