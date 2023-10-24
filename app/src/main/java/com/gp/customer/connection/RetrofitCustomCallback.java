package com.gp.customer.connection;


import android.app.Activity;
import android.content.Context;
import android.database.Cursor;
import android.util.Log;

import com.google.gson.Gson;
import com.gp.customer.R;
import com.gp.customer.databasehandler.OfflineDataBaseHandler;
import com.gp.customer.exception.NoConnectivityException;
import com.gp.customer.model.BaseModel;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/**
 * Created by ashwini.gupta on 14/8/17.
 */

public class RetrofitCustomCallback<T> implements Callback<BaseModel> {
    private static Call<BaseModel> oldCall;
    private final Callback mCallback;
    private final RetrofitCallback retrofitCallBack;
    private final Context mContext;
    String TAG = "RetrofitCustomCallback";
    private OfflineDataBaseHandler offLineDBHandler;
    private String dbMethodName;
    private String id;

    public RetrofitCustomCallback(Context context, Callback callback, String id, String dbMethodName, RetrofitCallback retrofitCallBack/*, T t*/) {
        Log.d(TAG, "onResponse: 1");
        this.mCallback = callback;
        this.mContext = context;
        this.offLineDBHandler = new OfflineDataBaseHandler(mContext);
        this.id = id;
        this.dbMethodName = dbMethodName;
        this.retrofitCallBack = retrofitCallBack;
//        this.t = t;
    }


    @Override
    public void onResponse(Call<BaseModel> call, Response<BaseModel> response) {
        Gson gson = new Gson();
        Log.d("Test", gson.toJson(response.body()));
        if (response.isSuccessful()) {
            insertIntoDATABASE(gson.toJson(response.body()));
            mCallback.onResponse(call, response);
        }
    }

    @Override
    public void onFailure(Call<BaseModel> call, Throwable t) {
        Log.d(TAG, "onResponse: 3");
        t.printStackTrace();
        if (t instanceof NoConnectivityException) {
            t.printStackTrace();
            returnResponseFromOffLineDB((Activity) mContext);
        }
    }

    private void insertIntoDATABASE(String response) {
        offLineDBHandler.updateIntoOfflineDB(dbMethodName, response, id);
    }

    private void returnResponseFromOffLineDB(Activity activityObj) {
        if (dbMethodName == null) {
            activityObj.setContentView(R.layout.connection_not_available);
        } else {
            Cursor databaseCursor = offLineDBHandler.selectFromOfflineDB(dbMethodName, id);
            if (databaseCursor != null) {
                Log.d("GetVolleyResponse", "Number of Records found: " + databaseCursor.getCount());
                if (databaseCursor.getCount() != 0) {
                    databaseCursor.moveToFirst();
                    String responseData = databaseCursor.getString(0);
                    Log.d("GetVolleyResponse", "Data from Database Query: Method Name : " + databaseCursor.getString(1) + ", Data : " + databaseCursor.getString(0));
                    databaseCursor.close();

                    retrofitCallBack.onSuccess(responseData);
                } else {
                    activityObj.setContentView(R.layout.connection_not_available);
                }
            } else {
                activityObj.setContentView(R.layout.connection_not_available);
            }
        }
    }

    public interface RetrofitCallback {
        void onSuccess(String response);
    }

}
