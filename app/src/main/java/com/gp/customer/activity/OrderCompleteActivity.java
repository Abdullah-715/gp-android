package com.gp.customer.activity;

import androidx.databinding.DataBindingUtil;

import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.widget.Toolbar;

import android.text.TextUtils;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;

import com.gp.customer.R;
import com.gp.customer.databinding.ActivityOrderCompleteBinding;
import com.gp.customer.fragments.ViewOrderDetails;
import com.gp.customer.helper.AppSharedPref;
import com.gp.customer.model.MultipleProfileData;


public class OrderCompleteActivity extends BaseActivity {

    private ActivityOrderCompleteBinding binding;
    private boolean isClick;
    private Toolbar toolbar;
    private ActionBar actionBar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = DataBindingUtil.setContentView(this, R.layout.activity_order_complete);
        toolbar = (Toolbar) findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        actionBar = getSupportActionBar();
        actionBar.setDisplayHomeAsUpEnabled(true);
        setTitle(getString(R.string.app_name));
        try {
            String orderCount = AppSharedPref.getOrderCount(this);
            int count = Integer.parseInt(orderCount) + 1;
            AppSharedPref.setOrderCount(this, String.valueOf(count));
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (getIntent() != null) {
            binding.tvOrderId.setText(getIntent().getStringExtra("order_id"));
            if (getIntent().getBundleExtra("address") != null) {
                MultipleProfileData.UsersBean mUsersBean = (MultipleProfileData.UsersBean) getIntent().getBundleExtra("address").getSerializable("user_data");
                if (mUsersBean != null) {
                    binding.tvName.setText(mUsersBean.getProfile_name());
                    StringBuilder sbAddress = new StringBuilder();
                    if (!TextUtils.isEmpty(mUsersBean.getS_address_2()))
                        binding.tvBuilding.setText(String.format(getString(R.string.building_s), mUsersBean.getS_address_2()));
                    else
                        binding.tvBuilding.setVisibility(View.GONE);


                    if (!TextUtils.isEmpty(mUsersBean.getS_city())) {
                        binding.tvZone.setText(String.format(getString(R.string.zone_s), mUsersBean.getS_city()));
                    } else {
                        binding.tvZone.setVisibility(View.GONE);
                    }

                    if (!TextUtils.isEmpty(mUsersBean.getS_address()))
                        binding.tvState.setText(String.format(getString(R.string.street_s), mUsersBean.getS_address()));
                    else
                        binding.tvState.setVisibility(View.GONE);

                    if (!TextUtils.isEmpty(mUsersBean.getS_phone()))
                        binding.tvPhone.setText(mUsersBean.getS_phone());
                }
            }

            binding.tvTotal.setText(getIntent().getStringExtra("total_amount"));
            binding.tvMessage.setText(getIntent().getStringExtra("message"));
        }

        binding.confirmButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                isClick = true;
                binding.llMain.setVisibility(View.GONE);
                Fragment f = getSupportFragmentManager().findFragmentById(android.R.id.content);
                ViewOrderDetails orderDeatilFargment = new ViewOrderDetails();
                Bundle arg = new Bundle();
                arg.putString("orderId", getIntent().getStringExtra("order_id"));
                orderDeatilFargment.setArguments(arg);
                FragmentTransaction transaction = getSupportFragmentManager().beginTransaction();
                transaction.replace(android.R.id.content, orderDeatilFargment, ViewOrderDetails.class.getSimpleName());
             /*   if ((f instanceof ViewOrderDetails)) {
                    getSupportFragmentManager().popBackStack();
                }
                transaction.addToBackStack(null);*/
                transaction.commit();
            }
        });
    }

   /* @Override
    public void onBackPressed() {
        if (isClick) {
            isClick = false;
            getSupportFragmentManager().popBackStack();
            binding.llMain.setVisibility(View.VISIBLE);
            binding.fragmentContainer.setVisibility(View.GONE);
        } else {
            finish();
        }

    }*/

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
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();
        if (id == android.R.id.home) {
            onBackPressed();
            return true;
        }

        return super.onOptionsItemSelected(item);
    }
}
