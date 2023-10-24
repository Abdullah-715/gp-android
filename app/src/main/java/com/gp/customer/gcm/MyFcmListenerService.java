package com.gp.customer.gcm;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.database.sqlite.SQLiteConstraintException;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.media.RingtoneManager;
import android.net.Uri;

import androidx.core.app.NotificationCompat;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;

import android.text.Html;
import android.util.Log;

import com.gp.customer.activity.MainActivity;
import com.google.firebase.messaging.FirebaseMessagingService;
import com.google.firebase.messaging.RemoteMessage;
import com.gp.customer.R;
import com.gp.customer.activity.CategoryActivity;
import com.gp.customer.activity.NotificationActivity;
import com.gp.customer.activity.ViewProductSimple1;
import com.gp.customer.handler.DataBaseHandler;

import java.util.HashSet;
import java.util.List;
import java.util.Map;

import static com.gp.customer.handler.main.HomeProductImageClickHandler.ARG_REVEAL_START_LOCATION;

/**
 * Copyright 2015 Google Inc. All Rights Reserved.
 * <p>
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 * <p>
 * http://www.apache.org/licenses/LICENSE-2.0
 * <p>
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

public class MyFcmListenerService extends FirebaseMessagingService {

    private static final String TAG = "MyFirebaseMsgService";
    int notificationId = 0;
    private String title;
    private String message = "";
    private SharedPreferences configShared;
    private Map<String, String> data;
//    private JSONObject drawerDataObject;

    /**
     * Called when message is received.
     *
     * @param remoteMessage Object representing the message received from Firebase Cloud Messaging.
     */
    // [START receive_message]
    @Override
    public void onMessageReceived(RemoteMessage remoteMessage) {
//        title = data.getString("title");
//        notificationId = Integer.parseInt(data.getString("id"));
        Log.d(TAG, "From: " + remoteMessage.getFrom());
        Log.d(TAG, "Message: " + message);
        Log.d(TAG, "Data: " + remoteMessage.getData());
        if (remoteMessage.getData().containsKey("content") && remoteMessage.getData().get("content") != null)
            message = Html.fromHtml(Html.fromHtml(remoteMessage.getData().get("content")).toString()).toString();

        onPostExecute(remoteMessage);
        // [START_EXCLUDE]
        /**
         * Production applications would usually process the message here.
         * Eg: - Syncing with server.
         *     - Store message in local database.
         *     - Update UI.
         */

        /**
         * In some cases it may be useful to show a notification indicating to the user
         * that a message was received.
         */
        // [END_EXCLUDE]
    }


    protected void onPostExecute(RemoteMessage remoteMessage) {
        data = remoteMessage.getData();
        title = data.get("title");
        if (remoteMessage.getData().containsKey("id") && remoteMessage.getData().get("id") != null)
            notificationId = Integer.parseInt(data.get("id"));

        if (remoteMessage.getData().containsKey("content") && remoteMessage.getData().get("content") != null)
            message = Html.fromHtml(Html.fromHtml(data.get("content")).toString()).toString();

        Intent intent = null;
        configShared = getSharedPreferences("com.general_products.smartapp", Context.MODE_MULTI_PROCESS);
        SharedPreferences.Editor editor = configShared.edit();
        HashSet<String> unreadNotifications = (HashSet<String>) configShared.getStringSet("unreadNotifications", new HashSet<String>());
        unreadNotifications.add(notificationId + "");
        DataBaseHandler db = new DataBaseHandler(this);
        /**
         * CRUD Operations
         * */
        // Inserting notificationId
        try {
            db.addNotificationID("" + notificationId);
        } catch (SQLiteConstraintException e) {
            e.printStackTrace();
        }

        // Reading all notificationId
        Log.d("DEBUG: ", "Reading all notificationId..");
        List<String> notificationIdList = db.getAllNotification();
        for (String str : notificationIdList) {
            // Writing Contacts to log
            Log.d("DEBUG notificationId: ", str);
            //
        }
//        Log.d("DEBUG: ", "Inserting notificationId..");
        db.close();


//        String notificationSubTitle = data.getString("content");
        String notificationType = "";
        if (data.containsKey("type"))
            notificationType = data.get("type");
        if (notificationType.equals("P")) {
            intent = new Intent(this, ViewProductSimple1.class);
            intent.putExtra("idOfProduct", data.get("type_data"));
            intent.putExtra("nameOfProduct", title);
            intent.putExtra("isNotification", "");
            intent.putExtra("notificationId", notificationId + "");
            int[] startingLocation = new int[2];
            startingLocation[0] += 330;
            startingLocation[1] += 300;
            Log.d("NotificationHandler", "onClickNotificationItem: " + startingLocation[0] + " " + startingLocation[1]);
            intent.putExtra(ARG_REVEAL_START_LOCATION, startingLocation);
            sendNotification(intent);
        } else if (notificationType.equals("C")) {
            intent = new Intent(this, CategoryActivity.class);
            intent.putExtra("ID", data.get("type_data"));
            intent.putExtra("CATEGORY_NAME", title);
            intent.putExtra("type", "category");
            intent.putExtra("isNotification", "");
            intent.putExtra("notificationId", notificationId + "");
//            drawerData = getSharedPreferences("drawerData", MODE_PRIVATE);
//            String drawerString = drawerData.getString("drawerData", "");
//            try {
//                drawerDataObject = new JSONObject(drawerString);
//            } catch (JSONException e) {
//                e.printStackTrace();
//            }
//            intent.putExtra("drawerData", drawerDataObject + "");
            sendNotification(intent);
        } else if (notificationType.equals("order")) {
            intent = new Intent(this, MainActivity.class);
            intent.putExtra("myorderDetail", message);
            intent.putExtra("orderId", data.get("type_data"));
            sendNotification(intent);
            db.deleteNotification(notificationId + "");
            db.close();

        } else {
            intent = new Intent(this, NotificationActivity.class);
            intent.putExtra("title", title);
            intent.putExtra("shortDiscription", message);
            intent.putExtra("type", "other");
            intent.putExtra("isNotification", "");
            intent.putExtra("notificationId", notificationId + "");
            sendNotification(intent);
        }
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
        editor.putStringSet("unreadNotifications", unreadNotifications);
        editor.commit();
//
////        mHandler = new Handler(Looper.getMainLooper());
////        clickAButton();
//        Log.d("unreadNotifications ids after", unreadNotifications.toString());            android:icon="@drawable/ic_notification"

        sendMessage();

    }

    private void sendMessage() {
        Intent intent = new Intent("my-event");
        // add data
        intent.putExtra("message", "from broad cast reviever");
        LocalBroadcastManager.getInstance(this).sendBroadcast(intent);
    }
//
//public void clickAButton() {
//    // Do something that takes a while
//    Runnable runnable = new Runnable() {
//        @Override            android:icon="@drawable/ic_notification"

//        public void run() {
//            mHandler.post(new Runnable() { // This thread runs in the UI
//                @Override
//                public void run() {
//                    new BaseActivity().invalidateOptionsMenu();
//                }
//            });
//        }
//    };
//    new Thread(runnable).start();
//}

    // [END receive_message]

//    /**
//     * Create and show a simple notification containing the received GCM message.
//     *
//     * @param message GCM message received.
//     */

    private void sendNotification(Intent intent) {
        PendingIntent pendingIntent = PendingIntent.getActivity(this, notificationId /* Request code */, intent,
                PendingIntent.FLAG_UPDATE_CURRENT);

        Bitmap largeIcon = BitmapFactory.decodeResource(getResources(), R.drawable.ic_launcher);
        String CHANNEL_ID = "cart";

        Uri defaultSoundUri = RingtoneManager.getDefaultUri(RingtoneManager.TYPE_NOTIFICATION);
        NotificationCompat.Builder notificationBuilder = new NotificationCompat.Builder(this, CHANNEL_ID)
                .setSmallIcon(R.drawable.ic_launcher)
                .setLargeIcon(largeIcon)
                .setContentTitle(title)
                .setContentText(message)
                .setAutoCancel(true)
                .setSound(defaultSoundUri)
                .setContentIntent(pendingIntent);
        Notification notification = notificationBuilder.build();
        // cancel notification after click
        notification.flags |= Notification.FLAG_AUTO_CANCEL;
        notification.defaults |= Notification.DEFAULT_VIBRATE;
        notification.defaults |= Notification.DEFAULT_SOUND;
        // show scrolling text on status bar when notification arrives
        notification.tickerText = title;
        NotificationManager notificationManager =
                (NotificationManager) getSystemService(Context.NOTIFICATION_SERVICE);
        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {
            CharSequence name = "CS-cart";
            int importance = NotificationManager.IMPORTANCE_HIGH;
            NotificationChannel mChannel = new NotificationChannel(CHANNEL_ID, name, importance);
            mChannel.enableLights(true);
            mChannel.setLightColor(Color.RED);
            mChannel.enableVibration(true);
            mChannel.setVibrationPattern(new long[]{100, 200, 300, 400, 500, 400, 300, 200, 400});
            mChannel.setShowBadge(false);
            notificationManager.createNotificationChannel(mChannel);
        }
        notificationManager.notify(notificationId /* ID of notification */, notificationBuilder.build());
    }


}
