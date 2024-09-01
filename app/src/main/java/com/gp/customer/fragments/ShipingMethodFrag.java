package com.gp.customer.fragments;

import android.content.Context;

import androidx.databinding.DataBindingUtil;

import android.net.Uri;
import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.recyclerview.widget.LinearLayoutManager;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.gp.customer.R;
import com.gp.customer.SweetAlertDialogUtil;
import com.gp.customer.activity.Checkout;
import com.gp.customer.adapters.ShippingMethodListAdapter;
import com.gp.customer.connection.RetrofitCalls;
import com.gp.customer.databinding.FragmentShipingMethodBinding;
import com.gp.customer.handler.checkout.ShippingMethodHandler;
import com.gp.customer.helper.AppSharedPref;
import com.gp.customer.helper.Helper;
import com.gp.customer.model.cart.CartModel;
import com.gp.customer.model.checkout.PaymentMethodFragModel;
import com.gp.customer.model.checkout.ShippingMethodInfoModel;
import com.gp.customer.model.checkout.SubmitOrderResponseData;
import com.gp.customer.model.requestmodel.BillingShippingRequestModel;

import java.util.ArrayList;
import java.util.HashMap;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;


public class ShipingMethodFrag extends Fragment implements Callback<PaymentMethodFragModel> {
    // TODO: Rename parameter arguments, choose names that match
    private static final String ARG_PARAM1 = "param1";
    private static final String ARG_PARAM2 = "param2";
    private ShippingMethodInfoModel modelData;
    private BillingShippingRequestModel requestModel;
    private FragmentShipingMethodBinding fragmentBinding;
    private Context mContext;
    private SweetAlertDialogUtil dialog;

    public ShipingMethodFrag() {
        // Required empty public constructor
    }

    public static ShipingMethodFrag newInstance(ShippingMethodInfoModel data, BillingShippingRequestModel requestModel, Bundle bundle) {
        ShipingMethodFrag fragment = new ShipingMethodFrag();
        Bundle args = bundle;
        args.putParcelable(ARG_PARAM1, data);
        args.putSerializable(ARG_PARAM2, requestModel);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            modelData = (ShippingMethodInfoModel) getArguments().getParcelable(ARG_PARAM1);
            requestModel = (BillingShippingRequestModel) getArguments().getSerializable(ARG_PARAM2);
        }
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        fragmentBinding = (FragmentShipingMethodBinding) DataBindingUtil.inflate(LayoutInflater.from(getContext()), R.layout.fragment_shiping_method, container, false);

        ShippingMethodHandler handler = new ShippingMethodHandler(getActivity());

        handler.setShippingOptionLayout(fragmentBinding.shippingMethod, modelData);
        fragmentBinding.setHandler(handler);
        dialog = new SweetAlertDialogUtil(mContext);
        if (modelData != null && modelData.getAllShippings() != null && modelData.getAllShippings().getShippingInfo() != null)
            setAdapter();

        fragmentBinding.continueShippingMethod.setOnClickListener(v -> callApi());

        fragmentBinding.checkout.setOnClickListener(v -> getActivity().onBackPressed());
        return fragmentBinding.getRoot();
    }

    private void callApi() {
        boolean notCall = false;
        if (modelData != null && modelData.getAllShippings() != null && modelData.getAllShippings().getShippingInfo() != null) {
            String[] shippingMethodCode = new String[modelData.getAllShippings().getShippingInfo().size()];
            for (int i = 0; i < modelData.getAllShippings().getShippingInfo().size(); i++) {
                if (modelData.getAllShippings().getShippingInfo().get(i).getShippingMethods() != null) {
                    String companyMethodCode = "";
                    for (int j = 0; j < modelData.getAllShippings().getShippingInfo().get(i).getShippingMethods().size(); j++) {
                        if (modelData.getAllShippings().getShippingInfo().get(i).getShippingMethods().get(j).isSelected()) {
                            companyMethodCode = modelData.getAllShippings().getShippingInfo().get(i).getShippingMethods().get(j).getShippingId();
                            break;
                        }
                    }
                    if (companyMethodCode.length() < 1) {
                        Helper.showErrorToast(mContext, getResources().getString(R.string.select_shipping_options));
//                          Helper.showErrorToast(mContext, "Select shipping mode for " + modelData.getAllShippings().getShippingInfo().get(i).getCompany());                        break;
                    } else {
                        shippingMethodCode[i] = companyMethodCode;
                    }
                }
            }
            ((Checkout) mContext).shippingMethodCode = new ArrayList<>();
            for (int i = 0; i < shippingMethodCode.length; i++) {
                if (TextUtils.isEmpty(shippingMethodCode[i])) {
                    notCall = false;
                    break;
                } else {
                    ((Checkout) mContext).shippingMethodCode.add(shippingMethodCode[i]);
                    notCall = true;
                }
            }
            if (notCall) {
                dialog.loading(mContext.getResources().getString(R.string.please_wait));
                RetrofitCalls.getPaymentMethodData(mContext, shippingMethodCode, ((Checkout) mContext).guestData.getShipToAnother() + ""
                        , AppSharedPref.getGiftCode(mContext).toString().replaceAll(" ", ""), this, new HashMap<String, String>());
            }
        }
        if (!notCall) {
            Helper.showErrorToast(mContext, "Something went wrong!!!");
        }
    }

    private void setAdapter() {

        fragmentBinding.rvShippingMethod.setLayoutManager(new LinearLayoutManager(mContext));
        if (modelData.getAllShippings().getShippingInfo().size() > 0) {
            if (modelData.getAllShippings().getShippingInfo().get(0).getShippingMethods().size() > 0) {
          /*      modelData.getAllShippings().getShippingInfo().get(0).getShippingMethods().get(0).setSelected(true);
            }*/
                boolean isSelected = false;
                for (int i = 0; i < modelData.getAllShippings().getShippingInfo().get(0).getShippingMethods().size(); i++) {
                    if (modelData.getAllShippings().getShippingInfo().get(0).getShippingMethods().get(i).isSelected()) {
                        isSelected = true;
                        break;
                    }
                }
                if (!isSelected) {
                    modelData.getAllShippings().getShippingInfo().get(0).getShippingMethods().get(0).setSelected(true);
                }
            }
        }
        fragmentBinding.rvShippingMethod.setAdapter(new ShippingMethodListAdapter(mContext, modelData.getAllShippings().getShippingInfo()));

    }

    public void onButtonPressed(Uri uri) {
    }

    @Override
    public void onAttach(Context context) {
        super.onAttach(context);
        mContext = context;
    }

    @Override
    public void onDetach() {
        super.onDetach();

    }

    @Override
    public void onResume() {
        super.onResume();
        ((Checkout) mContext).setToolBarTitle(((Checkout) mContext).actionBar, mContext.getString(R.string.shipping));
    }

    @Override
    public void onResponse(Call<PaymentMethodFragModel> call, Response<PaymentMethodFragModel> response) {
        PaymentMethodFragModel paymentData = response.body();
        dialog.dismiss();
        if (paymentData.getError()) {
            dialog.errorType(null, paymentData.getMessage());
        } else {
            if (response.body().getCart() != null) {
                CartModel mCartData;
                mCartData = (CartModel) getArguments().getSerializable("cart_data");
                mCartData.setCart(response.body().getCart());
                getArguments().putSerializable("cart_data", mCartData);
            }
            FragmentTransaction fragmentTransaction = ((Checkout) mContext).getSupportFragmentManager().beginTransaction();
            fragmentTransaction.hide(((Checkout) mContext).getSupportFragmentManager().findFragmentByTag(ShipingMethodFrag.class.getSimpleName()));
            fragmentTransaction.replace(R.id.checkout_fragment, ConfirmYourOrderFragment.newInstance(paymentData, getArguments()), ConfirmYourOrderFragment.class.getSimpleName());
            fragmentTransaction.addToBackStack(ConfirmYourOrderFragment.class.getSimpleName() + "BackStack");
            fragmentTransaction.commit();
        }
    }

    @Override
    public void onFailure(Call<PaymentMethodFragModel> call, Throwable t) {
        dialog.dismiss();
        Helper.showErrorToast(mContext, "Something went wrong!!!");

    }
}
