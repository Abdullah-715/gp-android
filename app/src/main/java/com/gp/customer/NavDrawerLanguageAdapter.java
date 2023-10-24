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
import com.gp.customer.model.main.ActiveLanguage;

import java.util.List;


public class NavDrawerLanguageAdapter extends RecyclerView.Adapter<NavDrawerLanguageAdapter.ViewHolder> {
    private final LayoutInflater mInflater;
    private final Context mContext;
    List<ActiveLanguage> languageList;


    public NavDrawerLanguageAdapter(Context mContext, List<ActiveLanguage> activeLanguages) {
        mInflater = LayoutInflater.from(mContext);
        this.mContext = mContext;
        languageList = activeLanguages;
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = mInflater.inflate(R.layout.list_nav_drawer_child, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {
        holder.mBinding.setLanguage(languageList.get(position));
        LeftNavDrawerHandler myHandler;
        if (AppSharedPref.getLanguageCode(mContext).equalsIgnoreCase(languageList.get(position).getLangCode())) {
            holder.mBinding.navDrawerChildTitle.setTextColor(ContextCompat.getColor(mContext, R.color.accent_color));
//            holder.mBinding.setIsSelected(true);
            myHandler = new LeftNavDrawerHandler(mContext, position, true);
        } else {
            holder.mBinding.navDrawerChildTitle.setTextColor(ContextCompat.getColor(mContext, R.color.gray));
//            holder.mBinding.setIsSelected(false);
            myHandler = new LeftNavDrawerHandler(mContext, position, false);
        }
        holder.mBinding.setMyHandler(myHandler);
    }

    @Override
    public int getItemCount() {
        return languageList.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        ListNavDrawerChildBinding mBinding;

        public ViewHolder(View itemView) {
            super(itemView);
            mBinding = DataBindingUtil.bind(itemView);
        }
    }
}
