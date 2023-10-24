package com.gp.customer.adapters;

import android.content.Context;

import androidx.databinding.DataBindingUtil;
import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;

import com.bignerdranch.expandablerecyclerview.ParentViewHolder;
import com.gp.customer.R;
import com.gp.customer.databinding.ItemSubcategoryFragmentElvGroupBinding;
import com.gp.customer.handler.subcategory.SubCategoryHandler;
import com.gp.customer.model.main.Category;
import com.gp.customer.utility.Utils;

import java.util.List;

public class SubCategoryExpandableRecyclerAdapter extends RecyclerView.Adapter<SubCategoryExpandableRecyclerAdapter.SubCategoryParentViewHolder> {
    private final List<Category> mCategoriesData;
    private LayoutInflater mInflater;
    private Context mContext;

    public SubCategoryExpandableRecyclerAdapter(Context context, @NonNull List<Category> itemList) {
        mContext = context;
        mCategoriesData = itemList;
        mInflater = LayoutInflater.from(context);
    }


    @NonNull
    @Override
    public SubCategoryParentViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = mInflater.inflate(R.layout.item_subcategory_fragment_elv_group, parent, false);
        CardView linearLayout = view.findViewById(R.id.grid_home_ll);
        linearLayout.setLayoutParams(new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, (int) (Utils.getScreenWidth() / 2.5)));
        return new SubCategoryParentViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull SubCategoryParentViewHolder holder, int position) {
        holder.mBindingParent.setData(mCategoriesData.get(position));
        SubCategoryHandler subCategoryHandler = new SubCategoryHandler(mContext, position, holder.mBindingParent, mCategoriesData);
        holder.mBindingParent.setMyHandler((subCategoryHandler));
    }

    @Override
    public int getItemCount() {
        return mCategoriesData.size();
    }

    class SubCategoryParentViewHolder extends ParentViewHolder {
        ItemSubcategoryFragmentElvGroupBinding mBindingParent;

        SubCategoryParentViewHolder(View itemView) {
            super(itemView);
            mBindingParent = DataBindingUtil.bind(itemView);
        }
    }
}
