package com.gp.customer.adapters;

import android.content.Context;

import androidx.databinding.DataBindingUtil;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.ViewGroup;

import com.gp.customer.R;
import com.gp.customer.databinding.CheckoutMultiProfileLayoutBinding;
import com.gp.customer.handler.checkout.CheckoutHandler;

import java.util.List;

/**
 * Created by ashwini.gupta on 13/9/17.
 */

public class MultiProfileRVAdaptor extends RecyclerView.Adapter<MultiProfileRVAdaptor.MyViewHolder> {
    private final Context mContext;
    private final List<String> profileIdList, profileNameList, profileTypeList;
    private final CheckoutHandler mHandler;
    private String id;

    public MultiProfileRVAdaptor(Context context, List idList, List nameList, String id, List typeList, CheckoutHandler handler) {
        mContext = context;
        profileIdList = idList;
        profileNameList = nameList;
        profileTypeList = typeList;
        mHandler = handler;
        this.id = id;
    }

    @Override
    public MyViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(mContext);
        CheckoutMultiProfileLayoutBinding binding = DataBindingUtil.inflate(inflater, R.layout.checkout_multi_profile_layout, parent, false);
        return new MyViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(MyViewHolder holder, int position) {
        holder.mBinding.setProfileId(profileIdList.get(position));
        holder.mBinding.setProfileType(profileTypeList.get(position));
        holder.mBinding.setProfileName(profileNameList.get(position));
        holder.mBinding.setHandler(mHandler);
        if (id.equalsIgnoreCase(profileIdList.get(position))) {
            holder.mBinding.setActiveProfile(true);
        } else {
            holder.mBinding.setActiveProfile(false);
        }
    }

    @Override
    public int getItemCount() {
        return profileIdList.size();
    }

    public void setId(String id) {
        this.id = id;
    }

    public void addIdNameType(String profileId, String profileName, String profileType) {
        profileIdList.add(profileId);
        profileNameList.add(profileName);
        profileTypeList.add(profileType);
    }

    public class MyViewHolder extends RecyclerView.ViewHolder {
        CheckoutMultiProfileLayoutBinding mBinding;

        public MyViewHolder(CheckoutMultiProfileLayoutBinding binding) {
            super(binding.getRoot());
            mBinding = binding;
        }
    }
}
