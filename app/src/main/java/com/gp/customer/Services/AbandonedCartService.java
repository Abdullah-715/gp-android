package com.gp.customer.Services;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.media.RingtoneManager;
import android.net.Uri;

import androidx.annotation.NonNull;
import androidx.core.app.JobIntentService;
import androidx.core.app.NotificationCompat;

import com.gp.customer.R;
import com.gp.customer.activity.Cart;

public class AbandonedCartService extends JobIntentService {

    public static final int JOB_ID = 1;

    public AbandonedCartService() {
        super();
    }

    public static void enqueueWork(Context context, Intent work) {
        enqueueWork(context, AbandonedCartService.class, JOB_ID, work);
    }

    @Override
    protected void onHandleWork(@NonNull Intent intent) {
        try {
            Intent cartIntent = new Intent(this, Cart.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);

            PendingIntent pendingIntent = PendingIntent.getActivity(this, 0 /* Request code */, cartIntent, PendingIntent.FLAG_ONE_SHOT);

            Bitmap icon = BitmapFactory.decodeResource(getResources(), R.mipmap.ic_launcher);
            Uri defaultSoundUri = RingtoneManager.getDefaultUri(RingtoneManager.TYPE_NOTIFICATION);
            String CHANNEL_ID = "abandonedCart";

            NotificationCompat.Builder notificationBuilder = new NotificationCompat.Builder(this, "abandonedCart")
                    .setSmallIcon(R.mipmap.ic_launcher)
                    .setContentTitle(getString(R.string.cart_missing))
                    .setContentText(getString(R.string.cart_waiting_msg))
                    .setLargeIcon(icon)
                    .setAutoCancel(true)
                    .setVisibility(NotificationCompat.VISIBILITY_PUBLIC)
                    .setSound(defaultSoundUri)
                    .setContentIntent(pendingIntent)
                    .setPriority(NotificationCompat.PRIORITY_HIGH);

            notificationBuilder.setStyle(new NotificationCompat.BigTextStyle()
                    .bigText(getString(R.string.cart_waiting_msg))
                    .setBigContentTitle(getString(R.string.cart_missing)));

            NotificationManager notificationManager = (NotificationManager) getSystemService(Context.NOTIFICATION_SERVICE);
            if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {
                CharSequence name = "Abandoned Cart";
                String Description = "Waiting for you";
                int importance = NotificationManager.IMPORTANCE_HIGH;
                NotificationChannel mChannel = new NotificationChannel(CHANNEL_ID, name, importance);
                mChannel.setDescription(Description);
                mChannel.enableLights(true);
                mChannel.setLightColor(Color.RED);
                mChannel.enableVibration(true);
                mChannel.setVibrationPattern(new long[]{100, 200, 300, 400, 500, 400, 300, 200, 400});
                mChannel.setShowBadge(false);
                notificationManager.createNotificationChannel(mChannel);
            }
            if (notificationManager != null) {
                notificationManager.notify(34555, notificationBuilder.build());
            }
            stopSelf();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}