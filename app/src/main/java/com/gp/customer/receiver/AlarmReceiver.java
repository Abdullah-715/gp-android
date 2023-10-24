package com.gp.customer.receiver;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Log;

import com.gp.customer.Services.AbandonedCartService;


public class AlarmReceiver extends BroadcastReceiver {
    @Override
    public void onReceive(Context context, Intent intent) {
        Log.d("running", "\"I'm running\"");
//        Intent i = new Intent(context, AbandonedCartService.class);
//        context.startService(i);
//        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
//            context.startForegroundService(new Intent(context, AbandonedCartService.class));
//        } else {
//            context.startService(new Intent(context, AbandonedCartService.class));
//        }
        AbandonedCartService.enqueueWork(context, new Intent());
    }
}
