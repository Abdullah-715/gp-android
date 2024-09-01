package com.gp.customer.activity;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Configuration;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.view.ViewGroup;

import com.gp.customer.model.main.ActiveCurrency;
import com.gp.customer.model.main.ActiveLanguage;
import com.google.gson.Gson;
import com.gp.customer.ApplicationConstant;
import com.gp.customer.BuildConfig;
import com.gp.customer.R;
import com.gp.customer.connection.RetrofitCalls;
import com.gp.customer.connection.RetrofitCustomCallback;
import com.gp.customer.helper.AppSharedPref;
import com.gp.customer.model.main.HomepageData;

import java.util.List;
import java.util.Locale;

import cn.pedant.SweetAlert.SweetAlertDialog;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

import static com.gp.customer.ApplicationConstant.APP_PLAYSTORE_URL;
import static com.gp.customer.handler.main.HomeProductImageClickHandler.ARG_REVEAL_START_LOCATION;

public class SplashScreen extends Activity implements Callback<HomepageData>, RetrofitCustomCallback.RetrofitCallback {
    protected int RC_UPDATE_APP_FROM_PLAYSTORE = 1;
    boolean clickToUpdate = false;
    private String languageToLoad;
    private String mLatestVersionName;
    private SweetAlertDialog mSweetAlertDialog;

    public void retryConnection(View v) {
        Intent intent = getIntent();
        intent.putExtra("Reload", "");
        intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
        overridePendingTransition(0, 0);
        startActivity(intent);
        finish();
    }

    public void onCancel(View v) {
        finish();
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setLanguage();
        setContentView(R.layout.activity_splashscreen);
        Animation animationFadeIn = AnimationUtils.loadAnimation(this, R.anim.splashscreen_fade_in);
        findViewById(R.id.container).startAnimation(animationFadeIn);
//        VersionChecker versionChecker = new VersionChecker();
//        try {
//            mLatestVersionName = versionChecker.execute().get();
//            Log.d(ApplicationConstant.TAG, "SplashScreenActivity onNewIntent : " + mLatestVersionName);
//        } catch (InterruptedException | ExecutionException e) {
//            e.printStackTrace();
//        }
        new android.os.Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                // Execute the code to get the homepage data or transition to another activity
                getHomepageData();
            }
        }, 2000); // 2000 milliseconds = 2 seconds
    }

    private void setLanguage() {
        languageToLoad = AppSharedPref.getLanguageCode(this);
        Locale locale = new Locale(languageToLoad);
        Locale.setDefault(locale);
        Configuration config = new Configuration();
        config.locale = locale;
        getResources().updateConfiguration(config, getResources().getDisplayMetrics());
    }

    public void getHomepageData() {

        if (mLatestVersionName != null && Double.parseDouble(BuildConfig.VERSION_NAME) < Double.parseDouble(mLatestVersionName)) {
            openCheckerDialog();
        } else {
            getIntentData();
//            RetrofitCalls.getHomePage(SplashScreen.this, SplashScreen.this, SplashScreen.this);
        }
    }

    public void getIntentData() {
        Bundle extra = getIntent().getExtras();
        String notificationType = "";
        if (extra != null && extra.containsKey("type")) {
            notificationType = extra.getString("type");
            String title = extra.getString("title");
            int notificationId = 0;
            if (extra.containsKey("id") && extra.get("id") != null)
                notificationId = Integer.parseInt(extra.getString("id"));
            Intent intent;
            if (notificationType.equals("P")) {
                intent = new Intent(this, ViewProductSimple1.class);
                intent.putExtra("idOfProduct", extra.getString("type_data"));
                intent.putExtra("nameOfProduct", title);
                intent.putExtra("isNotification", "");
                intent.putExtra("notificationId", notificationId + "");
                int[] startingLocation = new int[2];
                startingLocation[0] += 330;
                startingLocation[1] += 300;
                Log.d("NotificationHandler", "onClickNotificationItem: " + startingLocation[0] + " " + startingLocation[1]);
                intent.putExtra(ARG_REVEAL_START_LOCATION, startingLocation);
            } else if (notificationType.equals("C")) {
                intent = new Intent(this, CategoryActivity.class);
                intent.putExtra("ID", extra.getString("type_data"));
                intent.putExtra("CATEGORY_NAME", title);
                intent.putExtra("type", "category");
                intent.putExtra("isNotification", "");
                intent.putExtra("notificationId", notificationId + "");
            } else if (notificationType.equals("order")) {
                intent = new Intent(this, MainActivity.class);
                intent.putExtra("myorderDetail", title);
                intent.putExtra("orderId", extra.getString("type_data"));
                intent.putExtra("isNotification", "");
            } else {
                intent = new Intent(this, NotificationActivity.class);
                intent.putExtra("title", title);
                String message = "";
                intent.putExtra("shortDiscription", message);
                intent.putExtra("type", "other");
                intent.putExtra("isNotification", "");
                intent.putExtra("notificationId", notificationId + "");
            }
            startActivity(intent);
            this.finish();
        } else {
            Call<HomepageData> call = RetrofitCalls.getHomePage(SplashScreen.this, SplashScreen.this, SplashScreen.this);
        }
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == RC_UPDATE_APP_FROM_PLAYSTORE && resultCode == Activity.RESULT_OK)
            getIntentData();
        else
            openCheckerDialog();
    }

    @Override
    protected void onResume() {
        super.onResume();
    }

    public void openCheckerDialog() {
        mSweetAlertDialog = new SweetAlertDialog(SplashScreen.this, SweetAlertDialog.WARNING_TYPE);
        mSweetAlertDialog.setTitleText(getString(R.string.update_alert_title))
                .setContentText(getResources().getString(R.string.new_version_available))
                .setConfirmText(getResources().getString(R.string.update))
                .setConfirmClickListener(sDialog -> {
                    sDialog.dismissWithAnimation();
                    Intent i = new Intent(Intent.ACTION_VIEW);
                    i.setData(Uri.parse(APP_PLAYSTORE_URL));
                    startActivityForResult(i, RC_UPDATE_APP_FROM_PLAYSTORE);
                    clickToUpdate = true;
                })
                .show();
        mSweetAlertDialog.setCanceledOnTouchOutside(false);
        mSweetAlertDialog.setCancelable(false);
    }

    @Override
    public void onResponse(Call<HomepageData> call, Response<HomepageData> response) {
        Gson gson = new Gson();
        HomepageData homepageData = response.body();
        afterResponse(homepageData, gson.toJson(response.body()));
    }

    @Override
    public void onFailure(Call<HomepageData> call, Throwable t) {
        t.printStackTrace();
    }

    @Override
    public void onSuccess(String response) {
        Gson gson = new Gson();
        afterResponse(gson.fromJson(response, HomepageData.class), response);
    }

    public void afterResponse(HomepageData homepageData, String response) {
        boolean isOnBoard = false;
        if (AppSharedPref.getLanguageCode(this).isEmpty() || AppSharedPref.getCurrencyCode(this).isEmpty()) {
            isOnBoard = true;
        }
        AppSharedPref.setCompanyId(SplashScreen.this, homepageData.getCompanyId());
        if (homepageData.getProductTotal().equalsIgnoreCase("0"))
            AppSharedPref.setCartCount(SplashScreen.this, AppSharedPref.getCartCount(this));
        else
            AppSharedPref.setCartCount(SplashScreen.this, homepageData.getProductTotal() + "");
        if (homepageData.getDefaultLanguage() != null && AppSharedPref.getLanguageCode(this).isEmpty()) {
            AppSharedPref.setLanguageCode(this, homepageData.getDefaultLanguage());
            setLanguage();
        } else {
            List<ActiveLanguage> activeLanguages = homepageData.getActiveLanguages();
            String selectedLanguage = AppSharedPref.getLanguageCode(this);
            boolean is_available = false;
            for (int i = 0; i < activeLanguages.size(); i++) {
                if (activeLanguages.get(i).getLangCode().equalsIgnoreCase(selectedLanguage)) {
                    is_available = true;
                }
            }
            if (!is_available) {
                AppSharedPref.setLanguageCode(this, homepageData.getDefaultLanguage());
                setLanguage();
            }

        }

        if (homepageData.getDefaultCurrency() != null && AppSharedPref.getCurrencyCode(this).isEmpty()) {
            AppSharedPref.setCurrencyCode(this, homepageData.getDefaultCurrency());
        } else {
            List<ActiveCurrency> activeCurrencies = homepageData.getActiveCurrencies();
            String selectedCurrency = AppSharedPref.getCurrencyCode(this);
            boolean is_available = false;
            for (int i = 0; i < activeCurrencies.size(); i++) {
                if (activeCurrencies.get(i).getCurrencyCode().equalsIgnoreCase(selectedCurrency)) {
                    is_available = true;
                }
            }
            if (!is_available) {
                AppSharedPref.setCurrencyCode(this, homepageData.getDefaultCurrency());
            }
        }
//        if (isOnBoard){
//            Intent intent = new Intent(SplashScreen.this, OnBoardingActivity.class);
////        intent.putExtra("homePageResponse", response);
//            startActivity(intent);
//            overridePendingTransition(R.anim.push_up_in, R.anim.push_up_out);
//            SplashScreen.this.finish();
//        }else {
        if (ApplicationConstant.VERSION_NUMBER < homepageData.getApi_version()) {
            showUpdateDialog(SplashScreen.this, homepageData.getApp_update_message(), homepageData.isMandatory_to_update(), homepageData);
        } else {
            Intent intent = new Intent(SplashScreen.this, MainActivity.class);
//        intent.putExtra("homePageResponse", response);
            startActivity(intent);
            overridePendingTransition(R.anim.push_up_in, R.anim.push_up_out);
            SplashScreen.this.finish();
        }
//        }
    }


    public void showUpdateDialog(final Activity context, String message, boolean isMandatory, HomepageData homepageData) {
        final AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setTitle(context.getString(R.string.app_name));
        builder.setMessage(message);
        builder.setCancelable(false);
        builder.setPositiveButton(context.getString(R.string.update), new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                builder.show();
                final String appPackageName = getPackageName(); // getPackageName() from Context or Activity object
                try {
                    startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse("market://details?id=" + appPackageName)));
                } catch (android.content.ActivityNotFoundException anfe) {
                    startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse("https://play.google.com/store/apps/details?id=" + appPackageName)));
                }
            }
        });
        if (!isMandatory)
            builder.setNegativeButton(context.getString(R.string.cancel), new DialogInterface.OnClickListener() {
                @Override
                public void onClick(DialogInterface dialog, int which) {
                    Intent intent = new Intent(SplashScreen.this, MainActivity.class);
//        intent.putExtra("homePageResponse", response);
                    startActivity(intent);
                    overridePendingTransition(R.anim.push_up_in, R.anim.push_up_out);
                    SplashScreen.this.finish();
                    dialog.cancel();
                }
            });
        builder.show();
    }
}