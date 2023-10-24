package com.gp.customer.adapters;

import android.content.Context;

import androidx.databinding.DataBindingUtil;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.ViewGroup;

import com.gp.customer.R;
import com.gp.customer.databinding.ItemFeaturedCategoryBinding;
import com.gp.customer.handler.main.HomePageClickHandler;
import com.gp.customer.model.main.Category;
import com.gp.customer.utility.Utils;

import java.util.List;

public class FeaturedCategoriesRvAdapter extends RecyclerView.Adapter<FeaturedCategoriesRvAdapter.MyViewHolder> {

    private final Context mContext;
    private final List<Category> mFeaturedCategory;
    private final int imageWidth = Utils.getScreenWidth();

    public FeaturedCategoriesRvAdapter(Context context, List<Category> categotyList) {
        mContext = context;
        mFeaturedCategory = categotyList;
    }

    @Override
    public MyViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(mContext);
        ItemFeaturedCategoryBinding category = DataBindingUtil.bind(inflater.inflate(R.layout.item_featured_category, parent, false));
        MyViewHolder viewHolder = new MyViewHolder(category);
        return viewHolder;
    }

    @Override
    public void onBindViewHolder(final MyViewHolder holder, int position) {

        final Category featuredCategory = mFeaturedCategory.get(position);
        holder.categoryBinding.setUrl(featuredCategory.getIconImages());
        holder.categoryBinding.setId(featuredCategory.getCategoryId());
        holder.categoryBinding.setName(featuredCategory.getCategory());
        holder.categoryBinding.setClickHandler(new HomePageClickHandler(mContext));
        holder.categoryBinding.setPosition(position);

    }

    @Override
    public int getItemCount() {
        return mFeaturedCategory.size();
    }

    static class MyViewHolder extends RecyclerView.ViewHolder {
        ItemFeaturedCategoryBinding categoryBinding;

        private MyViewHolder(ItemFeaturedCategoryBinding featuredCategoryBinding) {
            super(featuredCategoryBinding.getRoot());
            categoryBinding = featuredCategoryBinding;
        }
    }
}