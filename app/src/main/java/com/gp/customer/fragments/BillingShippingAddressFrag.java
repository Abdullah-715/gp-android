package com.gp.customer.fragments;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;

import androidx.databinding.DataBindingUtil;

import android.net.Uri;
import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.recyclerview.widget.GridLayoutManager;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.webkit.WebView;

import com.gp.customer.R;
import com.gp.customer.SweetAlertDialogUtil;
import com.gp.customer.activity.Checkout;
import com.gp.customer.activity.EditProfileActivity;
import com.gp.customer.adapters.MultipleProfileListAdapter;
import com.gp.customer.connection.RetrofitCalls;
import com.gp.customer.connection.RetrofitCustomCallbackCheckout;
import com.gp.customer.databinding.FragmentBillingShippingAddressBinding;
import com.gp.customer.helper.AppSharedPref;
import com.gp.customer.helper.Helper;
import com.gp.customer.model.CitiesBean;
import com.gp.customer.model.MultipleProfileData;
import com.gp.customer.model.checkout.Profiles;
import com.gp.customer.model.checkout.ShippingMethodInfoModel;
import com.gp.customer.model.requestmodel.BillingShippingRequestModel;

import java.util.ArrayList;
import java.util.Objects;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class BillingShippingAddressFrag extends Fragment implements Callback<MultipleProfileData>, MultipleProfileListAdapter.OnItemClickListner, RetrofitCustomCallbackCheckout.RetrofitCallback {
    // TODO: Rename parameter arguments, choose names that match
    // the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
    private static final String ARG_PARAM1 = "param1";
    private static final String ARG_PARAM2 = "param2";

    // TODO: Rename and change types of parameters
    private String mParam1;
    private String mParam2;
    private FragmentBillingShippingAddressBinding billShipAddressBinding;
    private Context mContext;
    private Profiles mainBillShipModel;
    private String bCountryCode = "", bState = "";
    private String sCountryCode = "", sState = "";
    private ArrayList<MultipleProfileData.UsersBean> usersBeanArrayList;
    private SweetAlertDialogUtil dialog;
    private Bundle bundle;
    private ArrayList<CitiesBean> mCitiesBeanArrayList;

    public BillingShippingAddressFrag() {
        // Required empty public constructor
    }

    public static BillingShippingAddressFrag newInstance(String param1, String param2) {
        BillingShippingAddressFrag fragment = new BillingShippingAddressFrag();
        Bundle args = new Bundle();
        args.putString(ARG_PARAM1, param1);
        args.putString(ARG_PARAM2, param2);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            mParam1 = getArguments().getString(ARG_PARAM1);
            mParam2 = getArguments().getString(ARG_PARAM2);
        }
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        billShipAddressBinding = DataBindingUtil.inflate(inflater, R.layout.fragment_billing_shipping_address, container, false);
        mContext = getContext();
        dialog = new SweetAlertDialogUtil(mContext);
        usersBeanArrayList = new ArrayList<>();
        mCitiesBeanArrayList = new ArrayList<>();
        billShipAddressBinding.save.setOnClickListener(v -> callSave());

        billShipAddressBinding.checkout.setOnClickListener(v -> getActivity().onBackPressed());

        billShipAddressBinding.tvAddNewAddress.setOnClickListener(v -> {
            if (mCitiesBeanArrayList != null && mCitiesBeanArrayList.size() > 0) {
                Intent intent = new Intent(mContext, EditProfileActivity.class);
                Bundle bundle = new Bundle();
                bundle.putSerializable("user_cities", mCitiesBeanArrayList);
                intent.putExtra("user_bundle", bundle);
                startActivity(intent);
            }
        });

        return billShipAddressBinding.getRoot();
    }


    @Override
    public void onResume() {
        super.onResume();
        ((Checkout) mContext).setToolBarTitle(((Checkout) mContext).actionBar, mContext.getString(R.string.delivery_address));
        if (AppSharedPref.isLoggedIn(mContext)) {
            billShipAddressBinding.setIsLoading(true);
            RetrofitCalls.getMultipleProfile(mContext, this);
        }
    }

    private void callSave() {
        for (int i = 0; i < usersBeanArrayList.size(); i++) {
            if (usersBeanArrayList.get(i).isSelect()) {
                saveProfile(usersBeanArrayList.get(i));
                break;
            }
        }
    }


    // TODO: Rename method, update argument and hook method into UI event
    public void onButtonPressed(Uri uri) {

    }

    @Override
    public void onAttach(Context context) {
        super.onAttach(context);

    }

    @Override
    public void onDetach() {
        super.onDetach();
    }

    private void showDialog(String fullAgreement) {
        Dialog dialog = new Dialog(mContext);
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        dialog.setContentView(R.layout.aggrement_dialog);
        Window window = dialog.getWindow();
        assert window != null;
        window.setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT);
        WebView webView = (WebView) dialog.findViewById(R.id.webView);
        webView.loadData(fullAgreement, "text/html", "UTF-8");
        dialog.show();
    }

    @Override
    public void onResponse(Call<MultipleProfileData> call, Response<MultipleProfileData> response) {
        billShipAddressBinding.setIsLoading(false);
        if (response.isSuccessful() && response.body().getUsers() != null && response.body().getUsers().size() > 0) {
            usersBeanArrayList.clear();
            usersBeanArrayList.addAll(response.body().getUsers());
            usersBeanArrayList.get(0).setSelect(true);
            setAdapter();

        }
        if (response.isSuccessful() && response.body().getCities() != null && response.body().getCities().size() > 0) {
            mCitiesBeanArrayList.clear();
            mCitiesBeanArrayList.addAll(response.body().getCities());
        }
        if (response != null && response.body() != null && response.body().isIncomplete_profile()) {
            /*if (mCitiesBeanArrayList != null && mCitiesBeanArrayList.size() > 0)*/
            {
                Intent intent = new Intent(mContext, EditProfileActivity.class);
                Bundle bundle = new Bundle();
                bundle.putSerializable("user_cities", mCitiesBeanArrayList);
                bundle.putSerializable("user_data", usersBeanArrayList.get(0));
                intent.putExtra("user_bundle", bundle);
                startActivity(intent);
//                ((Checkout) mContext).finish();
            }
        }
    }

    @Override
    public void onFailure(Call<MultipleProfileData> call, Throwable t) {
        billShipAddressBinding.setIsLoading(false);
        t.printStackTrace();
    }

    private void setAdapter() {
        billShipAddressBinding.multyProfileRV.setLayoutManager(new GridLayoutManager(mContext, 2));
        billShipAddressBinding.multyProfileRV.setAdapter(new MultipleProfileListAdapter(mContext, usersBeanArrayList, this, "billing"));
    }

    @Override
    public void onEditClick(MultipleProfileData.UsersBean usersBean) {
        /*if (mCitiesBeanArrayList != null && mCitiesBeanArrayList.size() > 0)*/
        {
            Intent intent = new Intent(mContext, EditProfileActivity.class);
            Bundle bundle = new Bundle();
            bundle.putSerializable("user_cities", mCitiesBeanArrayList);
            bundle.putSerializable("user_data", usersBean);
            intent.putExtra("user_bundle", bundle);
            startActivity(intent);
        }
    }

    private void saveProfile(MultipleProfileData.UsersBean usersBean) {
        if (!TextUtils.isEmpty(usersBean.getS_address()) && !TextUtils.isEmpty(usersBean.getS_address_2())) {
            BillingShippingRequestModel requestModel = new BillingShippingRequestModel();
            requestModel.setCompanyId(AppSharedPref.getCompanyId(mContext));
            requestModel.setUserType("C");
            requestModel.setView("checkout");
            requestModel.setGc(AppSharedPref.getGiftCode(mContext).toString().replaceAll(" ", ""));
            requestModel.setProfileId(usersBean.getProfile_id());
            requestModel.setShipToAnother(1);
            requestModel.setLanguageCode(AppSharedPref.getLanguageCode(mContext));
            requestModel.setCurrencyCode(AppSharedPref.getCurrencyCode(mContext));
            ((Checkout) mContext).profileId = usersBean.getProfile_id();
            {
                requestModel.setUpdateUserData("Y");
                requestModel.setGuestCheckout(null);
            }
            dialog.loading(mContext.getResources().getString(R.string.please_wait));
            bundle = getArguments();
            bundle.putSerializable("user_data", usersBean);
            new RetrofitCustomCallbackCheckout(mContext, this, requestModel);
            ((Checkout) mContext).guestData = requestModel;
        } else {
            Intent intent = new Intent(mContext, EditProfileActivity.class);
            Bundle bundle = new Bundle();
            bundle.putSerializable("user_cities", mCitiesBeanArrayList);
            bundle.putSerializable("user_data", usersBean);
            intent.putExtra("user_bundle", bundle);
            startActivity(intent);
//            ((Checkout) mContext).finish();
        }
    }

    @Override
    public void onSuccess(ShippingMethodInfoModel response, BillingShippingRequestModel requestModel) {
        if (dialog != null)
            dialog.dismiss();
        if (response.getError() && response.getMessage() != null) {
            Helper.showErrorToast(mContext, response.getMessage());
        } else {
            FragmentTransaction fragmentTransaction = ((Checkout) mContext).getSupportFragmentManager().beginTransaction();
            fragmentTransaction.hide(Objects.requireNonNull(((Checkout) mContext).getSupportFragmentManager().findFragmentByTag(BillingShippingAddressFrag.class.getSimpleName())));
            fragmentTransaction.replace(R.id.checkout_fragment, ShipingMethodFrag.newInstance(response, requestModel, bundle), ShipingMethodFrag.class.getSimpleName());
            fragmentTransaction.setTransition(FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
            fragmentTransaction.addToBackStack(ShipingMethodFrag.class.getSimpleName() + "BackStack");
            fragmentTransaction.commit();
        }
    }
}
