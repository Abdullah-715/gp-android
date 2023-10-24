package com.gp.customer.adapters;

import android.content.Context;

import androidx.databinding.DataBindingUtil;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.RelativeLayout;

import com.gp.customer.R;
import com.gp.customer.databinding.ItemBrandBinding;
import com.gp.customer.handler.main.BrandActvityClickHandler;
import com.gp.customer.model.main.Brand;
import com.gp.customer.utility.Utils;

import java.util.List;

public class BrandeRvAdapter extends RecyclerView.Adapter<BrandeRvAdapter.MyViewHolder> {

    private final Context mContext;
    private final List<Brand> brandList;
    private final int imageWidth = Utils.getScreenWidth();

    public BrandeRvAdapter(Context context, List<Brand> brandList1) {
        mContext = context;
        brandList = brandList1;
    }

    @Override
    public MyViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(mContext);
        ItemBrandBinding category = DataBindingUtil.bind(inflater.inflate(R.layout.item_brand, parent, false));
        MyViewHolder viewHolder = new MyViewHolder(category);
        return viewHolder;
    }

    @Override
    public void onBindViewHolder(final MyViewHolder holder, int position) {
        final Brand brand = brandList.get(position);
        holder.binding.setBrand(brand);
        holder.binding.setSizeDevider(3);
        holder.binding.setHandler(new BrandActvityClickHandler(mContext));
        holder.binding.executePendingBindings();
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) holder.binding.imageView.getLayoutParams();
        layoutParams.width = ((int) (Utils.getScreenWidth() / 3.5));
        layoutParams.height = ((int) (Utils.getScreenWidth() / 3.5));
        holder.binding.imageView.setLayoutParams(layoutParams);
    }

    @Override
    public int getItemCount() {
        if (brandList.size() > 8) {
            return 8;
        }
        return brandList.size();
    }

    static class MyViewHolder extends RecyclerView.ViewHolder {
        ItemBrandBinding binding;

        private MyViewHolder(ItemBrandBinding featuredCategoryBinding) {
            super(featuredCategoryBinding.getRoot());
            binding = featuredCategoryBinding;
        }
    }
}