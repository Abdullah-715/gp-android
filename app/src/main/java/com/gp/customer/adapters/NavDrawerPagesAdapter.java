package com.gp.customer.adapters;

import android.content.Context;

import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.ViewGroup;

import com.gp.customer.databinding.ListNavDrawerPageChildBinding;
import com.gp.customer.handler.main.LeftNavDrawerHandler;
import com.gp.customer.model.main.Page;

import java.util.List;


public class NavDrawerPagesAdapter extends RecyclerView.Adapter<NavDrawerPagesAdapter.PageViewHolder> {
    private final Context mContext;
    private final List<Page> pages;

    public NavDrawerPagesAdapter(Context context, List<Page> pages) {
        mContext = context;
        this.pages = pages;
    }

    @Override
    public PageViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(mContext);
        ListNavDrawerPageChildBinding binding = ListNavDrawerPageChildBinding.inflate(inflater, parent, false);
        return new PageViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(PageViewHolder holder, int position) {
        holder.mBinding.setMyHandler(new LeftNavDrawerHandler(mContext));
        holder.mBinding.setPage(pages.get(position));
    }

    @Override
    public int getItemCount() {
        if (pages != null) {
            return pages.size();
        }
        return 0;
    }

    public class PageViewHolder extends RecyclerView.ViewHolder {

        private ListNavDrawerPageChildBinding mBinding;

        public PageViewHolder(ListNavDrawerPageChildBinding binding) {
            super(binding.getRoot());
            mBinding = binding;
        }
    }
}
