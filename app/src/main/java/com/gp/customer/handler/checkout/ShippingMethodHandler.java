package com.gp.customer.handler.checkout;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Typeface;
import android.os.Build;

import androidx.fragment.app.FragmentTransaction;

import android.text.Html;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;

import com.gp.customer.R;
import com.gp.customer.SweetAlertDialogUtil;
import com.gp.customer.activity.Checkout;
import com.gp.customer.fragments.PaymentMethodFragment;
import com.gp.customer.fragments.ShipingMethodFrag;
import com.gp.customer.helper.AppSharedPref;
import com.gp.customer.model.checkout.PaymentMethodFragModel;
import com.gp.customer.model.checkout.ShippingInfo;
import com.gp.customer.model.checkout.ShippingMethod;
import com.gp.customer.model.checkout.ShippingMethodInfoModel;
import com.gp.customer.model.requestmodel.UserData;

import java.util.HashMap;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;


public class ShippingMethodHandler implements Callback<PaymentMethodFragModel> {
    private final Context mContext;
    private final String TAG = "ShippingMethodHandler";
    private String[] shippingMethodCode;
    private RadioGroup shippingMethodsGroup;
    private String shippingMethodlabel;
    private SweetAlertDialogUtil dialog;
    private String shippingMethodRequired;

    public ShippingMethodHandler(Context context) {
        mContext = context;
        dialog = new SweetAlertDialogUtil(mContext);
    }

    public void setShippingOptionLayout(LinearLayout shippingMethodLayout, ShippingMethodInfoModel modelData) {
        shippingMethodLayout.setVisibility(View.VISIBLE);
        shippingMethodLayout.setPadding(10, 10, 10, 10);

        if (modelData.getShippingRequired() != null && modelData.getShippingRequired().equalsIgnoreCase("N")) {
            setShippingMethodRequired(modelData.getShippingRequired());
            TextView noShippingMethod = new TextView(mContext);
            noShippingMethod.setText(R.string.no_shipping_required);
            noShippingMethod.setTypeface(null, Typeface.BOLD);
            noShippingMethod.setPadding(5, 5, 5, 10);
            shippingMethodLayout.addView(noShippingMethod);
        } else if (modelData.isShippingMethodError()) {  // use for globle identified check
            TextView shippingMethodError = new TextView(mContext);
            shippingMethodError.setText(modelData.getNoShippingMethodErrorMSG());
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                shippingMethodError.setTextColor(mContext.getColor(R.color.colorError));
            }
            shippingMethodError.setTypeface(null, Typeface.BOLD);
            shippingMethodError.setPadding(5, 5, 5, 10);
            shippingMethodLayout.addView(shippingMethodError);
        } else if (modelData.getAllShippings() != null) {
            List<ShippingInfo> allShipping = modelData.getAllShippings().getShippingInfo();
            if (allShipping != null) {
                shippingMethodCode = new String[allShipping.size()];
                for (int i = 0; i < allShipping.size(); i++) {
                    ShippingInfo shippingInfo = allShipping.get(i);
                    shippingMethodsGroup = new RadioGroup(mContext);
                    shippingMethodsGroup.setPadding(10, 0, 0, 10);
                    shippingMethodLayout.addView(shippingMethodsGroup);
                    TextView vendorName = new TextView(mContext);
                    vendorName.setText(shippingInfo.getCompany());
                    vendorName.setTextSize(18);
                    vendorName.setTypeface(Typeface.DEFAULT_BOLD);
                    shippingMethodsGroup.addView(vendorName);
                    TextView productTitle = new TextView(mContext);
                    productTitle.setText(mContext.getString(R.string.products));
                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                        productTitle.setTextColor(mContext.getColor(R.color.accent_color));
                    }
                    shippingMethodsGroup.addView(productTitle);

                    for (int j = 0; j < shippingInfo.getProducts().size(); j++) {
                        TextView productName = new TextView(mContext);
                        productName.setText(shippingInfo.getProducts().get(j).getProduct());
                        productName.setPadding(20, 0, 0, 10);
                        shippingMethodsGroup.addView(productName);
                    }
                    TextView title = new TextView(mContext);
                    title.setText(mContext.getString(R.string.choose_shipping_method));
                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                        title.setTextColor(mContext.getColor(R.color.accent_color));
                    }
                    shippingMethodsGroup.addView(title);

                    if (shippingInfo.getShippingMethods() != null) {
                        for (int j = 0; j < shippingInfo.getShippingMethods().size(); j++) {
                            ShippingMethod shippingMethod = shippingInfo.getShippingMethods().get(j);
                            RadioButton shippingMethodRadio = new RadioButton(mContext);

                            if (shippingMethod.getRate().equalsIgnoreCase("0"))
                                shippingMethodRadio.setText(shippingMethod.getShipping() + " " + shippingMethod.getDeliveryTime());
                            else
                                shippingMethodRadio.setText(shippingMethod.getShipping() + " " + shippingMethod.getDeliveryTime() + " - " + (Html.fromHtml("<b>" + shippingMethod.getRate() + "</b>")));
                            shippingMethodRadio.setTag(shippingMethod.getShippingId());
                            shippingMethodsGroup.addView(shippingMethodRadio);
                            final int finalI = i;
                            shippingMethodsGroup.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {
                                @Override
                                public void onCheckedChanged(RadioGroup group, int checkedId) {
                                    shippingMethodlabel = (String) ((RadioButton) ((Checkout) mContext).findViewById(checkedId)).getText();
                                    shippingMethodCode[finalI] = (String) ((Checkout) mContext).findViewById(checkedId).getTag();
                                }
                            });
                        }
                    }
                    shippingRequireVerification(shippingInfo, shippingMethodLayout);
                }
            }

        } else if (modelData.getShipping().getShippingMethods() != null) {
            shippingMethodsGroup = new RadioGroup(mContext);
            shippingMethodsGroup.setPadding(10, 0, 0, 10);
            shippingMethodLayout.addView(shippingMethodsGroup);
            shippingMethodCode = new String[1];
            for (int i = 0; modelData.getShipping().getShippingMethods().size() > i; i++) {
                ShippingMethod shippingMethod = modelData.getShipping().getShippingMethods().get(i);
                TextView title = new TextView(mContext);
                title.setText(shippingMethod.getShipping());
                shippingMethodsGroup.addView(title);

                RadioButton shippingMethodRadio = new RadioButton(mContext);

                if (shippingMethod.getRate().equalsIgnoreCase("0"))
                    shippingMethodRadio.setText(shippingMethod.getShipping() + " " + shippingMethod.getDeliveryTime());
                else
                    shippingMethodRadio.setText(shippingMethod.getShipping() + " " + shippingMethod.getDeliveryTime() + " - " + (Html.fromHtml("<b>" + shippingMethod.getRate() + "</b>")));
                shippingMethodRadio.setTag(shippingMethod.getShippingId());
                shippingMethodsGroup.addView(shippingMethodRadio);
//                    }
                shippingMethodsGroup.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {

                    @Override
                    public void onCheckedChanged(RadioGroup group, int checkedId) {
                        shippingMethodlabel = (String) ((RadioButton) ((Checkout) mContext).findViewById(checkedId)).getText();
                        shippingMethodCode[0] = (String) ((Checkout) mContext).findViewById(checkedId).getTag();
                    }
                });
            }
            shippingRequireVerification(modelData.getShipping(), shippingMethodLayout);
        }
    }

    private void shippingRequireVerification(ShippingInfo shippingInfo, LinearLayout shippingMethodLayout) {
        if (!shippingInfo.getShippingRequired() && shippingInfo.isShowText()) {
            shippingMethodCode[0] = "";
            TextView noShippingMethod = new TextView(mContext);
            noShippingMethod.setPadding(20, 0, 0, 10);
            noShippingMethod.setText(shippingInfo.getNoShippingRequiredMSG());
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                noShippingMethod.setTextColor(mContext.getColor(R.color.green_font_color));
            }
//                     shippingMethodsGroup.addView(title);
            shippingMethodLayout.addView(noShippingMethod);
        } else if (shippingInfo.isShowText() && shippingInfo.getShippingMethods().size() == 0) {
            TextView noShippingMethod = new TextView(mContext);
            noShippingMethod.setPadding(20, 0, 0, 10);
            noShippingMethod.setText(shippingInfo.getNoShippingRequiredMSG());
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                noShippingMethod.setTextColor(mContext.getColor(R.color.colorError));
            }
//                     shippingMethodsGroup.addView(title);
            shippingMethodLayout.addView(noShippingMethod);
        }
    }

    private void showErrorDialog() {
        AlertDialog.Builder alert = new AlertDialog.Builder(mContext);
        alert.setPositiveButton(mContext.getResources().getString(android.R.string.ok), new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                dialog.dismiss();
            }
        });
        alert.setMessage(mContext.getResources().getString(R.string.alert_sipping_method)).show();
    }

    @Override
    public void onResponse(Call<PaymentMethodFragModel> call, Response<PaymentMethodFragModel> response) {
        PaymentMethodFragModel paymentData = response.body();
        dialog.dismiss();
        if (paymentData.getError()) {
            dialog.errorType(null, paymentData.getMessage());
        } else {
            FragmentTransaction fragmentTransaction = ((Checkout) mContext).getSupportFragmentManager().beginTransaction();
            fragmentTransaction.hide(((Checkout) mContext).getSupportFragmentManager().findFragmentByTag(ShipingMethodFrag.class.getSimpleName()));
            fragmentTransaction.add(R.id.checkout_fragment, PaymentMethodFragment.newInstance(paymentData, null), PaymentMethodFragment.class.getSimpleName());
            fragmentTransaction.addToBackStack(PaymentMethodFragment.class.getSimpleName() + "BackStack");
            fragmentTransaction.commit();
        }
    }

    @Override
    public void onFailure(Call<PaymentMethodFragModel> call, Throwable t) {
        dialog.dismiss();
        t.printStackTrace();
    }

    public String getShippingMethodRequired() {
        return shippingMethodRequired;
    }

    public void setShippingMethodRequired(String shippingMethodRequired) {
        this.shippingMethodRequired = shippingMethodRequired;
    }

    public void setUserData(HashMap<String, String> userData) {
        UserData guestData = ((Checkout) mContext).guestData.getUserData();
        userData.put("user_data[b_address]", guestData.getbAddress());
        userData.put("user_data[b_city]", guestData.getbCity());
        userData.put("user_data[b_email]", guestData.getbEmail());
        userData.put("user_data[b_firstname]", guestData.getbFirstName());
        userData.put("user_data[b_lastname]", guestData.getbLastName());
        userData.put("user_data[b_phone]", guestData.getbPhone());
        userData.put("user_data[b_state]", guestData.getbState());
        userData.put("user_data[b_zipcode]", guestData.getbZipCode());
        userData.put("user_data[b_country]", guestData.getbCountry());
        userData.put("user_data[ship_to_another]", ((Checkout) mContext).guestData.getShipToAnother() + "");
        if (((Checkout) mContext).guestData.getShipToAnother() == 1) {
            userData.put("user_data[s_address]", guestData.getsAddress());
            userData.put("user_data[s_city]", guestData.getsCity());
            userData.put("user_data[s_firstname]", guestData.getsFirstName());
            userData.put("user_data[s_lastname]", guestData.getsLastName());
            userData.put("user_data[s_phone]", guestData.getsPhone());
            userData.put("user_data[s_state]", guestData.getsState());
            userData.put("user_data[s_zipcode]", guestData.getsZipCode());
            userData.put("user_data[s_country]", guestData.getsCountry());
        }
        userData.put("user_data[\"user_id\"]", AppSharedPref.getCustomerId(mContext));
    }
}
