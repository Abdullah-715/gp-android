package com.gp.customer.handler.cart;

import android.app.Activity;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;

import androidx.databinding.DataBindingUtil;

import android.os.Bundle;

import com.google.android.material.snackbar.Snackbar;

import androidx.recyclerview.widget.LinearLayoutManager;

import android.util.Log;
import android.view.View;

import com.gp.customer.R;
import com.gp.customer.SweetAlertDialogUtil;
import com.gp.customer.activity.BaseActivity;
import com.gp.customer.activity.Cart;
import com.gp.customer.activity.Checkout;
import com.gp.customer.activity.MainActivity;
import com.gp.customer.activity.new_otp.MobileInputActivity;
import com.gp.customer.adapters.CartRVAdapter;
import com.gp.customer.connection.RetrofitCalls;
import com.gp.customer.helper.AppSharedPref;
import com.gp.customer.helper.Helper;
import com.gp.customer.model.cart.AskGuestCheckoutResModel;
import com.gp.customer.model.cart.CartModel;
import com.gp.customer.model.cart.CartProduct;
import com.gp.customer.model.requestmodel.ProductData;
import com.gp.customer.model.requestmodel.UpdateCartRequest;
import com.gp.customer.utility.Utils;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import cn.pedant.SweetAlert.SweetAlertDialog;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;


/**
 * Created by ashwini.gupta on 28/3/17.
 */

public class CartActivityHandler implements Callback<CartModel> {
    final Context mContext;
    private String cartUrl;
    private SweetAlertDialog sweetAlertDialog;
    private SweetAlertDialogUtil dialog;
    private ProgressDialog progress;

    /*
        private Callback<CartModel> updateCartCallback = new Callback<CartModel>() {
            @Override
            public void onResponse(Call<CartModel> call, Response<CartModel> response) {
                if (response != null && response.body() != null) {
                    if (sweetAlertDialog != null)
                        sweetAlertDialog.dismiss();
                        ((Cart) mContext).mainCartModel = response.body();
                        ((Cart) mContext).mainCartModel.setGarndTotal(((Cart) mContext).mainCartModel.getCart().getTotal());
                        ((Cart) mContext).mainCartModel.setEmptyCartView(false);
                        ((Cart) mContext).mCartBinding.setData(((Cart) mContext).mainCartModel);
                        if (((Cart) mContext).mainCartModel.getProductTotal() != 0)
                            AppSharedPref.setCartCount(mContext, ((Cart) mContext).mainCartModel.getProductTotal() + "");
                        if (!response.body().getError()) {
                            dialog.successType(null, ((Cart) mContext).mainCartModel.getMsg());
                        }else if (response.body().getError() && !response.body().getSuccess()) {
                            dialog.warningType(null, ((Cart) mContext).mainCartModel.getMsg());
                        }else{
                            dialog.errorType(null, ((Cart) mContext).mainCartModel.getMsg());
                        }
                        ((Cart) mContext).mCartBinding.productsRv.setLayoutManager(new LinearLayoutManager(mContext));
                        ((Cart) mContext).mCartBinding.productsRv.setAdapter(new CartRVAdapter(mContext, ((Cart) mContext).mainCartModel.getCart().getProducts()));
                }else{
                    Helper.showErrorToast(mContext, mContext.getString(R.string.sorry_server_error));
                }
            }

            @Override
            public void onFailure(Call<CartModel> call, Throwable t) {
                Helper.showErrorToast(mContext, mContext.getString(R.string.sorry_server_error));
            }
        };
    */
    private Callback<CartModel> updateCartCallback = new Callback<CartModel>() {
        @Override
        public void onResponse(Call<CartModel> call, Response<CartModel> response) {
            if (response != null && response.body() != null) {
                if (sweetAlertDialog != null)
                    sweetAlertDialog.dismiss();
                ((Cart) mContext).mainCartModel = response.body();
                ((Cart) mContext).mainCartModel.setGarndTotal(((Cart) mContext).mainCartModel.getCart().getTotal());
                ((Cart) mContext).mainCartModel.setEmptyCartView(false);
                ((Cart) mContext).mCartBinding.setData(((Cart) mContext).mainCartModel);
                if (((Cart) mContext).mainCartModel.getProductTotal() != 0)
                    AppSharedPref.setCartCount(mContext, ((Cart) mContext).mainCartModel.getProductTotal() + "");
                if (!response.body().getError()) {
                    dialog.successType(null, ((Cart) mContext).mainCartModel.getMsg());
                } else if (response.body().getError() && !response.body().getSuccess()) {
                    dialog.warningType(null, ((Cart) mContext).mainCartModel.getMsg());
                } else {
                    dialog.errorType(null, ((Cart) mContext).mainCartModel.getMsg());
                }
                ((Cart) mContext).mCartBinding.productsRv.setLayoutManager(new LinearLayoutManager(mContext));
                ((Cart) mContext).mCartBinding.productsRv.setAdapter(new CartRVAdapter(mContext, ((Cart) mContext).mainCartModel.getCart().getProducts()));
            } else {
                Helper.showErrorToast(mContext, mContext.getString(R.string.sorry_server_error));
            }
        }

        @Override
        public void onFailure(Call<CartModel> call, Throwable t) {
            Helper.showErrorToast(mContext, mContext.getString(R.string.sorry_server_error));
        }
    };

    public CartActivityHandler(Context context) {
        mContext = context;
        dialog = new SweetAlertDialogUtil(mContext);
    }

    public void onClickContinueShopping(View v) {
        Intent intent = new Intent(mContext, MainActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP | Intent.FLAG_ACTIVITY_CLEAR_TOP);
        mContext.startActivity(intent);
    }

    public void onClickUpdateCart(View view, List<CartProduct> items) {
        UpdateCartRequest request = new UpdateCartRequest();
        Map<String, ProductData> productMap;
        productMap = new HashMap<String, ProductData>();
        ProductData productData;
        Map<String, String> productOption;
        for (int i = 0; i < items.size(); i++) {
            if (items.get(i).getItemId() != null) {
                CartProduct item = items.get(i);
                productData = new ProductData();
                productData.setAmount(item.getQty() + "");
                productData.setProductId(item.getProductId());
                productData.setObjectId(item.getItemId());
                productOption = new HashMap<String, String>();
                for (int j = 0; j < item.getProductOptions().size(); j++) {
                    productOption.put(item.getProductOptions().get(j).getOptionId() + ""
                            , item.getProductOptions().get(j).getVariantId());
                }
                productData.setProductOptions(productOption);
                productMap.put(item.getItemId(), productData);
            }
        }
        sweetAlertDialog = new SweetAlertDialog(mContext, SweetAlertDialog.PROGRESS_TYPE).setTitleText(mContext.getString(R.string.please_wait));
        sweetAlertDialog.show();
        request.setCartProducts(productMap);
        request.setScope("update_cart");
        request.setWidth(Utils.getScreenWidth() + "");
        request.setGc(AppSharedPref.getGiftCode(mContext).toString().replaceAll(" ", ""));
        request.setCurrencyCode(AppSharedPref.getCurrencyCode(mContext));
        request.setLanguageCode(AppSharedPref.getLanguageCode(mContext));
        RetrofitCalls.updateCart(mContext, updateCartCallback, request);
    }

    public void onClickClearCart() {
        SweetAlertDialog sweetAlertDialog = new SweetAlertDialog(mContext, SweetAlertDialog.WARNING_TYPE)
                .setTitleText(mContext.getString(R.string.are_you_sure))
                /*.setContentText(mContext.getString(R.string.are_you_sure_clear_cart))*/
                .setConfirmText(mContext.getString(R.string.yes_clear_it))
                .setConfirmClickListener(new SweetAlertDialog.OnSweetClickListener() {
                    @Override
                    public void onClick(SweetAlertDialog sDialog) {
                        sDialog.dismiss();
                        clearCart();

                    }
                });
        sweetAlertDialog.show();
        sweetAlertDialog.showCancelButton(true);
    }


    private void clearCart() {
        sweetAlertDialog = new SweetAlertDialog(mContext, SweetAlertDialog.PROGRESS_TYPE).setTitleText(mContext.getString(R.string.please_wait));
        sweetAlertDialog.show();
        RetrofitCalls.deleteCart(mContext, new Callback<CartModel>() {
            @Override
            public void onResponse(Call<CartModel> call, Response<CartModel> response) {
                sweetAlertDialog.dismiss();
                if (response.body() != null) {
                    ((Cart) mContext).mainCartModel = response.body();
                    ((Cart) mContext).mCartBinding.setData(((Cart) mContext).mainCartModel);
                    if (((Cart) mContext).mainCartModel.getError()) {
                        Snackbar sb = ((Cart) mContext).getCustomSnackBar(((Cart) mContext).mCartBinding.mainCartContainer, ((Cart) mContext).mainCartModel.getMessage(), BaseActivity.MY_SNACK_DURATION);
                        sb.show();
                    } else {
                        AppSharedPref.setCartCount(mContext, "0");
                        AppSharedPref.getGiftCode(mContext).clear();
                        AppSharedPref.setGiftCode(mContext, new HashSet<String>());
                        AppSharedPref.setAfterCoupanCodeTotal(mContext, "");
                        new SweetAlertDialog(mContext, SweetAlertDialog.SUCCESS_TYPE).setTitleText(((Cart) mContext).mainCartModel.getMessage()).show();
                        ((Cart) mContext).mCartBinding.setIsEmpty(true);
                    }
                } else {
                    Helper.showErrorToast(mContext, mContext.getString(R.string.sorry_server_error));
                }
            }

            @Override
            public void onFailure(Call<CartModel> call, Throwable t) {
                t.printStackTrace();
                sweetAlertDialog.dismiss();
                Helper.showErrorToast(mContext, mContext.getString(R.string.sorry_server_error));
            }
        }, "clear_cart");
    }

    public void onclickProceedtoCheckout(final View view) {
        if (AppSharedPref.isLoggedIn(mContext)) {
            Intent i = new Intent(mContext, Checkout.class);
            ((Cart) mContext).setResult(Activity.RESULT_OK);
            Cart.cartObject = (Cart) mContext;
            i.putExtra("cartKey", "");
            Bundle bundle = new Bundle();
            bundle.putSerializable("cart_data", ((Cart) mContext).mainCartModel);
            i.putExtra("cart_bundle", bundle);
            ((Cart) mContext).startActivityForResult(i, 1);
        } else {
            view.setEnabled(false);
            RetrofitCalls.askForGuestCheckout(mContext, new Callback<AskGuestCheckoutResModel>() {
                @Override
                public void onResponse(Call<AskGuestCheckoutResModel> call, Response<AskGuestCheckoutResModel> response) {
                    view.setEnabled(true);
                    Intent intent = new Intent(view.getContext(), MobileInputActivity.class);
                    intent.putExtra("proceed_to_checkout", true);
                    ((Cart) view.getContext()).startActivityForResult(intent, 0);
               /*     BottomSheetDialog proceedToCheckoutBottomSheet = new BottomSheetDialog(mContext);
                    BottomSheetCartProceedToCheckoutBinding bottomSheetCartProceedToCheckoutBinding = DataBindingUtil.inflate(LayoutInflater.from(mContext)
                            , R.layout.bottom_sheet_cart_proceed_to_checkout, null, false);
                    if (response.body().isDisableCheckout()) {
                        bottomSheetCartProceedToCheckoutBinding.checkoutAsGuestBtn.setVisibility(View.GONE);
                    }
                    bottomSheetCartProceedToCheckoutBinding.setHandler(new BottomSheetCartProceedToCheckoutHandler(proceedToCheckoutBottomSheet));
                    proceedToCheckoutBottomSheet.setContentView(bottomSheetCartProceedToCheckoutBinding.getRoot());
                    proceedToCheckoutBottomSheet.setCancelable(true);
                    proceedToCheckoutBottomSheet.show();
                    if(proceedToCheckoutBottomSheet.isShowing()){
                        view.setEnabled(true);
                    }*/
                }

                @Override
                public void onFailure(Call<AskGuestCheckoutResModel> call, Throwable t) {
                    Helper.showErrorToast(mContext, mContext.getString(R.string.sorry_server_error));
                    view.setEnabled(true);
                }
            });
        }
    }

    public void onClickDiscountApplyBtn() {
        Set<String> coupanCode = AppSharedPref.getGiftCode(mContext);
        Log.d("TAG", "onClickDiscountApplyBtn: " + coupanCode);
        if (/*!customerDataShared.getString("giftCode", "").equalsIgnoreCase("") &&*/ coupanCode.contains(((Cart) mContext).mainCartModel.getCoupanCode().toLowerCase())) {
            sweetAlertDialog = new SweetAlertDialog(mContext, SweetAlertDialog.WARNING_TYPE);
            sweetAlertDialog.setTitleText("Warrning");
            sweetAlertDialog.setContentText(mContext.getString(R.string.duplicate_coupon_error)).show();
        } else {
            if (!((Cart) mContext).mainCartModel.getCoupanCode().equalsIgnoreCase("")) {
                progress = ProgressDialog.show(mContext, mContext.getResources().getString(R.string.please_wait), mContext.getResources().getString(R.string.apply_coupon_response), true);
                progress.setCanceledOnTouchOutside(false);
                coupanCode.add(((Cart) mContext).mainCartModel.getCoupanCode().toLowerCase());
//                coupanCode.add("GC-Z12T-E0NW-0CS9");
                AppSharedPref.setGiftCode(mContext, coupanCode);

                Log.d("TAG", "onClickDiscountApplyBtn: " + coupanCode.toString().replaceAll(", ", ","));
                RetrofitCalls.applyCoupanCode(mContext, this);
            } else {
                dialog.errorType(null, mContext.getString(R.string.empty_coupon_error));
            }
        }
    }

    public void onDeleteCoupan(String giftCode) {
        Log.d("TAG", "onDeleteCoupan: " + giftCode + AppSharedPref.getGiftCode(mContext).remove(giftCode.toLowerCase()));
        AppSharedPref.getGiftCode(mContext).clear();
        AppSharedPref.setAfterCoupanCodeTotal(mContext, "");
        dialog.successType(null, mContext.getString(R.string.promotion_deteled_success_msg));
        RetrofitCalls.getCartData(mContext, (Cart) mContext);
    }

    @Override
    public void onResponse(Call<CartModel> call, Response<CartModel> response) {
        if (progress != null)
            progress.dismiss();
        CartModel modelData = response.body();
        if (modelData.getError()) {
//            AppSharedPref.setGiftCode(mContext, "");
            AppSharedPref.getGiftCode(mContext).remove(((Cart) mContext).mainCartModel.getCoupanCode().toLowerCase());
            dialog.errorType(null, modelData.getMessage());
        } else {
            dialog.successType(null, modelData.getMessage());
            if (modelData.getCart() != null)
                AppSharedPref.setAfterCoupanCodeTotal(mContext, modelData.getCart().getFormatTotal());
            ((Cart) mContext).loadCartData(modelData);
        }
    }

    @Override
    public void onFailure(Call<CartModel> call, Throwable t) {
        AppSharedPref.getGiftCode(mContext).remove(((Cart) mContext).mainCartModel.getCoupanCode().toLowerCase());
        Helper.showErrorToast(mContext, mContext.getString(R.string.sorry_server_error));
    }
}
