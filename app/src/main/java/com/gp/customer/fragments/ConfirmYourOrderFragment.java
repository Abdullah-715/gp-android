package com.gp.customer.fragments;


import android.app.Activity;
import android.content.Context;
import android.content.Intent;

import androidx.databinding.DataBindingUtil;

import android.os.Bundle;

import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;


import com.gp.customer.R;
import com.gp.customer.SweetAlertDialogUtil;
import com.gp.customer.activity.Cart;
import com.gp.customer.activity.Checkout;
import com.gp.customer.activity.Gateway3DSecureActivity;
import com.gp.customer.activity.OrderCompleteActivity;
import com.gp.customer.activity.WebViewActivity;
import com.gp.customer.adapters.ConfirmProductListAdapter;
import com.gp.customer.connection.RetrofitCalls;
import com.gp.customer.databinding.FragmentConfirmYourOrderBinding;
import com.gp.customer.helper.AppSharedPref;
import com.gp.customer.helper.Helper;
import com.gp.customer.model.GatewayMap;
import com.gp.customer.model.MultipleProfileData;
import com.gp.customer.model.cart.CartModel;
import com.gp.customer.model.checkout.CreditCardFieldsBean;
import com.gp.customer.model.checkout.PaymentMethod;
import com.gp.customer.model.checkout.SubmitOrderResponseData;
import com.gp.customer.model.requestmodel.SubmitOrderRequestData;
import com.gp.customer.paymentgayeway.ApiController;
//import com.mastercard.gateway.android.sdk.Gateway;

import java.util.Calendar;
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
    private PaymentMethod mPaymentMethod;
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


    public static ConfirmYourOrderFragment newInstance(SubmitOrderRequestData model, Bundle bundle) {
        ConfirmYourOrderFragment fragment = new ConfirmYourOrderFragment();
        Bundle args = bundle;
        args.putSerializable(ARG_PARAM1, model);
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
            mPaymentMethod = (PaymentMethod) getArguments().getParcelable("payment_data");
            mSubmitOrderRequestData = (SubmitOrderRequestData) getArguments().getSerializable(ARG_PARAM1);
            mUsersBean = (MultipleProfileData.UsersBean) getArguments().getSerializable("user_data");
            mCartData = (CartModel) getArguments().getSerializable("cart_data");
            orderID = getArguments().getString("order_id");
            paymentSecret = getArguments().getString("payment_secret");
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
        setPaymentInfo();

        binding.confirmButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (!mPaymentMethod.getInline_credit_card()) {
                    if (mSubmitOrderRequestData != null && TextUtils.isEmpty(paymentSecret)) {
                        mSubmitOrderRequestData.setNotes(binding.messgae.getText().toString().trim());
                        dialog.loading(mContext.getResources().getString(R.string.loading));
                        mSubmitOrderRequestData.setProfileId(((Checkout) mContext).profileId);
                        RetrofitCalls.submitOrder(mContext, ConfirmYourOrderFragment.this, mSubmitOrderRequestData);
                    }
                } else if (doValidation()) {
                    /* if (mSubmitOrderRequestData != null && TextUtils.isEmpty(paymentSecret)) {*/
                    mSubmitOrderRequestData.setNotes(binding.messgae.getText().toString().trim());
                    dialog.loading(mContext.getResources().getString(R.string.loading));
                    mSubmitOrderRequestData.setProfileId(((Checkout) mContext).profileId);
                    mSubmitOrderRequestData.setCardNumber(binding.etCreditCardNumber.getText().toString());
                    mSubmitOrderRequestData.setMonth(binding.etCreditCardMonth.getText().toString());
                    mSubmitOrderRequestData.setYear(binding.etCreditCardYear.getText().toString());
                    mSubmitOrderRequestData.setCvv(binding.etCreditCardCvv.getText().toString());
                    mSubmitOrderRequestData.setName(binding.etCreditCardName.getText().toString());
                    RetrofitCalls.submitOrder(mContext, ConfirmYourOrderFragment.this, mSubmitOrderRequestData);
                    /*   } else {

                     *//*PaymentMethodCreateParams params = binding.cardInputWidget.getPaymentMethodCreateParams();
                    if (params != null) {
                        dialog.loading(mContext.getResources().getString(R.string.loading));
                        ConfirmPaymentIntentParams confirmParams = ConfirmPaymentIntentParams
                                .createWithPaymentMethodCreateParams(params, paymentSecret);
                        stripe = new Stripe(
                                mContext,
                                PaymentConfiguration.getInstance(mContext).getPublishableKey()
                        );
                        stripe.confirmPayment(ConfirmYourOrderFragment.this, confirmParams);
                    }*//*
                    }*/
                }
            }
        });
        return binding.getRoot();
    }

    private boolean doValidation() {
        if (binding.etCreditCardNumber.getText().length() < 1) {
            Helper.showErrorToast(mContext, getResources().getString(R.string.enter_card_number));
            return false;
        } else if (binding.etCreditCardNumber.getText().length() < 19) {
            Helper.showErrorToast(mContext, getResources().getString(R.string.enter_card_full_number));
            return false;
        } else if (binding.etCreditCardMonth.getText().length() < 1) {
            Helper.showErrorToast(mContext, getResources().getString(R.string.enter_month));
            return false;
        } else if (binding.etCreditCardYear.getText().length() < 1) {
            Helper.showErrorToast(mContext, getResources().getString(R.string.enter_year));
            return false;
        } else if (binding.etCreditCardYear.getText().length() < 2) {
            Helper.showErrorToast(mContext, getResources().getString(R.string.enter_complete_year));
            return false;
        } else if (binding.etCreditCardCvv.getText().length() < 1) {
            Helper.showErrorToast(mContext, getResources().getString(R.string.enter_cvv_number));
            return false;
        } else if (binding.etCreditCardCvv.getText().length() < 3) {
            Helper.showErrorToast(mContext, getResources().getString(R.string.enter_cvv_number_three_digits));
            return false;
        } else if (binding.etCreditCardName.getText().length() < 1) {
            Helper.showErrorToast(mContext, getResources().getString(R.string.enter_card_name));
            return false;
        }
        return true;
    }

    @Override
    public void onResume() {
        super.onResume();
        ((Checkout) mContext).setToolBarTitle(((Checkout) mContext).actionBar, mContext.getString(R.string.place_order));
    }

    private void setPaymentInfo() {
        if (mPaymentMethod != null) {
            if (!mPaymentMethod.getInline_credit_card()) {
                binding.llPaymentInfo.setVisibility(View.VISIBLE);
                binding.llPaymentInfoCard.setVisibility(View.GONE);
                binding.tvPaymentMethod.setText(mPaymentMethod.getPayment() + "\n" + mPaymentMethod.getDescription());
            } else {
                binding.llPaymentInfo.setVisibility(View.GONE);
                binding.llPaymentInfoCard.setVisibility(View.VISIBLE);
                setCardNumberListner(mPaymentMethod.getCredit_card_fields());
            }

        } else {
            binding.llPaymentInfo.setVisibility(View.GONE);
//            binding.cardInputWidget.setShouldShowPostalCode(false);
//            binding.cardInputWidget.setVisibility(View.VISIBLE);
        }
    }

    private void setCardNumberListner(CreditCardFieldsBean credit_card_fields) {
        if (credit_card_fields != null) {
            binding.etCreditCardNumberLabel.setText(credit_card_fields.getCard_number_label());
            binding.etCreditCardNumber.setHint(credit_card_fields.getCard_number_placeholder());
            binding.etCreditCardExpiryLabel.setText(credit_card_fields.getCard_expiry_label());
            binding.etCreditCardMonth.setHint(credit_card_fields.getCard_month_placeholder());
            binding.etCreditCardYear.setHint(credit_card_fields.getCard_year_placeholder());
            binding.etCreditCardName.setHint(credit_card_fields.getCard_name_placeholder());
            binding.etCreditCardNameLabel.setText(credit_card_fields.getCard_name_label());
        }
        binding.etCreditCardNumber.addTextChangedListener(new TextWatcher() {

            private static final int TOTAL_SYMBOLS = 19; // size of pattern 0000-0000-0000-0000
            private static final int TOTAL_DIGITS = 16; // max numbers of digits in pattern: 0000 x 4
            private static final int DIVIDER_MODULO = 5; // means divider position is every 5th symbol beginning with 1
            private static final int DIVIDER_POSITION = DIVIDER_MODULO - 1; // means divider position is every 4th symbol beginning with 0
            private static final char DIVIDER = ' ';

            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
                // noop
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                // noop
            }

            @Override
            public void afterTextChanged(Editable s) {
                if (!isInputCorrect(s, TOTAL_SYMBOLS, DIVIDER_MODULO, DIVIDER)) {
                    s.replace(0, s.length(), buildCorrectString(getDigitArray(s, TOTAL_DIGITS), DIVIDER_POSITION, DIVIDER));
                }
            }

            private boolean isInputCorrect(Editable s, int totalSymbols, int dividerModulo, char divider) {
                boolean isCorrect = s.length() <= totalSymbols; // check size of entered string
                for (int i = 0; i < s.length(); i++) { // check that every element is right
                    if (i > 0 && (i + 1) % dividerModulo == 0) {
                        isCorrect &= divider == s.charAt(i);
                    } else {
                        isCorrect &= Character.isDigit(s.charAt(i));
                    }
                }
                return isCorrect;
            }

            private String buildCorrectString(char[] digits, int dividerPosition, char divider) {
                final StringBuilder formatted = new StringBuilder();

                for (int i = 0; i < digits.length; i++) {
                    if (digits[i] != 0) {
                        formatted.append(digits[i]);
                        if ((i > 0) && (i < (digits.length - 1)) && (((i + 1) % dividerPosition) == 0)) {
                            formatted.append(divider);
                        }
                    }
                }

                return formatted.toString();
            }

            private char[] getDigitArray(final Editable s, final int size) {
                char[] digits = new char[size];
                int index = 0;
                for (int i = 0; i < s.length() && index < size; i++) {
                    char current = s.charAt(i);
                    if (Character.isDigit(current)) {
                        digits[index] = current;
                        index++;
                    }
                }
                return digits;
            }
        });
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

/*
    // ...

    private final class PaymentResultCallback
            implements ApiResultCallback<PaymentIntentResult>, RetrofitCustomCallbackSubmitStripeOrder.RetrofitCallback {
        @NonNull
        private final WeakReference<Checkout> activityRef;

        PaymentResultCallback(@NonNull Checkout activity) {
            activityRef = new WeakReference<>(activity);
        }

        @Override
        public void onSuccess(@NonNull PaymentIntentResult result) {
            final Checkout activity = activityRef.get();
            if (activity == null) {
                return;
            }

            PaymentIntent paymentIntent = result.getIntent();
            PaymentIntent.Status status = paymentIntent.getStatus();
            if (status == PaymentIntent.Status.Succeeded) {
                // Payment completed successfully
                Gson gson = new GsonBuilder().setPrettyPrinting().create();
                Helper.showSuccessToast(mContext, "Payment completed");
                SubmitStripeOrderRequestData requestData = new SubmitStripeOrderRequestData();
                requestData.setOrder_id(orderId);
                requestData.setUserId(AppSharedPref.getCustomerId(mContext));
                requestData.setLanguageCode(AppSharedPref.getLanguageCode(mContext));
                requestData.setPaymentIntent(gson.toJson(paymentIntent));
                requestData.setNotes(binding.messgae.getText().toString().trim());
                dialog.loading(mContext.getResources().getString(R.string.loading));
                new RetrofitCustomCallbackSubmitStripeOrder(mContext, this, requestData);
              *//*  activity.displayAlert(
                        "Payment completed",
                        gson.toJson(paymentIntent),
                        true
                );*//*
            } else if (status == PaymentIntent.Status.RequiresPaymentMethod) {
                // Payment failed
                dialog.errorType("Payment failed",
                        Objects.requireNonNull(paymentIntent.getLastPaymentError()).getMessage());
//                Helper.showErrorToast(mContext, );
*//*
                activity.displayAlert(
                        "Payment failed",
                        Objects.requireNonNull(paymentIntent.getLastPaymentError()).getMessage(),
                        false
                );*//*
            }
        }

        @Override
        public void onError(@NonNull Exception e) {
            final Checkout activity = activityRef.get();
            if (activity == null) {
                return;
            }
            // Payment request failed – allow retrying using the same payment method
//            Helper.showErrorToast(mContext, "Error :- " + e.getMessage());
            Helper.showErrorToast(mContext, "Wrong payment information. Please try again.");
//            getActivity().onBackPressed();
//            activity.displayAlert("Error", e.toString(), false);
        }

        @Override
        public void onSuccess(SubmitStripeOrderResponseData response) {
            if (dialog != null)
                dialog.dismiss();
            if (response != null) {
                if (!response.isSuccess()) {
                    dialog.errorType(null, response.getMessage());
                } else {
                    String orderId = response.getOrderId();
                    if (AppSharedPref.getGuestOrderID(mContext).isEmpty())
                        AppSharedPref.setGuestOrderID(mContext, response.getOrderId());
                    else
                        AppSharedPref.setGuestOrderID(mContext, AppSharedPref.getGuestOrderID(mContext) + "," + response.getOrderId());

                    AppSharedPref.setCartCount(mContext, "0");
                    if (!AppSharedPref.getWalletCartId(mContext).isEmpty()) {
                        Helper.deleteWalletCartData(mContext);
                    }
                    // update Wallet info
                *//*if (applyWalletCash) {
                    AppSharedPref.setWalletAmount(mContext, currentWalletBalance);
                    AppSharedPref.setWalletFormatedAmount(mContext, paymentMethodModel.getCurrencyCode() + currentWalletBalance);
                }*//*
                    AppSharedPref.setAfterCoupanCodeTotal(mContext, "");
                    Set<String> coupanCode = AppSharedPref.getGiftCode(mContext);
                    coupanCode.clear();
                    AppSharedPref.setGiftCode(mContext, coupanCode);
                    Intent intent = new Intent(mContext, OrderCompleteActivity.class);
                    intent.putExtra("order_id", orderId);
                    intent.putExtra("address", binding.tvAddress.getText().toString());
                    intent.putExtra("total_amount", mCartData.getCart().getFormatTotal());
                    intent.putExtra("message", response.getMessage());
                    intent.setFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP);
                    startActivity(intent);
                    ((Checkout) mContext).setResult(Activity.RESULT_OK);
                    ((Checkout) mContext).finish();
                    Cart.cartObject.finish();
                }
                }
            else {
                Helper.showErrorToast(mContext, "Server Error");
                if (dialog != null)
                    dialog.dismiss();
            }
        }
    }*/

}
