package com.gp.customer.adapters;

import android.app.Activity;
import android.content.Context;

import androidx.databinding.DataBindingUtil;

import android.graphics.Point;
import android.os.Build;

import androidx.recyclerview.widget.RecyclerView;

import android.view.Display;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;

import com.gp.customer.R;
import com.gp.customer.activity.CategoryActivity;
import com.gp.customer.databinding.ItemProductGridViewBinding;
//import com.bressentials.smartapp.databinding.ItemProductListViewBinding;
import com.gp.customer.handler.category.CategoryActivityClickHandler;
import com.gp.customer.helper.AppSharedPref;
import com.gp.customer.model.category.Product;
import com.gp.customer.utility.Utils;

import java.util.List;


public class CategoryRVAdapter extends RecyclerView.Adapter<CategoryRVAdapter.ViewHolder> {

    public static int LAYOUT_ITEM_GRID = 0;
    public static int LAYOUT_ITEM_LIST = 1;
    int screen_width;
    private List<Product> mDataset;
    private Context mContext;
    private int viewType;
    private View view;

    public CategoryRVAdapter(Context context, List<Product> list) {
        mDataset = list;
        mContext = context;
        screen_width = getScreenWidth();
        if (AppSharedPref.isGridView(mContext)) {
            viewType = LAYOUT_ITEM_GRID;
        } else {
            viewType = LAYOUT_ITEM_LIST;
        }
    }

    public int getViewType() {
        return viewType;
    }

    public void addAll(List<Product> items) {
        mDataset.addAll(items);
    }

    public void setType(int viewType) {
        this.viewType = viewType;
    }

    @Override
    public int getItemViewType(int position) {
        return viewType;
    }

    private int getScreenWidth() {
        Display display = ((Activity) mContext).getWindowManager().getDefaultDisplay();
        Point size = new Point();
        display.getSize(size);
        return size.x;
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        view = null;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_product_grid_view, parent, false);
        ItemProductGridViewBinding listViewNewBinding = DataBindingUtil.bind(LayoutInflater.from(parent.getContext()).inflate(R.layout.item_product_grid_view, parent, false));
        ViewHolder vh = new ViewHolder(listViewNewBinding);
        return vh;
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {

        RelativeLayout.LayoutParams params = (RelativeLayout.LayoutParams) holder.productGridViewBinding.productImage.getLayoutParams();
        params.height = (int) (Utils.getScreenWidth() / 2.0);
//            params.width  = (int) (Utils.getScreenWidth() / 2.1);

        holder.productGridViewBinding.setProducts(mDataset.get(position));
//            holder.productGridViewBinding.setComment(mDataset.get(position).getComments());
//            holder.productGridViewBinding.setSizeDevider(2.5);
        holder.productGridViewBinding.setHandler(new CategoryActivityClickHandler(mContext, holder.productGridViewBinding, mDataset.get(position), this));
        holder.productGridViewBinding.executePendingBindings();
        holder.productGridViewBinding.productImage.setLayoutParams(params);
        holder.productGridViewBinding.setContext((CategoryActivity) mContext);
//            if (mDataset.get(position).getListPrice() != 0 ||  mDataset.get(position).getIsDiscount()) {
//                holder.productGridViewBinding.newPrice.setTextColor(ContextCompat.getColor(mContext, R.color.gray));
//                holder.productGridViewBinding.newPrice.setPaintFlags(Paint.STRIKE_THRU_TEXT_FLAG);
//            } else {
//                holder.productGridViewBinding.newPrice.setTextColor(ContextCompat.getColor(mContext, R.color.price_color));
//                holder.productGridViewBinding.newPrice.setPaintFlags(holder.productGridViewBinding.newPrice.getPaintFlags() & (~Paint.STRIKE_THRU_TEXT_FLAG));
//            }
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
            if (mDataset.get(position).isProductInWishlist()) {
                holder.productGridViewBinding.wishlist.setImageDrawable(mContext.getDrawable(R.drawable.ic_wishlist));
            } else {
                holder.productGridViewBinding.wishlist.setImageDrawable(mContext.getDrawable(R.drawable.ic_wishlist_unselect));
            }
        }
//        }
    }

    // Return the size of your dataset (invoked by the activity_mobikul_landing_page manager)
    @Override
    public int getItemCount() {
        return mDataset.size();
    }


    // Provide a reference to the views for each data item
    // Complex data items may need more than one view per item, and
    // you provide access to all the views for a data item in a view holder
    public class ViewHolder extends RecyclerView.ViewHolder {
        // each data item is just a string in this case
        public ItemProductGridViewBinding productGridViewBinding;


        public ViewHolder(ItemProductGridViewBinding binding) {
            super(binding.getRoot());
            productGridViewBinding = binding;
        }


    }

}
