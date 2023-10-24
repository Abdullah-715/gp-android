package com.gp.customer.handler;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.util.Log;
import android.view.View;

import com.gp.customer.R;
import com.gp.customer.SweetAlertDialogUtil;
import com.gp.customer.connection.ApiInterface;
import com.gp.customer.connection.RetrofitCalls;
import com.gp.customer.connection.RetrofitClient;
import com.gp.customer.databinding.ActivityTrackOrderBinding;
import com.gp.customer.helper.AppSharedPref;
import com.gp.customer.helper.Helper;
import com.gp.customer.model.OrderTrackModel;
import com.gp.customer.model.orders.CarrierInfo;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/**
 * Created by ashwini.gupta on 28/3/18.
 */

public class TrackHandler implements Callback<OrderTrackModel> {

    SweetAlertDialogUtil dialog;
    private Context mContext;
    private OrderTrackModel trackData;
    private ActivityTrackOrderBinding mBinding;

    public TrackHandler(Context context) {
        mContext = context;
    }

    public TrackHandler(Context context, OrderTrackModel model, ActivityTrackOrderBinding mainBinding) {
        trackData = model;
        mContext = context;
        dialog = new SweetAlertDialogUtil(context);
        mBinding = mainBinding;
    }

    public static void setOrderTrack(Context mContext, Callback<OrderTrackModel> callback, String trackId) {
        Call<OrderTrackModel> call = RetrofitClient.getClient(mContext).create(ApiInterface.class).setOrderTrack(
                Helper.getAuthToken()
                , trackId
                , AppSharedPref.getLanguageCode(mContext)
        );
        call.enqueue(callback);
    }

    public void onClickSubmit(View view) {
        Log.d("TAG", "onClickSubmit: " + Helper.isStringEmpty(trackData.getTrackData()));
        if (!Helper.isStringEmpty(trackData.getTrackData())) {
            dialog.loading(mContext.getString(R.string.please_wait));
            RetrofitCalls.setOrderTrack(mContext, this, trackData.getTrackData());
        } else {
            mBinding.trackET.setError(mContext.getString(R.string.is_require_text));
        }
    }

    @Override
    public void onResponse(Call<OrderTrackModel> call, Response<OrderTrackModel> response) {
        if (response.body() != null) {
            dialog.dismiss();
            OrderTrackModel model = response.body();
            if (!model.isError()) {
                dialog.successType(null, model.getMsg());
            } else {
                dialog.errorType(null, model.getMsg());
            }
        } else {
            Helper.showErrorToast(mContext, mContext.getString(R.string.sorry_server_error));
        }
    }

    @Override
    public void onFailure(Call<OrderTrackModel> call, Throwable t) {
        Helper.showErrorToast(mContext, mContext.getString(R.string.sorry_server_error));
    }

    public void onClickTrackOrder(CarrierInfo carrierInfo) {
        Intent i = new Intent(Intent.ACTION_VIEW);
        i.setData(Uri.parse(carrierInfo.getTrackingUrl()));
        mContext.startActivity(i);
    }
}
