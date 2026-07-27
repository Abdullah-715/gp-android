package com.gp.customer.fragments;


import android.content.Context;
import android.content.Intent;

import androidx.databinding.DataBindingUtil;

import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.gp.customer.R;
import com.gp.customer.activity.EditAccountActivity;
import com.gp.customer.activity.EditProfileActivity;
import com.gp.customer.activity.MainActivity;
import com.gp.customer.activity.new_otp.MobileInputActivity;
import com.gp.customer.adapters.MultipleProfileListAdapter;
import com.gp.customer.connection.RetrofitCalls;
import com.gp.customer.databinding.FragmentMyAccountBinding;
import com.gp.customer.handler.SocialLoginHandler;
import com.gp.customer.handler.main.HomeActvityClickHandler;
import com.gp.customer.helper.AppSharedPref;
import com.gp.customer.model.MultipleProfileData;
import com.gp.customer.model.dashboard.Profiles;
import com.google.android.gms.common.api.GoogleApiClient;

import java.util.ArrayList;
import java.util.regex.Pattern;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

import static com.gp.customer.ApplicationConstant.IS_FROM;

/**
 * A simple {@link Fragment} subclass.
 */
public class MyAccountFragment extends Fragment implements View.OnClickListener, Callback<MultipleProfileData>, MultipleProfileListAdapter.OnItemClickListner {

    public static final Pattern EMAIL_PATTERN = Pattern.compile("^[_A-Za-z0-9-\\+]+(\\.[_A-Za-z0-9-]+)*@" + "[A-Za-z0-9-]+(\\.[A-Za-z0-9]+)*(\\.[A-Za-z]{2,})$");
    private static final int REQUEST_CODE = 101;
    private FragmentMyAccountBinding binding;
    private Context mContext;
//    private CallbackManager callbackManager;
    private GoogleApiClient mGoogleApiClient;
    private SocialLoginHandler socialLoginHandler;
    private Call<MultipleProfileData> call;
    private Profiles addressModel;
    private ArrayList<MultipleProfileData.UsersBean> mUsersBeanArrayList = new ArrayList<>();
    private MultipleProfileListAdapter mAdapter;

    public MyAccountFragment() {
        // Required empty public constructor
    }

    @Override
    public void onResume() {
        super.onResume();
        if (AppSharedPref.isLoggedIn(mContext)) {
//            RetrofitCalls.getAccountAndAddressInfo(mContext, this);
        }
    }

    @Override
    public void onAttach(Context context) {
        super.onAttach(context);
        this.mContext = context;
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        binding = DataBindingUtil.inflate(inflater, R.layout.fragment_my_account, container, false);
//        callbackManager = CallbackManager.Factory.create();
//        socialLoginHandler = new SocialLoginHandler(mContext, callbackManager, mGoogleApiClient);
        binding.setIsLogin(AppSharedPref.isLoggedIn(mContext));
        binding.setSocialLoginHandler(socialLoginHandler);
        binding.setHandler(new HomeActvityClickHandler(mContext));
        if (AppSharedPref.isLoggedIn(mContext)) {
            binding.tvName.setText(AppSharedPref.getCustomerName(mContext));
            binding.tvEmail.setText(AppSharedPref.getCustomerEmail(mContext));
            binding.setIsGetResponse(false);
            binding.setIsLoading(true);
            call = RetrofitCalls.getMultipleProfile(mContext, this);
//            RetrofitCalls.getAccountAndAddressInfo(mContext, this);
        } else {
            binding.setIsLoading(false);
            binding.setIsGetResponse(true);
        }
        listners();
        getActivity().setTitle(getString(R.string.my_account));
        setAdapter();
        return binding.getRoot();
    }

    private void listners() {
        binding.login.setOnClickListener(this);
        binding.signUp.setOnClickListener(this);
        binding.tvLogout.setOnClickListener(this);

        binding.tvAddNewAddress.setOnClickListener(v -> {
            Intent iintent = new Intent(mContext, EditProfileActivity.class);
            startActivityForResult(iintent, REQUEST_CODE);
        });
        binding.tvEditProfile.setOnClickListener(v -> {
            Intent intent = new Intent(mContext, EditAccountActivity.class);
            Bundle bundle = new Bundle();
            bundle.putSerializable("profilesList", mUsersBeanArrayList);
            intent.putExtra("user_bundle", bundle);
            startActivityForResult(intent, REQUEST_CODE);
        });
        binding.myAddresses.setOnClickListener(v -> {
            Intent intent = new Intent(mContext, EditAccountActivity.class);
            Bundle bundle = new Bundle();
            bundle.putSerializable("profilesList", mUsersBeanArrayList);
            intent.putExtra("user_bundle", bundle);
            startActivityForResult(intent, REQUEST_CODE);
        });
    }

    @Override
    public void onClick(View v) {

        switch (v.getId()) {
            case R.id.login:
                ((MainActivity) mContext).startActivityForResult(new Intent(mContext, MobileInputActivity.class), 0);
                break;
            case R.id.signUp:
                Intent intent = new Intent(mContext, MobileInputActivity.class);
                intent.putExtra(IS_FROM, "sign_up");
                mContext.startActivity(intent);
                break;
            case R.id.tvLogout:
                AppSharedPref.clearCustomerData(mContext);
                Intent i = new Intent(mContext, MainActivity.class);
                i.putExtra("logout", "logout");
                mContext.startActivity(i);
                ((MainActivity) mContext).showToast(getString(R.string.logout_msg));
                break;
            default:
                break;
        }

    }

    private void setAdapter() {
        binding.rvProfile.setLayoutManager(new LinearLayoutManager(mContext));
        mAdapter = new MultipleProfileListAdapter(mContext, mUsersBeanArrayList, this, "my_account");
        binding.rvProfile.setAdapter(mAdapter);
    }

    @Override
    public void onResponse(Call<MultipleProfileData> call, Response<MultipleProfileData> response) {
        binding.setIsLoading(false);
        if (response.isSuccessful() && response.body().getUsers() != null && response.body().getUsers().size() > 0) {
            mUsersBeanArrayList.clear();
            mUsersBeanArrayList.addAll(response.body().getUsers());
            binding.tvEmail.setText(response.body().getUsers().get(0).getEmail());
            binding.tvName.setText(response.body().getUsers().get(0).getFirstname() + " " + response.body().getUsers().get(0).getFirstname());
            binding.tvPhone.setText(response.body().getUsers().get(0).getPhone());
        }
    }

    @Override
    public void onFailure(Call<MultipleProfileData> call, Throwable t) {
        binding.setIsLoading(false);
        t.printStackTrace();
    }

    @Override
    public void onEditClick(MultipleProfileData.UsersBean usersBean) {
        Intent intent = new Intent(mContext, EditProfileActivity.class);
        Bundle bundle = new Bundle();
        bundle.putSerializable("user_data", usersBean);
        intent.putExtra("user_bundle", bundle);
        startActivityForResult(intent, REQUEST_CODE);
    }

    @Override
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == REQUEST_CODE) {
            if (AppSharedPref.isLoggedIn(mContext)) {
                RetrofitCalls.getMultipleProfile(mContext, this);
            }
        }
    }


//    @Override
//    public void onResponse(Call<MultipleProfileData> call, Response<MultipleProfileData> response) {
//        binding.setIsLoading(false);
//        if(response.isSuccessful() && response.body().getUsers()!=null && response.body().getUsers().size()>0)
//        {
//            setAdapter(response.body().getUsers());
//        }
//    }
//
//    @Override
//    public void onFailure(Call<MultipleProfileData> call, Throwable t) {
//        binding.setIsLoading(false);
//
//    }

//    @Override
//    public void onEditClick(MultipleProfileData.UsersBean usersBean) {
//        Intent intent = new Intent(mContext, EditProfileActivity.class);
//        Bundle bundle = new Bundle();
//        bundle.putSerializable("user_data",usersBean);
//        intent.putExtra("user_bundle", bundle);
//        startActivity(intent);
//    }
//    public void onResponse(Call<Profiles> call, Response<Profiles> response) {
//        addressModel = response.body();
//        EditAddressModel editAddressModel = new EditAddressModel();
//        editAddressModel.setBillingAddress(addressModel.getBillingAddress());
//        editAddressModel.setShippingAddress(addressModel.getShippingAddress());
//        binding.setAddressModel(editAddressModel);
//        binding.setIsGetResponse(true);
//        binding.setIsLoading(false);
//        binding.setDashboardHandler(new DashbordHandler(mContext));
//    }
//
//    @Override
//    public void onFailure(Call<Profiles> call, Throwable t) {
//        t.printStackTrace();
//        binding.setIsLoading(false);
//        binding.setIsGetResponse(true);
//    }

}
