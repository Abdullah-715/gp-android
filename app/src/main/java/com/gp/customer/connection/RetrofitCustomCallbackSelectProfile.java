package com.gp.customer.connection;

import android.content.Context;
import android.util.Log;

import com.gp.customer.databasehandler.OfflineDataBaseHandler;
import com.gp.customer.exception.NoConnectivityException;
import com.gp.customer.model.BaseModel;
import com.gp.customer.model.SelectMultipleProfileResponse;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class RetrofitCustomCallbackSelectProfile<T> implements Callback<SelectMultipleProfileResponse> {
    private static Call<BaseModel> oldCall;
    private final RetrofitCallback retrofitCallBack;
    private final Context mContext;
    String TAG = "RetrofitCustomCallback";
    private String profileId;
    private OfflineDataBaseHandler offLineDBHandler;
    private String dbMethodName;
    private String id;

    public RetrofitCustomCallbackSelectProfile(Context context, RetrofitCallback callback, String profile_id) {
        Log.d(TAG, "onResponse: 1");
        this.mContext = context;
        this.offLineDBHandler = new OfflineDataBaseHandler(mContext);
        this.id = id;
        this.profileId = profile_id;
        this.dbMethodName = dbMethodName;
        this.retrofitCallBack = callback;
        RetrofitCalls.selectMultiProfileEdit(mContext, this, profileId);

//        this.t = t;
    }


    @Override
    public void onResponse(Call<SelectMultipleProfileResponse> call, Response<SelectMultipleProfileResponse> response) {
//        Gson gson = new Gson();
//        Log.d("Test", gson.toJson(response.body()).toString());
        if (response.isSuccessful()) {
            retrofitCallBack.onSuccessSelectProfile(response.body());
        }
    }

    @Override
    public void onFailure(Call<SelectMultipleProfileResponse> call, Throwable t) {
        Log.d(TAG, "onResponse: 3");
        t.printStackTrace();
        if (t instanceof NoConnectivityException) {
            t.printStackTrace();
        }
    }

    public interface RetrofitCallback {
        public void onSuccessSelectProfile(SelectMultipleProfileResponse response);
    }

}
