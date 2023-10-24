package com.gp.customer.activity;

import android.content.Intent;
import android.database.Cursor;
import android.database.SQLException;

import androidx.databinding.DataBindingUtil;

import android.graphics.Color;
import android.os.Bundle;

import androidx.appcompat.app.ActionBar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.appcompat.widget.Toolbar;

import android.view.Menu;
import android.view.MenuItem;
import android.view.View;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.gp.customer.R;
import com.gp.customer.adapters.AppliedGiftCertificateRVAdapter;
import com.gp.customer.adapters.AppliedPromotionsRVAdapter;
import com.gp.customer.adapters.CartRVAdapter;
import com.gp.customer.analytics.SmartApplication;
import com.gp.customer.connection.RetrofitCalls;
import com.gp.customer.databasehandler.OfflineDataBaseHandler;
import com.gp.customer.databinding.ActivityCartBinding;
import com.gp.customer.handler.cart.CartActivityHandler;
import com.gp.customer.helper.AppSharedPref;
import com.gp.customer.helper.Helper;
import com.gp.customer.model.AddToCartResponseModel;
import com.gp.customer.model.cart.CartModel;
import com.gp.customer.model.requestmodel.AddToCartRequest;
import com.gp.customer.model.requestmodel.OfflineCartRequestData;
import com.gp.customer.model.requestmodel.ProductData;
import com.gp.customer.utility.NetworkUtil;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import cn.pedant.SweetAlert.SweetAlertDialog;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class Cart extends BaseActivity implements Callback<CartModel> {
    public static Cart cartObject = new Cart();
    public ActivityCartBinding mCartBinding;
    public CartModel mainCartModel;
    public ActionBar actionBar;
    Object response = null;
    private Toolbar toolbar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (!NetworkUtil.isOnline(this)) {
            showDialog(this);
            setContentView(R.layout.connection_not_available);
        } else {
            mCartBinding = DataBindingUtil.setContentView(Cart.this, R.layout.activity_cart);
            toolbar = findViewById(R.id.toolbar);
            setSupportActionBar(toolbar);
            actionBar = getSupportActionBar();
            assert actionBar != null;
            setToolBarTitle(actionBar, getResources().getString(R.string.title_activity_Cart));
//            toolbar.setTitle(getResources().getString(R.string.title_activity_Cart));
            actionBar.setDisplayHomeAsUpEnabled(true);

            mSmartApplication = (SmartApplication) getApplication();
            mCartBinding.productsRv.setLayoutManager(new LinearLayoutManager(Cart.this));
            AppSharedPref.setAfterCoupanCodeTotal(this, "");
            mCartBinding.setIsLoading(true);
            checkOfflineCartData();
        }
    }

    // Offline Cart Code.
    public void checkOfflineCartData() {
        final OfflineDataBaseHandler offlineDataBaseHandler = new OfflineDataBaseHandler(this);
        final Cursor cursor = offlineDataBaseHandler.selectFromOfflineCartDB(AppSharedPref.getCustomerId(this));
        if (cursor != null && cursor.getCount() != 0) {
            SweetAlertDialog dialog = new SweetAlertDialog(this, SweetAlertDialog.NORMAL_TYPE);
            dialog.setTitleText(getString(R.string.offline_cart_product_title));
            dialog.setContentText(getString(R.string.alert_msg_from_offline_cart_to_cart));
            dialog.setConfirmClickListener(new SweetAlertDialog.OnSweetClickListener() {
                @Override
                public void onClick(SweetAlertDialog sweetAlertDialog) {
                    sweetAlertDialog.dismiss();
                    OfflineCartRequestData offlineCartRequestData = new OfflineCartRequestData();
                    List<AddToCartRequest> cartList = new ArrayList<AddToCartRequest>();
                    try {
                        // use for converting Dynomic TYPE for JSON Object.
                        Gson gson = new Gson();
                        Type type = new TypeToken<Map<String, String>>() {
                        }.getType();
                        cursor.moveToFirst();
                        do {
                            AddToCartRequest cartRequest = new AddToCartRequest();
                            ProductData request = new ProductData();
                            request.setAmount(cursor.getInt(cursor.getColumnIndex("amount")) + "");
                            request.setProductId(cursor.getString(cursor.getColumnIndex("productId")));
                            request.setExtra(gson.fromJson(cursor.getString(cursor.getColumnIndex("extra")), type));
                            request.setProductOptions(gson.fromJson(cursor.getString(cursor.getColumnIndex("productOption")), type));
                            cartRequest.setProductData(request);
                            cartList.add(cartRequest);
                        } while (cursor.moveToNext());

                        offlineCartRequestData.setOfflineCArtData(cartList);
                        offlineCartRequestData.setUrserId(AppSharedPref.getCustomerId(Cart.this));
                        addToOfflineCart(offlineDataBaseHandler, offlineCartRequestData);
                    } catch (SQLException e) {
                        cursor.close();
                        offlineDataBaseHandler.close();
                        e.printStackTrace();
                    }
                }
            });
            dialog.setCancelText(getString(R.string.after_some_time));
            dialog.setCancelClickListener(new SweetAlertDialog.OnSweetClickListener() {
                @Override
                public void onClick(SweetAlertDialog sweetAlertDialog) {
                    sweetAlertDialog.dismiss();
                    RetrofitCalls.getCartData(Cart.this, Cart.this);
                }
            });
            dialog.show();
            dialog.setCanceledOnTouchOutside(false);
            dialog.setCancelable(false);
        } else {
            RetrofitCalls.getCartData(Cart.this, Cart.this);
        }
    }

    protected void addToOfflineCart(final OfflineDataBaseHandler offlineDataBaseHandler, OfflineCartRequestData offlineCartData) {
        final SweetAlertDialog pDialog = new SweetAlertDialog(this, SweetAlertDialog.PROGRESS_TYPE);
        pDialog.getProgressHelper().setBarColor(Color.parseColor("#A5DC86"));
        pDialog.setTitleText(this.getString(R.string.dialog_adding));
        pDialog.setCancelable(false);
        pDialog.show();
        RetrofitCalls.addOfflineCartData(this, new Callback<AddToCartResponseModel>() {
            @Override
            public void onResponse(Call<AddToCartResponseModel> call, Response<AddToCartResponseModel> response) {
                AddToCartResponseModel model = response.body();
                pDialog.dismiss();
                if (model.getError()) {
                    Helper.showErrorToast(Cart.this, model.getMsg());
                    checkOfflineCartData();
                } else {
                    Helper.showSuccessToast(Cart.this, model.getMsg());
                    offlineDataBaseHandler.deleteCartData(AppSharedPref.getCustomerId(Cart.this));
                    if (model.getGId() != null) {
                        AppSharedPref.setCustomerId(Cart.this, model.getGId());
                    }
                    AppSharedPref.setCartCount(Cart.this, model.getProductTotal() + "");
                    updateCartItem(AppSharedPref.getCartCount(Cart.this), Cart.this);
                    // cart page api
                    RetrofitCalls.getCartData(Cart.this, Cart.this);
                }
            }

            @Override
            public void onFailure(Call<AddToCartResponseModel> call, Throwable t) {

            }
        }, offlineCartData);
    }

    @Override
    protected void onNewIntent(Intent intent) {
        Intent newIntent = getIntent();
        finish();
        startActivity(newIntent);
        super.onNewIntent(intent);
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {

        if (requestCode == INTENT_LOGIN) {
            if (resultCode == RESULT_OK) {
                Intent intent = new Intent(this, Checkout.class);
                Cart.cartObject = this;
                intent.putExtra("cartKey", "");
                startActivityForResult(intent, 1);
            }
        } else if (requestCode == INTENT_CHECKOUT) {
            Intent newIntent = getIntent();
            finish();
            startActivity(newIntent);
        }
        super.onActivityResult(requestCode, resultCode, data);
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        super.onCreateOptionsMenu(menu);
        menu.findItem(R.id.action_cart).setVisible(false);
        menu.findItem(R.id.action_bell).setVisible(false);
        menu.findItem(R.id.search).setVisible(false);
        menu.findItem(R.id.action_settings).setVisible(false);
        return true;
    }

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
    public void onResponse(Call<CartModel> call, Response<CartModel> response) {
        loadCartData(response.body());
    }

    @Override
    public void onFailure(Call<CartModel> call, Throwable t) {
        t.printStackTrace();
    }

    public void loadCartData(CartModel body) {
        mainCartModel = body;
        mCartBinding.setIsLoading(false);
        mCartBinding.setHandler(new CartActivityHandler(Cart.this));
//        if (!(new Gson().toJson(mainCartModel.getCart().getProducts()).toString().equalsIgnoreCase("[]"))) {
        if (mainCartModel.getCart() != null && mainCartModel.getCart().getProducts()!=null && !mainCartModel.getCart().getProducts().isEmpty()) {
            AppSharedPref.setCartCount(Cart.this, mainCartModel.getProductTotal() + "");
            mCartBinding.setIsEmpty(false);
            mCartBinding.setIsWallet(false);
            setCartData();
        } else {
            AppSharedPref.setCartCount(Cart.this, "0");
            mCartBinding.setIsEmpty(true);
            mCartBinding.setIsWallet(false);
            mCartBinding.llCheckout.setVisibility(View.GONE);
        }

//        } else {
//            AppSharedPref.setCartCount(Cart.this, "0");
//            mCartBinding.setIsEmpty(true);
//        }
    }

    private void setCartData() {
        boolean appliedCoupanFlag = false;
        if (mainCartModel.getCart().getAppliedPromotions() != null && mainCartModel.getCart().getAppliedPromotions().size() > 0) {
            appliedCoupanFlag = true;
            mCartBinding.promotionsRV.setLayoutManager(new LinearLayoutManager(this));
            mCartBinding.promotionsRV.setNestedScrollingEnabled(false);
            mCartBinding.promotionsRV.setAdapter(new AppliedPromotionsRVAdapter(this, mainCartModel.getCart().getAppliedPromotions()));
        }
        if (mainCartModel.getCart().getPendingCertificates() != null && mainCartModel.getCart().getPendingCertificates().size() > 0) {
            appliedCoupanFlag = true;
            mCartBinding.giftCodeRV.setLayoutManager(new LinearLayoutManager(this));
            mCartBinding.giftCodeRV.setNestedScrollingEnabled(false);
            mCartBinding.giftCodeRV.setAdapter(new AppliedGiftCertificateRVAdapter(this, mainCartModel.getCart().getPendingCertificates()));
        }
        mCartBinding.setAppliedCoupan(appliedCoupanFlag);
//        if (!AppSharedPref.getGiftCode(this).toString().equalsIgnoreCase(""))
//            mCartBinding.setCouponCode("\"" + AppSharedPref.getGiftCode(this) + "\"");
        AppSharedPref.setAfterCoupanCodeTotal(this, mainCartModel.getCart().getTotal() + "");

        mCartBinding.setData(mainCartModel);
        mCartBinding.productsRv.setLayoutManager(new LinearLayoutManager(Cart.this));
        if (!mainCartModel.getCart().getProducts().isEmpty()) {
            mCartBinding.llCheckout.setVisibility(View.VISIBLE);
            mCartBinding.productsRv.setAdapter(new CartRVAdapter(Cart.this, mainCartModel.getCart().getProducts()));
            setToolBarTitle(actionBar, getResources().getString(R.string.title_activity_Cart) + " (" + mainCartModel.getCart().getProducts().size() + ")");
            mCartBinding.tvProductsCount.setText(getString(R.string.products) + "(" + mainCartModel.getCart().getProducts().size() + ")");
        } else {
            mCartBinding.llCheckout.setVisibility(View.GONE);
        }
    }

}