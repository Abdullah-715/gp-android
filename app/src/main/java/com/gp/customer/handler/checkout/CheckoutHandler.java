package com.gp.customer.handler.checkout;

import android.content.Context;

import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import android.view.View;

import com.gp.customer.R;
import com.gp.customer.SweetAlertDialogUtil;
import com.gp.customer.activity.Checkout;
import com.gp.customer.adapters.MultiProfileRVAdaptor;
import com.gp.customer.connection.RetrofitCalls;
import com.gp.customer.databinding.FragmentBillingShippingAddressBinding;
import com.gp.customer.fragments.BillingShippingAddressFrag;
import com.gp.customer.fragments.ShipingMethodFrag;
import com.gp.customer.helper.AppSharedPref;
import com.gp.customer.helper.Helper;
import com.gp.customer.model.checkout.BillingShippingBinder;
import com.gp.customer.model.checkout.CheckoutLayoutModel;
import com.gp.customer.model.checkout.CountryList;
import com.gp.customer.model.checkout.CreateProfileRequestData;
import com.gp.customer.model.checkout.MultiProfileResponse;
import com.gp.customer.model.checkout.Profiles;
import com.gp.customer.model.checkout.ShippingMethodInfoModel;
import com.gp.customer.model.requestmodel.BillingShippingRequestModel;
import com.gp.customer.model.requestmodel.UserData;

import java.util.Objects;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/**
 * Created by ashwini.gupta on 1/5/17.
 */

public class CheckoutHandler implements Callback<ShippingMethodInfoModel> {
    private static final String TAG = "CheckoutHandler";
    Profiles billShipModelData;
    String mProfileId;
    private Profiles mProfile, mCloneProfile;
    private Context mContext;
    private SweetAlertDialogUtil dialog;
    private FragmentBillingShippingAddressBinding mBinding;
    public Callback<Profiles> selectProfileCallBack = new Callback<Profiles>() {
        @Override
        public void onResponse(Call<Profiles> call, Response<Profiles> response) {
            dialog.dismiss();
            try {
                if (response.isSuccessful()) {
                    Profiles selectedProfile = response.body();
                    mProfile.setProfileData(selectedProfile);
                    mProfile.setMutipleProfileEnable(true);
                    mCloneProfile.setProfileData(selectedProfile);
                    mCloneProfile.setMutipleProfileEnable(true);
                    mBinding.setBillShipModel(mProfile);
                    mBinding.setCloneProfileData(mCloneProfile);

                    // use for new profile
                    BillingShippingBinder binder = mBinding.getBillShipObsevable();
                    binder.setIsnewProfile(false);
                    binder.setShowEditAddress(false);

                    for (int i = 0; i < mCloneProfile.getCountryList().size(); i++) {
                        CountryList country = mCloneProfile.getCountryList().get(i);
                        String code = country.getCountryCode();

                        if (code.equalsIgnoreCase(selectedProfile.getBCountry()))
                            mBinding.billingAddressForm.countrySpinner.setSelection(i);

                        if (code.equalsIgnoreCase(selectedProfile.getSCountry()))
                            mBinding.shippingAddressForm.countrySpinner.setSelection(i);
                    }
                    ((MultiProfileRVAdaptor) mBinding.multyProfileRV.getAdapter()).setId(selectedProfile.getProfileId());
                    mBinding.multyProfileRV.getAdapter().notifyDataSetChanged();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        @Override
        public void onFailure(Call<Profiles> call, Throwable t) {
            t.printStackTrace();
        }
    };
    // MultyProfile data
    private boolean enableSaveProfile = false;
    private boolean enableCreateProfile = false;
    /*Callback use for getting result when Create New Profile*/
    public Callback<MultiProfileResponse> createNewProfileCallback = new Callback<MultiProfileResponse>() {
        @Override
        public void onResponse(Call<MultiProfileResponse> call, Response<MultiProfileResponse> response) {
            MultiProfileResponse profileResponse = response.body();
            if (profileResponse != null) {
                enableCreateProfile = false;
                RetrofitCalls.selectCheckoutMultiProfile(mContext, selectProfileCallBack, profileResponse.getProfileId());
                if (mBinding.multyProfileRV.getAdapter() != null) {
                    ((MultiProfileRVAdaptor) mBinding.multyProfileRV.getAdapter()).addIdNameType(profileResponse.getProfileId(), mProfile.getProfileName(), mProfile.getProfileType());
                    mBinding.multyProfileRV.getAdapter().notifyDataSetChanged();
                }
            }
        }

        @Override
        public void onFailure(Call<MultiProfileResponse> call, Throwable t) {
            if (dialog != null)
                dialog.dismiss();
            t.printStackTrace();
        }
    };
    private boolean enableSelectProfile = false;
    private boolean enableDeleteProfile = false;
    private boolean isCloneProfile = false;

    public CheckoutHandler(Context context) {
        mContext = context;
        dialog = new SweetAlertDialogUtil(mContext);
    }

    public CheckoutHandler(Context context, FragmentBillingShippingAddressBinding binding, String profileId) {
        mContext = context;
        dialog = new SweetAlertDialogUtil(mContext);
        mBinding = binding;
        mProfile = binding.getBillShipModel();
        mProfileId = profileId;
        mCloneProfile = binding.getCloneProfileData();
    }

    public void onClickShippingMethodIv(View view, CheckoutLayoutModel checkoutData) {
        FragmentManager fm = ((Checkout) mContext).getSupportFragmentManager();
        fm.popBackStack();
    }

    public void onClickBillingShippingInfoIv(View view, CheckoutLayoutModel checkoutModelData) {
        FragmentManager fm = ((Checkout) mContext).getSupportFragmentManager();
        fm.popBackStack();
        if (fm.getBackStackEntryCount() > 2)
            fm.popBackStack();
    }

    public void onClickEditAddress(View view, BillingShippingBinder billShipObservable) {
        if (!billShipObservable.showEditAddresChecker) {
            billShipObservable.setBillingShowError(false);
            billShipObservable.setShowEditAddress(true);
        } else {
            billShipObservable.setShowEditAddress(false);
            billShipObservable.setBillingShowError(false);
        }
        billShipObservable.showEditAddresChecker = !billShipObservable.showEditAddresChecker;
    }

    private void saveProfile(final Profiles data, BillingShippingBinder billShipObservable) {
        BillingShippingRequestModel requestModel = new BillingShippingRequestModel();
        requestModel.setCompanyId(AppSharedPref.getCompanyId(mContext));
        requestModel.setUserType("C");
        requestModel.setView("checkout");
        requestModel.setGc(AppSharedPref.getGiftCode(mContext).toString().replaceAll(" ", ""));
        requestModel.setProfileId(data.getProfileId());
        requestModel.setShipToAnother(0);
        requestModel.setLanguageCode(AppSharedPref.getLanguageCode(mContext));
        requestModel.setCurrencyCode(AppSharedPref.getCurrencyCode(mContext));

        if (billShipObservable.isGuestCheckout()) {
            requestModel.setGuestCheckout("Y");
            requestModel.setUpdateUserData(null);
        } else {
            requestModel.setUpdateUserData("Y");
            requestModel.setGuestCheckout(null);
        }
        if (data.isSelectGdprAgreement()) {
            requestModel.setSelectGdprAgreement("Y");
        } else {
            requestModel.setSelectGdprAgreement("N");
        }
        UserData userData = new UserData();
        userData.setbFirstName(data.getBFirstname());
        userData.setbLastName(data.getBLastname());
        userData.setbPhone(data.getBPhone());
        userData.setbAddress(data.getBAddress());
        userData.setbCity(data.getBCity());
        userData.setbState(data.getBState());
        userData.setbZipCode(data.getBZipcode());
        userData.setbCountry(data.getBCountry());
        userData.setProfileName(mProfile.getProfileName());
        userData.setUserId(AppSharedPref.getCustomerId(mContext));
        userData.setbEmail(data.getBEmail());
        if (!billShipObservable.isShippingAddressVisible()) {
            requestModel.setShipToAnother(1);
            userData.setShipToAnother(1);
            userData.setsFirstName(data.getSFirstname());
            userData.setsLastName(data.getSLastname());
            userData.setsPhone(data.getSPhone());
            userData.setsAddress(data.getSAddress());
            userData.setsCity(data.getSCity());
            userData.setsCity(data.getSCity());
            userData.setsState(data.getSState());
            userData.setsZipCode(data.getSZipcode());
            userData.setsCountry(data.getSCountry());

        } else if (billShipObservable.isGuestCheckout()) {   //// solving Shipping Price Guest Checkout issue. (jamala app)
            requestModel.setShipToAnother(0);
            userData.setsFirstName(data.getBFirstname());
            userData.setsLastName(data.getBLastname());
            userData.setsPhone(data.getBPhone());
            userData.setsAddress(data.getBAddress());
            userData.setsCity(data.getBCity());
            userData.setsState(data.getBState());
            userData.setsZipCode(data.getBZipcode());
            userData.setsCountry(data.getBCountry());
        }
        requestModel.setUserData(userData);

        if (enableCreateProfile) {
            CreateProfileRequestData requestData = new CreateProfileRequestData();
            requestData.setUserData(userData);
            RetrofitCalls.createMultiProfile(mContext, createNewProfileCallback, requestData);
        }
        RetrofitCalls.getShippingMethodData(mContext, this, requestModel);
        ((Checkout) mContext).guestData = requestModel;
    }

    @Override
    public void onResponse(Call<ShippingMethodInfoModel> call, Response<ShippingMethodInfoModel> response) {
        if (dialog != null)
            dialog.dismiss();
        if (response.isSuccessful()) {
            AppSharedPref.setCustomerName(mContext, ((Checkout) mContext).guestData.getUserData().getbFirstName());
            FragmentTransaction fragmentTransaction = ((Checkout) mContext).getSupportFragmentManager().beginTransaction();
            fragmentTransaction.hide(Objects.requireNonNull(((Checkout) mContext).getSupportFragmentManager().findFragmentByTag(BillingShippingAddressFrag.class.getSimpleName())));
            fragmentTransaction.add(R.id.checkout_fragment, ShipingMethodFrag.newInstance(response.body(), ((Checkout) mContext).guestData, ((Checkout) mContext).getIntent().getBundleExtra("cart_bundle")), ShipingMethodFrag.class.getSimpleName());
            fragmentTransaction.setTransition(FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
            fragmentTransaction.addToBackStack(ShipingMethodFrag.class.getSimpleName() + "BackStack");
            fragmentTransaction.commit();
        }
    }

    @Override
    public void onFailure(Call<ShippingMethodInfoModel> call, Throwable t) {
        if (dialog != null)
            dialog.dismiss();
        t.printStackTrace();
    }

    // form validation
    public boolean isFormValidated(Profiles profileData, boolean shippingAddressVisible, boolean guestCheckout) {

        if (guestCheckout && profileData.getBEmailError() != null && !profileData.getBEmailError().isEmpty()) {
            mBinding.billingAddressForm.addBookEmailTitlelayout.setFocusable(true);
            mBinding.billingAddressForm.addBookEmailTitlelayout.requestFocus();
            Helper.scrollToView(mBinding.scrollView, mBinding.billingAddressForm.addBookEmailTitlelayout);
            return false;
        }

        if (Helper.isStringEmpty(profileData.getBFirstname())) {
            mBinding.billingAddressForm.addBookfirstnamelayout.setFocusable(true);
            mBinding.billingAddressForm.addBookfirstnamelayout.requestFocus();
            Helper.scrollToView(mBinding.scrollView, mBinding.billingAddressForm.addBookfirstnamelayout);
            return false;
        }
        if (Helper.isStringEmpty(profileData.getBLastname())) {
            mBinding.billingAddressForm.addBooklastnamelayout.setFocusable(true);
            mBinding.billingAddressForm.addBooklastnamelayout.requestFocus();
            Helper.scrollToView(mBinding.scrollView, mBinding.billingAddressForm.addBooklastnamelayout);
            return false;
        }
        if (Helper.isStringEmpty(profileData.getBAddress())) {
            mBinding.billingAddressForm.addBookStreetAddlayout.setFocusable(true);
            mBinding.billingAddressForm.addBookStreetAddlayout.requestFocus();
            Helper.scrollToView(mBinding.scrollView, mBinding.billingAddressForm.addBookStreetAddlayout);
            return false;
        }
        if (Helper.isStringEmpty(profileData.getBCity())) {
            mBinding.billingAddressForm.addBookCitylayout.setFocusable(true);
            mBinding.billingAddressForm.addBookCitylayout.requestFocus();
            Helper.scrollToView(mBinding.scrollView, mBinding.billingAddressForm.addBookCitylayout);
            return false;
        }
        if (Helper.isStringEmpty(profileData.getBCountry())) {
            mBinding.billingAddressForm.addBookCountryTitle.setFocusable(true);
            mBinding.billingAddressForm.addBookCountryTitle.requestFocus();
            Helper.scrollToView(mBinding.scrollView, mBinding.billingAddressForm.addBookCountryTitle);
            return false;
        }
        if (Helper.isStringEmpty(profileData.getBState())) {
            mBinding.billingAddressForm.statesLayout.setFocusable(true);
            mBinding.billingAddressForm.statesLayout.requestFocus();
            Helper.scrollToView(mBinding.scrollView, mBinding.billingAddressForm.statesLayout);
            return false;
        }
        if (Helper.isStringEmpty(profileData.getBZipcode())) {
            mBinding.billingAddressForm.addBookZiplayout.setFocusable(true);
            mBinding.billingAddressForm.addBookZiplayout.requestFocus();
            Helper.scrollToView(mBinding.scrollView, mBinding.billingAddressForm.addBookZiplayout);
            return false;
        }

        if (!shippingAddressVisible) {
            if (Helper.isStringEmpty(profileData.getSFirstname())) {
                mBinding.shippingAddressForm.addBookfirstnamelayout.setFocusable(true);
                mBinding.shippingAddressForm.addBookfirstnamelayout.requestFocus();
                Helper.scrollToView(mBinding.scrollView, mBinding.shippingAddressForm.addBookfirstnamelayout);
                return false;
            }
            if (Helper.isStringEmpty(profileData.getSLastname())) {
                mBinding.shippingAddressForm.addBooklastnamelayoutShip.setFocusable(true);
                mBinding.shippingAddressForm.addBooklastnamelayoutShip.requestFocus();
                Helper.scrollToView(mBinding.scrollView, mBinding.shippingAddressForm.addBooklastnamelayoutShip);
                return false;
            }
            if (Helper.isStringEmpty(profileData.getSAddress())) {
                mBinding.shippingAddressForm.addBookStreetAddlayout.setFocusable(true);
                mBinding.shippingAddressForm.addBookStreetAddlayout.requestFocus();
                Helper.scrollToView(mBinding.scrollView, mBinding.shippingAddressForm.addBookStreetAddlayout);
                return false;
            }
            if (Helper.isStringEmpty(profileData.getSCity())) {
                mBinding.shippingAddressForm.addBookCitylayout.setFocusable(true);
                mBinding.shippingAddressForm.addBookCitylayout.requestFocus();
                Helper.scrollToView(mBinding.scrollView, mBinding.shippingAddressForm.addBookCitylayout);
                return false;
            }
            if (Helper.isStringEmpty(profileData.getSCountry())) {
                mBinding.shippingAddressForm.addBookCountryTitle.setFocusable(true);
                mBinding.shippingAddressForm.addBookCountryTitle.requestFocus();
                Helper.scrollToView(mBinding.scrollView, mBinding.shippingAddressForm.addBookCountryTitle);
                return false;
            }
            if (Helper.isStringEmpty(profileData.getSState())) {
                mBinding.shippingAddressForm.statesLayout.setFocusable(true);
                mBinding.shippingAddressForm.statesLayout.requestFocus();
                Helper.scrollToView(mBinding.scrollView, mBinding.shippingAddressForm.statesLayout);
                return false;
            }
            if (Helper.isStringEmpty(profileData.getSZipcode())) {
                mBinding.shippingAddressForm.addBookZiplayout.setFocusable(true);
                mBinding.shippingAddressForm.addBookZiplayout.requestFocus();
                Helper.scrollToView(mBinding.scrollView, mBinding.shippingAddressForm.addBookZiplayout);
                return false;
            }
        }
        if (!profileData.isSelectGdprAgreement()) {
            Helper.showErrorToast(mContext, mContext.getString(R.string.specify_aggrement_error));
            return false;
        }
        return true;
    }

    // multivendor data profile
    //Create new Profile
    public void onClickNewProfile() {
//        mBinding.setProfileData(profiles);
        Profiles profiles = new Profiles();
        profiles.setProfileName("New");
        profiles.setProfileType("S");
        profiles.setProfileId(mProfileId);
        enableCreateProfile = true;
        profiles.setBEmail(AppSharedPref.getCustomerEmail(mContext));
        mProfile.setProfileData(profiles);
        mCloneProfile.setProfileData(profiles);
        BillingShippingBinder binder = mBinding.getBillShipObsevable();
        binder.setIsnewProfile(true);
        binder.setShowEditAddress(true);
        mCloneProfile.setMutipleProfileEnable(true);
        mProfile.setMutipleProfileEnable(true);

        mBinding.setCloneProfileData(mCloneProfile);
        mBinding.setBillShipModel(mProfile);
        mBinding.billingAddressForm.countrySpinner.setSelection(0);
        mBinding.shippingAddressForm.countrySpinner.setSelection(0);
        if (mBinding.multyProfileRV.getAdapter() != null) {
            ((MultiProfileRVAdaptor) mBinding.multyProfileRV.getAdapter()).setId("");
            mBinding.multyProfileRV.getAdapter().notifyDataSetChanged();
        }
    }

    public void onClickSelectProfile(String profileId) {
        dialog.loading(mContext.getString(R.string.please_wait));
        enableCreateProfile = false;
        RetrofitCalls.selectCheckoutMultiProfile(mContext, selectProfileCallBack, profileId);
    }

}
