package com.gp.customer.adapters;

import android.content.Context;

import androidx.databinding.DataBindingUtil;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.gp.customer.R;
import com.gp.customer.databinding.ItemTopBrandsBinding;
import com.gp.customer.handler.main.BrandActvityClickHandler;
import com.gp.customer.model.main.Brand;
import com.gp.customer.utility.Utils;

import java.util.ArrayList;


public class GridLayoutRecyclerViewAdapter extends RecyclerView.Adapter<GridLayoutRecyclerViewAdapter.ViewHolder> {

    private float layoutSize;
    private Context mContext;
    private ArrayList<Brand> brandArray;
    private int arraySize;

    public GridLayoutRecyclerViewAdapter(Context context, ArrayList<Brand> brandArray, int arraySize, float layoutSize) {
        mContext = context;
        this.brandArray = brandArray;
        this.arraySize = arraySize;
        this.layoutSize = layoutSize;
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        LayoutInflater layoutinflater = LayoutInflater.from(mContext);

        View view = layoutinflater.inflate(R.layout.item_top_brands, parent, false);
        ItemTopBrandsBinding brandBinder = DataBindingUtil.bind(view);

        GridLayoutManager.LayoutParams layoutParams = (GridLayoutManager.LayoutParams) view.getLayoutParams();
        layoutParams.width = ((int) (Utils.getScreenWidth() / layoutSize));
        layoutParams.height = ((int) (Utils.getScreenWidth() / layoutSize));
        view.setLayoutParams(layoutParams);
        return new ViewHolder(brandBinder);
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {
        final Brand brand = brandArray.get(position);
        holder.binding.setBrand(brand);
        holder.binding.setSizeDevider(3);
        holder.binding.setHandler(new BrandActvityClickHandler(mContext));
        holder.binding.executePendingBindings();
    }

    @Override
    public int getItemCount() {
        return this.arraySize;
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        ItemTopBrandsBinding binding;

        public ViewHolder(ItemTopBrandsBinding itemView) {
            super(itemView.getRoot());
            binding = itemView;
        }
    }
}