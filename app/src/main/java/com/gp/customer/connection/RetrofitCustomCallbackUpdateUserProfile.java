package com.gp.customer.connection;


import android.content.Context;
import android.util.Log;

import com.gp.customer.model.dashboard.Profiles;
import com.gp.customer.model.requestmodel.CreateProfileRequest;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class RetrofitCustomCallbackUpdateUserProfile<T> implements Callback<Profiles> {
    private final RetrofitCallback retrofitCallBack;
    private final Context mContext;
    private final CreateProfileRequest createProfileRequest;
    String TAG = "RetrofitCustomCallback";
    private String dbMethodName;
    private String id;

    public RetrofitCustomCallbackUpdateUserProfile(Context context, RetrofitCallback callback, CreateProfileRequest createProfileRequest) {
        Log.d(TAG, "onResponse: 1");
        this.mContext = context;
        this.id = id;
        this.createProfileRequest = createProfileRequest;
        this.dbMethodName = dbMethodName;
        this.retrofitCallBack = callback;
        RetrofitCalls.saveProfileData(mContext, this, createProfileRequest);
    }

    @Override
    public void onResponse(Call<Profiles> call, Response<Profiles> response) {
        if (response.isSuccessful()) {
            retrofitCallBack.onSuccessAddProfile(response.body());
        }
    }

    @Override
    public void onFailure(Call<Profiles> call, Throwable t) {

    }


    public interface RetrofitCallback {
        public void onSuccessAddProfile(Profiles response);
    }

}
