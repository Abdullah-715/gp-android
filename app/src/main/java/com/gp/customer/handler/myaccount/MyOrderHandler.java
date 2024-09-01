package com.gp.customer.handler.myaccount;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;

import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import android.util.Log;
import android.view.View;
import android.view.ViewGroup;

import com.gp.customer.R;
import com.gp.customer.SweetAlertDialogUtil;
import com.gp.customer.activity.Cart;
import com.gp.customer.activity.MainActivity;
import com.gp.customer.activity.MyOrders;
import com.gp.customer.connection.RetrofitCalls;
import com.gp.customer.fragments.ViewOrderDetails;
import com.gp.customer.handler.order.ReorderRequestData;
import com.gp.customer.model.NormalResponse;
import com.gp.customer.model.requestmodel.AddToCartRequest;
import com.gp.customer.model.requestmodel.ProductData;

import java.util.HashMap;

import cn.pedant.SweetAlert.SweetAlertDialog;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/**
 * Created by ashwini.gupta on 19/6/17.
 */

public class MyOrderHandler implements Callback<NormalResponse> {
    private Context mContext;
    private ViewGroup mContainer;
    SweetAlertDialog pDialog;
    View view;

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

    public void onClickReorder(View view, String orderId) {
        this.view = view;
        pDialog = new SweetAlertDialog(mContext, SweetAlertDialog.PROGRESS_TYPE);
        pDialog.getProgressHelper().setBarColor(Color.parseColor("#A5DC86"));
        pDialog.setTitleText(mContext.getString(R.string.dialog_adding));
        pDialog.setCancelable(false);
        pDialog.show();
        ReorderRequestData requestData = new ReorderRequestData();
        RetrofitCalls.reorder(mContext, this, requestData, orderId);
    }

    @Override
    public void onResponse(Call<NormalResponse> call, Response<NormalResponse> response) {

        if(response.isSuccessful()){
            if (pDialog != null) {
                pDialog.dismiss();
            }
        }

        if (response.body().getError()) {
            new SweetAlertDialogUtil(mContext).errorType(mContext.getString(R.string.opps), response.body().getMessage());

        } else {
            Intent menuIntent = new Intent(mContext, Cart.class);
            menuIntent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
            mContext.startActivity(menuIntent);
        }

    }

    @Override
    public void onFailure(Call<NormalResponse> call, Throwable t) {

    }
}
