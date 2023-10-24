package com.gp.customer.activity;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;

import androidx.databinding.DataBindingUtil;

import android.graphics.drawable.LayerDrawable;
import android.os.Bundle;

import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.appcompat.app.ActionBar;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.appcompat.widget.Toolbar;

import android.text.InputType;
import android.text.TextUtils;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;

import com.gp.customer.R;
import com.gp.customer.SweetAlertDialogUtil;
import com.gp.customer.adapters.AreaListAdapter;
import com.gp.customer.connection.RetrofitCalls;
import com.gp.customer.connection.RetrofitCustomCallbackAddNewProfile;
import com.gp.customer.connection.RetrofitCustomCallbackEditProfile;
import com.gp.customer.connection.RetrofitCustomCallbackSelectProfile;
import com.gp.customer.databinding.ActivityEditProfileBinding;
import com.gp.customer.fragments.MyOrders;
import com.gp.customer.fragments.MyWishlistFragment;
import com.gp.customer.helper.AppSharedPref;
import com.gp.customer.helper.Helper;
import com.gp.customer.model.CitiesBean;
import com.gp.customer.model.CountryListBean;
import com.gp.customer.model.GetProfileCountryResponse;
import com.gp.customer.model.MultipleProfileData;
import com.gp.customer.model.SelectMultipleProfileResponse;
import com.gp.customer.model.dashboard.Profiles;
import com.gp.customer.model.requestmodel.CreateProfileRequest;
import com.gp.customer.utility.Utils;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class EditProfileActivity extends BaseActivity implements View.OnClickListener, Callback<Profiles>, RetrofitCustomCallbackEditProfile.RetrofitCallback, RetrofitCustomCallbackSelectProfile.RetrofitCallback, RetrofitCustomCallbackAddNewProfile.RetrofitCallback, AreaListAdapter.OnItemClickListner {

    private static final String TAG = EditProfileActivity.class.getName();
    private Toolbar toolbar;
    private ActionBar actionBar;
    private ActivityEditProfileBinding binding;
    private MultipleProfileData.UsersBean usersBean;
    private Context mContext;
    private SweetAlertDialogUtil dialog;
    private String selectedStateB;
    private String selectedStateS;
    private String selectedCountryB;
    private String selectedCountryS;
    private List<CountryListBean> countryList;
    private ArrayList<CitiesBean> mCitiesBeanArrayList;
    private ArrayList<CitiesBean.StatesBean> mStateBeanArrayList;
    private AreaListAdapter stateAdapter;
    private String sState = "";


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = DataBindingUtil.setContentView(this, R.layout.activity_edit_profile);
        mContext = EditProfileActivity.this;
        toolbar = (Toolbar) findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        actionBar = getSupportActionBar();
        countryList = new ArrayList<>();
        mCitiesBeanArrayList = new ArrayList<>();
        mStateBeanArrayList = new ArrayList<>();
        assert actionBar != null;
        setToolBarTitle(actionBar, getResources().getString(R.string.edit_profile));
        actionBar.setDisplayHomeAsUpEnabled(true);
        dialog = new SweetAlertDialogUtil(mContext);
        setData();
        setAdapter();
        setListners();
        binding.profileName.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_FLAG_CAP_WORDS);

    }

    private void setAdapter() {
        stateAdapter = new AreaListAdapter(EditProfileActivity.this, mStateBeanArrayList, this);
       /* FlexboxLayoutManager layoutManager = new FlexboxLayoutManager(EditProfileActivity.this);
        layoutManager.setFlexDirection(FlexDirection.ROW);
        layoutManager.setJustifyContent(JustifyContent.CENTER);
        layoutManager.setAlignItems(AlignItems.CENTER);*/
        binding.rvStates.setLayoutManager(new GridLayoutManager(EditProfileActivity.this, 3));
        binding.rvStates.setAdapter(stateAdapter);
    }

    private void setListners() {
        binding.tvRegister.setOnClickListener(this);
    /*    binding.etSCity.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                boolean isFind = false;
                if (binding.etSCity.getText().toString().length() > 0) {
                    for (int i = 0; i < mCitiesBeanArrayList.size(); i++) {
                        if (binding.etSCity.getText().toString().equalsIgnoreCase(mCitiesBeanArrayList.get(i).getCity())) {
                            isFind = true;
                            mStateBeanArrayList.clear();
                            ArrayList<CitiesBean.StatesBean> statesBeans = new ArrayList<>();
                            statesBeans.addAll(mCitiesBeanArrayList.get(i).getStates());
                            if (!TextUtils.isEmpty(sState)) {
                                for (int j = 0; j < statesBeans.size(); j++) {
                                    if (statesBeans.get(j).getCode().equals(sState)) {
                                        statesBeans.get(j).setSelected(true);
                                        break;
                                    }
                                }
                            }
                            mStateBeanArrayList.addAll(statesBeans);
                            stateAdapter.notifyDataSetChanged();
                            break;
                        }
                    }
                    if (!isFind) {
                        mStateBeanArrayList.clear();
                        sState = "";
                        stateAdapter.notifyDataSetChanged();
                    }

                } else {
                    sState = "";
                    mStateBeanArrayList.clear();
                    stateAdapter.notifyDataSetChanged();

                }
            }

            @Override
            public void afterTextChanged(Editable s) {

            }
        });*/
    }

//    private void setBillingAddressData() {
//        binding.bFirstName.setText(binding.sfirstName.getText());
//        binding.bLastName.setText(binding.sLastName.getText());
//        binding.bMobile.setText(binding.sMobile.getText());
//        binding.baddress.setText(binding.saddress.getText());
//        binding.bcity.setText(binding.scity.getText());
//        binding.bcountry.setText(binding.scountry.getText());
//        binding.bzipcode.setText(binding.szipcode.getText());
//        selectedStateB=selectedStateS;
//        selectedCountryB=selectedCountryS;
//        setCountrySpinner(countryList,
//                selectedCountryS, selectedStateS,
//                selectedCountryB, selectedStateB);
//    }


    private void setData() {
        if (getIntent() != null && getIntent().getBundleExtra("user_bundle") != null) {
            Bundle bundle = getIntent().getBundleExtra("user_bundle");
            if (bundle.getSerializable("user_data") != null && bundle.getSerializable("user_cities") != null) {
                usersBean = (MultipleProfileData.UsersBean) bundle.getSerializable("user_data");
                mCitiesBeanArrayList = (ArrayList<CitiesBean>) bundle.getSerializable("user_cities");
                if (usersBean != null) {
                    sState = usersBean.getS_state();
                    binding.tvRegister.setText(getString(R.string.update));
                    dialog.loading(mContext.getResources().getString(R.string.please_wait));
                    new RetrofitCustomCallbackSelectProfile(mContext, this, usersBean.getProfile_id());
                } else {
               /*     Helper.showErrorToast(mContext, "Some Error occurred try later.");
                    finish();*/
                }
            }
            if (mCitiesBeanArrayList != null && usersBean == null) {
                mCitiesBeanArrayList = (ArrayList<CitiesBean>) bundle.getSerializable("user_cities");
                binding.tvRegister.setText(getString(R.string.save1));
            }
//            dialog.loading(mContext.getResources().getString(R.string.please_wait));
//            new RetrofitCustomCallbackEditProfile(mContext, this);
        }

    }


    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.tvRegister:
                if (doValidation()) {
                    onClickUpdateProfile();
//                    if (binding.tvRegister.getText().toString().equalsIgnoreCase(getString(R.string.update))) {
//                        onClickUpdateProfile();
//                    } else {
//                        onClickSaveProfile();
//                    }
                }
                break;
        }
    }

//    private void onClickSaveProfile() {
//        CreateProfileRequestData createProfileRequestData = new CreateProfileRequestData();
//        createProfileRequestData.setLanguageCode(AppSharedPref.getLanguageCode(mContext));
//        CreateProfileRequest createProfileRequest = new CreateProfileRequest();
//        createProfileRequest.setUserId(AppSharedPref.getCustomerId(mContext));
//        createProfileRequest.setUserType(AppSharedPref.getCustomerType(mContext));
//        createProfileRequest.setProfileName(binding.profileName.getText().toString());
//        createProfileRequest.setsFirstName(binding.sfirstName.getText().toString());
//        createProfileRequest.setsLastName(binding.sLastName.getText().toString());
//        createProfileRequest.setsPhone(binding.sMobile.getText().toString());
//        createProfileRequest.setsAddress(binding.saddress.getText().toString());
//        createProfileRequest.setsAddress2(binding.saddress2.getText().toString());
//        createProfileRequest.setsCity(binding.scity.getText().toString());
//        createProfileRequest.setsState(selectedStateS);
//        createProfileRequest.setsCountry(selectedCountryS);
//        createProfileRequest.setsZipCode(binding.szipcode.getText().toString());
//        createProfileRequest.setEmail(usersBean.getEmail());
//        if (!binding.swBilling.isChecked()) {
//            createProfileRequest.setShipToAnother(1);
//            createProfileRequest.setbFirstName(binding.bFirstName.getText().toString());
//            createProfileRequest.setbLastName(binding.bLastName.getText().toString());
//            createProfileRequest.setbPhone(binding.bMobile.getText().toString());
//            createProfileRequest.setBAddress(binding.baddress.getText().toString());
//            createProfileRequest.setbCity(binding.bcity.getText().toString());
//            if (!TextUtils.isEmpty(selectedStateB))
//            createProfileRequest.setbState(selectedStateB);
//            if (!TextUtils.isEmpty(selectedCountryB))
//                createProfileRequest.setBCountry(selectedCountryB);
//            createProfileRequest.setMailingList(true);
//            createProfileRequest.setbZipCode(binding.bzipcode.getText().toString());
//        } else {
//            createProfileRequest.setShipToAnother(0);
//        }
//        createProfileRequestData.setUserData(createProfileRequest);
//        dialog.loading(mContext.getString(R.string.please_wait));
//        new RetrofitCustomCallbackAddNewProfile(mContext, this, createProfileRequestData);
//    }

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
        itemCart.setOnMenuItemClickListener(item -> {
            Intent menuIntent = new Intent(EditProfileActivity.this, Cart.class);
            menuIntent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
            Fragment f = getSupportFragmentManager().findFragmentByTag("myOreder");
            Fragment f1 = getSupportFragmentManager().findFragmentByTag("myWishlist");

            if ((f != null && f instanceof MyOrders) || (f1 != null && f1 instanceof MyWishlistFragment)) {
                startActivityForResult(menuIntent, 1);
            } else
                startActivity(menuIntent);
            return true;
        });
        return true;
    }


    private boolean doValidation() {
        if (binding.profileName.getText().length() < 1) {
            Helper.showErrorToast(mContext, "Enter valid shipping profile name.");
            return false;
        }/* else if (binding.sfirstName.getText().length() < 1) {
            Helper.showErrorToast(mContext, "Enter valid shipping firstname.");
            return false;
        } else if (binding.sLastName.getText().length() < 1) {
            Helper.showErrorToast(mContext, "Enter your shipping lastname.");
            return false;
        } else if (binding.sMobile.getText().length() < 1) {
            Helper.showErrorToast(mContext, "Enter your shipping mobile.");
            return false;
        }*/ else if (binding.etSAddress2.getText().length() < 1) {
            Helper.showErrorToast(mContext, "Enter your building number.");
            return false;
        } else if (binding.etSAddress.getText().length() < 1) {
            Helper.showErrorToast(mContext, "Enter your street no.");
            return false;
        } else if (binding.etSCity.getText().length() < 1) {
            Helper.showErrorToast(mContext, "Enter your zone no.");
            return false;
        } /*else if (!getAreaSelected()) {
            Helper.showErrorToast(mContext, "Enter select one area");
            return false;
        } else if (TextUtils.isEmpty(sState)) {
            Helper.showErrorToast(mContext, "Enter select one area");
            return false;
        }*/
        /*else if (binding.scountry.getText().length() < 1) {
            Helper.showErrorToast(mContext, "Enter your shipping country.");
            return false;
        }*/ /*else if (binding.scity.getText().length() < 1) {
            Helper.showErrorToast(mContext, "Enter your shipping city.");
            return false;
        } else if (binding.szipcode.getText().length() < 1) {
            Helper.showErrorToast(mContext, "Enter your shipping zip code.");
            return false;
        }*/
//        else if (!binding.swBilling.isChecked()) {
//            if (binding.bFirstName.getText().length() < 1) {
//                Helper.showErrorToast(mContext, "Enter valid billing firstname.");
//                return false;
//            } else if (binding.bLastName.getText().length() < 1) {
//                Helper.showErrorToast(mContext, "Enter your billing lastname.");
//                return false;
//            } else if (binding.bMobile.getText().length() < 1) {
//                Helper.showErrorToast(mContext, "Enter your billing mobile.");
//                return false;
//            } else if (binding.baddress.getText().length() < 1) {
//                Helper.showErrorToast(mContext, "Enter valid billing address.");
//                return false;
//            }/* else if (binding.bcountry.getText().length() < 1) {
//                Helper.showErrorToast(mContext, "Enter your billing country.");
//                return false;
//            } */ else if (binding.bcity.getText().length() < 1) {
//                Helper.showErrorToast(mContext, "Enter your billing city.");
//                return false;
//            } else if (binding.bzipcode.getText().length() < 1) {
//                Helper.showErrorToast(mContext, "Enter your billing zip code.");
//                return false;
//            }/* else
//            if (!binding.cbTerm.isChecked()) {
//                Helper.showErrorToast(mContext, "Please check our term and services.");
//                return false;
//            }
//            return true;
       /* } else if (!binding.cbTerm.isChecked()) {
            Helper.showErrorToast(mContext, "Please check our term and services.");
            return false;
        }*/
        return true;
    }

    private boolean getAreaSelected() {
        for (int i = 0; i < mStateBeanArrayList.size(); i++) {
            if (mStateBeanArrayList.get(i).isSelected()) {
                sState = mStateBeanArrayList.get(i).getCode();
                return true;
            }
        }
        sState = "";
        return false;
    }

    public void onClickUpdateProfile() {
        CreateProfileRequest request;
        Profiles profileData = new Profiles();
        profileData.setBillingShowError(true);
        dialog.loading(mContext.getResources().getString(R.string.please_wait));
        request = getProfileRequst();
        if (usersBean != null && usersBean.getProfile_id() != null)
            request.setProfileId(usersBean.getProfile_id());
        else
            request.setProfileId("");
//        request.setEmail(usersBean.getEmail());
//        request.setUserType(usersBean.getUser_type());
        if (profileData.isSelectGdprAgreement())
            request.setSelectGdprAgreement("Y");
        else
            request.setSelectGdprAgreement("N");
        RetrofitCalls.saveProfileData(mContext, this, request);
    }

    public CreateProfileRequest getProfileRequst() {
        CreateProfileRequest request = new CreateProfileRequest();
        request.setUserId(AppSharedPref.getCustomerId(mContext));
        request.setProfileName(binding.profileName.getText().toString());
        request.setsFirstName(binding.sfirstName.getText().toString());
        request.setsLastName(binding.sLastName.getText().toString());
        request.setsPhone(binding.sMobile.getText().toString());
        request.setsAddress(binding.etSAddress.getText().toString());
        request.setsAddress2(binding.etSAddress2.getText().toString());
        request.setsCity(binding.etSCity.getText().toString());
        request.setsState(sState);
    /*    if (!TextUtils.isEmpty(selectedCountryS))
            request.setsCountry(selectedCountryS);
        request.setsZipCode(binding.szipcode.getText().toString());*/
        request.setShipToAnother(1);
//        if (!binding.swBilling.isChecked()) {
//            request.setShipToAnother(1);
//            request.setbFirstName(binding.bFirstName.getText().toString());
//            request.setbLastName(binding.bLastName.getText().toString());
//            request.setbPhone(binding.bMobile.getText().toString());
//            request.setBAddress(binding.baddress.getText().toString());
//            request.setbCity(binding.bcity.getText().toString());
//            if (!TextUtils.isEmpty(selectedStateB))
//            request.setbState(selectedStateB);
//            if (!TextUtils.isEmpty(selectedCountryB))
//                request.setBCountry(selectedCountryB);
//            request.setMailingList(true);
//            request.setbZipCode(binding.bzipcode.getText().toString());
//        } else {
//            request.setShipToAnother(0);
//        }
        return request;
    }

    @Override
    public void onResponse(Call<Profiles> call, Response<Profiles> response) {
        dialog.dismiss();
        Profiles profile = response.body();
        if (profile != null) {
            if (profile.isError()) {
                dialog.errorType(null, profile.getMsg());
            } else {
                Helper.showSuccessToast(mContext, profile.getMsg());
                setResult(Activity.RESULT_OK);
                finish();
            }
        }
    }

    @Override
    public void onFailure(Call<Profiles> call, Throwable t) {
        dialog.dismiss();
        t.printStackTrace();
    }

    @Override
    public void onSuccessProfileNew(GetProfileCountryResponse response) {
        if (dialog != null) {
            dialog.dismiss();
            if (response.getCountry_list() != null && response.getCountry_list().size() > 0) {
                countryList.clear();
                countryList.addAll(response.getCountry_list());
                setCountrySpinner(countryList,
                        response.getS_country(), response.getS_state(),
                        response.getB_country(), response.getB_state());
            }
        }
    }

    private void setCountrySpinner(List<CountryListBean> countryList, String countryCodeS, String stateCodeS, String countryCodeB, String stateCodeB) {
        int selectedCountryPositionS = 0;
        int selectedCountryPositionB = 0;
        String[] countries = new String[countryList.size()];
        for (int i = 0; i < countries.length; i++) {
            countries[i] = countryList.get(i).getCountry_name();
            if (!TextUtils.isEmpty(countryCodeS) && countryCodeS.equalsIgnoreCase(countryList.get(i).getCountry_code())) {
                selectedCountryPositionS = i;
            }
            if (!TextUtils.isEmpty(countryCodeB) && countryCodeB.equalsIgnoreCase(countryList.get(i).getCountry_code())) {
                selectedCountryPositionB = i;
            }
        }
        ArrayAdapter<String> adapterS = new ArrayAdapter<String>(mContext, R.layout.spiner_row, countries);
        binding.spinnerSCountry.setAdapter(adapterS);
        binding.spinnerSCountry.setSelection(selectedCountryPositionS);
        binding.spinnerSCountry.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                selectedCountryS = countryList.get(position).getCountry_code();
                setSateSpinnerS(countryList.get(position).getState_list(), stateCodeS);
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
            }
        });
        ArrayAdapter<String> adapterB = new ArrayAdapter<String>(mContext, R.layout.spiner_row, countries);
        binding.spinnerBCountry.setAdapter(adapterB);
        binding.spinnerBCountry.setSelection(selectedCountryPositionB);
        binding.spinnerBCountry.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                selectedCountryB = countryList.get(position).getCountry_code();
                setSateSpinnerB(countryList.get(position).getState_list(), stateCodeS);
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
            }
        });
    }

    private void setSateSpinnerB(List<CountryListBean.StateListBean> state_list, String stateCode) {
        int selectedStatePositionB = 0;
        if (state_list != null && state_list.size() > 0) {
            String[] state = new String[state_list.size()];
            for (int i = 0; i < state.length; i++) {
                state[i] = state_list.get(i).getState_name();
                if (!TextUtils.isEmpty(stateCode) && stateCode.equalsIgnoreCase(state_list.get(i).getState_code())) {
                    selectedStatePositionB = i;
                }
            }
            binding.llBCity.setVisibility(View.VISIBLE);
            ArrayAdapter<String> adapterBState = new ArrayAdapter<String>(mContext, R.layout.spiner_row, state);
            binding.spinnerBCity.setAdapter(adapterBState);
            binding.spinnerBCity.setSelection(selectedStatePositionB);
            binding.spinnerBCity.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                @Override
                public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                    selectedStateB = state_list.get(position).getState_code();
                }

                @Override
                public void onNothingSelected(AdapterView<?> parent) {
                }
            });

        } else {
            selectedStateB = "";
            binding.llBCity.setVisibility(View.GONE);
        }
    }

    private void setSateSpinnerS(List<CountryListBean.StateListBean> state_list, String stateCodeS) {

        int selectedStatePositionS = 0;
        if (state_list != null && state_list.size() > 0) {
            String[] state = new String[state_list.size()];
            for (int i = 0; i < state.length; i++) {
                state[i] = state_list.get(i).getState_name();
                if (!TextUtils.isEmpty(stateCodeS) && stateCodeS.equalsIgnoreCase(state_list.get(i).getState_code())) {
                    selectedStatePositionS = i;
                }
            }
            binding.llSCity.setVisibility(View.VISIBLE);
            binding.sstateLayout.setVisibility(View.GONE);
            ArrayAdapter<String> adapterSState = new ArrayAdapter<String>(mContext, R.layout.spiner_row, state);
            binding.spinnerSCity.setAdapter(adapterSState);
            binding.spinnerSCity.setSelection(selectedStatePositionS);
            binding.spinnerSCity.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                @Override
                public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                    selectedStateS = state_list.get(position).getState_code();
                }

                @Override
                public void onNothingSelected(AdapterView<?> parent) {
                }
            });

        } else {
            selectedStateS = "";
            binding.sstateLayout.setVisibility(View.VISIBLE);
            binding.sstateInput.setText(stateCodeS);
            binding.llSCity.setVisibility(View.GONE);
        }
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
    }

    @Override
    public void onSuccessSelectProfile(SelectMultipleProfileResponse response) {
        if (dialog != null) {
            dialog.dismiss();
        }
        if (response.getCountry_list() != null && response.getCountry_list().size() > 0) {
            countryList.clear();
            countryList.addAll(response.getCountry_list());
            setCountrySpinner(countryList,
                    response.getS_country(), response.getS_state(),
                    response.getB_country(), response.getB_state());
        }
        binding.profileName.setText(response.getProfile_name());
//        binding.profileName.setEnabled(false);
        binding.sfirstName.setText(response.getS_firstname());
        binding.sLastName.setText(response.getS_lastname());
        binding.sMobile.setText(response.getS_phone());
        binding.etSAddress.setText(response.getS_address());
        binding.etSAddress2.setText(response.getS_address_2());
        binding.etSCity.setText(response.getS_city());
        binding.szipcode.setText(response.getS_zipcode());
        binding.sstateInput.setText(response.getS_state());
//        if (response.getShip_to_another() != 0) {
//            binding.swBilling.setChecked(false);
//        }else {
//            binding.swBilling.setChecked(true);
//        }
//        binding.bFirstName.setText(response.getB_firstname());
//        binding.bLastName.setText(response.getB_lastname());
//        binding.bMobile.setText(response.getB_phone());
//        binding.baddress.setText(response.getB_address());
//        binding.bcity.setText(response.getB_city());
//        binding.bzipcode.setText(response.getB_zipcode());
    }

    @Override
    public void onSuccessAddProfile(Profiles response) {
        Helper.showSuccessToast(mContext, getString(R.string.profile_added));
        setResult(RESULT_OK);
        finish();
    }

    @Override
    public void onItemClick(int position) {
        for (int i = 0; i < mStateBeanArrayList.size(); i++) {
            mStateBeanArrayList.get(i).setSelected(false);
        }
        mStateBeanArrayList.get(position).setSelected(true);
        stateAdapter.notifyDataSetChanged();
    }
}
