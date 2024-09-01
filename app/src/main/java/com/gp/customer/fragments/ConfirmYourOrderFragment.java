package com.gp.customer.fragments;


import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;

import androidx.annotation.RequiresApi;
import androidx.databinding.DataBindingUtil;

import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;

import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.recyclerview.widget.LinearLayoutManager;

import android.text.Editable;
import android.text.Html;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.TextWatcher;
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
import com.gp.customer.activity.Cart;
import com.gp.customer.activity.Checkout;
import com.gp.customer.activity.Gateway3DSecureActivity;
import com.gp.customer.activity.OrderCompleteActivity;
import com.gp.customer.activity.WebViewActivity;
import com.gp.customer.adapters.ConfirmProductListAdapter;
import com.gp.customer.adapters.PaymentMethodAdapter;
import com.gp.customer.connection.RetrofitCalls;
import com.gp.customer.databinding.FragmentConfirmYourOrderBinding;
import com.gp.customer.databinding.FragmentPaymentMethodBinding;
import com.gp.customer.helper.AppSharedPref;
import com.gp.customer.helper.Helper;
import com.gp.customer.model.GatewayMap;
import com.gp.customer.model.MultipleProfileData;
import com.gp.customer.model.cart.CartModel;
import com.gp.customer.model.checkout.CreditCardFieldsBean;
import com.gp.customer.model.checkout.PaymentMethod;
import com.gp.customer.model.checkout.PaymentMethodFragModel;
import com.gp.customer.model.checkout.SubmitOrderResponseData;
import com.gp.customer.model.dashboard.GDPR;
import com.gp.customer.model.requestmodel.SubmitOrderRequestData;
import com.gp.customer.paymentgayeway.ApiController;
//import com.mastercard.gateway.android.sdk.Gateway;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.Set;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

import static android.app.Activity.RESULT_OK;

/**
 * A simple {@link Fragment} subclass.
 */
public class ConfirmYourOrderFragment extends Fragment implements Callback<SubmitOrderResponseData> {

    static final int REQUEST_CARD_INFO = 100;
    // static for demo
    static final String AMOUNT = "1.00";
    static final String CURRENCY = "USD";
    private static final int REQUEST_3D_SECURE = 2002;
    private static final String ARG_PARAM1 = "param_1";
    //    Gateway gateway;
    String sessionId, apiVersion, threeDSecureId, orderId, transactionId;
    boolean isGooglePay = false;
    ApiController apiController = ApiController.getInstance();
    private FragmentConfirmYourOrderBinding binding;
    private PaymentMethodFragModel paymentMethodModel;
    private SubmitOrderRequestData mSubmitOrderRequestData;
    private MultipleProfileData.UsersBean mUsersBean;
    private CartModel mCartData;
    private Context mContext;
    private SweetAlertDialogUtil dialog;
    private String orderID;
    private String paymentSecret;
    private String message;

    public ConfirmYourOrderFragment() {
        // Required empty public constructor
    }


    public static ConfirmYourOrderFragment newInstance(PaymentMethodFragModel paymentMethodFragModel, Bundle bundle) {
        ConfirmYourOrderFragment fragment = new ConfirmYourOrderFragment();
        Bundle args = bundle;
        args.putParcelable(ARG_PARAM1, paymentMethodFragModel);
        fragment.setArguments(args);
        return fragment;
    }

    public static void start3DSecureActivity(Activity activity, String html, String title) {
        Intent intent = new Intent(activity, Gateway3DSecureActivity.class);
        start3DSecureActivity(activity, html, title, intent);
    }

    // separated for testability
    static void start3DSecureActivity(Activity activity, String html, String title, Intent intent) {
        intent.putExtra(Gateway3DSecureActivity.EXTRA_HTML, html); // required

        if (title != null) {
            intent.putExtra(Gateway3DSecureActivity.EXTRA_TITLE, title);
        }

        activity.startActivityForResult(intent, REQUEST_3D_SECURE);
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            mSubmitOrderRequestData = (SubmitOrderRequestData) getArguments().getSerializable(ARG_PARAM1);
            mUsersBean = (MultipleProfileData.UsersBean) getArguments().getSerializable("user_data");
            mCartData = (CartModel) getArguments().getSerializable("cart_data");
            orderID = getArguments().getString("order_id");
            paymentSecret = getArguments().getString("payment_secret");
            paymentMethodModel = (PaymentMethodFragModel) getArguments().getParcelable(ARG_PARAM1);
        }
    }

    @Override
    public void onAttach(Context context) {
        super.onAttach(context);
        mContext = context;
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        binding = DataBindingUtil.inflate(inflater, R.layout.fragment_confirm_your_order, container, false);
        dialog = new SweetAlertDialogUtil(mContext);

        setCartAdapter();
        setTaxData();
        setShippingInfo();

        binding.confirmButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                SubmitOrderRequestData requestData = new SubmitOrderRequestData();
                requestData.setUserId(AppSharedPref.getCustomerId(mContext));
                requestData.setCompanyId(AppSharedPref.getCompanyId(mContext));
                requestData.setPaymentId(getSelectedPaymentMethod().getPaymentId());
                requestData.setProfileId(((Checkout) mContext).profileId);
                requestData.setGc(AppSharedPref.getGiftCode(mContext).toString().replaceAll(" ", ""));
                requestData.setShippingId(((Checkout) mContext).shippingMethodCode);
                requestData.setLanguageCode(AppSharedPref.getLanguageCode(mContext));
                requestData.setCurrencyCode(AppSharedPref.getCurrencyCode(mContext));
                mSubmitOrderRequestData = requestData;
                if (mSubmitOrderRequestData != null && TextUtils.isEmpty(paymentSecret)) {
                    dialog.loading(mContext.getResources().getString(R.string.loading));
                    mSubmitOrderRequestData.setProfileId(((Checkout) mContext).profileId);
                    RetrofitCalls.submitOrder(mContext, ConfirmYourOrderFragment.this, mSubmitOrderRequestData);
                }
            }
        });

        setGDPRData(paymentMethodModel.getGdpr());
        if (paymentMethodModel != null && paymentMethodModel.getPaymentMethod() != null) {
            setAdapter();
        }
        return binding.getRoot();
    }

    private PaymentMethodAdapter paymentMethodAdapter;

    private void setAdapter() {
        binding.rvPaymentMrthod.setLayoutManager(new LinearLayoutManager(mContext));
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

        final List<PaymentMethod> paymentMethods = paymentMethodModel.getPaymentMethod();

        List<PaymentMethod> filteredMethods = new ArrayList<>();
        for (PaymentMethod method : paymentMethods) {
            if (!"ec_apple_pay.php".equals(method.getPaymentProcessor())) {
                filteredMethods.add(method);
            }
        }

        paymentMethodAdapter = new PaymentMethodAdapter(mContext, filteredMethods);
        binding.rvPaymentMrthod.setAdapter(paymentMethodAdapter);
    }

    private PaymentMethod getSelectedPaymentMethod() {
        return paymentMethodAdapter.getSelectedPaymentMethod();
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

            binding.checkbox.setText(ss);
            binding.checkbox.setMovementMethod(LinkMovementMethod.getInstance());
            binding.checkbox.setHighlightColor(Color.TRANSPARENT);
        } else {
            binding.checkbox.setChecked(true);
            binding.registerGDPRLayout.setVisibility(View.GONE);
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
    public void onResume() {
        super.onResume();
        ((Checkout) mContext).setToolBarTitle(((Checkout) mContext).actionBar, mContext.getString(R.string.place_order));
    }


    private void setShippingInfo() {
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


        Calendar calendar = Calendar.getInstance();
//        calendar.
//        binding.tvDate.setText(mUsersBean.getS_address()+", "+mUsersBean.getS_state_descr()+", "+mUsersBean.getS_country_descr()+", "+mUsersBean.getS_zipcode());
    }

    private void setTaxData() {
        binding.tvSubtotalHeader.setText(mContext.getString(R.string.product_s) + mCartData.getProductTotal());
        binding.tvSubtotal.setText(mCartData.getCart().getFormatDisplaySubtotal());
        binding.tvTax.setText(mCartData.getCart().getFormatTax());
        binding.tvDiscount.setText(mCartData.getCart().getFormatDiscount());
        if (!TextUtils.isEmpty(mCartData.getCart().getGift_cert_discount())) {
            binding.llGiftCode.setVisibility(View.VISIBLE);
            binding.tvGiftDiscount.setText(mCartData.getCart().getGift_cert_discount());

        } else {
            binding.llGiftCode.setVisibility(View.GONE);
        }
        binding.tvShipping.setText(mCartData.getCart().getFormatDisplayShippingCost());
        binding.tvGrandTotal.setText(mCartData.getCart().getFormatTotal());
    }

    private void setCartAdapter() {
        binding.rvProduct.setLayoutManager(new LinearLayoutManager(mContext));
        binding.rvProduct.setAdapter(new ConfirmProductListAdapter(mContext, mCartData.getCart().getProducts()));
    }

    @Override
    public void onResponse(Call<SubmitOrderResponseData> call, Response<SubmitOrderResponseData> response) {
        final SubmitOrderResponseData responseData = response.body();
        if (dialog != null)
            dialog.dismiss();
        if (responseData != null) {
            if (responseData.isRedirect_payment()) {
                orderID = responseData.getOrderId();
                Intent intent = new Intent(mContext, WebViewActivity.class);

                if(responseData.getRedirect_url() != null && !TextUtils.isEmpty(responseData.getRedirect_url())) {
                    intent.putExtra("redirect_url", responseData.getRedirect_url()); // for debit card qpay
                } else if(responseData.getWebview_content() != null && !TextUtils.isEmpty(responseData.getWebview_content())) {
                    intent.putExtra("webview_content", responseData.getWebview_content()); // for credit card transactions
                    intent.putExtra("isCreditCard", true);
                    intent.putExtra("fail_url", responseData.getFail_url());
                } else {
                    dialog.errorType("No redirection url received", response.body().getMessage()); // in case no url is received
                }
                intent.putExtra("success_url", responseData.getSuccess_url());
                intent.putExtra("order_id", orderID);
                startActivityForResult(intent, 2001);

//                AppSharedPref.setCartCount(this, "0");
                message = responseData.getMessage();
            } else if (responseData.getError() || responseData.getOrderId() == null) {
                dialog.errorType(null, responseData.getMessage());
            } else if (responseData.getHtml() != null) {
                start3DSecureActivity(getActivity(), responseData.getHtml(), mContext.getString(R.string.three_d_secure_auth));
            } else {
                String orderId = responseData.getOrderId();
                if (AppSharedPref.getGuestOrderID(mContext).isEmpty())
                    AppSharedPref.setGuestOrderID(mContext, responseData.getOrderId());
                else
                    AppSharedPref.setGuestOrderID(mContext, AppSharedPref.getGuestOrderID(mContext) + "," + responseData.getOrderId());

                AppSharedPref.setCartCount(mContext, "0");

                AppSharedPref.setAfterCoupanCodeTotal(mContext, "");
                Set<String> coupanCode = AppSharedPref.getGiftCode(mContext);
                coupanCode.clear();
                AppSharedPref.setGiftCode(mContext, coupanCode);
                Intent intent = new Intent(mContext, OrderCompleteActivity.class);
                Bundle bundle = new Bundle();
                bundle.putSerializable("user_data", mUsersBean);
                intent.putExtra("order_id", orderId);
                intent.putExtra("address", bundle);
                intent.putExtra("total_amount", mCartData.getCart().getFormatTotal());
                intent.putExtra("message", response.body().getMessage());
                intent.setFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP);
                startActivity(intent);
                ((Checkout) mContext).setResult(RESULT_OK);
                ((Checkout) mContext).finish();
                Cart.cartObject.finish();

            }
        } else {
            Helper.showErrorToast(mContext, "Server Error");
            if (dialog != null)
                dialog.dismiss();
        }
    }

    @Override
    public void onFailure(Call<SubmitOrderResponseData> call, Throwable t) {
        Helper.showErrorToast(mContext, "Server Error");
        t.printStackTrace();
        if (dialog != null)
            dialog.dismiss();
    }

    @Override
    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        // Handle the result of stripe.confirmPayment
        //
        if (requestCode == 2001) {
            if (resultCode == Activity.RESULT_OK) {
                if (AppSharedPref.getGuestOrderID(mContext).isEmpty())
                    AppSharedPref.setGuestOrderID(mContext, orderID);
                else
                    AppSharedPref.setGuestOrderID(mContext, AppSharedPref.getGuestOrderID(mContext) + "," + orderID);

                AppSharedPref.setCartCount(mContext, "0");

                AppSharedPref.setAfterCoupanCodeTotal(mContext, "");
                Set<String> coupanCode = AppSharedPref.getGiftCode(mContext);
                coupanCode.clear();
                AppSharedPref.setGiftCode(mContext, coupanCode);
                Intent intent = new Intent(mContext, OrderCompleteActivity.class);
                Bundle bundle = new Bundle();
                bundle.putSerializable("user_data", mUsersBean);
                intent.putExtra("order_id", orderID);
                intent.putExtra("address", bundle);
                intent.putExtra("total_amount", mCartData.getCart().getFormatTotal());
                intent.putExtra("message", message);
                intent.setFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP);
                startActivity(intent);
                ((Checkout) mContext).setResult(RESULT_OK);
                ((Checkout) mContext).finish();
                Cart.cartObject.finish();
            } else {
                dialog.dismiss();
                if(data!= null && data.getStringExtra("MESSAGE") != null) {
                    dialog.errorType(mContext.getString(R.string.app_name), data.getStringExtra("MESSAGE"));
                } else {
                    dialog.errorType(mContext.getString(R.string.app_name), mContext.getString(R.string.payment_failed));
                }
            }
        } else if (requestCode == REQUEST_3D_SECURE) {
            if (resultCode == Activity.RESULT_OK) {
                String acsResultJson = data.getStringExtra(Gateway3DSecureActivity.EXTRA_ACS_RESULT);
                GatewayMap acsResult = new GatewayMap(acsResultJson);

                int apiVersionInt = Integer.valueOf(apiVersion);

                if (apiVersionInt <= 46) {
                    if ("AUTHENTICATION_FAILED".equalsIgnoreCase((String) acsResult.get("3DSecure.summaryStatus"))) {
                        dialog.dismiss();
                        dialog.errorType(mContext.getString(R.string.place_order), mContext.getString(R.string.pay_error_3ds_authentication_failed));
                        return;
                    }
                } else { // version >= 47
                    if ("DO_NOT_PROCEED".equalsIgnoreCase((String) acsResult.get("response.gatewayRecommendation"))) {
                        dialog.dismiss();
                        dialog.errorType(mContext.getString(R.string.place_order), mContext.getString(R.string.pay_error_3ds_authentication_failed));
                        return;
                    }
                }


//                ProcessPaymentActivity.this.threeDSecureId = threeDSecureId;

//                processPayment();
            } else {
                dialog.dismiss();
                dialog.errorType(mContext.getString(R.string.place_order), mContext.getString(R.string.pay_error_3ds_authentication_failed));
            }

        }

//        stripe.onPaymentResult(requestCode, data, new PaymentResultCallback(((Checkout) mContext)));

    }
}
