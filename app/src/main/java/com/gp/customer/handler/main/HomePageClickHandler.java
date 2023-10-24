package com.gp.customer.handler.main;

import android.content.Context;
import android.content.Intent;
import android.view.View;

import com.gp.customer.activity.CategoryActivity;
import com.gp.customer.SweetAlertDialogUtil;
import com.gp.customer.activity.BaseActivity;
import com.gp.customer.activity.BrandsActivity;
import com.gp.customer.activity.MainActivity;
import com.gp.customer.model.main.Brand;

import java.util.ArrayList;

import cn.pedant.SweetAlert.SweetAlertDialog;

/**
 * Created by ashwini.gupta on 5/6/17.
 */

public class HomePageClickHandler {

    private final Context mContext;
    private SweetAlertDialogUtil progress;
    private SweetAlertDialog dialog;

    public HomePageClickHandler(Context context) {
        mContext = context;
    }


    public void onClickShopByCategoryProducts(View view, String name, String id, int position) {
//        if (((MainActivity) mContext).categoriesList.get(position).getSubcategories().size() > 0) {
//            Intent intent = new Intent(mContext, Subcategory.class);
//            intent.putExtra("menuId", position);
//            intent.putExtra("categoryList", new Gson().toJson(((MainActivity) mContext).categoriesList));
//            int[] startingLocation = new int[2];
//            view.getLocationOnScreen(startingLocation);
//            startingLocation[0] += view.getWidth() / 2;
//            intent.putExtra(ARG_REVEAL_START_LOCATION, startingLocation);
//            view.getContext().startActivity(intent);
//        } else {
        Intent intent = new Intent(mContext, CategoryActivity.class);
        intent.putExtra("ID", ((MainActivity) mContext).categoriesList.get(position).getCategoryId());
        intent.putExtra("CATEGORYNAME", ((MainActivity) mContext).categoriesList.get(position).getCategory());
        view.getContext().startActivity(intent);
//        }
    }

    public void onClickViewAllBrand(View view, ArrayList<Brand> brand) {
        Intent intent = new Intent(mContext, BrandsActivity.class);
        intent.putParcelableArrayListExtra("Brands", brand);
//        mContext.startActivity(intent);
        ((BaseActivity) mContext).transitionTo(intent);
    }
}
