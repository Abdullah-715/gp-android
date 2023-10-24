package com.gp.customer.adapters;

import android.content.Context;

import androidx.databinding.DataBindingUtil;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.ViewGroup;

import com.gp.customer.R;
import com.gp.customer.databinding.ItemConfirmProductLayoutBinding;
import com.gp.customer.model.cart.CartProduct;

import java.util.List;

public class ConfirmProductListAdapter extends RecyclerView.Adapter<ConfirmProductListAdapter.MyViewholder> {

    private final List<CartProduct> mCartProductList;
    private final Context mContext;

    public ConfirmProductListAdapter(Context context, List<CartProduct> cartProductList) {
        mContext = context;
        mCartProductList = cartProductList;
    }

    @Override
    public MyViewholder onCreateViewHolder(ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(mContext);
        ItemConfirmProductLayoutBinding binding = DataBindingUtil.inflate(inflater, R.layout.item_confirm_product_layout, parent, false);
        return new MyViewholder(binding);
    }

    @Override
    public void onBindViewHolder(MyViewholder holder, int position) {
       /* Picasso.with(mContext).load(mCartProductList.get(position).getImagePath())
                .into(holder.binding.productImage);*/
        holder.binding.setEachProduct(mCartProductList.get(position));
//        holder.binding.productName.setText(mCartProductList.get(position).getProduct());
//        holder.binding.productQuantity.setText(mCartProductList.get(position).getQty() + " Items(s)");
//        holder.binding.price.setText(mCartProductList.get(position).getFormatSubtotal());

    }

    @Override
    public int getItemCount() {
        return mCartProductList.size();
    }

    public class MyViewholder extends RecyclerView.ViewHolder {
        ItemConfirmProductLayoutBinding binding;

        public MyViewholder(ItemConfirmProductLayoutBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }
    }
}
