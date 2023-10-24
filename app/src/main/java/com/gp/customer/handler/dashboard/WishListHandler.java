package com.gp.customer.handler.dashboard;

import android.app.AlertDialog;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Color;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;

import android.view.View;

import com.gp.customer.R;
import com.gp.customer.SweetAlertDialogUtil;
import com.gp.customer.activity.BaseActivity;
import com.gp.customer.activity.ViewProductSimple1;
import com.gp.customer.connection.RetrofitCalls;
import com.gp.customer.databasehandler.OfflineDataBaseHandler;
import com.gp.customer.helper.AppSharedPref;
import com.gp.customer.helper.Helper;
import com.gp.customer.model.AddToCartResponseModel;
import com.gp.customer.model.NormalResponse;
import com.gp.customer.model.requestmodel.AddToCartRequest;
import com.gp.customer.model.requestmodel.ProductData;
import com.gp.customer.model.wishlist.WishlistData;
import com.gp.customer.model.wishlist.WishlistModel;
import com.gp.customer.utility.NetworkUtil;

import org.json.JSONArray;

import java.util.HashMap;
import java.util.List;

import cn.pedant.SweetAlert.SweetAlertDialog;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

import static com.gp.customer.handler.main.HomeProductImageClickHandler.ARG_REVEAL_START_LOCATION;

/**
 * Created by ashwini.gupta on 26/7/17.
 */

public class WishListHandler implements Callback<AddToCartResponseModel> {
    private final WishlistModel wishlistModel;
    Context mContext;
    RecyclerView.Adapter rvAdapter;
    List<WishlistData> wishlistDataList;
    private ProgressDialog progress;
    private SweetAlertDialog pDialog;
    private boolean isWishlist;

    public WishListHandler(Context context, RecyclerView.Adapter rvAdapter, WishlistModel wishlistModel) {
        mContext = context;
        this.rvAdapter = rvAdapter;
        wishlistDataList = wishlistModel.getWishlistData();
        this.wishlistModel = wishlistModel;
    }

    public void onClickNameAndImage(View view, String productId, String productName) {
        Intent intent = new Intent(mContext, ViewProductSimple1.class);
        intent.putExtra("idOfProduct", productId);
        intent.putExtra("nameOfProduct", productName);
        int[] startingLocation = new int[2];
        view.getLocationOnScreen(startingLocation);
        startingLocation[0] += view.getWidth() / 2;
        intent.putExtra(ARG_REVEAL_START_LOCATION, startingLocation);
        ((AppCompatActivity) view.getContext()).overridePendingTransition(0, 0);
        mContext.startActivity(intent);
    }

    public void onClickDeleteItem(View view, final String itemId, final int position) {
        AlertDialog.Builder alert = new AlertDialog.Builder(mContext);
        alert.setPositiveButton(mContext.getString(android.R.string.ok), new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                dialog.dismiss();
                progress = ProgressDialog.show(mContext, mContext.getString(R.string.please_wait),
                        mContext.getString(R.string.updating_wishlist), true);
                progress.setCanceledOnTouchOutside(false);
                deleteWishlistItem(itemId, position);

            }
        });
        alert.setNegativeButton(mContext.getString(android.R.string.cancel), new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                dialog.dismiss();

            }
        });
        alert.setMessage(mContext.getString(R.string.add_to_wishlist_ques)).show();
    }

    public void deleteWishlistItem(final String itemId, final int position) {
        RetrofitCalls.deleteWishlistItem(mContext, new Callback<NormalResponse>() {
            @Override
            public void onResponse(Call<NormalResponse> call, Response<NormalResponse> response) {
                progress.dismiss();
                if (response.body() != null) {
                    NormalResponse normalResponse = response.body();
                    SweetAlertDialogUtil dialog = new SweetAlertDialogUtil(mContext);
                    if (normalResponse.getError() || !normalResponse.getSuccess()) {
                        dialog.errorType(null, normalResponse.getMessage());
                    } else {
                        dialog.successType(null, mContext.getString(R.string.successful_delete_item));
                        wishlistDataList.remove(position);
                        rvAdapter.notifyDataSetChanged();
                        if (wishlistDataList.size() == 0)
                            wishlistModel.setWishListSize(0);
                    }
                } else {
                    Helper.showErrorToast(mContext, mContext.getString(R.string.sorry_server_error));
                }
            }

            @Override
            public void onFailure(Call<NormalResponse> call, Throwable t) {
                progress.dismiss();
                Helper.showErrorToast(mContext, mContext.getString(R.string.sorry_server_error));
                t.printStackTrace();
            }
        }, itemId);
    }

    public void onClickAddtocart(View view, final String productId, final String productName) {

        final JSONArray jsonArray = new JSONArray();
        if (!NetworkUtil.isOnline(mContext)) {
            pDialog = new SweetAlertDialog(mContext, SweetAlertDialog.NORMAL_TYPE);
            pDialog.setTitleText(mContext.getString(R.string.offline_title));
            pDialog.setContentText(mContext.getString(R.string.offline_cart_alert));
            pDialog.setConfirmClickListener(new SweetAlertDialog.OnSweetClickListener() {
                @Override
                public void onClick(SweetAlertDialog sweetAlertDialog) {
                    sweetAlertDialog.dismissWithAnimation();
                    new OfflineDataBaseHandler(mContext).updateOfflineCartDB(AppSharedPref.getCustomerId(mContext), productId, productName, jsonArray.toString(), jsonArray.toString(), 1);
                    Helper.showSuccessToast(mContext, mContext.getString(R.string.success_msg_offline_cart));
                }
            });
            pDialog.setCancelText(mContext.getString(R.string.cancel));
            pDialog.setCancelClickListener(new SweetAlertDialog.OnSweetClickListener() {
                @Override
                public void onClick(SweetAlertDialog sweetAlertDialog) {
                    sweetAlertDialog.dismiss();
                }
            });
            pDialog.setCanceledOnTouchOutside(false);
            pDialog.setCancelable(false);
            pDialog.show();
        } else {
            pDialog = new SweetAlertDialog(mContext, SweetAlertDialog.PROGRESS_TYPE);
            pDialog.getProgressHelper().setBarColor(Color.parseColor("#A5DC86"));
            pDialog.setTitleText(mContext.getString(R.string.dialog_adding));
            pDialog.setCancelable(false);
            pDialog.show();
            isWishlist = true;
            ProductData request = new ProductData();
            request.setAmount("1");
            request.setProductId(productId);
            request.setExtra(new HashMap<String, String>());
            request.setProductOptions(new HashMap<String, String>());
            AddToCartRequest cartRequest = new AddToCartRequest();
            cartRequest.setProductData(request);
            if (AppSharedPref.getCustomerId(mContext).equalsIgnoreCase(""))
                RetrofitCalls.addToCartPost(mContext, this, cartRequest);
            else
                RetrofitCalls.addToCartPut(mContext, this, cartRequest);
        }
    }

    @Override
    public void onResponse(Call<AddToCartResponseModel> call, Response<AddToCartResponseModel> response) {
        if (response.isSuccessful()) {
            if (pDialog != null)
                pDialog.dismiss();

            AddToCartResponseModel responseModel = response.body();
            if (responseModel.getError()) {
//                if (!isWishlist)
                new SweetAlertDialogUtil(mContext).errorType(mContext.getString(R.string.opps), responseModel.getMsg());
//                else
//                    Helper.showErrorToast(mContext, responseModel.getMsg());
            } else {
                if (responseModel.isWarning()) {
                    new SweetAlertDialogUtil(mContext).warningType(mContext.getString(R.string.success), responseModel.getMsg());

                } else {
                    new SweetAlertDialogUtil(mContext).successType(mContext.getString(R.string.success), responseModel.getMsg());
                }
                if (responseModel.getGId() != null) {
                    AppSharedPref.setCustomerId(mContext, responseModel.getGId());
                }
//                if (!isWishlist) {
                AppSharedPref.setCartCount(mContext, responseModel.getProductTotal() + "");
                ((BaseActivity) mContext).updateCartItem(AppSharedPref.getCartCount(mContext), mContext);
////                } /*else if (mProduct != null && categoryRVAdapter != null) {
//                    mProduct.setProductInWishlist(true);
//                    categoryRVAdapter.notifyDataSetChanged();
//                }*/
            }
        }

    }

    @Override
    public void onFailure(Call<AddToCartResponseModel> call, Throwable t) {
        t.printStackTrace();
    }
}
