package com.gp.customer.adapters;

import android.content.Context;

import androidx.databinding.DataBindingUtil;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;

import com.gp.customer.R;
import com.gp.customer.databinding.OrderedProductsInfBinding;
import com.gp.customer.handler.myaccount.MyOrderDetailHandler;
import com.gp.customer.model.orders.Product;

import java.util.List;


public class ViewOrderDetailProductRV extends RecyclerView.Adapter<ViewOrderDetailProductRV.MyViewHolder> {
    private final Context mContext;
    boolean isWalletProduct = false;
    private List<Product> productlist;

    public ViewOrderDetailProductRV(Context context, List<Product> productlist) {
        mContext = context;
        this.productlist = productlist;
    }

    public ViewOrderDetailProductRV(Context context, List<Product> productlist, boolean isWalletProduct) {
        mContext = context;
        this.productlist = productlist;
        this.isWalletProduct = isWalletProduct;
    }

    @Override
    public MyViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(mContext);
        OrderedProductsInfBinding binding = DataBindingUtil.inflate(inflater, R.layout.ordered_products_inf, parent, false);
        return new MyViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(MyViewHolder holder, int position) {
        holder.binding.setProduct(productlist.get(position));
        holder.binding.setHandler(new MyOrderDetailHandler(mContext));
        holder.binding.setIsWalletProduct(isWalletProduct);
        holder.binding.executePendingBindings();
    }

    @Override
    public int getItemCount() {
        return productlist.size();
    }

    public View line() {

        View v = new View(mContext);
        v.setBackgroundColor(mContext.getResources().getColor(R.color.line_color));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, 1);

        layoutParams.setMargins(10, 10, 10, 10);
        v.setLayoutParams(layoutParams);
//        v.setPadding(0, 10, 0, 20);
        return v;

    }

    public class MyViewHolder extends RecyclerView.ViewHolder {
        OrderedProductsInfBinding binding;

        public MyViewHolder(OrderedProductsInfBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }
    }
}
