package com.gp.customer.handler;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.os.Build;

import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import android.util.Log;
import android.view.View;

import com.gp.customer.R;
import com.gp.customer.SweetAlertDialogUtil;
import com.gp.customer.activity.AllReviews;
import com.gp.customer.activity.CategoryActivity;
import com.gp.customer.activity.ViewProductSimple1;
import com.gp.customer.connection.RetrofitCalls;
import com.gp.customer.fragments.ProductDescriptionFragment;
import com.gp.customer.fragments.ProductFeaturedFragment;
import com.gp.customer.helper.AppSharedPref;
import com.gp.customer.helper.Helper;
import com.gp.customer.model.AddToCartResponseModel;
import com.gp.customer.model.Comments;
import com.gp.customer.model.ProductFeature;
import com.gp.customer.model.ViewProductSimpleModel;
import com.gp.customer.model.category.Product;
import com.gp.customer.model.requestmodel.AddToCartRequest;
import com.gp.customer.model.requestmodel.ProductData;

import java.util.HashMap;
import java.util.List;

import cn.pedant.SweetAlert.SweetAlertDialog;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;


public class ViewProductSimpleHandler implements Callback<AddToCartResponseModel> {

    SweetAlertDialog pDialog;
    private int productId;
    private Context mContext;
    private boolean isWishlist = false;
    private int qtyOfproduct;
    private long mLastClickTime = 0;

    public ViewProductSimpleHandler(Context context, int productId) {
        mContext = context;
        this.productId = productId;
    }

    public ViewProductSimpleHandler(Context mContext) {
        this.mContext = mContext;
    }

    public void onClickDescription(@SuppressWarnings("UnusedParameters") View view, String description) {
        FragmentManager fragmentManager = ((ViewProductSimple1) mContext).getSupportFragmentManager();
        FragmentTransaction fragmentTransaction = fragmentManager.beginTransaction();
        fragmentTransaction.setCustomAnimations(android.R.anim.slide_in_left, android.R.anim.slide_out_right, android.R.anim.slide_in_left, android.R.anim.slide_out_right);
        fragmentTransaction.add(android.R.id.content, ProductDescriptionFragment.newInstance(description));
        fragmentTransaction.addToBackStack(ViewProductSimple1.class.getSimpleName() + "backstack");
        fragmentTransaction.commit();
    }

    public void onClickFeatured(@SuppressWarnings("UnusedParameters") View view, List<ProductFeature> feature) {
        FragmentManager fragmentManager = ((ViewProductSimple1) mContext).getSupportFragmentManager();
        FragmentTransaction fragmentTransaction = fragmentManager.beginTransaction();
        fragmentTransaction.setCustomAnimations(android.R.anim.fade_in, android.R.anim.fade_out, android.R.anim.slide_in_left, android.R.anim.slide_out_right);
        fragmentTransaction.add(android.R.id.content, ProductFeaturedFragment.newInstance(feature));
        fragmentTransaction.addToBackStack(ViewProductSimple1.class.getSimpleName() + "backstack");
        fragmentTransaction.commit();
    }

    public void onClickReview(@SuppressWarnings("UnusedParameters") View view, Comments review, boolean allowReview) {
        Intent intent = new Intent(mContext, AllReviews.class);
        if (review != null)
            intent.putExtra("type", review.getType());
        else {
            intent.putExtra("type", "");
        }
        intent.putExtra("productId", productId);
        intent.putExtra("allowReview", allowReview);
        mContext.startActivity(intent);
    }

    public void onClickSharedProduct(View view, ViewProductSimpleModel product) {
        String productUrl = "";
        if (product.getProductUrl().contains("?")) {
            productUrl = product.getProductUrl() + "&productId=" + product.getProductId() + "&productName=" + product.getProduct();
        } else {
            productUrl = product.getProductUrl() + "?productId=" + product.getProductId() + "&productName=" + product.getProduct();
        }
        Log.d("TAG", "onClickSharedProduct: " + productUrl);
        Intent sendIntent = new Intent();
        sendIntent.setAction(Intent.ACTION_SEND);
        sendIntent.putExtra(Intent.EXTRA_TEXT, productUrl);
        view.setEnabled(false);
        sendIntent.setType("text/plain");
        sendIntent.setFlags(Intent.FLAG_ACTIVITY_NO_HISTORY);
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP_MR1) {
            ((ViewProductSimple1) view.getContext()).startActivityForResult(Intent.createChooser(sendIntent, "Choose an Action:", null), ViewProductSimple1.INTENTCHECK);
        } else {
            ((ViewProductSimple1) view.getContext()).startActivityForResult(sendIntent, ViewProductSimple1.INTENTCHECK);
        }
    }

    public void onClickAddToWishListTV(View view) {
        isWishlist = true;
        ((ViewProductSimple1) mContext).addToCart(isWishlist, false);
    }


    public void onClickAddQuantity(View view, ViewProductSimpleModel model, int quantityAvailable) {
        if (model.getProductType().equalsIgnoreCase("P")) {
            if ((quantityAvailable == -1 || Integer.parseInt(model.getQuantity()) + model.getQtyStep() <= quantityAvailable)/* || model.getStockTracking().equals(ApplicationConstant.StockTracking.DO_NOT_TRACK)*/) {
                model.setQuantity(Integer.parseInt(model.getQuantity()) + model.getQtyStep());
            } else {
                Helper.showErrorToast(mContext, mContext.getString(R.string.more_product_quantity_error));
            }
        } else if (model.getProductType().equalsIgnoreCase("C")) {
            if ((Integer.parseInt(model.getQuantity()) + model.getQtyStep() <= quantityAvailable)/* || model.getStockTracking().equals(ApplicationConstant.StockTracking.DO_NOT_TRACK)*/) {
                model.setQuantity(Integer.parseInt(model.getQuantity()) + model.getQtyStep());
            } else {
                Helper.showErrorToast(mContext, mContext.getString(R.string.more_product_quantity_error));
            }
        }

    }

    public void onClickSubQuantity(View view, ViewProductSimpleModel model, int quantityAvailable) {

        if (model.getProductType().equalsIgnoreCase("P")) {
            if (model.getMinQty() != 0 && Integer.parseInt(model.getQuantity()) - model.getQtyStep() >= model.getMinQty()) {
                model.setQuantity(Integer.parseInt(model.getQuantity()) - model.getQtyStep());
            } else {
                Helper.showErrorToast(mContext, mContext.getString(R.string.min_qty_error));
            }
        } else if (model.getProductType().equalsIgnoreCase("C")) {
            if (model.getMinQty() != 0 && Integer.parseInt(model.getQuantity()) - model.getQtyStep() >= model.getMinQty()) {
                model.setQuantity(Integer.parseInt(model.getQuantity()) - model.getQtyStep());
            } else {
                Helper.showErrorToast(mContext, mContext.getString(R.string.min_qty_error));
            }
        }
    }

    public void onClickVendorName(View view, String vendorName, String vendorId) {
        Intent i = new Intent(mContext, CategoryActivity.class);
        i.putExtra("company_id", vendorId);
        i.putExtra("vendor_name", vendorName);
        mContext.startActivity(i);
    }

    public void onClickAddToCartTv(View v, Product product) {
        try {
            pDialog = new SweetAlertDialog(mContext, SweetAlertDialog.PROGRESS_TYPE);
            pDialog.getProgressHelper().setBarColor(Color.parseColor("#A5DC86"));
            pDialog.setTitleText(mContext.getString(R.string.dialog_adding));
            pDialog.setCancelable(false);
            pDialog.show();
            isWishlist = false;
            ProductData request = new ProductData();
            request.setAmount("1");
            request.setProductId(product.getProductId());
            request.setExtra(new HashMap<String, String>());
            request.setProductOptions(new HashMap<String, String>());
            AddToCartRequest cartRequest = new AddToCartRequest();
            cartRequest.setProductData(request);

            if (AppSharedPref.getCustomerId(mContext).equalsIgnoreCase(""))
                RetrofitCalls.addToCartPost(mContext, this, cartRequest);
            else
                RetrofitCalls.addToCartPut(mContext, this, cartRequest);


        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void onResponse(Call<AddToCartResponseModel> call, Response<AddToCartResponseModel> response) {
        if (response.isSuccessful()) {
            if (pDialog != null)
                pDialog.dismiss();
            AddToCartResponseModel responseModel = response.body();
            if (responseModel.getError()  /*|| !responseModel.getSuccess()*/) {
                new SweetAlertDialogUtil(mContext).errorType(mContext.getResources().getString(R.string.opps), responseModel.getMsg());
            } else {

                if (responseModel.isWarning())
                    new SweetAlertDialogUtil(mContext).warningType(mContext.getResources().getString(R.string.opps), responseModel.getMsg());
                else
                    new SweetAlertDialogUtil(mContext).successType(mContext.getResources().getString(R.string.success), responseModel.getMsg());


                if (responseModel.getGId() != null) {
                    AppSharedPref.setCustomerId(mContext, responseModel.getGId());
                }
                AppSharedPref.setCartCount(mContext, responseModel.getProductTotal().toString());
                Log.d("TAG", "onResponse: " + responseModel.getProductTotal().toString());
                ((ViewProductSimple1) mContext).updateCartItem(responseModel.getProductTotal().toString(), mContext);
            }
        }
    }

    @Override
    public void onFailure(Call<AddToCartResponseModel> call, Throwable t) {
        t.printStackTrace();
    }
}
