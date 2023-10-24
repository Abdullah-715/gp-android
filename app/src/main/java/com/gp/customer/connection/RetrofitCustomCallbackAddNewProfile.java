package com.gp.customer.connection;

import android.content.Context;
import android.util.Log;

import com.gp.customer.databasehandler.OfflineDataBaseHandler;
import com.gp.customer.model.BaseModel;
import com.gp.customer.model.dashboard.Profiles;
import com.gp.customer.model.requestmodel.CreateProfileRequestData;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class RetrofitCustomCallbackAddNewProfile<T> implements Callback<Profiles> {
    private static Call<BaseModel> oldCall;
    private final RetrofitCallback retrofitCallBack;
    private final Context mContext;
    private final CreateProfileRequestData createProfileRequest;
    String TAG = "RetrofitCustomCallback";
    private String profileId;
    private OfflineDataBaseHandler offLineDBHandler;
    private String dbMethodName;
    private String id;

    public RetrofitCustomCallbackAddNewProfile(Context context, RetrofitCallback callback, CreateProfileRequestData createProfileRequest) {
        Log.d(TAG, "onResponse: 1");
        this.mContext = context;
        this.offLineDBHandler = new OfflineDataBaseHandler(mContext);
        this.id = id;
        this.createProfileRequest = createProfileRequest;
        this.dbMethodName = dbMethodName;
        this.retrofitCallBack = callback;
        RetrofitCalls.addNewMultipleProfile(mContext, this, this.createProfileRequest);

//        this.t = t;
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
