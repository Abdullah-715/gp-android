package com.gp.customer.connection;

import android.content.Context;
import android.os.Environment;

import com.jakewharton.retrofit2.adapter.rxjava2.RxJava2CallAdapterFactory;

import java.io.File;
import java.net.CookieManager;
import java.net.CookiePolicy;
import java.util.concurrent.TimeUnit;

import okhttp3.Cache;
import okhttp3.Dispatcher;
import okhttp3.JavaNetCookieJar;
import okhttp3.OkHttpClient;
import okhttp3.logging.HttpLoggingInterceptor;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

import static com.gp.customer.ApplicationConstant.BASE_URL;
import static com.gp.customer.ApplicationConstant.DEFAULT_CONNECT_TIMEOUT_IN_MIN;
import static com.gp.customer.ApplicationConstant.DEFAULT_READ_TIMEOUT_IN_MIN;
import static com.gp.customer.ApplicationConstant.DEFAULT_WRITE_TIMEOUT_IN_MIN;

/**
 * Created by Aman Gupta on 15/7/17. @Webkul Software Private limited
 */

public class RetrofitClient {
    private static Retrofit retrofit = null;
    private static Retrofit sUpdatedRetrofit;
    private static Dispatcher dispatcher;

    public static Retrofit getClient(Context mContext) {
        if (retrofit == null) {
            CookieManager cookieManager = new CookieManager();
            cookieManager.setCookiePolicy(CookiePolicy.ACCEPT_ALL);

            HttpLoggingInterceptor logging = new HttpLoggingInterceptor();
            logging.setLevel(HttpLoggingInterceptor.Level.BODY);

            OkHttpClient.Builder oktHttpClient = new OkHttpClient.Builder()
                    .connectTimeout(DEFAULT_CONNECT_TIMEOUT_IN_MIN, TimeUnit.MINUTES)
                    .writeTimeout(DEFAULT_WRITE_TIMEOUT_IN_MIN, TimeUnit.MINUTES)
                    .readTimeout(DEFAULT_READ_TIMEOUT_IN_MIN, TimeUnit.MINUTES)
                    .addInterceptor(new ConnectivityInterceptor(mContext))
                    .cookieJar(new JavaNetCookieJar(cookieManager));

            oktHttpClient.addInterceptor(logging);


//            // remove when usage.
//            oktHttpClient.addNetworkInterceptor(new CacheControlInterceptor(mContext));
//            File httpCacheDirectory = new File(mContext.getCacheDir(), "responses");
//            int cacheSize = 10 * 1024 * 1024; // 10 MiB
//            Cache cache = new Cache(httpCacheDirectory, cacheSize);
//            oktHttpClient.cache(cache);

            retrofit = new Retrofit.Builder()
                    .baseUrl(BASE_URL)
                    .addConverterFactory(GsonConverterFactory.create())
                    .client(oktHttpClient.build())
                    .build();

        }
        return retrofit;
    }

    public static Retrofit getUpdatedClient(Context context) {
        if (sUpdatedRetrofit == null) {
            sUpdatedRetrofit = new Retrofit.Builder()
                    .baseUrl(BASE_URL)
                    .addCallAdapterFactory(RxJava2CallAdapterFactory.create())
                    .addConverterFactory(GsonConverterFactory.create())
                    .client(getOkHttpClientBuilder(1, context).build())
                    .build();

        }
        return sUpdatedRetrofit;
    }

    private static OkHttpClient.Builder getOkHttpClientBuilder(int timeoutMuliplier, Context mContext) {
        File httpCacheDirectory = new File(Environment.getExternalStorageDirectory(), "HttpCache");

        int cacheSize = 10 * 1024 * 1024; // 10 MiB
        Cache cache = new Cache(httpCacheDirectory, cacheSize);
        CookieManager cookieManager = new CookieManager();
        cookieManager.setCookiePolicy(CookiePolicy.ACCEPT_ALL);

        HttpLoggingInterceptor logging = new HttpLoggingInterceptor();
        logging.setLevel(HttpLoggingInterceptor.Level.BODY);


        OkHttpClient.Builder oktHttpClient = new OkHttpClient.Builder()
                .connectTimeout(DEFAULT_CONNECT_TIMEOUT_IN_MIN, TimeUnit.MINUTES)
                .writeTimeout(DEFAULT_WRITE_TIMEOUT_IN_MIN, TimeUnit.MINUTES)
                .readTimeout(DEFAULT_READ_TIMEOUT_IN_MIN, TimeUnit.MINUTES)
                .addInterceptor(new ConnectivityInterceptor(mContext))
                .cookieJar(new JavaNetCookieJar(cookieManager));
        oktHttpClient.dispatcher(getDispatcher());
        oktHttpClient.addInterceptor(logging);

        return oktHttpClient;
    }

    public static Dispatcher getDispatcher() {
        if (dispatcher == null) {
            return new Dispatcher();

        }
        return dispatcher;
    }
}