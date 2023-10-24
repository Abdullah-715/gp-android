package com.gp.customer.activity;


import android.app.Activity;
import android.content.Intent;

import androidx.databinding.DataBindingUtil;

import android.graphics.drawable.LayerDrawable;
import android.os.Bundle;

import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.appcompat.app.ActionBar;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.appcompat.widget.Toolbar;

import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;


import com.gp.customer.R;
import com.gp.customer.SweetAlertDialogUtil;
import com.gp.customer.adapters.MultipleProfileListAdapter;
import com.gp.customer.connection.RetrofitCalls;
import com.gp.customer.connection.RetrofitCustomCallbackUpdateUserProfile;
import com.gp.customer.databinding.ActivityEditAccountBinding;
import com.gp.customer.fragments.MyOrders;
import com.gp.customer.fragments.MyWishlistFragment;
import com.gp.customer.helper.AppSharedPref;
import com.gp.customer.helper.Helper;
import com.gp.customer.model.CitiesBean;
import com.gp.customer.model.MultipleProfileData;
import com.gp.customer.model.dashboard.Profiles;
import com.gp.customer.model.requestmodel.CreateProfileRequest;
import com.gp.customer.utility.Utils;

import java.util.ArrayList;
import java.util.regex.Pattern;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class EditAccountActivity extends BaseActivity implements View.OnClickListener, Callback<MultipleProfileData>, MultipleProfileListAdapter.OnItemClickListner, RetrofitCustomCallbackUpdateUserProfile.RetrofitCallback {

    public static final Pattern EMAIL_PATTERN = Pattern.compile("^[_A-Za-z0-9-\\+]+(\\.[_A-Za-z0-9-]+)*@" + "[A-Za-z0-9-]+(\\.[A-Za-z0-9]+)*(\\.[A-Za-z]{2,})$");
    private static final int REQUEST_CODE = 101;
    private static final String TAG = EditAccountActivity.class.getName();
    private ActivityEditAccountBinding binding;
    private EditAccountActivity mContext;
    private Toolbar toolbar;
    private ActionBar actionBar;
    private SweetAlertDialogUtil dialog;
    private Call<MultipleProfileData> call;
    private ArrayList<MultipleProfileData.UsersBean> mUsersBeanArrayList;
    private ArrayList<CitiesBean> mCitiesBeanArrayList;
    private MultipleProfileListAdapter mAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = DataBindingUtil.setContentView(this, R.layout.activity_edit_account);
        mContext = EditAccountActivity.this;
        mUsersBeanArrayList = new ArrayList<>();
        mCitiesBeanArrayList = new ArrayList<>();

        toolbar = (Toolbar) findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        actionBar = getSupportActionBar();
        assert actionBar != null;
        setToolBarTitle(actionBar, getResources().getString(R.string.edit_profile));
        actionBar.setDisplayHomeAsUpEnabled(true);
        dialog = new SweetAlertDialogUtil(mContext);
        if (getIntent() != null && getIntent().getBundleExtra("user_bundle") != null) {
            Bundle bundle = getIntent().getBundleExtra("user_bundle");
            mUsersBeanArrayList = (ArrayList<MultipleProfileData.UsersBean>) bundle.getSerializable("profilesList");
            if (mUsersBeanArrayList == null) {
                setData();
            }
//            } else {
//                Helper.showErrorToast(mContext, "Some Error occurred try later.");
//                finish();
//            }
        } else {
            setData();
        }
        setListners();
        setAdapter();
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
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_details, menu);
        itemCart = menu.findItem(R.id.menu_item_cart);
        itemShare = menu.findItem(R.id.share);
        MenuItem itemSearch = menu.findItem(R.id.search);
        itemShare.setVisible(false);
        itemSearch.setVisible(false);
        LayerDrawable icon2 = (LayerDrawable) itemCart.getIcon();
        // Update LayerDrawable's BadgeDrawable
        Utils.setBadgeCount(this, icon2, AppSharedPref.getCartCount(this));

        itemCart.setOnMenuItemClickListener(new MenuItem.OnMenuItemClickListener() {

            @Override
            public boolean onMenuItemClick(MenuItem item) {

                Intent menuIntent = new Intent(EditAccountActivity.this, Cart.class);
                menuIntent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
                Fragment f = getSupportFragmentManager().findFragmentByTag("myOreder");
                Fragment f1 = getSupportFragmentManager().findFragmentByTag("myWishlist");

                if ((f != null && f instanceof MyOrders) || (f1 != null && f1 instanceof MyWishlistFragment)) {
                    startActivityForResult(menuIntent, 1);
                } else
                    startActivity(menuIntent);
                return true;
            }
        });
        return true;
    }


    private void setData() {
        binding.setIsLoading(true);
        call = RetrofitCalls.getMultipleProfile(mContext, this);
    }

    private void setListners() {
        binding.tvUpdate.setOnClickListener(this);
        binding.tvAddNewAddress.setOnClickListener(this);
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == REQUEST_CODE) {
            if (resultCode == Activity.RESULT_OK) {
                setData();
            }
        }
    }

    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.tvUpdate:
                if (doValidation()) {
                    onClickUpdateProfile();

                }
                break;
            case R.id.tvAddNewAddress:
                /* if (mCitiesBeanArrayList != null && mCitiesBeanArrayList.size() > 0) */
            {
                Intent intent = new Intent(mContext, EditProfileActivity.class);
                Bundle bundle = new Bundle();
                bundle.putSerializable("user_cities", mCitiesBeanArrayList);
                intent.putExtra("user_bundle", bundle);
                startActivityForResult(intent, REQUEST_CODE);
            }
            break;
        }
    }

    private void onClickUpdateProfile() {
        CreateProfileRequest request = new CreateProfileRequest();
        Log.d(TAG, "isFormValidated: " + true);
        dialog.loading(mContext.getResources().getString(R.string.please_wait));
        request.setUserId(AppSharedPref.getCustomerId(mContext));
        request.setEmail(binding.tvEmail.getText().toString());
        request.setFirstName(binding.tvfirstName.getText().toString());
        request.setLastName(binding.tvLastName.getText().toString());
        request.setPhone(binding.tvMobile.getText().toString());
        if (!binding.password.getText().toString().trim().isEmpty()) {
            request.setPassword(binding.password.getText().toString());
            request.setConfirmPassword(binding.confirmPassword.getText().toString());
        }
        request.setUserType(AppSharedPref.getCustomerType(mContext));
        new RetrofitCustomCallbackUpdateUserProfile(mContext, this, request);
    }

    private void setProfileData(MultipleProfileData.UsersBean usersBean) {
        Log.d("LogData", usersBean.getFirstname());
        binding.tvfirstName.setText(usersBean.getFirstname());
        binding.tvLastName.setText(usersBean.getLastname());
        binding.tvEmail.setText(usersBean.getEmail());
        binding.tvMobile.setText(usersBean.getPhone());
        binding.password.setText("      ");
        binding.confirmPassword.setText("      ");
    }

    private boolean doValidation() {
        if (binding.tvfirstName.getText().length() < 1) {
            Helper.showErrorToast(mContext, getResources().getString(R.string.fname_is_required));
            return false;
        } else if (binding.tvLastName.getText().length() < 1) {
            Helper.showErrorToast(mContext, getResources().getString(R.string.lname_is_required));
            return false;
        } else if (binding.tvMobile.getText().length() < 1) {
            Helper.showErrorToast(mContext, getResources().getString(R.string.telephone_is_required));
            return false;
        } else if (binding.tvEmail.getText().length() < 1 || !EMAIL_PATTERN.matcher(binding.tvEmail.getText()).matches()) {
            Helper.showErrorToast(mContext, getResources().getString(R.string.enter_valid_email));
            return false;
        } else if (binding.password.getText().toString().trim().length() != 0 && !isValidPassword(binding.password.getText().toString().trim())) {
//            Helper.showErrorToast(mContext, "Enter valid password.");
            Helper.showErrorToast(mContext, getResources().getString(R.string.alert_password_length));
            return false;
        } else if (!binding.password.getText().toString().equalsIgnoreCase(binding.confirmPassword.getText().toString())) {
            Helper.showErrorToast(mContext, getResources().getString(R.string.password_shud_match));
            return false;
        }
        return true;
    }

    private boolean isValidPassword(String temp) {
        boolean chartype = false;
        boolean digits = false;
        for (int i = 0; i < temp.length(); i++) {
            if (Character.isUpperCase(temp.charAt(i)))
                chartype = true;
            else if (Character.isLowerCase(temp.charAt(i)))
                chartype = true;
            else if (Character.isDigit(temp.charAt(i)))
                digits = true;
        }
        return chartype && digits && temp.length() >= 6;
    }

    private void setAdapter() {
        binding.rvMultipleProfile.setLayoutManager(new GridLayoutManager(mContext, 2));
        mAdapter = new MultipleProfileListAdapter(mContext, mUsersBeanArrayList, this, "my_account");
        binding.rvMultipleProfile.setAdapter(mAdapter);
    }

    @Override
    public void onResponse(Call<MultipleProfileData> call, Response<MultipleProfileData> response) {
        binding.setIsLoading(false);
        if (response.isSuccessful() && response.body().getUsers() != null && response.body().getUsers().size() > 0) {
            Log.d("usersCount", response.body().getUsers().size() + "" + response.body().getUsers().get(0).getFirstname());
            mUsersBeanArrayList.clear();
            mUsersBeanArrayList.addAll(response.body().getUsers());
            mAdapter.notifyDataSetChanged();
            setProfileData(response.body().getUsers().get(0));
        }
        if (response.body().getCities() != null && response.body().getCities().size() > 0) {
            mCitiesBeanArrayList.clear();
            mCitiesBeanArrayList.addAll(response.body().getCities());
        }
    }

    @Override
    public void onFailure(Call<MultipleProfileData> call, Throwable t) {
        binding.setIsLoading(false);
        t.printStackTrace();
    }

    @Override
    public void onEditClick(MultipleProfileData.UsersBean usersBean) {
        /*if (mCitiesBeanArrayList != null && mCitiesBeanArrayList.size() > 0)*/
        {
            Intent intent = new Intent(mContext, EditProfileActivity.class);
            Bundle bundle = new Bundle();
            bundle.putSerializable("user_data", usersBean);
            bundle.putSerializable("user_cities", mCitiesBeanArrayList);
            intent.putExtra("user_bundle", bundle);
            startActivityForResult(intent, REQUEST_CODE);
        }
    }

    @Override
    public void onSuccessAddProfile(Profiles response) {
        dialog.dismiss();
        Profiles profile = response;
        if (profile != null) {
            if (profile.isError()) {
                dialog.errorType(null, profile.getMsg());
            } else {
                AppSharedPref.setCustomerName(mContext, binding.tvfirstName.getText().toString() + " " + binding.tvLastName.getText().toString());
                AppSharedPref.setCustomerEmail(mContext, binding.tvEmail.getText().toString());
                Helper.showSuccessToast(mContext, profile.getMsg());
                setResult(Activity.RESULT_OK);
                finish();
            }
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        setData();
    }
}
