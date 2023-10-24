package com.gp.customer.adapters;

import android.content.Context;

import androidx.databinding.DataBindingUtil;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.ViewGroup;

import com.gp.customer.R;
import com.gp.customer.databinding.AppliedGiftCodeBinding;
import com.gp.customer.handler.cart.CartActivityHandler;

import java.util.List;


public class AppliedGiftCertificateRVAdapter extends RecyclerView.Adapter<AppliedGiftCertificateRVAdapter.ViewHolder> {
    private final List<String> mAppliedGiftCertificate;
    private final Context mcontext;

    public AppliedGiftCertificateRVAdapter(Context context, List<String> appliedGiftCertificate) {
        mcontext = context;
        mAppliedGiftCertificate = appliedGiftCertificate;
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(mcontext);
        AppliedGiftCodeBinding binding = DataBindingUtil.inflate(inflater, R.layout.applied_gift_code, parent, false);
        return new ViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {
        holder.mBinding.setHandler(new CartActivityHandler(mcontext));
        holder.mBinding.setAppliedGiftCode(mAppliedGiftCertificate.get(position));
    }

    @Override
    public int getItemCount() {
        return mAppliedGiftCertificate.size();
    }

    class ViewHolder extends RecyclerView.ViewHolder {
        AppliedGiftCodeBinding mBinding;

        public ViewHolder(AppliedGiftCodeBinding binding) {
            super(binding.getRoot());
            mBinding = binding;
        }
    }
}
