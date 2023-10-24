package com.gp.customer.handler.main;

import android.content.Intent;
import android.graphics.Color;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;

import com.gp.customer.R;
import com.gp.customer.SweetAlertDialogUtil;
import com.gp.customer.activity.CategoryActivity;
import com.gp.customer.activity.MainActivity;
import com.gp.customer.activity.ViewProductSimple1;
import com.gp.customer.connection.RetrofitCalls;
import com.gp.customer.databinding.GridhomeBinding;
import com.gp.customer.helper.AppSharedPref;
import com.gp.customer.model.AddToCartResponseModel;
import com.gp.customer.model.main.ProductList;
import com.gp.customer.model.requestmodel.AddToCartRequest;
import com.gp.customer.model.requestmodel.ProductData;

import java.util.HashMap;

import cn.pedant.SweetAlert.SweetAlertDialog;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;


public class HomeProductImageClickHandler implements Callback<AddToCartResponseModel> {
    public static final String ARG_REVEAL_START_LOCATION = "reveal_start_location";
    MainActivity mContext;
    GridhomeBinding binding;
    boolean isWishlist = false;
    SweetAlertDialog pDialog;
    View view;

    public HomeProductImageClickHandler(MainActivity context, GridhomeBinding myBinder) {
        mContext = context;
        binding = myBinder;
    }

    public HomeProductImageClickHandler(MainActivity context) {
        mContext = context;
    }

    public void onClickHomeProductImage(View view, ProductList eachProduct) {
        Intent intent = new Intent(view.getContext(), ViewProductSimple1.class);
        intent.putExtra("idOfProduct", eachProduct.getProductId());
        intent.putExtra("nameOfProduct", eachProduct.getProduct());
        intent.putExtra("productImage", eachProduct.getImages().get(0));
//        final View v = binding.productImage;
//        ActivityOptionsCompat options = ActivityOptionsCompat.
//                makeSceneTransitionAnimation(mContext, v, "profile");
        int[] startingLocation = new int[2];
        view.getLocationOnScreen(startingLocation);
        startingLocation[0] += view.getWidth() / 2;
        intent.putExtra(ARG_REVEAL_START_LOCATION, startingLocation);
        view.getContext().startActivity(intent); //, options.toBundle()
        mContext.overridePendingTransition(0, 0);
    }

    public void onClickSignINHandler() {

    }


    public void onClickViewALL(String title, String pageId) {
        Log.d("TAG", "onClickViewALL: " + title);
        Intent intent = new Intent(mContext, CategoryActivity.class);
        intent.putExtra("homePageId", pageId);
        intent.putExtra("title", title);
        intent.putExtra("isHomePage", true);
        mContext.startActivity(intent);
    }

    public void onClickWishList(View view, String productId, String product) {
        this.view = view;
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
            RetrofitCalls.addToWishlistPost(mContext, this, cartRequest);
        else
            RetrofitCalls.addToWishlistPut(mContext, this, cartRequest);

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
                ((ImageView) view).setImageDrawable(mContext.getResources().getDrawable(R.drawable.ic_wishlist));
//                if (!isWishlist) {
//                    AppSharedPref.setCartCount(mContext, responseModel.getProductTotal() + "");
//                    ((BaseActivity) mContext).updateCartItem(AppSharedPref.getCartCount(mContext), mContext);
//                }
//                else if (mProduct != null && categoryRVAdapter != null) {
//                    mProduct.setProductInWishlist(true);
//                    categoryRVAdapter.notifyDataSetChanged();
//                }
            }
        }

    }

    @Override
    public void onFailure(Call<AddToCartResponseModel> call, Throwable t) {
        t.printStackTrace();
    }
//    public void onClickWishListLottie(final View view){
//        ((LottieAnimationView) view).playAnimation();
////        LottieComposition.Factory.fromAssetFileName(view.getContext(), "TwitterHeart.json", new OnCompositionLoadedListener() {
////            @Override
////            public void onCompositionLoaded(LottieComposition composition) {
////                ((LottieAnimationView) view).setComposition(composition);
////                ((LottieAnimationView) view).playAnimation();
////            }
////        });
//
//    }

}
