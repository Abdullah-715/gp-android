package com.gp.customer.connection;

import android.content.Context;
import android.util.Log;

import com.gp.customer.databasehandler.OfflineDataBaseHandler;
import com.gp.customer.exception.NoConnectivityException;
import com.gp.customer.model.BaseModel;
import com.gp.customer.model.GetProfileCountryResponse;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class RetrofitCustomCallbackEditProfile<T> implements Callback<GetProfileCountryResponse> {
    private static Call<BaseModel> oldCall;
    private final RetrofitCallback retrofitCallBack;
    private final Context mContext;
    String TAG = "RetrofitCustomCallback";
    private OfflineDataBaseHandler offLineDBHandler;
    private String dbMethodName;
    private String id;

    public RetrofitCustomCallbackEditProfile(Context context, RetrofitCallback callback) {
        Log.d(TAG, "onResponse: 1");
        this.mContext = context;
        this.offLineDBHandler = new OfflineDataBaseHandler(mContext);
        this.id = id;
        this.dbMethodName = dbMethodName;
        this.retrofitCallBack = callback;
        RetrofitCalls.getCountryList(mContext, this);

//        this.t = t;
    }


    @Override
    public void onResponse(Call<GetProfileCountryResponse> call, Response<GetProfileCountryResponse> response) {
//        Gson gson = new Gson();
//        Log.d("Test", gson.toJson(response.body()).toString());
        if (response.isSuccessful()) {
            retrofitCallBack.onSuccessProfileNew(response.body());
        }
    }

    @Override
    public void onFailure(Call<GetProfileCountryResponse> call, Throwable t) {
        Log.d(TAG, "onResponse: 3");
        t.printStackTrace();
        if (t instanceof NoConnectivityException) {
            t.printStackTrace();
        }
    }

    public interface RetrofitCallback {
        public void onSuccessProfileNew(GetProfileCountryResponse response);
    }

}
