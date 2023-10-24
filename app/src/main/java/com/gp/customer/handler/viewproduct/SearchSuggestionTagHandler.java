package com.gp.customer.handler.viewproduct;

import android.content.Context;
import android.content.Intent;
import android.util.Log;

import com.gp.customer.activity.BaseActivity;
import com.gp.customer.activity.ViewProductSimple1;
import com.gp.customer.model.SearchData;

import static com.gp.customer.handler.main.HomeProductImageClickHandler.ARG_REVEAL_START_LOCATION;

/**
 * Created by ashwini.gupta on 8/8/18.
 */

public class SearchSuggestionTagHandler {
    private final Context mContext;
    private final SearchData mData;

    public SearchSuggestionTagHandler(Context context, SearchData data) {
        mContext = context;
        mData = data;
    }

    public void onTagSelected() {
        String id = mData.getProductId();
        String name = mData.getProduct();
        Intent in = new Intent(mContext, ViewProductSimple1.class);
        in.putExtra("idOfProduct", id);
        in.putExtra("nameOfProduct", name);
        int[] startingLocation = new int[2];
        startingLocation[0] += 330;
        startingLocation[1] += 300;
        Log.d("NotificationHandler", "onClickNotificationItem: " + startingLocation[0] + " " + startingLocation[1]);
        in.putExtra(ARG_REVEAL_START_LOCATION, startingLocation);
        ((BaseActivity) mContext).overridePendingTransition(0, 0);
        mContext.startActivity(in);
    }
}
