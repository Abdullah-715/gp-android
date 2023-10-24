/*
EDIT History:
 */
package com.gp.customer.activity;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.ProgressDialog;
import android.app.SearchManager;
import android.content.Intent;

import androidx.databinding.DataBindingUtil;

import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.os.Bundle;

import com.google.android.material.snackbar.Snackbar;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.appcompat.app.ActionBar;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.OnScrollListener;

import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.ImageView;
import android.widget.Toast;

import com.airbnb.lottie.LottieAnimationView;
import com.gp.customer.R;
import com.gp.customer.adapters.CategoryRVAdapter;
import com.gp.customer.connection.RetrofitCalls;
import com.gp.customer.connection.RetrofitCustomCallback;
import com.gp.customer.databinding.ActivityCategoryBinding;
import com.gp.customer.handler.category.CategoryActivityClickHandler;
import com.gp.customer.helper.AppSharedPref;
import com.gp.customer.helper.LinearSpacesItemDecoration;
import com.gp.customer.model.category.CategoryModel;
import com.gp.customer.model.category.Filter;
import com.gp.customer.model.category.Product;
import com.gp.customer.utility.Utils;
import com.google.gson.Gson;

import org.json.JSONObject;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class CategoryActivity extends BaseActivity implements Callback<CategoryModel>, RetrofitCustomCallback.RetrofitCallback {
    public static final int INTENT_LAYERED_NAVIGATION_REQUEST = 1;
    public static final int INTENT_SORT_BY_REQUEST = 2;
    static public ArrayList<Filter> layernavigation;
    public static String currencyCode;
    public static String currencySymbol;
    public static HashMap<String, String> filterDataHashMap;
    static int isFilterClick = 0;
    public CategoryRVAdapter myAdapter;
    public int totalItems;
    public ProgressDialog mCategoryActivityConnectionProgressBar;
    public ActivityCategoryBinding mBinding;
    protected int pageNumber = 1;
    protected Toast mToast;
    String featuresHash;
    private String categoryId;
    private RecyclerView recyclerView;
    private ImageView viewSwticherImageView;
    private String searchQuery = "";
    private boolean loading = false;
    //    private SharedPreferences categoryViewShared;
    private String sortType = "";
    private String sortOrder = "";
    private Bundle extras;
    private String companyId;
    private Fragment newFragment;
    private boolean isOnCreateCall = false;
    private CategoryModel categoryMainObject;
    private String homePageId;

    @Override
    protected void onResume() {
        if (itemCart != null) {
            LayerDrawable icon = (LayerDrawable) itemCart.getIcon();
            Utils.setBadgeCount(this, icon, AppSharedPref.getCartCount(this));
        }
        super.onResume();
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        initialize();
    }


    @Override
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
//        if (!isOnCreateCall)
        initialize();
//        else
//            isOnCreateCall = false;
    }

    @Override
    public void onBackPressed() {
        super.onBackPressed();
        if (extras != null && extras.containsKey("isNotification")) {
            Intent i = new Intent(CategoryActivity.this, MainActivity.class);
            i.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
            startActivity(i);
        }
    }

    private void callMainCategoryDataConnection() {
        searchQuery = searchQuery.replace(" ", "%20");
        if (!searchQuery.isEmpty()) {
            RetrofitCalls.getSearchData(this, this, this, categoryId, pageNumber, sortType, sortOrder, searchQuery);
        } else if (extras.containsKey("company_id")) {
            RetrofitCalls.getVendorStore(this, this, companyId, pageNumber, sortType, sortOrder, featuresHash);
        } else if (extras.containsKey("Varient_Id")) {
            RetrofitCalls.getBrandData(this, this, this, extras.getString("Varient_Id"), pageNumber, sortType, sortOrder, featuresHash);
        } else if (extras.containsKey("homePageId")) {
            RetrofitCalls.getHomePageProduct(this, this, this, extras.getString("homePageId"), pageNumber, sortType, sortOrder, featuresHash);
        } else {
            RetrofitCalls.getCategoryData(this, this, this, categoryId, pageNumber, sortType, sortOrder, featuresHash);
        }
    }

    public void getResponseLazyLoad(CategoryModel backresult) {
        mBinding.listcategoryRequestBar.setVisibility(View.GONE);
        CategoryModel lazyCategoryModel;
        lazyCategoryModel = backresult;
        if (extras.containsKey("homePageId")) {
            totalItems = totalItems + backresult.getHomepageProducts().getProducts().size();
            myAdapter.addAll(backresult.getHomepageProducts().getProducts());
        } else {
            totalItems = totalItems + backresult.getProducts().size();
            myAdapter.addAll(lazyCategoryModel.getProducts());
        }
        myAdapter.notifyDataSetChanged();
        loading = false;
    }

    private void initialize() {
        isOnCreateCall = true;
        mBinding = DataBindingUtil.setContentView(CategoryActivity.this, R.layout.activity_category);
        LottieAnimationView lottieAnimationView = findViewById(R.id.progress_bar_empty_fragment);
        lottieAnimationView.setImageAssetsFolder("images/grid_loading");
//        if (AppSharedPref.isGridView(this))
        lottieAnimationView.setAnimation("grid.json");
//        else
//            lottieAnimationView.setAnimation("list.json");
//        lottieAnimationView.setLo
        setSupportActionBar(mBinding.toolbar);
        ActionBar actionBar = getSupportActionBar();
        if (actionBar != null) {
            actionBar.setDisplayHomeAsUpEnabled(true);
        }
        recyclerView = mBinding.myRecyclerView;
        isFilterClick = 0;
        layernavigation = null;
        filterDataHashMap = new HashMap<>();
        extras = getIntent().getExtras();
        String title = "";
        mBinding.categoryToolBar.setVisibility(View.GONE);
        if (extras != null) {
            getIntent();
            if (extras.containsKey("isNotification")) {
                deleteNotificationIdFromDataBase(extras.getString("notificationId"));
                title = extras.getString("CATEGORY_NAME");
            } else if (extras.containsKey("company_id")) {
                title = extras.getString("vendor_name");
                companyId = extras.getString("company_id");
                findViewById(R.id.vendorLayout).setVisibility(View.VISIBLE);
            } else
                /*In case of Search by user*/

                if (Intent.ACTION_SEARCH.equals(getIntent().getAction())) {
                    title = searchQuery = getIntent().getStringExtra(SearchManager.QUERY);
                    findViewById(R.id.shop_by_button_layout).setVisibility(View.GONE);
                } else if (extras.containsKey("Varient_Id")) {
                    title = extras.getString("Varient_Name");
                    findViewById(R.id.shop_by_button_layout).setVisibility(View.GONE);
                    /*In case of calling category by user*/
                } else if (extras.containsKey("isHomePage")) {
                    title = extras.getString("title");
                    homePageId = extras.getString("homePageId");
                } else {
                    categoryId = extras.getString("ID");
                    title = extras.getString("CATEGORYNAME");
                }
            setTitle(title);
            setToolBarTitle(actionBar, title);
            try {
                callMainCategoryDataConnection();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
//        setTitle("");
//        setToolBarTitle(actionBar, "");
//        configShared = getSharedPreferences("configureView", MODE_PRIVATE);

        viewSwticherImageView = mBinding.viewSwitcher;
        AppSharedPref.setGridView(this, true);
        LinearLayoutManager mLayoutManager;
//        if (AppSharedPref.isGridView(this)) {
        mLayoutManager = new GridLayoutManager(this, 2);
//            viewSwticherImageView.setImageDrawable(ResourcesCompat.getDrawable(getResources(), R.drawable.ic_list_view, null));
//        }
//        else {
//            mLayoutManager = new LinearLayoutManager(this);
//            viewSwticherImageView.setImageDrawable(ResourcesCompat.getDrawable(getResources(), R.drawable.ic_grid_view, null));
//        }
        recyclerView.setLayoutManager(mLayoutManager);
        recyclerView.addItemDecoration(new LinearSpacesItemDecoration(1, true));
    }


    @TargetApi(Build.VERSION_CODES.KITKAT)
    public void vendorProfile(View v) {

        try {
            try {
                Class fragmentClass = mSmartApplication.vendorProfile();
                newFragment = (Fragment) fragmentClass.newInstance();
            } catch (InstantiationException | IllegalAccessException e) {
                e.printStackTrace();
            }
            Bundle args = new Bundle();
            args.putString("company_id", companyId);
            FragmentTransaction transaction = getSupportFragmentManager().beginTransaction();
            newFragment.setArguments(args);
            transaction.add(R.id.main_content, newFragment, "VendorProfile");
            transaction.addToBackStack("VendorProfile");
            transaction.commit();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    protected void addSellerData(JSONObject eachProduct, List<Product> products, int i) {
        // Overrided in marketplace and other add-ons.
    }


    public void home(View v) {
        Intent homeIntent = new Intent(this, MainActivity.class);
        homeIntent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
        startActivity(homeIntent);
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {

        if (requestCode == INTENT_LAYERED_NAVIGATION_REQUEST) {
            if (resultCode == Activity.RESULT_OK) {
                pageNumber = 1;
                totalItems = 0;
                mCategoryActivityConnectionProgressBar = ProgressDialog.show(CategoryActivity.this, null, getResources().getString(R.string.loading), true);
//                mBinding.notificationMessage.setVisibility(View.VISIBLE);
                featuresHash = getFeaturesHash();
                callMainCategoryDataConnection();
            }
        }
        if (requestCode == INTENT_SORT_BY_REQUEST) {
            if (resultCode == Activity.RESULT_OK) {
                pageNumber = 1;
                totalItems = 0;
                mCategoryActivityConnectionProgressBar = ProgressDialog.show(CategoryActivity.this, null, getResources().getString(R.string.loading), true);
//                mBinding.notificationMessage.setVisibility(View.VISIBLE);
                String[] sortData = data.getExtras().getStringArray("sortData");
                sortType = sortData[0];
                sortOrder = sortData[1];
                callMainCategoryDataConnection();
            }
        }
    }

    private String getFeaturesHash() {
        if (!filterDataHashMap.isEmpty()) {
            Object[] keys = filterDataHashMap.keySet().toArray();
            featuresHash = "";
            for (int i = 0; i < keys.length; i++) {
                if (i == 0)
                    featuresHash = filterDataHashMap.get(keys[i]);
                else
                    featuresHash = featuresHash.concat("_" + filterDataHashMap.get(keys[i]));
            }
            return featuresHash;
        }
        return null;
    }

    @Override
    public void onResponse(Call<CategoryModel> call, Response<CategoryModel> response) {
        if (response.body() == null || response.body().getError()) {
            Snackbar sb = getCustomSnackBar(findViewById(R.id.main_content), response.body().getMessage(), BaseActivity.MY_SNACK_DURATION);
            sb.setAction(getResources().getString(R.string.retry), new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    mCategoryActivityConnectionProgressBar = ProgressDialog.show(CategoryActivity.this, getResources().getString(R.string.please_wait),
                            getResources().getString(R.string.processing_request_response), true);
                    mCategoryActivityConnectionProgressBar.setCanceledOnTouchOutside(false);
                    callMainCategoryDataConnection();
                }
            });
        } else {
            categoryMainObject = response.body();
            afterResponse();
        }
        if (mCategoryActivityConnectionProgressBar != null)
            mCategoryActivityConnectionProgressBar.dismiss();
    }

    @Override
    public void onFailure(Call<CategoryModel> call, Throwable t) {
        t.printStackTrace();
    }

    @Override
    public void onSuccess(String response) {
        categoryMainObject = new Gson().fromJson(response, CategoryModel.class);
        afterResponse();
    }

    public void afterResponse() {
        try {
            if (mCategoryActivityConnectionProgressBar != null)
                mCategoryActivityConnectionProgressBar.dismiss();
            mBinding.setHandler(new CategoryActivityClickHandler(CategoryActivity.this));
            mBinding.setModelObj(categoryMainObject);
            mBinding.setContext(this);
            mBinding.executePendingBindings();
            myAdapter = null;//
            List<Product> products;
            if (categoryMainObject.getHomepageProducts() != null) {
                products = categoryMainObject.getHomepageProducts().getProducts();
//                Params params = new Params();
//                params.setTotalItems(products.size() + "");
//                categoryMainObject.setParams(categoryMainObject);
            } else {
                products = categoryMainObject.getProducts();
            }
            if (products != null && products.size() > 0) {
                mBinding.emptyView.emptyContent.setVisibility(View.GONE);
                mBinding.notificationMessage.setVisibility(View.GONE);
                mBinding.categoryToolBar.setVisibility(View.VISIBLE);
                recyclerView.setVisibility(View.VISIBLE);
                myAdapter = new CategoryRVAdapter(CategoryActivity.this, products);
                totalItems = totalItems + products.size();
                RecyclerView.ItemAnimator itemAnimator = new DefaultItemAnimator();
                itemAnimator.setAddDuration(1000);
                itemAnimator.setRemoveDuration(1000);
                recyclerView.setItemAnimator(itemAnimator);

                recyclerView.setAdapter(myAdapter);
                recyclerView.addOnScrollListener(new OnScrollListener() {

                    public void onScrollStateChanged(RecyclerView recyclerView, int newState) {
                        if (newState == RecyclerView.TOUCH_SLOP_PAGING || newState != RecyclerView.SCROLL_STATE_IDLE) {
                            hideViews();
                        } else {
                            mBinding.listCategoryContainer.animate().alpha(1.0f).translationY(0).setInterpolator(new DecelerateInterpolator(1)).start();
                            showViews();
                        }
                    }

                    @Override
                    public void onScrolled(RecyclerView recyclerView, int dx, int dy) {
                        super.onScrolled(recyclerView, dx, dy);
                        int lastCompletelyVisibleItemPosition = 0;
//                        if (AppSharedPref.isGridView(CategoryActivity.this)) {
//                            try {
                        lastCompletelyVisibleItemPosition = ((GridLayoutManager) recyclerView.getLayoutManager()).findLastVisibleItemPosition();
//                            } catch (Exception exception) {
//                                lastCompletelyVisibleItemPosition = ((LinearLayoutManager) recyclerView.getLayoutManager()).findLastVisibleItemPosition();
//                            }
//                        } else {
//                            try {
//                                lastCompletelyVisibleItemPosition = ((LinearLayoutManager) recyclerView.getLayoutManager()).findLastVisibleItemPosition();
//                            } catch (Exception exception) {
//                                lastCompletelyVisibleItemPosition = ((GridLayoutManager) recyclerView.getLayoutManager()).findLastVisibleItemPosition();
//                            }
//                        }
                        if (mToast != null)
                            mToast.setText((lastCompletelyVisibleItemPosition + 1) + getResources().getString(R.string.of_toast_for_no_of_item) + categoryMainObject.getParams().getTotalItems());
                        else
                            mToast = Toast.makeText(CategoryActivity.this, lastCompletelyVisibleItemPosition + 1 + getResources().getString(R.string.of_toast_for_no_of_item) + categoryMainObject.getParams().getTotalItems(), Toast.LENGTH_LONG);

                        if (dy > 5) {
                            mToast.show();
                        }

//                        if (lastCompletelyVisibleItemPosition == (Integer.parseInt(categoryMainObject.getParams().getTotalItems())) - 1)
//                            mBinding.categoryToolbarAbove.setVisibility(View.VISIBLE);
//                        else
//                            mBinding.categoryToolbarAbove.setVisibility(View.GONE);

                        try {
                            if (lastCompletelyVisibleItemPosition == totalItems - 1 && totalItems < (Integer.parseInt(categoryMainObject.getParams().getTotalItems()))) {
                                if (!loading) {
                                    mBinding.listcategoryRequestBar.setVisibility(View.VISIBLE);
                                    loading = true;
                                    pageNumber++;

                                    if (!searchQuery.isEmpty()) {
                                        RetrofitCalls.getSearchData(CategoryActivity.this, new Callback<CategoryModel>() {
                                            @Override
                                            public void onResponse(Call<CategoryModel> call, Response<CategoryModel> response) {
//
                                                if (response.body().getError()) {
                                                    Snackbar.make(findViewById(R.id.main_content), response.body().getMessage() + "", Snackbar.LENGTH_LONG)
                                                            .setAction("Action", null).show();

                                                } else {
                                                    getResponseLazyLoad(response.body());
                                                }
                                            }

                                            @Override
                                            public void onFailure(Call<CategoryModel> call, Throwable t) {
                                                t.printStackTrace();
                                            }
                                        }, null, categoryId, pageNumber, sortType, sortOrder, searchQuery);
                                    } else if (extras.containsKey("company_id")) {
                                        RetrofitCalls.getVendorStore(CategoryActivity.this, new Callback<CategoryModel>() {
                                            @Override
                                            public void onResponse(Call<CategoryModel> call, Response<CategoryModel> response) {
//
                                                if (response.body().getError()) {
                                                    Snackbar.make(findViewById(R.id.main_content), response.body().getMessage() + "", Snackbar.LENGTH_LONG)
                                                            .setAction("Action", null).show();

                                                } else {
                                                    getResponseLazyLoad(response.body());
                                                }
                                            }

                                            @Override
                                            public void onFailure(Call<CategoryModel> call, Throwable t) {
                                                t.printStackTrace();
                                            }
                                        }, companyId, pageNumber, sortType, sortOrder, featuresHash);
                                    } else if (extras.containsKey("Varient_Id")) {
                                        RetrofitCalls.getBrandData(CategoryActivity.this, new Callback<CategoryModel>() {
                                            @Override
                                            public void onResponse(Call<CategoryModel> call, Response<CategoryModel> response) {
//
                                                if (response.body().getError()) {
                                                    Snackbar.make(findViewById(R.id.main_content), response.body().getMessage() + "", Snackbar.LENGTH_LONG)
                                                            .setAction("Action", null).show();

                                                } else {
                                                    getResponseLazyLoad(response.body());
                                                }
                                            }

                                            @Override
                                            public void onFailure(Call<CategoryModel> call, Throwable t) {
                                                t.printStackTrace();
                                            }
                                        }, null, extras.getString("Varient_Id"), pageNumber, sortType, sortOrder, featuresHash);

                                    } else if (extras.containsKey("homePageId")) {
                                        RetrofitCalls.getHomePageProduct(CategoryActivity.this, new Callback<CategoryModel>() {
                                            @Override
                                            public void onResponse(Call<CategoryModel> call, Response<CategoryModel> response) {
//
                                                if (response.body().getError()) {
                                                    Snackbar.make(findViewById(R.id.main_content), response.body().getMessage() + "", Snackbar.LENGTH_LONG)
                                                            .setAction("Action", null).show();

                                                } else {
                                                    getResponseLazyLoad(response.body());
                                                }
                                            }

                                            @Override
                                            public void onFailure(Call<CategoryModel> call, Throwable t) {
                                                t.printStackTrace();
                                            }
                                        }, null, extras.getString("homePageId"), pageNumber, sortType, sortOrder, featuresHash);

                                    } else {
                                        RetrofitCalls.getCategoryData(CategoryActivity.this, new Callback<CategoryModel>() {
                                            @Override
                                            public void onResponse(Call<CategoryModel> call, Response<CategoryModel> response) {
//
                                                if (response.body().getError()) {
                                                    Snackbar.make(findViewById(R.id.main_content), response.body().getMessage() + "", Snackbar.LENGTH_LONG)
                                                            .setAction("Action", null).show();
                                                } else {
                                                    getResponseLazyLoad(response.body());
                                                }
                                            }

                                            @Override
                                            public void onFailure(Call<CategoryModel> call, Throwable t) {
                                                t.printStackTrace();
                                            }
                                        }, null, categoryId, pageNumber, sortType, sortOrder, featuresHash);
                                    }
                                }
                            }
                        } catch (NumberFormatException e) {
                            e.printStackTrace();
                            trackException(e, CategoryActivity.this);
                        }
                    }
                });

            } else {
                totalItems = 0;
                mBinding.emptyView.emptyContent.setVisibility(View.VISIBLE);
                mBinding.notificationMessage.setVisibility(View.VISIBLE);
                recyclerView.setVisibility(View.GONE);
                if (featuresHash == null)
                    mBinding.categoryToolBar.setVisibility(View.GONE);

//                mBinding.categoryToolbarAbove.setVisibility(View.GONE);
            }
            mBinding.listCategoryContainer.setVisibility(View.VISIBLE);
//                mBinding.categoryToolBar.setVisibility(View.VISIBLE);
            mBinding.progressBarEmptyFragment.setVisibility(View.GONE);


        } catch (Exception e) {
            e.printStackTrace();
            trackException(e, CategoryActivity.this);
        }
    }


    private void hideViews() {
//        // TODO (+mToolbar)  plus means  2 view forward ho jaye or not visible to user
//        mBinding.categoryToolBar.animate().alpha(0f).translationY(+mBinding.categoryToolBar.getHeight()).setInterpolator(new AccelerateInterpolator(1.4f)).setListener(new Animator.AnimatorListener() {
//            @Override
//            public void onAnimationStart(Animator animation) {
//            }
//
//            @Override
//            public void onAnimationEnd(Animator animation) {
//                mBinding.categoryToolBar.setVisibility(View.GONE);
//            }
//
//            @Override
//            public void onAnimationCancel(Animator animation) {
//            }
//
//            @Override
//            public void onAnimationRepeat(Animator animation) {
//            }
//        });
    }

    private void showViews() {
//        // TODO uncomment this Hide Footer in android when Scrolling
//        mBinding.categoryToolBar.animate().alpha(1.0f).translationY(0).setInterpolator(new DecelerateInterpolator(1.4f)).setListener(new Animator.AnimatorListener() {
//            @Override
//            public void onAnimationStart(Animator animation) {
//                mBinding.categoryToolBar.setVisibility(View.VISIBLE);
//            }
//
//            @Override
//            public void onAnimationEnd(Animator animation) {
//                mBinding.categoryToolBar.setVisibility(View.VISIBLE);
//            }
//
//            @Override
//            public void onAnimationCancel(Animator animation) {
//            }
//
//            @Override
//            public void onAnimationRepeat(Animator animation) {
//            }
//        });
    }

}