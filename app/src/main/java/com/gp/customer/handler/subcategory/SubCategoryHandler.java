package com.gp.customer.handler.subcategory;

import android.content.Context;
import android.content.Intent;
import android.util.Log;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.google.gson.Gson;
import com.gp.customer.activity.CategoryActivity;
import com.gp.customer.activity.Subcategory;
import com.gp.customer.databinding.ItemSubcategoryFragmentElvGroupBinding;
import com.gp.customer.model.main.Category;

import java.util.List;


public class SubCategoryHandler {

    private static LinearLayout oldNavParentLl;
    private static TextView oldTextView;
    private final Context mContext;
    ItemSubcategoryFragmentElvGroupBinding mBinding;
    private List<Category> subcategories;
    private int position;

    public SubCategoryHandler(Context context, int positon, ItemSubcategoryFragmentElvGroupBinding mBinding, List<Category> subcategories) {
        mContext = context;
        this.position = positon;
        this.mBinding = mBinding;
        this.subcategories = subcategories;
    }

    public SubCategoryHandler(Context context, int positon) {
        mContext = context;
        this.position = positon;
    }

    public void onClickCategory() {
     /*   if (oldNavParentLl != null) {
            oldNavParentLl.setBackgroundColor(ContextCompat.getColor(mContext, R.color.white_background));
            oldTextView.setTextColor(ContextCompat.getColor(mContext, R.color.gray));
        }
        mBinding.itemLayout.setBackgroundColor(ContextCompat.getColor(mContext, R.color.accent_color));
        mBinding.lblListHeader.setTextColor(ContextCompat.getColor(mContext, R.color.textcolor_white));
        oldNavParentLl = mBinding.itemLayout;
        oldTextView = mBinding.lblListHeader;*/
        if (subcategories.get(position).getSubcategories().size() > 0) {
            Intent intent = new Intent(mContext, Subcategory.class);
            intent.putExtra("menuId", position);
//            if(subcategories.size() > 0 )
//                subcategories.remove(0);
            intent.putExtra("categoryList", new Gson().toJson(subcategories));
            mContext.startActivity(intent);
        } else {
            Intent intent = new Intent(mContext, CategoryActivity.class);
            intent.putExtra("ID", subcategories.get(position).getCategoryId());
            intent.putExtra("CATEGORYNAME", subcategories.get(position).getCategory());
            mContext.startActivity(intent);
        }
    }
}