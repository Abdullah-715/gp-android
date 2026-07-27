package com.gp.customer.handler.order;

import android.content.Context;

import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.graphics.Color;
import android.view.View;

import com.gp.customer.R;
import com.gp.customer.SweetAlertDialogUtil;
import com.gp.customer.activity.Cart;
import com.gp.customer.connection.RetrofitCalls;
import com.gp.customer.fragments.OrderCommunicationFrag;
import com.gp.customer.fragments.ViewTrackOrderDeatils;
import com.gp.customer.model.NormalResponse;
import com.gp.customer.model.ReorderResponse;
import com.gp.customer.model.dashboard.GDPR;
import com.gp.customer.model.orders.Post;
import com.gp.customer.model.orders.TrackingId;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import cn.pedant.SweetAlert.SweetAlertDialog;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/**
 * Created by ashwini.gupta on 6/9/17.
 */

public class OrderDetailHandler implements Callback<ReorderResponse> {
    private Context mContext;
    private String orderId;
    SweetAlertDialog pDialog;
    View view;

    public OrderDetailHandler(Context context, String orderId) {
        mContext = context;
        this.orderId = orderId;
    }

    public void onClickCommunication(View v, String threadId, ArrayList<Post> communicationList, GDPR gdpr) {
        FragmentManager fragmentManager = ((AppCompatActivity) mContext).getSupportFragmentManager();
        FragmentTransaction fragmentTransaction = fragmentManager.beginTransaction();
        fragmentTransaction.setCustomAnimations(android.R.anim.slide_in_left, android.R.anim.slide_out_right);
        fragmentTransaction.replace(android.R.id.content, OrderCommunicationFrag.newInstance(communicationList, threadId, orderId, gdpr), OrderCommunicationFrag.class.getSimpleName());
        fragmentTransaction.addToBackStack(OrderCommunicationFrag.class.getSimpleName() + "backstack");
        fragmentTransaction.commit();
    }

    public void onClickTrackOrders(View v, List<TrackingId> trackingIds) {
        FragmentManager fragmentManager = ((AppCompatActivity) mContext).getSupportFragmentManager();
        FragmentTransaction fragmentTransaction = fragmentManager.beginTransaction();
        fragmentTransaction.setCustomAnimations(android.R.anim.slide_in_left, android.R.anim.slide_out_right);
        fragmentTransaction.replace(android.R.id.content, ViewTrackOrderDeatils.newInstance((Serializable) trackingIds), ViewTrackOrderDeatils.class.getSimpleName());
        fragmentTransaction.addToBackStack(ViewTrackOrderDeatils.class.getSimpleName() + "backstack");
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
    public void onClickReorderExtends(View view, String orderId) {
        this.view = view;
        pDialog = new SweetAlertDialog(mContext, SweetAlertDialog.PROGRESS_TYPE);
        pDialog.getProgressHelper().setBarColor(Color.parseColor("#A5DC86"));
        pDialog.setTitleText(mContext.getString(R.string.dialog_adding));
        pDialog.setCancelable(false);
        pDialog.show();
        ReorderRequestData requestData = new ReorderRequestData();
//        RetrofitCalls.reorderExtendOrder(mContext, this, requestData, orderId);
    }

//    @Override
//    public void onResponse(Call<ReorderResponse> call, Response<ReorderResponse> response) {
//        if(response.isSuccessful()){
//            if (pDialog != null) {
//                pDialog.dismiss();
//            }
//        }
//
//        if (response.body().getError()) {
//            new SweetAlertDialogUtil(mContext).errorType(mContext.getString(R.string.opps), response.body().getMessage());
//
//        } else {
//            Intent menuIntent = new Intent(mContext, Cart.class);
//            menuIntent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
//            mContext.startActivity(menuIntent);
//        }
//    }
@Override
public void onResponse(Call<ReorderResponse> call, Response<ReorderResponse> response) {

    if (pDialog != null) {
        pDialog.dismiss();
    }

    if (!response.isSuccessful() || response.body() == null) {
        new SweetAlertDialogUtil(mContext)
                .errorType("Error", "Something went wrong");
        return;
    }

    ReorderResponse reorderResponse = response.body();

    if (reorderResponse.isStockIssue()) {

        showStockDialog();

    } else {

        callExtendOrderApi();
    }
}
    @Override
    public void onFailure(Call<ReorderResponse> call, Throwable t) {

        if (pDialog != null) {
            pDialog.dismiss();
        }

        new SweetAlertDialogUtil(mContext)
                .errorType("Error", "Network error");
    }
    private void showStockDialog() {

        new SweetAlertDialog(mContext, SweetAlertDialog.WARNING_TYPE)
                .setTitleText("Some items unavailable")
                .setContentText("Some items are not available in requested quantity.")
                .setConfirmText("Continue")
                .setCancelText("Close")
                .showCancelButton(true)

                .setConfirmClickListener(sDialog -> {

                    sDialog.dismissWithAnimation();
                    callExtendOrderApi();

                })

                .setCancelClickListener(SweetAlertDialog::dismissWithAnimation)

                .show();
    }
    private void callExtendOrderApi() {

        pDialog = new SweetAlertDialog(mContext, SweetAlertDialog.PROGRESS_TYPE);
        pDialog.getProgressHelper().setBarColor(Color.parseColor("#A5DC86"));
        pDialog.setTitleText(mContext.getString(R.string.dialog_adding));
        pDialog.setCancelable(false);
        pDialog.show();

        ReorderRequestData requestData = new ReorderRequestData();

        RetrofitCalls.reorderExtendOrder(
                mContext,
                new Callback<NormalResponse>() {

                    @Override
                    public void onResponse(Call<NormalResponse> call, Response<NormalResponse> response) {

                        if (pDialog != null) {
                            pDialog.dismiss();
                        }

                        if (response.body().getError()) {

                            new SweetAlertDialogUtil(mContext)
                                    .errorType("Oops", response.body().getMessage());

                        } else {

                            Intent intent = new Intent(mContext, Cart.class);
                            intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
                            mContext.startActivity(intent);
                        }
                    }

                    @Override
                    public void onFailure(Call<NormalResponse> call, Throwable t) {

                        if (pDialog != null) {
                            pDialog.dismiss();
                        }
                    }
                },
                requestData,
                orderId
        );
    }

}
