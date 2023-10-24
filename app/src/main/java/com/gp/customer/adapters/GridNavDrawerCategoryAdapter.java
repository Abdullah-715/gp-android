package com.gp.customer.adapters;

import android.content.Context;

import androidx.databinding.DataBindingUtil;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;

import com.gp.customer.R;
import com.gp.customer.databinding.ListGridNavDrawerParentBinding;
import com.gp.customer.handler.main.LeftNavDrawerHandler;
import com.gp.customer.model.main.Category;
import com.gp.customer.utility.Utils;

import java.util.List;

public class GridNavDrawerCategoryAdapter extends RecyclerView.Adapter<GridNavDrawerCategoryAdapter.ViewHolder> {
    private final LayoutInflater mInflater;
    private final Context mContext;
    List<Category> categoryList;

    public GridNavDrawerCategoryAdapter(Context mContext, List<Category> categories) {
        this.mContext = mContext;
        mInflater = LayoutInflater.from(mContext);
        categoryList = categories;
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = mInflater.inflate(R.layout.list_grid_nav_drawer_parent, parent, false);
        CardView linearLayout = view.findViewById(R.id.grid_home_ll);
        linearLayout.setLayoutParams(new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, (int) (Utils.getScreenWidth() / 2.5)));

        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {
        holder.mBinding.setData(categoryList.get(position));
        LeftNavDrawerHandler myHandler = new LeftNavDrawerHandler(mContext, position, null, categoryList);
        holder.mBinding.setMyHandler(myHandler);
    }

    @Override
    public int getItemCount() {
        return categoryList != null ? categoryList.size() : 0;
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        ListGridNavDrawerParentBinding mBinding;

        public ViewHolder(View itemView) {
            super(itemView);
            mBinding = DataBindingUtil.bind(itemView);
        }
    }
}
