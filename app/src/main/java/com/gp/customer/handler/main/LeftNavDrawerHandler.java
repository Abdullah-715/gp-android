package com.gp.customer.handler.main;

import android.content.Context;
import android.content.Intent;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.gp.customer.activity.CategoryActivity;
import com.google.gson.Gson;
import com.gp.customer.R;
import com.gp.customer.activity.MainActivity;
import com.gp.customer.activity.PageActivity;
import com.gp.customer.activity.SplashScreen;
import com.gp.customer.activity.SubCategoryActivityNew;
import com.gp.customer.databinding.ListNavDrawerParentBinding;
import com.gp.customer.helper.AppSharedPref;
import com.gp.customer.helper.Helper;
import com.gp.customer.model.main.ActiveCurrency;
import com.gp.customer.model.main.ActiveLanguage;
import com.gp.customer.model.main.Category;
import com.gp.customer.model.main.Page;

import java.util.List;


public class LeftNavDrawerHandler {

    private static LinearLayout oldNavParentLl;
    private static TextView oldTextView;
    private final Context mContext;
    ListNavDrawerParentBinding mBinding;
    MainActivity mainActivityObj;
    private int position;
    private boolean isLanguageSelected = false;
    private boolean isCurrencySelected = false;
    private List<Category> categoriesList;


    public LeftNavDrawerHandler(Context context, int positon, ListNavDrawerParentBinding mBinding, List<Category> categoriesList) {
        mContext = context;
        this.position = positon;
        this.mBinding = mBinding;
        this.categoriesList = categoriesList;
        mainActivityObj = (MainActivity) context;
    }

    //    public LeftNavDrawerHandler(Context context, int positon) {
//        mContext = context;
//        this.position = positon;
//        mainActivityObj = (MainActivity) context;
//    }
    public LeftNavDrawerHandler(Context context) {
        mContext = context;
        mainActivityObj = (MainActivity) context;
    }

    public LeftNavDrawerHandler(Context context, boolean isCurrencySelected, int positon) {
        mContext = context;
        this.position = positon;
        this.isCurrencySelected = isCurrencySelected;
    }

    public LeftNavDrawerHandler(Context context, int positon, boolean isLanguageSelected) {
        mContext = context;
        this.position = positon;
        this.isLanguageSelected = isLanguageSelected;
    }

    public void onClickCategory() {
      /*  if (oldNavParentLl != null) {
            oldNavParentLl.setBackgroundColor(ContextCompat.getColor(mContext, R.color.white_background));
            oldTextView.setTextColor(ContextCompat.getColor(mContext, R.color.gray));
        }
        mBinding.parentCategoryItemLl.setBackgroundColor(ContextCompat.getColor(mContext, R.color.accent_color));
        mBinding.navDrawerParentTitle.setTextColor(ContextCompat.getColor(mContext, R.color.textcolor_white));
        oldNavParentLl = mBinding.parentCategoryItemLl;
        oldTextView = mBinding.navDrawerParentTitle;*/
        if (categoriesList.get(position).getSubcategories().size() > 0) {
            Intent intent = new Intent(mContext, SubCategoryActivityNew.class);
            intent.putExtra("menuId", position);
            intent.putExtra("category_name", categoriesList.get(position).getCategory());
            intent.putExtra("categoryList", new Gson().toJson(categoriesList));
            mContext.startActivity(intent);
            mainActivityObj.closeDrawer();
        } else {
            Intent intent = new Intent(mContext, CategoryActivity.class);
            intent.putExtra("ID", categoriesList.get(position).getCategoryId());
            intent.putExtra("CATEGORYNAME", categoriesList.get(position).getCategory());
            mContext.startActivity(intent);
            mainActivityObj.closeDrawer();
        }
//        Intent intent = new Intent(mContext, SubCategoryActivityNew.class);
//        intent.putExtra("menuId", position);
//        intent.putExtra("category_name", categoriesList.get(position).getCategory());
//        intent.putExtra("categoryList", new Gson().toJson(categoriesList));
//        mContext.startActivity(intent);
//        mainActivityObj.closeDrawer();
    }

    public void onClickLanguageOrCurrency(Object modelData) {
        if (modelData instanceof ActiveLanguage) {
            ActiveLanguage languageData = (ActiveLanguage) modelData;
            AppSharedPref.setLanguageCode(mContext, languageData.getLangCode());
            if (!isLanguageSelected) {
                Intent intent = new Intent(mContext, SplashScreen.class);
                ((MainActivity) mContext).finish();
                mContext.startActivity(intent);
            } else {
                Helper.showWarnningToast(mContext, String.format(mContext.getString(R.string.already_selected), languageData.getName()));
            }
        } else {
            ActiveCurrency currencyData = (ActiveCurrency) modelData;
            AppSharedPref.setCurrencyCode(mContext, currencyData.getCurrencyCode());
            if (!isCurrencySelected) {
                Intent intent = new Intent(mContext, SplashScreen.class);
                ((MainActivity) mContext).finish();
                mContext.startActivity(intent);
            } else {
                Helper.showWarnningToast(mContext, String.format(mContext.getString(R.string.already_selected), currencyData.getDescription()));
            }
        }

    }

    public void onClickPage(Page page) {
        Intent intent = new Intent(mContext, PageActivity.class);
        intent.putExtra("pageId", page.getPageId());
        intent.putExtra("pageName", page.getPageName());
        mContext.startActivity(intent);
        mainActivityObj.closeDrawer();
    }
}