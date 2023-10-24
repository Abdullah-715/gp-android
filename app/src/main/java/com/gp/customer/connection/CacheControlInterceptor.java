package com.gp.customer.connection;

import android.content.Context;

import com.gp.customer.utility.NetworkUtil;

import java.io.IOException;

import okhttp3.Interceptor;
import okhttp3.Response;


public class CacheControlInterceptor implements Interceptor {
    private Context mContext;

    public CacheControlInterceptor(Context context) {
        mContext = context;
    }

    @Override
    public Response intercept(Chain chain) throws IOException {
        Response originalResponse = chain.proceed(chain.request());
        if (NetworkUtil.isOnline(mContext)) {
            int maxAge = 60; // read from cache for 1 minute
            return originalResponse.newBuilder()
                    .header("Cache-Control", "public, max-age=" + maxAge)
                    .build();
        } else {
            int maxStale = 60 * 60 * 24 * 28; // tolerate 4-weeks stale
            return originalResponse.newBuilder()
                    .header("Cache-Control", "public, only-if-cached, max-stale=" + maxStale)
                    .build();
        }
    }
}
