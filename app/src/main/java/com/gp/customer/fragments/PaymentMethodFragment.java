package com.gp.customer.fragments;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;

import androidx.databinding.DataBindingUtil;

import android.graphics.Color;
import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.recyclerview.widget.LinearLayoutManager;

import android.text.Html;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.webkit.WebView;

import com.gp.customer.R;
import com.gp.customer.SweetAlertDialogUtil;
import com.gp.customer.activity.Checkout;
import com.gp.customer.adapters.PaymentMethodAdapter;
import com.gp.customer.databinding.FragmentPaymentMethodBinding;
import com.gp.customer.handler.checkout.PaymentMethodHandler;
import com.gp.customer.helper.AppSharedPref;
import com.gp.customer.helper.Helper;
import com.gp.customer.model.checkout.PaymentMethod;
import com.gp.customer.model.checkout.PaymentMethodFragModel;
import com.gp.customer.model.checkout.SubmitOrderResponseData;
import com.gp.customer.model.dashboard.GDPR;
import com.gp.customer.model.requestmodel.SubmitOrderRequestData;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;


public class PaymentMethodFragment extends Fragment implements Callback<SubmitOrderResponseData> {
    // TODO: Rename parameter arguments, choose names that match
    // the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
    private static final String ARG_PARAM1 = "param1";

    // TODO: Rename and change types of parameters
    private PaymentMethodFragModel paymentMethodModel;
    private FragmentPaymentMethodBinding paymentMethodBinder;
    private Context mContext;
    private boolean applyWalletCash;
    private float useWalletBalance = 0.0f;
    private float currentWalletBalance = 0.0f;
    private SweetAlertDialogUtil dialog;


    public PaymentMethodFragment() {
        // Required empty public constructor
    }


    // TODO: Rename and change types and number of parameters
    public static PaymentMethodFragment newInstance(PaymentMethodFragModel model, Bundle bundle) {
        PaymentMethodFragment fragment = new PaymentMethodFragment();
        Bundle args = bundle;
        args.putParcelable(ARG_PARAM1, model);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            paymentMethodModel = (PaymentMethodFragModel) getArguments().getParcelable(ARG_PARAM1);
        }
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        paymentMethodBinder = DataBindingUtil.inflate(inflater, R.layout.fragment_payment_method, container, false);
        dialog = new SweetAlertDialogUtil(mContext);
        PaymentMethodHandler paymentMethodHandler = new PaymentMethodHandler(getActivity(), paymentMethodModel, paymentMethodBinder);
        paymentMethodBinder.setHandler(paymentMethodHandler);
        paymentMethodBinder.orderTotal.setText(paymentMethodModel.getOrderTotal() + paymentMethodModel.getCurrencyCode());
        setGDPRData(paymentMethodModel.getGdpr());
        if (paymentMethodModel != null && paymentMethodModel.getPaymentMethod() != null) {
            setAdapter();
        }

        paymentMethodBinder.continuePaymentMethod.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                callApi();
            }
        });
        paymentMethodBinder.checkout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                getActivity().onBackPressed();
            }
        });
        return paymentMethodBinder.getRoot();
    }

    @Override
    public void onResume() {
        super.onResume();
        ((Checkout) mContext).setToolBarTitle(((Checkout) mContext).actionBar, mContext.getString(R.string.paymet));
    }

    private void callApi() {
        boolean isSected = false;
        String code = "";
        PaymentMethod paymentMethod = null;
        for (int i = 0; i < paymentMethodModel.getPaymentMethod().size(); i++) {
            if (paymentMethodModel.getPaymentMethod().get(i).isSelected()) {
                isSected = true;
                code = paymentMethodModel.getPaymentMethod().get(i).getPaymentId();
                paymentMethod = paymentMethodModel.getPaymentMethod().get(i);
                break;
            }
        }
        if (isSected) {
            onClickSubmitOrder(code, paymentMethod);
        } else {
            Helper.showErrorToast(mContext, getResources().getString(R.string.select_payment_method));
        }
    }

    public void onClickSubmitOrder(String code, PaymentMethod paymentMethod) {
        if (paymentMethodBinder.checkbox.isChecked() && code != null && !code.equalsIgnoreCase("")) {
            SubmitOrderRequestData requestData = new SubmitOrderRequestData();
            requestData.setUserId(AppSharedPref.getCustomerId(mContext));
            requestData.setCompanyId(AppSharedPref.getCompanyId(mContext));
            requestData.setPaymentId(code);
            requestData.setProfileId(((Checkout) mContext).profileId);
            requestData.setGc(AppSharedPref.getGiftCode(mContext).toString().replaceAll(" ", ""));
            requestData.setShippingId(((Checkout) mContext).shippingMethodCode);
            requestData.setLanguageCode(AppSharedPref.getLanguageCode(mContext));
            requestData.setCurrencyCode(AppSharedPref.getCurrencyCode(mContext));
            requestData.setNotes(paymentMethodBinder.note.getText().toString());
           /* if (paymentMethod != null && paymentMethod.getPaymentData() != null) {
                if (!TextUtils.isEmpty(((Checkout) mContext).orderId)) {
                    requestData.setOrderId(((Checkout) mContext).orderId);
                }
                dialog.loading(mContext.getResources().getString(R.string.loading));
                RetrofitCalls.submitOrder(mContext, this, requestData);
            } else */
            {
                Bundle bundle = getArguments();
                bundle.putParcelable("payment_data", paymentMethod);
                FragmentTransaction fragmentTransaction = ((Checkout) mContext).getSupportFragmentManager().beginTransaction();
                fragmentTransaction.hide(((Checkout) mContext).getSupportFragmentManager().findFragmentByTag(ShipingMethodFrag.class.getSimpleName()));
                fragmentTransaction.replace(R.id.checkout_fragment, ConfirmYourOrderFragment.newInstance(requestData, bundle), ConfirmYourOrderFragment.class.getSimpleName());
                fragmentTransaction.addToBackStack(PaymentMethodFragment.class.getSimpleName() + "BackStack");
                fragmentTransaction.commit();
            }
        } else {
            AlertDialog.Builder alert = new AlertDialog.Builder(mContext);
            alert.setPositiveButton(mContext.getResources().getString(android.R.string.ok), (dialog, which) -> dialog.dismiss());
            if (!paymentMethodBinder.checkbox.isChecked()) {
                alert.setMessage(mContext.getResources().getString(R.string.specify_aggrement_error)).show();
            } else {
                alert.setMessage(mContext.getResources().getString(R.string.alert_billing_method)).show();
            }
        }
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

    private void setAdapter() {
        paymentMethodBinder.rvPaymentMrthod.setLayoutManager(new LinearLayoutManager(mContext));
        boolean isSelected = false;
        for (int i = 0; i < paymentMethodModel.getPaymentMethod().size(); i++) {
            if (paymentMethodModel.getPaymentMethod().get(i).isSelected()) {
                isSelected = true;
                break;
            }
        }
        if (!isSelected) {
            paymentMethodModel.getPaymentMethod().get(0).setSelected(true);
        }
        paymentMethodBinder.rvPaymentMrthod.setAdapter(new PaymentMethodAdapter(mContext, paymentMethodModel.getPaymentMethod()));
    }


    private void setGDPRData(final GDPR gdpr) {
        if (gdpr != null && gdpr.getShortAgreement() != null) {
            String test = gdpr.getShortAgreement().substring(gdpr.getShortAgreement().indexOf(">") + 1, gdpr.getShortAgreement().lastIndexOf("<"));
            SpannableString ss = new SpannableString(Html.fromHtml(gdpr.getShortAgreement()));
            ClickableSpan clickableSpan = new ClickableSpan() {
                @Override
                public void onClick(View textView) {
                    showDialog(gdpr.getFullAgreement());
                }

                @Override
                public void updateDrawState(TextPaint ds) {
                    super.updateDrawState(ds);
                    ds.setUnderlineText(true);
                }
            };
            Log.d("TAG", "setGDPRData: " + test + "-->");
            ss.setSpan(clickableSpan, ss.toString().indexOf(test), ss.length(), Spanned.SPAN_INCLUSIVE_INCLUSIVE);

            paymentMethodBinder.checkbox.setText(ss);
            paymentMethodBinder.checkbox.setMovementMethod(LinkMovementMethod.getInstance());
            paymentMethodBinder.checkbox.setHighlightColor(Color.TRANSPARENT);
        } else {
            paymentMethodBinder.checkbox.setChecked(true);
            paymentMethodBinder.registerGDPRLayout.setVisibility(View.GONE);
        }
    }

    private void showDialog(String fullAgreement) {
        Dialog dialog = new Dialog(getContext());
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
    public void onResponse(Call<SubmitOrderResponseData> call, Response<SubmitOrderResponseData> response) {
        if (dialog != null)
            dialog.dismiss();
        if (response.body() != null) {
            if ((!response.body().isRedirect_payment() || response.body().getRedirect_url() == null) && response.body().getError() || (response.body().getOrderId() == null && response.body().getPaymentIntentSecret() == null)) {
                dialog.errorType(null, response.body().getMessage());
            } else {
                String orderId = response.body().getOrderId();
                ((Checkout) mContext).orderId = orderId;
                String paymentSecretKey = response.body().getPaymentIntentSecret();
                Bundle bundle = getArguments();
                bundle.putString("payment_secret", paymentSecretKey);
                bundle.putString("order_id", orderId);
                FragmentTransaction fragmentTransaction = ((Checkout) mContext).getSupportFragmentManager().beginTransaction();
                fragmentTransaction.hide(((Checkout) mContext).getSupportFragmentManager().findFragmentByTag(ShipingMethodFrag.class.getSimpleName()));
                fragmentTransaction.replace(R.id.checkout_fragment, ConfirmYourOrderFragment.newInstance(null, bundle), ConfirmYourOrderFragment.class.getSimpleName());
                fragmentTransaction.addToBackStack(PaymentMethodFragment.class.getSimpleName() + "BackStack");
                fragmentTransaction.commit();
            }
        }


    }

    @Override
    public void onFailure(Call<SubmitOrderResponseData> call, Throwable t) {
        if (dialog != null) {
            dialog.dismiss();
        }
        dialog.errorType(null, t.getMessage());
    }
}
