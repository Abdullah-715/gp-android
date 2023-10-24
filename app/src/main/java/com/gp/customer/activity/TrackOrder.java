package com.gp.customer.activity;

import androidx.databinding.DataBindingUtil;

import android.os.Bundle;

import androidx.fragment.app.FragmentManager;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.widget.Toolbar;

import android.view.Menu;
import android.view.MenuItem;

import com.gp.customer.R;
import com.gp.customer.databinding.ActivityTrackOrderBinding;
import com.gp.customer.handler.TrackHandler;
import com.gp.customer.model.OrderTrackModel;

public class TrackOrder extends BaseActivity {

    private Toolbar toolbar;
    private ActionBar actionBar;
    private ActivityTrackOrderBinding mainBinding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        mainBinding = DataBindingUtil.setContentView(TrackOrder.this, R.layout.activity_track_order);
        toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        actionBar = getSupportActionBar();
        assert actionBar != null;
        actionBar.setDisplayHomeAsUpEnabled(true);
        setToolBarTitle(actionBar, getString(R.string.track_order));
        OrderTrackModel track = new OrderTrackModel();
        mainBinding.setTrackModel(track);
        mainBinding.setHandler(new TrackHandler(this, track, mainBinding));
    }

    @Override
    public void onBackPressed() {
        FragmentManager fm = getSupportFragmentManager();
        if (fm.getBackStackEntryCount() > 0) {
            fm.popBackStack();
        } else {
            super.onBackPressed();
        }
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();
        if (id == android.R.id.home) {
            onBackPressed();
        }
        return true;
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        return true;
    }

}
