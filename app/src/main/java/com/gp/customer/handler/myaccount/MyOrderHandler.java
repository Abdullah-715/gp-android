package com.gp.customer.handler.myaccount;

import android.content.Context;
import android.os.Bundle;

import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import android.util.Log;
import android.view.View;
import android.view.ViewGroup;

import com.gp.customer.activity.MainActivity;
import com.gp.customer.fragments.ViewOrderDetails;

/**
 * Created by ashwini.gupta on 19/6/17.
 */

public class MyOrderHandler {
    private Context mContext;
    private ViewGroup mContainer;

    public MyOrderHandler(Context context, ViewGroup container) {
        mContext = context;
        mContainer = container;
    }

    public void onClickViewOrderDetail(View v, String orderId) {
        FragmentManager manager;
        FragmentTransaction fragmentTransaction;
        manager = ((MainActivity) mContext).getSupportFragmentManager();
        fragmentTransaction = manager.beginTransaction();
        Log.d("TAG", "onClickViewOrderDetail: " + fragmentTransaction.toString());
        ViewOrderDetails orderDeatilFargment = new ViewOrderDetails();
        Bundle arg = new Bundle();
        arg.putString("orderId", orderId);
        orderDeatilFargment.setArguments(arg);
//        fragmentTransaction.hide(manager.findFragmentByTag(MyOrders.class.getSimpleName()));
        fragmentTransaction.setCustomAnimations(android.R.anim.fade_in, android.R.anim.fade_out, android.R.anim.slide_in_left, android.R.anim.slide_out_right);
        fragmentTransaction.replace(android.R.id.content, orderDeatilFargment, ViewOrderDetails.class.getSimpleName());
        fragmentTransaction.addToBackStack(ViewOrderDetails.class.getSimpleName() + "BackStack");
        fragmentTransaction.commit();
    }
}
