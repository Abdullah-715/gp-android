package com.gp.customer.handler.cart;

import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.LayerDrawable;

import androidx.recyclerview.widget.LinearLayoutManager;

import android.view.View;

import com.gp.customer.R;
import com.gp.customer.activity.BaseActivity;
import com.gp.customer.activity.Cart;
import com.gp.customer.activity.CategoryActivity;
import com.gp.customer.activity.ViewProductSimple1;
import com.gp.customer.adapters.CartRVAdapter;
import com.gp.customer.connection.RetrofitCalls;
import com.gp.customer.helper.AppSharedPref;
import com.gp.customer.helper.Helper;
import com.gp.customer.model.cart.CartModel;
import com.gp.customer.utility.Utils;

import java.util.Set;

import cn.pedant.SweetAlert.SweetAlertDialog;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

import static com.gp.customer.handler.main.HomeProductImageClickHandler.ARG_REVEAL_START_LOCATION;

public class CartItemsRecyclerHandler {

    private final Context mContext;

    private final CartRVAdapter mCartItemsRecyclerAdapter;
    private final int DEFAULT_MAX_QTY = 20;
    private SweetAlertDialog sweetAlertDialog;


    public CartItemsRecyclerHandler(Context context, CartRVAdapter cartItemsRecyclerAdapter) {
        mContext = context;
        mCartItemsRecyclerAdapter = cartItemsRecyclerAdapter;
    }

    public void onClickProductImage(View view, String productId, String productName) {
        Intent intent = new Intent(mContext, ViewProductSimple1.class);
        intent.putExtra("idOfProduct", productId);
        intent.putExtra("nameOfProduct", productName);
        int[] startingLocation = new int[2];
        view.getLocationOnScreen(startingLocation);
        startingLocation[0] += view.getWidth() / 2;
        intent.putExtra(ARG_REVEAL_START_LOCATION, startingLocation);
        ((Cart) view.getContext()).overridePendingTransition(0, 0);
        mContext.startActivity(intent);
    }


    public void onClickIncrementQty(View view) {
        int currentPostion = (int) view.getTag();
        if (mCartItemsRecyclerAdapter.getCartItem(currentPostion).getQty() >= DEFAULT_MAX_QTY) {
            Helper.showErrorToast(mContext, mContext.getString(R.string.more_than_default_qty_error));
        } else {
            mCartItemsRecyclerAdapter.getCartItem(currentPostion).setQty(mCartItemsRecyclerAdapter.getCartItem(currentPostion).getQty() + 1);
//        mCartItemsRecyclerAdapter.notifyDataSetChanged();
            ((Cart) mContext).mCartBinding.updateCartBtn.performClick();
        }
    }

    public void onClickDecrementQty(View view) {
        int currentPostion = (int) view.getTag();
        if (mCartItemsRecyclerAdapter.getCartItem(currentPostion).getQty() > 1) {
            mCartItemsRecyclerAdapter.getCartItem(currentPostion).setQty(mCartItemsRecyclerAdapter.getCartItem(currentPostion).getQty() - 1);
//        mCartItemsRecyclerAdapter.notifyDataSetChanged();
            ((Cart) mContext).mCartBinding.updateCartBtn.performClick();
        }
    }

    public void onClickDeleteItem(final String itemId, String productName) {
        sweetAlertDialog = new SweetAlertDialog(mContext, SweetAlertDialog.WARNING_TYPE)
                .setTitleText(mContext.getString(R.string.are_you_sure))
                .setConfirmText(mContext.getString(R.string.yes_delete_it))
                .setConfirmClickListener(new SweetAlertDialog.OnSweetClickListener() {
                    @Override
                    public void onClick(SweetAlertDialog sDialog) {
                        sDialog.dismiss();
                        sweetAlertDialog = new SweetAlertDialog(mContext, SweetAlertDialog.PROGRESS_TYPE).setTitleText(mContext.getString(R.string.please_wait));
                        sweetAlertDialog.show();

                        deleteItem(itemId);
                    }
                });
        sweetAlertDialog.show();
        sweetAlertDialog.showCancelButton(true);
    }

    private void deleteWalletCart() {
        sweetAlertDialog.dismiss();
        ((Cart) mContext).mCartBinding.mainProgressBar.setVisibility(View.VISIBLE);
        ((Cart) mContext).mCartBinding.setIsLoading(true);
        Helper.deleteWalletCartData(mContext);
        LayerDrawable icon = (LayerDrawable) ((BaseActivity) mContext).itemCart.getIcon();
        Utils.setBadgeCount(mContext, icon, AppSharedPref.getCartCount(mContext));
        RetrofitCalls.getCartData(mContext, (Cart) mContext);
    }

    public void deleteItem(String itemId) {
        RetrofitCalls.deleteItemFromCart(mContext, new Callback<CartModel>() {
            @Override
            public void onResponse(Call<CartModel> call, Response<CartModel> response) {
                if (sweetAlertDialog != null)
                    sweetAlertDialog.dismiss();
                ((Cart) mContext).mainCartModel = response.body();
                if (!((Cart) mContext).mainCartModel.getCart().getProducts().isEmpty()) {
                    AppSharedPref.setCartCount(mContext, ((Cart) mContext).mainCartModel.getCart().getProducts().size() + "");
                    ((Cart) mContext).mCartBinding.setIsEmpty(false);
                } else {
                    Set<String> coupanCode = AppSharedPref.getGiftCode(mContext);
                    coupanCode.clear();
                    AppSharedPref.setGiftCode(mContext, coupanCode);
                    AppSharedPref.setAfterCoupanCodeTotal(mContext, "");
                    AppSharedPref.setCartCount(mContext, "0");
                    ((Cart) mContext).mCartBinding.setIsEmpty(true);
                }
                ((Cart) mContext).mCartBinding.setData(((Cart) mContext).mainCartModel);
                ((Cart) mContext).setToolBarTitle(((Cart) mContext).actionBar, mContext.getResources().getString(R.string.title_activity_Cart) + " (" + ((Cart) mContext).mainCartModel.getCart().getProducts().size() + ")");
                ((Cart) mContext).mCartBinding.tvProductsCount.setText("Products (" + ((Cart) mContext).mainCartModel.getCart().getProducts().size() + ")");

                new SweetAlertDialog(mContext, SweetAlertDialog.SUCCESS_TYPE)
                        .setTitleText(mContext.getString(R.string.success)).setContentText(((Cart) mContext).mainCartModel.getMessage()).show();
                ((Cart) mContext).mCartBinding.productsRv.setLayoutManager(new LinearLayoutManager(mContext));
                if (((Cart) mContext).mainCartModel.getCart().getProducts() != null)
                    ((Cart) mContext).mCartBinding.productsRv.setAdapter(new CartRVAdapter(mContext, ((Cart) mContext).mainCartModel.getCart().getProducts()));
            }

            @Override
            public void onFailure(Call<CartModel> call, Throwable t) {
                t.printStackTrace();
            }
        }, "clear_cart_item", itemId);
    }

    public void onClickVendorName(View view, String vendorName, String vendorId) {
        Intent i = new Intent(mContext, CategoryActivity.class);
        i.putExtra("company_id", vendorId);
        i.putExtra("vendor_name", vendorName);
        mContext.startActivity(i);
    }
}
