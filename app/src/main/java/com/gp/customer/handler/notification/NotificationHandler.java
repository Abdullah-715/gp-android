package com.gp.customer.handler.notification;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;

import android.util.Log;
import android.view.View;

import com.gp.customer.R;
import com.gp.customer.activity.CategoryActivity;
import com.gp.customer.activity.NotificationActivity;
import com.gp.customer.activity.ViewProductSimple1;
import com.gp.customer.fragments.OtherNotification;
import com.gp.customer.model.notification.NotificationResponse;

import java.util.List;

import static com.gp.customer.handler.main.HomeProductImageClickHandler.ARG_REVEAL_START_LOCATION;

/**
 * Created by ashwini.gupta on 30/8/17.
 */

public class NotificationHandler {
    Context mContext;
    List<String> activeNotification;

    public NotificationHandler(Context context, List<String> activeNotification) {
        mContext = context;
        this.activeNotification = activeNotification;
    }

    public void onClickNotificationItem(View view, NotificationResponse itemData) {
        Intent intent;
        Log.d("Notification cloick", "onClickNotificationItem: ");
        switch (itemData.getType()) {
            case "C":
                intent = new Intent(mContext, CategoryActivity.class);
                intent.putExtra("ID", itemData.getTypeData());
                intent.putExtra("CATEGORYNAME", itemData.getTitle());
                if (activeNotification.contains(itemData.getId())) {
                    activeNotification.remove(itemData.getId());
                    ((NotificationActivity) mContext).deleteNotificationIdFromDataBase(itemData.getId());
                    ((NotificationActivity) mContext).mNotificationBinding.notificationRv.getAdapter().notifyDataSetChanged();
                }
                mContext.startActivity(intent);
                break;
            case "O":
            case "o":
                Fragment newFragment = new OtherNotification();
                ((NotificationActivity) mContext).setTitle(itemData.getTitle());
                FragmentTransaction transaction = ((NotificationActivity) mContext).getSupportFragmentManager().beginTransaction();
                Bundle bundle = new Bundle();
                bundle.putString("title", itemData.getTitle());
                bundle.putString("content", itemData.getContent());
                newFragment.setArguments(bundle);
                transaction.add(R.id.mainFrame, newFragment);
                transaction.addToBackStack(null);
                transaction.commit();
                if (activeNotification.contains(itemData.getId())) {
                    activeNotification.remove(itemData.getId());
                    ((NotificationActivity) mContext).deleteNotificationIdFromDataBase(itemData.getId());
                    ((NotificationActivity) mContext).mNotificationBinding.notificationRv.getAdapter().notifyDataSetChanged();
                }
                break;
            default: {
                intent = new Intent(mContext, ViewProductSimple1.class);
                intent.putExtra("idOfProduct", itemData.getTypeData());
                intent.putExtra("nameOfProduct", itemData.getTitle());
                if (activeNotification.contains(itemData.getId())) {
                    activeNotification.remove(itemData.getId());
                    ((NotificationActivity) mContext).deleteNotificationIdFromDataBase(itemData.getId());
                    ((NotificationActivity) mContext).mNotificationBinding.notificationRv.getAdapter().notifyDataSetChanged();
                }
                int[] startingLocation = new int[2];
                view.getLocationOnScreen(startingLocation);
                startingLocation[0] += view.getWidth() / 2;
                Log.d("NotificationHandler", "onClickNotificationItem: " + startingLocation[0] + " " + startingLocation[1]);
                intent.putExtra(ARG_REVEAL_START_LOCATION, startingLocation);
                ((NotificationActivity) mContext).overridePendingTransition(0, 0);
                mContext.startActivity(intent);
            }
        }
    }
}
