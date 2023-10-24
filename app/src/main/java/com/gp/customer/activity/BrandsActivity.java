package com.gp.customer.activity;

import android.os.Build;
import android.os.Bundle;

import androidx.annotation.RequiresApi;
import androidx.appcompat.app.ActionBar;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.appcompat.widget.Toolbar;

import android.transition.Slide;
import android.util.Log;
import android.view.Gravity;

import com.gp.customer.R;
import com.gp.customer.adapters.GridLayoutRecyclerViewAdapter;
import com.gp.customer.helper.LinearSpacesItemDecoration;
import com.gp.customer.model.main.Brand;

import java.util.ArrayList;

public class BrandsActivity extends BaseActivity {

    private Toolbar toolbar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_brands);
//        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
//            setupWindowAnimations();
//        }
        toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        ActionBar actionBar = getSupportActionBar();
        actionBar.setDisplayHomeAsUpEnabled(true);
        Bundle bundle = getIntent().getExtras();
        if (bundle != null) {
            ArrayList<Brand> brands = bundle.getParcelableArrayList("Brands");
            Log.d("Brands", "onCreate: " + brands);
            createViews(brands);
        }
    }

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    private void setupWindowAnimations() {
        Slide enterTransition = new Slide();
        enterTransition.setDuration(getResources().getInteger(R.integer.anim_duration_long));
        enterTransition.setSlideEdge(Gravity.RIGHT);
        getWindow().setEnterTransition(enterTransition);

//        Slide slideTransition = new Slide();
//        slideTransition.setSlideEdge(Gravity.LEFT);
//        slideTransition.setDuration(getResources().getInteger(R.integer.anim_duration_long));
//        getWindow().setExitTransition(slideTransition);
    }

    private void createViews(ArrayList brands) {
        RecyclerView brandRV = findViewById(R.id.topBrands_RV);
        brandRV.setLayoutManager(new GridLayoutManager(this, 3));
        brandRV.setNestedScrollingEnabled(false);
        brandRV.addItemDecoration(new LinearSpacesItemDecoration(3, false));
//            brandRV.addItemDecoration(new GridSpacingItemDecoration(3, 1, true, 0));
        brandRV.setAdapter(new GridLayoutRecyclerViewAdapter(this, brands, brands.size(), 3));
    }
}
