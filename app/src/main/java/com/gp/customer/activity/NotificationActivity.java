package com.gp.customer.activity;

import android.content.Intent;

import androidx.databinding.DataBindingUtil;

import android.graphics.drawable.LayerDrawable;
import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.appcompat.app.ActionBar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.appcompat.widget.Toolbar;

import android.view.Menu;
import android.view.MenuItem;
import android.view.View;

import com.gp.customer.R;
import com.gp.customer.adapters.NotificationRVAdapter;
import com.gp.customer.analytics.SmartApplication;
import com.gp.customer.databinding.ActivityNotificationBinding;
import com.gp.customer.fragments.OtherNotification;
import com.gp.customer.handler.DataBaseHandler;
import com.gp.customer.helper.AppSharedPref;
import com.gp.customer.helper.Helper;
import com.gp.customer.model.notification.NotificationResponse;
import com.gp.customer.utility.Utils;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;


public class NotificationActivity extends BaseActivity implements Callback<List<NotificationResponse>> {
    public DataBaseHandler db;
    public ActivityNotificationBinding mNotificationBinding;
    Object response = null;
    MenuItem itemCart;
    private SmartApplication mSmartApplication;
    private Toolbar toolbar;
    private Bundle extras;

    @Override
    protected void onResume() {
        if (itemCart != null) {
            LayerDrawable icon = (LayerDrawable) itemCart.getIcon();
            Utils.setBadgeCount(this, icon, AppSharedPref.getCartCount(this));
        }
        super.onResume();
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);
        mNotificationBinding = DataBindingUtil.setContentView(NotificationActivity.this, R.layout.activity_notification);
        mSmartApplication = (SmartApplication) getApplication();

        toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        ActionBar actionBar = getSupportActionBar();
        actionBar.setDisplayHomeAsUpEnabled(true);
        db = new DataBaseHandler(this);

        if (getIntent() != null)
            extras = getIntent().getExtras();
        if (extras != null && extras.containsKey("isNotification")) {
            Fragment newFragment = new OtherNotification();

            FragmentTransaction transaction = getSupportFragmentManager().beginTransaction();
            Bundle bundle = new Bundle();
            bundle.putString("title", extras.getString("title"));
            bundle.putString("content", extras.getString("shortDiscription"));
            setTitle(extras.getString("title"));
            newFragment.setArguments(bundle);
            transaction.replace(R.id.mainFrame, newFragment);
            transaction.commit();

        } else {
            mNotificationBinding.mainProgressBar.setVisibility(View.GONE);

//            RetrofitCalls.getNotificationData(this, this);
            mNotificationBinding.notificationRv.setVisibility(View.VISIBLE);
            List<String> notificationIdList = db.getAllNotification();
            mNotificationBinding.notificationRv.setLayoutManager(new LinearLayoutManager(NotificationActivity.this));
            mNotificationBinding.notificationRv.setAdapter(new NotificationRVAdapter(NotificationActivity.this, null, notificationIdList));
        }
    }

    @Override
    protected void onNewIntent(Intent intent) {
        Intent newIntent = getIntent();
        finish();
        startActivity(newIntent);
        super.onNewIntent(intent);
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        super.onCreateOptionsMenu(menu);
        menu.findItem(R.id.action_bell).setVisible(false);
        return true;
    }

    @Override
    public void onBackPressed() {
        super.onBackPressed();
        if (extras != null && extras.containsKey("isNotification")) {
            Intent i = new Intent(NotificationActivity.this, MainActivity.class);
            i.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
            startActivity(i);
        }
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();

        if (id == android.R.id.home) {
            onBackPressed();
            return true;
        }

        return super.onOptionsItemSelected(item);
    }

    @Override
    public void onResponse(Call<List<NotificationResponse>> call, Response<List<NotificationResponse>> response) {
        mNotificationBinding.mainProgressBar.setVisibility(View.GONE);
        List<NotificationResponse> notificationResponses = response.body();

        if (notificationResponses.size() == 0) {
            mNotificationBinding.noNotificationShow.setVisibility(View.VISIBLE);
            mNotificationBinding.notificationRv.setVisibility(View.GONE);
        } else {
            mNotificationBinding.notificationRv.setVisibility(View.VISIBLE);
            List<String> notificationIdList = db.getAllNotification();

            mNotificationBinding.notificationRv.setLayoutManager(new LinearLayoutManager(NotificationActivity.this));
            mNotificationBinding.notificationRv.setAdapter(new NotificationRVAdapter(NotificationActivity.this, notificationResponses, notificationIdList));

        }
    }

    @Override
    public void onFailure(Call<List<NotificationResponse>> call, Throwable t) {
        t.printStackTrace();
        Helper.showErrorToast(this, getString(R.string.sorry_server_error));
    }
}
