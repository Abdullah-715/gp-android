package com.gp.customer.handler.main;

import android.content.Context;
import android.content.Intent;
import android.view.View;

import com.gp.customer.activity.BaseActivity;
import com.gp.customer.activity.CategoryActivity;
import com.gp.customer.model.main.Brand;

/**
 * Created by ashwini.gupta on 7/6/17.
 */

public class BrandActvityClickHandler {
    private final Context mContext;

    public BrandActvityClickHandler(Context context) {
        mContext = context;
    }

    public void onClickBrand(View view, Brand brand) {
        Intent intent = new Intent(mContext, CategoryActivity.class);
        intent.putExtra("Varient_Id", brand.getVariantId());
        intent.putExtra("Varient_Name", brand.getVariant());
//        mContext.startActivity(intent);
        ((BaseActivity) mContext).transitionTo(intent);

    }

}
