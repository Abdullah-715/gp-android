package com.gp.customer.activity;

import android.content.Intent;

import androidx.databinding.DataBindingUtil;

import android.graphics.drawable.LayerDrawable;
import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.widget.Toolbar;

import android.text.TextUtils;
import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.gp.customer.R;
import com.gp.customer.databinding.ActivitySubCategoryNewBinding;
import com.gp.customer.fragments.MyOrders;
import com.gp.customer.fragments.SubcateryFragment;
import com.gp.customer.helper.AppSharedPref;
import com.gp.customer.model.main.Category;
import com.gp.customer.utility.Utils;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class SubCategoryActivityNew extends BaseActivity {

    private static final String TAG = SubCategoryActivityNew.class.getName();
    private ActivitySubCategoryNewBinding binding;
    private List<Category> categoryDataList;
    private int menuId;
    private Toolbar toolbar;
    private ActionBar actionBar;
    private String categoryName;
    private FragmentManager fragmentManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = DataBindingUtil.setContentView(this, R.layout.activity_sub_category_new);
        categoryDataList = new ArrayList<Category>();

        try {
            Bundle extras = getIntent().getExtras();
            if (extras != null) {
                menuId = extras.getInt("menuId");
                categoryName = extras.getString("category_name");
                if (extras.containsKey("categoryList")) {
                    Type listType = new TypeToken<List<Category>>() {
                    }.getType();
                    categoryDataList = new Gson().fromJson(extras.getString("categoryList"), listType);
                } else {
//                        categoryDataList = MainActivity.categoriesList;
                }
                for (int i = 0; i < categoryDataList.size(); i++) {
                    Log.d(TAG, "onCreate: " + categoryDataList.get(i).getCategory());
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            trackException(e, this);
        }

        setFragment(menuId);
        toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        actionBar = getSupportActionBar();
        assert actionBar != null;
        setToolBarTitle(actionBar, !TextUtils.isEmpty(categoryName) ? categoryName : getResources().getString(R.string.sub_categories));
//            toolbar.setTitle(getResources().getString(R.string.title_activity_Cart));
        actionBar.setDisplayHomeAsUpEnabled(true);


    }

    private void setFragment(int index) {
        Fragment fragment = SubcateryFragment.newInstance(categoryDataList.get(index));
        fragmentManager = getSupportFragmentManager();
        fragmentManager.beginTransaction().replace(R.id.fragment, fragment).commit();


    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        super.onCreateOptionsMenu(menu);
        menu.findItem(R.id.action_cart).setVisible(true);
        menu.findItem(R.id.action_bell).setVisible(false);
        menu.findItem(R.id.search).setVisible(false);
        menu.findItem(R.id.action_settings).setVisible(true);
        itemCart = menu.findItem(R.id.action_cart);
        LayerDrawable icon2 = (LayerDrawable) itemCart.getIcon();
        // Update LayerDrawable's BadgeDrawable
        Utils.setBadgeCount(this, icon2, AppSharedPref.getCartCount(this));

        itemCart.setOnMenuItemClickListener(new MenuItem.OnMenuItemClickListener() {

            @Override
            public boolean onMenuItemClick(MenuItem item) {

                Intent menuIntent = new Intent(SubCategoryActivityNew.this, Cart.class);
                menuIntent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
                Fragment f = getSupportFragmentManager().findFragmentByTag("myOreder");
                Fragment f1 = getSupportFragmentManager().findFragmentByTag("myWishlist");

                if ((f != null && f instanceof MyOrders)) {
                    startActivityForResult(menuIntent, 1);
                } else
                    startActivity(menuIntent);
                return true;
            }
        });
        return true;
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
}
