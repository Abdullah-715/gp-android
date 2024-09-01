package com.gp.customer.adapters;

import android.content.Context;
import android.net.Uri;
import android.text.Html;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.databinding.DataBindingUtil;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.gp.customer.R;
import com.gp.customer.databinding.ItemPaymentMethodLayoutBinding;
import com.gp.customer.model.checkout.PaymentMethod;

import java.util.List;

public class PaymentMethodAdapter extends RecyclerView.Adapter<PaymentMethodAdapter.MyViewholder> {

    private final Context mContext;
    private List<PaymentMethod> paymentMethodsList;
    private int selectedPosition = -1;

    public PaymentMethodAdapter(Context context, List<PaymentMethod> paymentMethods) {
        mContext = context;
        paymentMethodsList = paymentMethods;
        for (int i = 0; i < paymentMethods.size(); i++) {
            if (paymentMethods.get(i).isSelected()) {
                selectedPosition = i;
                break;
            }
        }
    }

    @Override
    public MyViewholder onCreateViewHolder(ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(mContext);
        ItemPaymentMethodLayoutBinding binding = DataBindingUtil.inflate(inflater, R.layout.item_payment_method_layout, parent, false);
        return new MyViewholder(binding);
    }

    @Override
    public void onBindViewHolder(MyViewholder holder, int position) {
        holder.mBinding.rbMethod.setChecked(paymentMethodsList.get(position).isSelected());
        holder.mBinding.tvPayment.setText(paymentMethodsList.get(position).getPayment());

        Glide.with(mContext)
                .load(Uri.parse(paymentMethodsList.get(position).getPaymentIcon()))
                .into(holder.mBinding.paymentIcon);

        holder.mBinding.rbMethod.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                updateSelectedMethod(holder.getAdapterPosition());
            }
        });

        holder.mBinding.llPaymentMethod.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                updateSelectedMethod(holder.getAdapterPosition());
            }
        });
    }

    @Override
    public int getItemCount() {
        return paymentMethodsList.size();
    }

    public PaymentMethod getSelectedPaymentMethod() {
        if (selectedPosition != -1) {
            return paymentMethodsList.get(selectedPosition);
        }
        return null;
    }

    private void updateSelectedMethod(int position) {
        if (selectedPosition != position) {
            if (selectedPosition != -1) {
                paymentMethodsList.get(selectedPosition).setSelected(false);
                notifyItemChanged(selectedPosition);
            }
            paymentMethodsList.get(position).setSelected(true);
            selectedPosition = position;
            notifyItemChanged(selectedPosition);
        }
    }

    public class MyViewholder extends RecyclerView.ViewHolder {
        ItemPaymentMethodLayoutBinding mBinding;

        public MyViewholder(ItemPaymentMethodLayoutBinding binding) {
            super(binding.getRoot());
            this.mBinding = binding;
        }
    }
}
