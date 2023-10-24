package com.gp.customer.handler.myaccount;

import android.content.Context;
import android.content.Intent;

import androidx.appcompat.app.AppCompatActivity;

import android.view.View;

import com.gp.customer.activity.ViewProductSimple1;

import static com.gp.customer.handler.main.HomeProductImageClickHandler.ARG_REVEAL_START_LOCATION;

/**
 * Created by ashwini.gupta on 31/7/17.
 */

public class MyOrderDetailHandler {
    private final Context mContext;

    public MyOrderDetailHandler(Context context) {
        mContext = context;
    }

    public void onClickProductName(View view, String productId, String productName) {
        Intent intent = new Intent(mContext, ViewProductSimple1.class);
        intent.putExtra("idOfProduct", productId);
        intent.putExtra("nameOfProduct", productName);
        int[] startingLocation = new int[2];
        view.getLocationOnScreen(startingLocation);
        startingLocation[0] += view.getWidth() / 2;
        intent.putExtra(ARG_REVEAL_START_LOCATION, startingLocation);
        ((AppCompatActivity) mContext).overridePendingTransition(0, 0);
        mContext.startActivity(intent);
    }
}
