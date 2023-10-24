package com.gp.customer;

import android.content.Context;

import androidx.databinding.DataBindingUtil;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.gp.customer.databinding.ListNavDrawerParentBinding;
import com.gp.customer.handler.main.LeftNavDrawerHandler;
import com.gp.customer.model.main.Category;

import java.util.List;

public class NavDrawerCategoryAdapter extends RecyclerView.Adapter<NavDrawerCategoryAdapter.ViewHolder> {
    private final LayoutInflater mInflater;
    private final Context mContext;
    List<Category> categoryList;

    public NavDrawerCategoryAdapter(Context mContext, List<Category> categories) {
        this.mContext = mContext;
        mInflater = LayoutInflater.from(mContext);
        categoryList = categories;
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = mInflater.inflate(R.layout.list_nav_drawer_parent, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {
        holder.mBinding.setData(categoryList.get(position));
        LeftNavDrawerHandler myHandler = new LeftNavDrawerHandler(mContext, position, holder.mBinding, categoryList);
        holder.mBinding.setMyHandler(myHandler);
    }

    @Override
    public int getItemCount() {
        return categoryList.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        ListNavDrawerParentBinding mBinding;

        public ViewHolder(View itemView) {
            super(itemView);
            mBinding = DataBindingUtil.bind(itemView);
        }
    }
}
