package com.gp.customer.activity;


import android.content.Intent;

import androidx.databinding.DataBindingUtil;

import android.graphics.drawable.LayerDrawable;
import android.os.Bundle;

import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.widget.Toolbar;

import android.util.Log;
import android.view.Menu;

import com.gp.customer.R;
import com.gp.customer.databinding.ActivityCheckoutBinding;
import com.gp.customer.fragments.BillingShippingAddressFrag;
import com.gp.customer.handler.checkout.CheckoutHandler;
import com.gp.customer.helper.AppSharedPref;
import com.gp.customer.model.checkout.CheckoutLayoutModel;
import com.gp.customer.model.requestmodel.BillingShippingRequestModel;
import com.gp.customer.utility.Utils;

import java.util.List;

public class Checkout extends BaseActivity implements FragmentManager.OnBackStackChangedListener {
    private static final String TAG = "paymentExample";
    public List<String> shippingMethodCode;
    public String profileId;
    public BillingShippingRequestModel guestData;
    public String orderId = "";
    public ActionBar actionBar;
    private Toolbar toolbar;
    private ActivityCheckoutBinding actvityCheckoutBinder;
    private CheckoutLayoutModel checkoutModelData;

    @Override
    public void onResume() {
        super.onResume();
        if (itemCart != null) {
            LayerDrawable icon = (LayerDrawable) itemCart.getIcon();
            Utils.setBadgeCount(this, icon, AppSharedPref.getCartCount(this));
        }
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        super.onCreateOptionsMenu(menu);
        menu.findItem(R.id.action_cart).setVisible(false);
        menu.findItem(R.id.action_bell).setVisible(false);
        menu.findItem(R.id.search).setVisible(false);
        menu.findItem(R.id.action_settings).setVisible(false);
        return true;
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);
        try {
            isOnline();
            if (isInternetAvailable) {
                actvityCheckoutBinder = DataBindingUtil.
                        setContentView(Checkout.this, R.layout.activity_checkout);
                checkoutModelData = new CheckoutLayoutModel();
                actvityCheckoutBinder.setData(checkoutModelData);
                actvityCheckoutBinder.setHandler(new CheckoutHandler(this));
                init();
                if (getIntent() != null && getIntent().getBundleExtra("cart_bundle") != null) {
                    Bundle bundle = getIntent().getBundleExtra("cart_bundle");
                    BillingShippingAddressFrag fragment = new BillingShippingAddressFrag();
                    fragment.setArguments(bundle);
                    FragmentTransaction ft = getSupportFragmentManager().beginTransaction();
                    ft.replace(R.id.checkout_fragment, fragment, BillingShippingAddressFrag.class.getSimpleName());
                    ft.addToBackStack(BillingShippingAddressFrag.class.getSimpleName() + "BackStack");
                    ft.commit();
                }

            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        actionBar = getSupportActionBar();
        assert actionBar != null;
        setToolBarTitle(actionBar, getResources().getString(R.string.checkout));
        getSupportFragmentManager().addOnBackStackChangedListener(this);
    }

    private void init() {
        toolbar = (Toolbar) findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        actionBar = getSupportActionBar();
        if (actionBar != null)
            actionBar.setDisplayHomeAsUpEnabled(true);
        actionBar.setDisplayShowHomeEnabled(true);
        toolbar.setTitle(getString(R.string.checkout));
    }

    @Override
    public void onBackPressed() {
        Log.d(TAG, "onBackPressed: " + getSupportFragmentManager().getBackStackEntryCount());
        if (getSupportFragmentManager().getBackStackEntryCount() == 1) {
            finish();
        } else {
            getSupportFragmentManager().popBackStack();
        }
    }

    @Override
    public void onBackStackChanged() {
        switch (getSupportFragmentManager().getBackStackEntryCount()) {
            case 1:
                checkoutModelData.setShippingMethodClickable(false);
                checkoutModelData.setPaymentMethodClickable(false);
                checkoutModelData.setOrderReviewClickable(false);
                break;

            case 2:
                checkoutModelData.setShippingMethodClickable(true);
                checkoutModelData.setPaymentMethodClickable(false);
                checkoutModelData.setOrderReviewClickable(false);
                break;

            case 3:
                checkoutModelData.setShippingMethodClickable(true);
                checkoutModelData.setPaymentMethodClickable(true);
                checkoutModelData.setOrderReviewClickable(false);
                break;
//            case 4:
//                checkoutModelData.setShippingMethodClickable(true);
//                checkoutModelData.setPaymentMethodClickable(true);
//                checkoutModelData.setOrderReviewClickable(true);
//                break;
        }
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        Fragment fragment = getSupportFragmentManager().findFragmentById(R.id.checkout_fragment);
        fragment.onActivityResult(requestCode, resultCode, data);
    }
}