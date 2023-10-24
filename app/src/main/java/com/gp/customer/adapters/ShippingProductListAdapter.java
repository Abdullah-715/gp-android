package com.gp.customer.adapters;

import android.content.Context;

import androidx.databinding.DataBindingUtil;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.ViewGroup;

import com.gp.customer.R;
import com.gp.customer.databinding.ItemShippingProductsLayoutBinding;
import com.gp.customer.model.checkout.Product;

import java.util.List;

public class ShippingProductListAdapter extends RecyclerView.Adapter<ShippingProductListAdapter.MyViewholder> {

    private final Context mContext;
    private List<Product> productsList;

    public ShippingProductListAdapter(Context context, List<Product> products) {
        mContext = context;
        productsList = products;

    }

    @Override
    public MyViewholder onCreateViewHolder(ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(mContext);
        ItemShippingProductsLayoutBinding binding = DataBindingUtil.inflate(inflater, R.layout.item_shipping_products_layout, parent, false);
        return new MyViewholder(binding);
    }

    @Override
    public void onBindViewHolder(MyViewholder holder, int position) {
        holder.mBinding.tvCount.setText("(" + (position + 1) + ")");
        holder.mBinding.tvProductName.setText(productsList.get(position).getProduct());
//        holder.mBinding.tvDelivery.setText("( "+productsList.get(position).getDeliveryTime()+" )");

    }

    @Override
    public int getItemCount() {
        return productsList.size();
    }

    public class MyViewholder extends RecyclerView.ViewHolder {
        ItemShippingProductsLayoutBinding mBinding;

        public MyViewholder(ItemShippingProductsLayoutBinding binding) {
            super(binding.getRoot());
            this.mBinding = binding;
        }
    }
}
