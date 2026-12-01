package com.gp.customer.analytics;

import android.app.AlarmManager;
import android.app.Application;
import android.app.PendingIntent;

import androidx.annotation.RequiresApi;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ProcessLifecycleOwner;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;

import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import androidx.appcompat.app.AppCompatDelegate;

import com.google.android.gms.analytics.GoogleAnalytics;
import com.google.android.gms.analytics.Tracker;
import com.gp.customer.R;
import com.gp.customer.helper.AppSharedPref;
import com.gp.customer.helper.SystemBarsInsetsHandler;
import com.gp.customer.receiver.AlarmReceiver;
import com.gp.customer.receiver.InternetConnector_Receiver;

public class SmartApplication extends Application implements LifecycleObserver {

    public static boolean activityVisible; // Variable that will check the

    static {
        AppCompatDelegate.setCompatVectorFromResourcesEnabled(true);
    }
    // current activity state

    private Tracker mTracker;

    public static boolean isActivityVisible() {
        return activityVisible; // return true or false
    }

    @Override
    public void onCreate() {
        super.onCreate();
        ProcessLifecycleOwner.get().getLifecycle().addObserver(this);
        SystemBarsInsetsHandler.register(this);
//        FacebookSdk.sdkInitialize(getApplicationContext());
//        AppEventsLogger.activateApp(this);
    }

    /**
     * Gets the default {@link Tracker} for this {@link Application}.
     *
     * @return tracker
     */
    synchronized public Tracker getDefaultTracker() {
        if (mTracker == null) {
            GoogleAnalytics analytics = GoogleAnalytics.getInstance(this);
            // To enable debug logging use: adb shell setprop log.tag.GAv4 DEBUG
            mTracker = analytics.newTracker(R.xml.app_tracker);
            mTracker.enableExceptionReporting(true);
        }
        return mTracker;
    }

    @RequiresApi(api = Build.VERSION_CODES.M)
    @OnLifecycleEvent(Lifecycle.Event.ON_START)
    public void onStartApp() {
        AlarmManager manager = (AlarmManager) getSystemService(Context.ALARM_SERVICE);
        Intent alarmIntent = new Intent(this, AlarmReceiver.class);
        PendingIntent pendingIntent = PendingIntent.getBroadcast(this, 0, alarmIntent, PendingIntent.FLAG_IMMUTABLE);
        if (manager != null) {
            manager.cancel(pendingIntent);
        }
        InternetConnector_Receiver connectionIntent = new InternetConnector_Receiver();

        LocalBroadcastManager.getInstance(this).registerReceiver(connectionIntent, new IntentFilter("my-event"));
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public void onStopApp() {
        if (!AppSharedPref.getCartCount(this).equalsIgnoreCase("")) {
            Intent alarmIntent = new Intent(this, AlarmReceiver.class);
            PendingIntent pendingIntent = PendingIntent.getBroadcast(this, 0, alarmIntent, 0);
            AlarmManager manager = (AlarmManager) getSystemService(Context.ALARM_SERVICE);
            manager.set(AlarmManager.RTC_WAKEUP, System.currentTimeMillis() + 7200000, pendingIntent);
        }
        InternetConnector_Receiver connectionIntent = new InternetConnector_Receiver();
        LocalBroadcastManager.getInstance(this).unregisterReceiver(connectionIntent);
    }

    public Class<?> viewAllVendors() {
        return null;
    }

    public Class<?> viewProductList() {
        return null;
    }

    public Class<?> viewVendorAdministratorList() {
        return null;
    }

    public Class<?> vendorProfile() {
        return null;
    }

    public Class<?> vendorProfileEdit() {
        return null;
    }

    public Class<?> testProfile() {
        return null;
    }

//    public Class viewCategoryList() {
//        return CategoryActivity.class;
//    }
// 	  public Class viewCategoryGrid() {
// 	    return CategoryGrid.class;
//	  }
//    public Class viewCategoryGrid() {
//        return CategoryActivity.class;
//    }
//    public Class viewProductSimple() {
//        return ViewProductSimple.class;
//    }
//    public Class viewProductBundle() {
//        return ViewProductBundle.class;
//    }
//    public Class viewProductConfigurable() {
//        return ViewProductConfigurable.class;
//    }
//    public Class viewProductDownloadable() {
//        return ViewProductDownloadable.class;
//    }
//    public Class viewProductGrouped() {
//        return ViewProductGrouped.class;
//    }
//    public Class<?> viewMarketPlaceHome() {
//        return null;
//    }
//    public Class<?> viewSellerDashBoard() {
//        // TODO Auto-generated method stub
//        return null;
//    }
//    public Class<?> viewSellerOrderHistory() {
//        // TODO Auto-generated method stub
//        return null;
//    }
//    public Class<?> viewAssignProductHomePage() {
//        // TODO Auto-generated method stub
//        return null;
//    }
//    public Class<?> viewAssignProductList() {
//        // TODO Auto-generated method stub
//        return null;
//    }
//    public Class<?> viewSellerProfile() {
//        // TODO Auto-generated method stub
//        return null;
//    }
}