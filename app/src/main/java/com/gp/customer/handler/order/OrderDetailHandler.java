package com.gp.customer.handler.order;

import android.content.Context;

import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.appcompat.app.AppCompatActivity;

import android.view.View;

import com.gp.customer.fragments.OrderCommunicationFrag;
import com.gp.customer.fragments.ViewTrackOrderDeatils;
import com.gp.customer.model.dashboard.GDPR;
import com.gp.customer.model.orders.Post;
import com.gp.customer.model.orders.TrackingId;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * Created by ashwini.gupta on 6/9/17.
 */

public class OrderDetailHandler {
    private Context mContext;
    private String orderId;

    public OrderDetailHandler(Context context, String orderId) {
        mContext = context;
        this.orderId = orderId;
    }

    public void onClickCommunication(View v, String threadId, ArrayList<Post> communicationList, GDPR gdpr) {
        FragmentManager fragmentManager = ((AppCompatActivity) mContext).getSupportFragmentManager();
        FragmentTransaction fragmentTransaction = fragmentManager.beginTransaction();
        fragmentTransaction.setCustomAnimations(android.R.anim.slide_in_left, android.R.anim.slide_out_right);
        fragmentTransaction.replace(android.R.id.content, OrderCommunicationFrag.newInstance(communicationList, threadId, orderId, gdpr), OrderCommunicationFrag.class.getSimpleName());
        fragmentTransaction.addToBackStack(OrderCommunicationFrag.class.getSimpleName() + "backstack");
        fragmentTransaction.commit();
    }

    public void onClickTrackOrders(View v, List<TrackingId> trackingIds) {
        FragmentManager fragmentManager = ((AppCompatActivity) mContext).getSupportFragmentManager();
        FragmentTransaction fragmentTransaction = fragmentManager.beginTransaction();
        fragmentTransaction.setCustomAnimations(android.R.anim.slide_in_left, android.R.anim.slide_out_right);
        fragmentTransaction.replace(android.R.id.content, ViewTrackOrderDeatils.newInstance((Serializable) trackingIds), ViewTrackOrderDeatils.class.getSimpleName());
        fragmentTransaction.addToBackStack(ViewTrackOrderDeatils.class.getSimpleName() + "backstack");
        fragmentTransaction.commit();
    }

}
