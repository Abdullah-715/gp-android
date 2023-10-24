package com.gp.customer.adapters;

import android.content.Context;

import androidx.databinding.DataBindingUtil;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.gp.customer.R;
import com.gp.customer.databinding.ItemAreaStateListLayoutBinding;
import com.gp.customer.model.CitiesBean;

import java.util.ArrayList;

public class AreaListAdapter extends RecyclerView.Adapter<AreaListAdapter.MyViewholder> {

    private final ArrayList<CitiesBean.StatesBean> mStateBeansList;
    private final Context mContext;
    private final OnItemClickListner mListner;

    public AreaListAdapter(Context context, ArrayList<CitiesBean.StatesBean> stateBeanList, OnItemClickListner listner) {
        mContext = context;
        mStateBeansList = stateBeanList;
        mListner = listner;
    }

    @Override
    public MyViewholder onCreateViewHolder(ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(mContext);
        ItemAreaStateListLayoutBinding binding = DataBindingUtil.inflate(inflater, R.layout.item_area_state_list_layout, parent, false);
        return new MyViewholder(binding);
    }

    @Override
    public void onBindViewHolder(MyViewholder holder, int position) {
        holder.binding.textArea.setBackground(ContextCompat.getDrawable(mContext, mStateBeansList.get(position).isSelected() ? R.drawable.blue_stroke_wite_bg : R.drawable.grey_troke_withe_solid));
        holder.binding.textArea.setTextColor(ContextCompat.getColor(mContext, mStateBeansList.get(position).isSelected() ? R.color.colorPrimary : R.color.grey_700));
        holder.binding.textArea.setText(mStateBeansList.get(position).getState());
        holder.binding.textArea.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                mListner.onItemClick(holder.getAdapterPosition());
            }
        });
       /* Picasso.with(mContext).load(mCartProductList.get(position).getImagePath())
                .into(holder.binding.productImage);*/
//        holder.binding.productName.setText(mCartProductList.get(position).getProduct());
//        holder.binding.productQuantity.setText(mCartProductList.get(position).getQty() + " Items(s)");
//        holder.binding.price.setText(mCartProductList.get(position).getFormatSubtotal());

    }

    @Override
    public int getItemCount() {
        return mStateBeansList.size();
    }

    public interface OnItemClickListner {
        void onItemClick(int position);
    }

    public class MyViewholder extends RecyclerView.ViewHolder {
        ItemAreaStateListLayoutBinding binding;

        public MyViewholder(ItemAreaStateListLayoutBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }
    }
}
