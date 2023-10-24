package com.gp.customer.adapters;

import android.content.Context;

import androidx.databinding.DataBindingUtil;
import androidx.recyclerview.widget.RecyclerView;

import android.text.Html;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.gp.customer.R;
import com.gp.customer.databinding.ItemPaymentMethodLayoutBinding;
import com.gp.customer.model.checkout.PaymentMethod;

import java.util.List;

public class PaymentMethodAdapter extends RecyclerView.Adapter<PaymentMethodAdapter.MyViewholder> {

    private final Context mContext;
    private List<PaymentMethod> paymentMethodsList;

    public PaymentMethodAdapter(Context context, List<PaymentMethod> paymentMethods) {
        mContext = context;
        paymentMethodsList = paymentMethods;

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
        if (!TextUtils.isEmpty(paymentMethodsList.get(position).getDescription())) {
            holder.mBinding.tvDescription.setVisibility(View.VISIBLE);
            holder.mBinding.tvDescription.setText(paymentMethodsList.get(position).getDescription());
        } else {
            holder.mBinding.tvDescription.setVisibility(View.GONE);
        }
        holder.mBinding.tvInstruction.setText((Html.fromHtml(paymentMethodsList.get(position).getInstructions())));

        holder.mBinding.rbMethod.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                for (int i = 0; i < paymentMethodsList.size(); i++) {
                    paymentMethodsList.get(i).setSelected(false);
                }
                paymentMethodsList.get(holder.getAdapterPosition()).setSelected(true);
                notifyDataSetChanged();
            }
        });
        holder.mBinding.llPaymentMethod.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                for (int i = 0; i < paymentMethodsList.size(); i++) {
                    paymentMethodsList.get(i).setSelected(false);
                }
                paymentMethodsList.get(holder.getAdapterPosition()).setSelected(true);
                notifyDataSetChanged();
            }
        });
    }

    @Override
    public int getItemCount() {
        return paymentMethodsList.size();
    }

    public class MyViewholder extends RecyclerView.ViewHolder {
        ItemPaymentMethodLayoutBinding mBinding;

        public MyViewholder(ItemPaymentMethodLayoutBinding binding) {
            super(binding.getRoot());
            this.mBinding = binding;
        }
    }
}
