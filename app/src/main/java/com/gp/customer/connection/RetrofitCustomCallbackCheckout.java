package com.gp.customer.connection;


import android.content.Context;
import android.util.Log;

import com.gp.customer.databasehandler.OfflineDataBaseHandler;
import com.gp.customer.exception.NoConnectivityException;
import com.gp.customer.model.BaseModel;
import com.gp.customer.model.checkout.ShippingMethodInfoModel;
import com.gp.customer.model.requestmodel.BillingShippingRequestModel;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;


public class RetrofitCustomCallbackCheckout<T> implements Callback<ShippingMethodInfoModel> {
    private static Call<BaseModel> oldCall;
    private final RetrofitCallback retrofitCallBack;
    private final Context mContext;
    private final BillingShippingRequestModel requestModel;
    String TAG = "RetrofitCustomCallback";
    private OfflineDataBaseHandler offLineDBHandler;
    private String dbMethodName;
    private String id;

    public RetrofitCustomCallbackCheckout(Context context, RetrofitCallback callback, BillingShippingRequestModel requestModel/*, T t*/) {
        Log.d(TAG, "onResponse: 1");
        this.mContext = context;
        this.offLineDBHandler = new OfflineDataBaseHandler(mContext);
        this.id = id;
        this.dbMethodName = dbMethodName;
        this.retrofitCallBack = callback;
        this.requestModel = requestModel;
        RetrofitCalls.getShippingMethodData(mContext, this, requestModel);

//        this.t = t;
    }


    @Override
    public void onResponse(Call<ShippingMethodInfoModel> call, Response<ShippingMethodInfoModel> response) {
//        Gson gson = new Gson();
//        Log.d("Test", gson.toJson(response.body()).toString());
        if (response.isSuccessful()) {
            retrofitCallBack.onSuccess(response.body(), requestModel);
        }
    }

    @Override
    public void onFailure(Call<ShippingMethodInfoModel> call, Throwable t) {
        Log.d(TAG, "onResponse: 3");
        t.printStackTrace();
        if (t instanceof NoConnectivityException) {
            t.printStackTrace();
        }
    }

    public interface RetrofitCallback {
        public void onSuccess(ShippingMethodInfoModel response, BillingShippingRequestModel requestModel);
    }

}
