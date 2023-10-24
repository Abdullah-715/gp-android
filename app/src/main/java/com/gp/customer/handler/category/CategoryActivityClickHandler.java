package com.gp.customer.handler.category;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;

import androidx.annotation.RequiresApi;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.core.content.res.ResourcesCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;

import android.util.Log;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.OvershootInterpolator;
import android.widget.ImageView;

import com.gp.customer.R;
import com.gp.customer.SweetAlertDialogUtil;
import com.gp.customer.activity.BaseActivity;
import com.gp.customer.activity.CategoryActivity;
import com.gp.customer.activity.FilterNavigation;
import com.gp.customer.activity.Sorter;
import com.gp.customer.activity.ViewProductSimple1;
import com.gp.customer.adapters.CategoryRVAdapter;
import com.gp.customer.connection.RetrofitCalls;
import com.gp.customer.databasehandler.OfflineDataBaseHandler;
import com.gp.customer.databinding.ItemProductGridViewBinding;
//import com.bressentials.smartapp.databinding.ItemProductListViewBinding;
import com.gp.customer.helper.AppSharedPref;
import com.gp.customer.helper.Helper;
import com.gp.customer.model.AddToCartResponseModel;
import com.gp.customer.model.category.CompanyData;
import com.gp.customer.model.category.Filter;
import com.gp.customer.model.category.FilterDataModel;
import com.gp.customer.model.category.Product;
import com.gp.customer.model.category.Sorting;
import com.gp.customer.model.requestmodel.AddToCartRequest;
import com.gp.customer.model.requestmodel.ProductData;
import com.gp.customer.utility.NetworkUtil;

import org.json.JSONArray;

import java.util.ArrayList;
import java.util.HashMap;

import cn.pedant.SweetAlert.SweetAlertDialog;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

import static com.gp.customer.handler.main.HomeProductImageClickHandler.ARG_REVEAL_START_LOCATION;

//import com.airbnb.lottie.LottieAnimationView;
//import com.airbnb.lottie.LottieComposition;
//import com.airbnb.lottie.OnCompositionLoadedListener;

/**
 * Created by ashwini.gupta on 18/3/17.
 */

public class CategoryActivityClickHandler implements Callback<AddToCartResponseModel> {
    private static final DecelerateInterpolator DECCELERATE_INTERPOLATOR = new DecelerateInterpolator();
    private static final AccelerateInterpolator ACCELERATE_INTERPOLATOR = new AccelerateInterpolator();
    private static final OvershootInterpolator OVERSHOOT_INTERPOLATOR = new OvershootInterpolator(4);
    public int LAYOUT_ITEM_GRID = 0;
    public int LAYOUT_ITEM_LIST = 1;
    Context mContext;
    SweetAlertDialog pDialog;
    private CategoryRVAdapter categoryRVAdapter;
    private Product mProduct;
    private ItemProductGridViewBinding gridholder;
    //    private ItemProductListViewBinding listHolder;
    private boolean isWishlist = false;
    private View view;

    public CategoryActivityClickHandler(Context context) {
        mContext = context;
    }

    public CategoryActivityClickHandler(Context context, ItemProductGridViewBinding gridholder, Product product, CategoryRVAdapter categoryRVAdapter) {
        mContext = context;
        this.gridholder = gridholder;
        mProduct = product;
        this.categoryRVAdapter = categoryRVAdapter;
    }


    public void onClickCategoryProductImage(View view, String productId, String productName) {
        Intent intent = new Intent(view.getContext(), ViewProductSimple1.class);
        intent.putExtra("idOfProduct", productId);
        intent.putExtra("nameOfProduct", productName);
        int[] startingLocation = new int[2];
        view.getLocationOnScreen(startingLocation);
        startingLocation[0] += view.getWidth() / 2;
        intent.putExtra(ARG_REVEAL_START_LOCATION, startingLocation);
        ((CategoryActivity) mContext).overridePendingTransition(0, 0);
        view.getContext().startActivity(intent);


    }

    public void onClickAddtocart(View view, final String productId, final String productName) {

        final JSONArray jsonArray = new JSONArray();
        if (!NetworkUtil.isOnline(mContext)) {
            SweetAlertDialog pDialog;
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
            isWishlist = false;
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

    public void onClickWishList(View view, String productId, String productName) {
//        if (gridholder != null)
//            animatePhotoLike(gridholder.vBgLike, gridholder.ivLike);
//        else if (listHolder != null)
//            animatePhotoLike(listHolder.vBgLike, listHolder.ivLike);

        onClickAddToWishlist(view.getContext(), productId);
    }

    private void animatePhotoLike(final View vBgLike, final View ivLike) {
        vBgLike.setVisibility(View.VISIBLE);
        ivLike.setVisibility(View.VISIBLE);
        vBgLike.setScaleY(0.1f);
        vBgLike.setScaleX(0.1f);
        vBgLike.setAlpha(1f);
        ivLike.setScaleY(0.1f);
        ivLike.setScaleX(0.1f);
        AnimatorSet animatorSet = new AnimatorSet();

        ObjectAnimator bgScaleYAnim = ObjectAnimator.ofFloat(vBgLike, "scaleY", 0.1f, 1f);
        bgScaleYAnim.setDuration(250);
        bgScaleYAnim.setInterpolator(DECCELERATE_INTERPOLATOR);
        ObjectAnimator bgScaleXAnim = ObjectAnimator.ofFloat(vBgLike, "scaleX", 0.1f, 1f);
        bgScaleXAnim.setDuration(250);
        bgScaleXAnim.setInterpolator(DECCELERATE_INTERPOLATOR);
        ObjectAnimator bgAlphaAnim = ObjectAnimator.ofFloat(vBgLike, "alpha", 1f, 0f);
        bgAlphaAnim.setDuration(250);
        bgAlphaAnim.setStartDelay(150);
        bgAlphaAnim.setInterpolator(DECCELERATE_INTERPOLATOR);

        ObjectAnimator imgScaleUpYAnim = ObjectAnimator.ofFloat(ivLike, "scaleY", 0.1f, 1f);
        imgScaleUpYAnim.setDuration(400);
        imgScaleUpYAnim.setInterpolator(DECCELERATE_INTERPOLATOR);
        ObjectAnimator imgScaleUpXAnim = ObjectAnimator.ofFloat(ivLike, "scaleX", 0.1f, 1f);
        imgScaleUpXAnim.setDuration(400);
        imgScaleUpXAnim.setInterpolator(DECCELERATE_INTERPOLATOR);

        ObjectAnimator imgScaleDownYAnim = ObjectAnimator.ofFloat(ivLike, "scaleY", 1f, 0f);
        imgScaleDownYAnim.setDuration(400);
        imgScaleDownYAnim.setInterpolator(ACCELERATE_INTERPOLATOR);
        ObjectAnimator imgScaleDownXAnim = ObjectAnimator.ofFloat(ivLike, "scaleX", 1f, 0f);
        imgScaleDownXAnim.setDuration(400);
        imgScaleDownXAnim.setInterpolator(ACCELERATE_INTERPOLATOR);

        animatorSet.playTogether(bgScaleYAnim, bgScaleXAnim, bgAlphaAnim, imgScaleUpYAnim, imgScaleUpXAnim);
        animatorSet.play(imgScaleDownYAnim).with(imgScaleDownXAnim).after(imgScaleUpYAnim);

        animatorSet.addListener(new AnimatorListenerAdapter() {
            @Override
            public void onAnimationEnd(Animator animation) {
                resetLikeAnimationState(vBgLike, ivLike);
            }
        });
        animatorSet.start();
    }

    private void resetLikeAnimationState(View vBgLike, View ivLike) {
        vBgLike.setVisibility(View.GONE);
        ivLike.setVisibility(View.GONE);
    }


    protected void onClickAddToWishlist(final Context context, String productId) {
        pDialog = new SweetAlertDialog(context, SweetAlertDialog.PROGRESS_TYPE);
        pDialog.getProgressHelper().setBarColor(Color.parseColor("#A5DC86"));
        pDialog.setTitleText(context.getString(R.string.dialog_adding));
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

    public void onClickCategoryViewSwitcher(View view) {
        try {
            final CategoryActivity obj = (CategoryActivity) mContext;

            if (obj.myAdapter.getViewType() == LAYOUT_ITEM_GRID) {
                obj.mBinding.myRecyclerView.setLayoutManager(new LinearLayoutManager(view.getContext()));
                obj.myAdapter.setType(LAYOUT_ITEM_LIST);
                ((ImageView) view).setImageDrawable(ResourcesCompat.getDrawable(view.getContext().getResources(), R.drawable.ic_grid_view, null));
                AppSharedPref.setGridView(obj, false);
            } else {
                obj.mBinding.myRecyclerView.setLayoutManager(new GridLayoutManager(view.getContext(), 2));
                obj.myAdapter.setType(LAYOUT_ITEM_GRID);
                ((ImageView) view).setImageDrawable(ResourcesCompat.getDrawable(view.getContext().getResources(), R.drawable.ic_list_view, null));
                AppSharedPref.setGridView(obj, true);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void onclickSortBy(View view, ArrayList<Sorting> sorting) {
        final CategoryActivity obj = (CategoryActivity) mContext;
        Bundle extras = obj.getIntent().getExtras();
        if (!extras.containsKey("isHomePage") || sorting.size() > 0) {
            Intent sortIntent = new Intent(view.getContext(), Sorter.class);
            sortIntent.putExtra("sortingLabels", sorting);
            ((CategoryActivity) mContext).startActivityForResult(sortIntent, CategoryActivity.INTENT_SORT_BY_REQUEST);
        } else {
            new SweetAlertDialog(mContext, SweetAlertDialog.ERROR_TYPE)
                    .setTitleText(mContext.getString(R.string.opps))
                    .setContentText(obj.getString(R.string.sorting_option_error))
                    .show();
        }
    }

    public void onClickShopBy(View v, ArrayList<Filter> filters) {
        final CategoryActivity obj = (CategoryActivity) mContext;
        final Context context = v.getContext();
        if (CategoryActivity.layernavigation == null) {
            Bundle extras = obj.getIntent().getExtras();
            if (extras.containsKey("company_id") || extras.containsKey("Varient_Id") || extras.containsKey("isHomePage")) {
                if (filters == null || filters.size() == 0) {
                    new SweetAlertDialog(context, SweetAlertDialog.ERROR_TYPE)
                            .setTitleText(context.getString(R.string.opps))
                            .setContentText(context.getString(R.string.no_filter_option_available))
                            .show();
                } else {
                    Intent filterIntent = new Intent(context.getApplicationContext(), FilterNavigation.class);
                    filterIntent.putExtra("filters", filters);
                    obj.startActivityForResult(filterIntent, CategoryActivity.INTENT_LAYERED_NAVIGATION_REQUEST);
                }
            } else {
                final SweetAlertDialog pDialog = new SweetAlertDialog(context, SweetAlertDialog.PROGRESS_TYPE);
                pDialog.setTitleText(context.getString(R.string.loading));
                pDialog.show();

                RetrofitCalls.getFilterData(mContext, new Callback<FilterDataModel>() {
                    @Override
                    public void onResponse(Call<FilterDataModel> call, Response<FilterDataModel> response) {
                        pDialog.dismiss();
                        if (response.body() != null) {
                            FilterDataModel filterDataModel = response.body();
                            if (filterDataModel.getError() != null) {
                                new SweetAlertDialog(context, SweetAlertDialog.ERROR_TYPE)
                                        .setTitleText(context.getString(R.string.opps))
                                        .setContentText(filterDataModel.getMessage())
                                        .show();
                            } else if (filterDataModel.getFilters().size() == 0) {
                                new SweetAlertDialog(context)
                                        .setTitleText(context.getString(R.string.opps))
                                        .setContentText(context.getString(R.string.no_filter_option_available))
                                        .show();
                            } else {
                                Intent filterIntent = new Intent(context.getApplicationContext(), FilterNavigation.class);
                                CategoryActivity.currencyCode = filterDataModel.getCurrency();
                                CategoryActivity.currencySymbol = filterDataModel.getCurrencySymbol();
                                filterIntent.putExtra("filters", filterDataModel.getFilters());
                                obj.startActivityForResult(filterIntent, CategoryActivity.INTENT_LAYERED_NAVIGATION_REQUEST);
                            }
                        }
                    }

                    @Override
                    public void onFailure(Call<FilterDataModel> call, Throwable t) {

                    }
                }, extras.getString("ID"));

            }
        } else {
            if (CategoryActivity.layernavigation.size() == 0)
                new SweetAlertDialog(context)
                        .setTitleText(context.getString(R.string.opps))
                        .setContentText(context.getString(R.string.no_filter_option_available))
                        .show();
            else {
                Intent filterIntent = new Intent(context.getApplicationContext(), FilterNavigation.class);
                filterIntent.putExtra("filters", CategoryActivity.layernavigation);
                obj.startActivityForResult(filterIntent, CategoryActivity.INTENT_LAYERED_NAVIGATION_REQUEST);
            }
        }
    }

    @RequiresApi(api = Build.VERSION_CODES.KITKAT)
    public void onClickVendorData(View view, CompanyData companyData) {
        Fragment newFragment;
        try {
            Class fragmentClass = ((CategoryActivity) mContext).mSmartApplication.vendorProfile();
            Log.d("fragmentClass---->", fragmentClass + "");
            newFragment = (Fragment) fragmentClass.newInstance();
            Bundle args = new Bundle();
            args.putString("company_id", companyData.getCompanyId());
            FragmentTransaction transaction = ((CategoryActivity) mContext).getSupportFragmentManager().beginTransaction();
            newFragment.setArguments(args);
            transaction.add(R.id.main_content, newFragment, "VendorProfile");
            transaction.addToBackStack("VendorProfile");
            transaction.commit();
        } catch (InstantiationException | IllegalAccessException e) {
            e.printStackTrace();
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
                if (!isWishlist) {
                    AppSharedPref.setCartCount(mContext, responseModel.getProductTotal() + "");
                    ((BaseActivity) mContext).updateCartItem(AppSharedPref.getCartCount(mContext), mContext);
                } else if (mProduct != null && categoryRVAdapter != null) {
                    mProduct.setProductInWishlist(true);
                    categoryRVAdapter.notifyDataSetChanged();
                }
            }
        }

    }

    @Override
    public void onFailure(Call<AddToCartResponseModel> call, Throwable t) {
        t.printStackTrace();
    }
}
