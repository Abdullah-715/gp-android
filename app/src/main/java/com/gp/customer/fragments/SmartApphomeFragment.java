package com.gp.customer.fragments;

import android.content.Intent;

import androidx.databinding.DataBindingUtil;

import android.os.Bundle;

import com.google.android.material.snackbar.Snackbar;

import androidx.fragment.app.Fragment;
import androidx.core.content.ContextCompat;
import androidx.viewpager.widget.ViewPager;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;

import com.gp.customer.adapters.BrandeRvAdapter;
import com.gp.customer.helper.AppSharedPref;
import com.gp.customer.helper.LinearSpacesItemDecoration;
import com.gp.customer.model.main.Category;
import com.gp.customer.utility.BindingAdapterUtils;
import com.google.gson.Gson;
import com.gp.customer.R;
import com.gp.customer.activity.BaseActivity;
import com.gp.customer.activity.MainActivity;
import com.gp.customer.activity.NewSignUpActivity;
import com.gp.customer.adapters.FeaturedCategoriesRvAdapter;
import com.gp.customer.adapters.HomeFeatureProductAdapter;
import com.gp.customer.adapters.HomeImagePagerAdapter;
import com.gp.customer.connection.RetrofitCalls;
import com.gp.customer.connection.RetrofitCustomCallback;
import com.gp.customer.databinding.ActivityMainBinding;
import com.gp.customer.databinding.HomePageProductsLayoutInfBinding;
import com.gp.customer.handler.main.HomePageClickHandler;
import com.gp.customer.handler.main.HomeProductImageClickHandler;
import com.gp.customer.helper.ZoomInTransformer;
import com.gp.customer.model.CreateDynomicTextView;
import com.gp.customer.model.main.HomeObservable;
import com.gp.customer.model.main.HomepageData;
import com.gp.customer.model.main.Product;
import com.gp.customer.model.main.ProductList;
//import com.bressentials.smartapp.model.wallet.WalletData;
import com.gp.customer.utility.Utils;

import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Timer;
import java.util.TimerTask;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/*
 * Edited by Aman Gupta on 29/1/16.
 */

public class SmartApphomeFragment extends Fragment implements Callback<HomepageData>, RetrofitCustomCallback.RetrofitCallback {
    public static HomepageData mainData;
    DetailOnPageChangeListener listener;
    RemindTask swipeAtInterval;
    Timer timer;
    private MainActivity mContext;
    private ProgressBar mainProgressBar;
    private ImageView[] dotList;
    private LayoutInflater inflater;
    private boolean firstTime;
    private JSONObject landingPageResponseObject;
    private ActivityMainBinding mainBinding;
    private boolean isItemDecorationAdded = false;
    private Call<HomepageData> call;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        this.inflater = inflater;
        mainBinding = ActivityMainBinding.inflate(inflater, container, false);
        getActivity().setTitle(getString(R.string.home));
        return mainBinding.getRoot();
    }

    @Override
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        mContext = (MainActivity) getActivity();
        init();
    }

    private void init() {
        mainProgressBar = mainBinding.mainProgressBar;
        mainProgressBar.setVisibility(View.VISIBLE);
        resetData();
        getDataFromExtras();
        mainBinding.swipeRefreshLayout.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() {
            @Override
            public void onRefresh() {
                getCatalogDataFromApi();
            }
        });
        mainBinding.topBrandRv.addItemDecoration(new LinearSpacesItemDecoration(5, false));
    }

    public void pageSwitcher(int seconds, int length) {
        swipeAtInterval = new RemindTask(length);
        timer = new Timer();
        timer.scheduleAtFixedRate(swipeAtInterval, 500, seconds * 1000);
    }

    protected void loadMainUI(String response) {
        mainBinding.llSignUp.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(mContext, NewSignUpActivity.class));
            }
        });
        mainData = (new Gson()).fromJson(response, HomepageData.class);
        mainBinding.setMainDataObject(mainData);
        mainBinding.setHandler(new HomePageClickHandler(mContext));
        mainBinding.mainProgressBar.setVisibility(View.GONE);
        mainBinding.setObservable(new HomeObservable());
        mainBinding.executePendingBindings();
//        MainActivity.categoriesList = mainData.getCategories();
        mContext.categoriesList = mainData.getCategories();
        MainActivity.languages = mainData.getActiveLanguages();
        MainActivity.currences = mainData.getActiveCurrencies();
        if (!mContext.isNavigationViewInflated)
            mContext.initNavDrawerRecyclerViewGuestMenu();
        loadBannerImages();
        shopByCategory();
        loadFeaturedProduct();


        if (mainData.getBrand() != null && mainData.getBrand().size() > 0) {
            loadTopBrand();
//            mainBinding.topBrandsLayout.setVisibility(View.GONE);
        } else {
            mainBinding.topBrandsLayout.setVisibility(View.GONE);
        }

    }


    private void loadTopBrand() {
        mainBinding.topBrandRv.setLayoutManager(new LinearLayoutManager(mContext));
//        if (!isItemDecorationAdded) {
//            isItemDecorationAdded = true;
//            mainBinding.topBrandRv.addItemDecoration(new GridSpacingItemDecoration(3, 3, true, 0));
////            mainBinding.topBrandRv.addItemDecoration(new GridSpacingItemDecoration(2, 1, true, 0));  // for 2
//        }
//        if (mainData.getBrand().size() < 9) {

        //  mainBinding.topBrandRv.setAdapter(new GridLayoutRecyclerViewAdapter(mContext, mainData.getBrand(), mainData.getBrand().size(), 3f));  // 2.1
//        }
//        else {
//            mainBinding.topBrandRv.setAdapter(new GridLayoutRecyclerViewAdapter(mContext, mainData.getBrand(), 9, 3f));
//        }
        LinearLayoutManager horizontalLayoutManagaer;
        horizontalLayoutManagaer = new LinearLayoutManager(mContext, LinearLayoutManager.HORIZONTAL, getResources().getBoolean(R.bool.is_right_to_left));
        mainBinding.topBrandRv.setLayoutManager(horizontalLayoutManagaer);
        mainBinding.topBrandRv.setAdapter(new BrandeRvAdapter(mContext, mainData.getBrand()));  // 2.1
        mainBinding.topBrandRv.setNestedScrollingEnabled(false);

//        RelativeLayout.LayoutParams params = (RelativeLayout.LayoutParams) mainBinding.topBrandBg.getLayoutParams();
//        params.width = Utils.getScreenWidth();
//        if (mainData.getBrand().size() < 4) {
//            params.height = (int) (Utils.getScreenWidth() / 4);
//        } else if (mainData.getBrand().size() < 7) {
//            params.height = (int) (Utils.getScreenWidth() / 1.27);
//        } else {
//            params.height = (int) (Utils.getScreenWidth() * 1.05);
//        }
//        mainBinding.topBrandBg.setLayoutParams(params);
    }

    private void loadBannerImages() {
        if (mainData != null && mainData.getBanner() != null && mainData.getBanner().size() != 0) {
            mainBinding.pagerLayout.setLayoutParams(new LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, (int) (Utils.getScreenWidth() / 2.5)));
            mainBinding.bannerPager.setAdapter(new HomeImagePagerAdapter(mContext, mainData.getBanner()));
            // set padding manually, the more you set the padding the more you see of prev & next page
            // sets a margin b/w individual pages to ensure that there is a gap b/w them
            mainBinding.bannerPager.setClipToPadding(false);
            mainBinding.bannerPager.setPadding(0, 0, 0, 0);
            mainBinding.bannerPager.setPageMargin(0);
//            mainBinding.bannerPager.setPageMargin(getResources().getDisplayMetrics().widthPixels / -7);
            mainBinding.bannerPager.setPageTransformer(true, new ZoomInTransformer());
            mainBinding.bannerPager.setOffscreenPageLimit(3);
            listener = new DetailOnPageChangeListener();
            mainBinding.bannerPager.setOnPageChangeListener(listener);
            ViewGroup group = mainBinding.dotGroup;
            if (group.getChildCount() > 0)
                group.removeAllViews();
            dotList = new ImageView[mainData.getBanner().size()];
            firstTime = true;
            if (swipeAtInterval != null)
                swipeAtInterval.cancel();
            pageSwitcher(5, mainData.getBanner().size());
            if (mainData.getBanner().size() == 1)
                group.setVisibility(View.GONE);
            for (int i = 0; i < mainData.getBanner().size(); i++) {
                ImageView dotImage = new ImageView(mContext);
                dotList[i] = dotImage;
                if (i == 0) dotList[i].setBackgroundResource(R.drawable.selected_dot_icon);
                else dotList[i].setBackgroundResource(R.drawable.unselected_dot_icon);
                LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(80, 10);
                params.setMargins(10, 5, 10, 5);
                group.addView(dotImage, params);
            }
        } else {
            mainBinding.bannerPager.setVisibility(View.GONE);
        }
    }

    private void getCatalogDataFromApi() {
        try {
            getHomepageData();
        } catch (Exception e) {
            e.printStackTrace();
            BaseActivity.trackerObject.trackException(e, mContext);
        }
    }

    public void getHomepageData() {
        call = RetrofitCalls.getHomePage(mContext, SmartApphomeFragment.this, SmartApphomeFragment.this);
    }

    private void loadFeaturedProduct() {
        HomeProductImageClickHandler homeProductImageClickHandler = new HomeProductImageClickHandler(mContext);
        mainBinding.setCreateTV(new CreateDynomicTextView(getContext()));
        try {
            ArrayList<Product> featuredProductsArr = (ArrayList<Product>) mainData.getProducts();
            for (int i = 0; i < featuredProductsArr.size(); i++) {
                final Product productListObject = featuredProductsArr.get(i);
                final ArrayList<ProductList> productArray = (ArrayList<ProductList>) productListObject.getProductList();
                if (productArray.size() != 0) {
                    HomePageProductsLayoutInfBinding homePageProductLayoutInfBinding = DataBindingUtil.inflate(inflater, R.layout.home_page_products_layout_inf, mainBinding.productLayout, false);
                    LinearLayoutManager horizontalLayoutManagaer;
                    horizontalLayoutManagaer = new LinearLayoutManager(mContext, LinearLayoutManager.HORIZONTAL, getResources().getBoolean(R.bool.is_right_to_left));
                    homePageProductLayoutInfBinding.featureProductRv.setLayoutManager(horizontalLayoutManagaer);
                    homePageProductLayoutInfBinding.featureProductRv.addItemDecoration(new LinearSpacesItemDecoration(10));
                    homePageProductLayoutInfBinding.featureViewAll.setOnClickListener(v -> homeProductImageClickHandler.onClickViewALL(productListObject.getTitle(), productListObject.getId()));
                    if (productListObject.getImage() != null && !productListObject.getImage().isEmpty()) {
                        homePageProductLayoutInfBinding.featureProductBG.setVisibility(View.VISIBLE);
                        BindingAdapterUtils.setImageUrl(homePageProductLayoutInfBinding.featureProductBG, productListObject.getImage(), null, 1, getActivity());
                        homePageProductLayoutInfBinding.featureProductBG.setOnClickListener(v -> homeProductImageClickHandler.onClickViewALL(productListObject.getTitle(), productListObject.getId()));

                    }
                    homePageProductLayoutInfBinding.featureProductRv.setBackgroundColor(ContextCompat.getColor(mContext, R.color.background_color));
                    homePageProductLayoutInfBinding.featureProductRv.setAdapter(new HomeFeatureProductAdapter(mContext, productArray, i,
                            productListObject.getTitle(), productListObject.getId()));
                    homePageProductLayoutInfBinding.featuredProductName.setText(productListObject.getTitle());
                    if (AppSharedPref.getLanguageCode(mContext).equalsIgnoreCase("ar")) {
                        homePageProductLayoutInfBinding.rlViewAll.setLayoutDirection(View.LAYOUT_DIRECTION_RTL);
                    } else {
                        homePageProductLayoutInfBinding.rlViewAll.setLayoutDirection(View.LAYOUT_DIRECTION_LTR);
                    }
                    mainBinding.productLayout.addView(homePageProductLayoutInfBinding.getRoot());
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void setRecyclerBehaviour(final HomePageProductsLayoutInfBinding homePageProductLayoutInfBinding) {

        homePageProductLayoutInfBinding.featureProductRv.addOnScrollListener(new RecyclerView.OnScrollListener() {
            @Override
            public void onScrolled(RecyclerView recyclerView, int dx, int dy) {
                super.onScrolled(recyclerView, dx, dy);
                int position = ((LinearLayoutManager) recyclerView.getLayoutManager()).findFirstCompletelyVisibleItemPosition();
            }
        });
    }

    private void shopByCategory() {
        try {
            mainBinding.featuredCategoryRV.setLayoutManager(new LinearLayoutManager(mContext, LinearLayoutManager.HORIZONTAL, getResources().getBoolean(R.bool.is_right_to_left)));
            mainBinding.featuredCategoryRV.setNestedScrollingEnabled(false);
            List<Category> categoryList = new ArrayList<>();
            for (int i = 0; i < mainData.getCategories().size(); i++) {
                if (!TextUtils.isEmpty(mainData.getCategories().get(i).getIconImages())) {
                    categoryList.add(mainData.getCategories().get(i));
                }
            }
            mainBinding.featuredCategoryRV.setAdapter(new FeaturedCategoriesRvAdapter(mContext, categoryList));
        } catch (Exception e) {
            e.printStackTrace();
            BaseActivity.trackerObject.trackException(e, getActivity());
        }
    }

    private void getDataFromExtras() {
        Bundle extras = getActivity().getIntent().getExtras();
        if (extras != null && extras.containsKey("homePageResponse")) {
            String mainResponseAsString = extras.getString("homePageResponse");
            try {
                landingPageResponseObject = new JSONObject(mainResponseAsString);
                extras.remove("homePageResponse");
                loadMainUI(mainResponseAsString);

            } catch (JSONException e) {
                e.printStackTrace();
                BaseActivity.trackerObject.trackException(e, getActivity());
            }
        } else {
            mainBinding.contentFrame.setVisibility(View.GONE);
            getCatalogDataFromApi();
        }
    }

    private void resetData() {
        try {
            mainBinding.dotGroup.removeAllViews();
        } catch (Exception e) {
            e.printStackTrace();
            BaseActivity.trackerObject.trackException(e, getActivity());
        }
    }

    /* On page listener for view pager */

//    public class ZoomInTransformer extends BaseTransformer {
//
//        @Override
//        protected void onTransform(View view, float position) {
//            final float scale = position < 0 ? position + 1f : Math.abs(1f - position);
//            view.setScaleX(scale);
//            view.setScaleY(scale);
//            view.setPivotX(view.getWidth() * 0.5f);
//            view.setPivotY(view.getHeight() * 0.5f);
//            view.setAlpha(position < -1f || position > 1f ? 0f : 1f - (scale - 1f));
//        }
//
//    }

    @Override
    public void onSuccess(String response) {
        afterAPIResponse(response);
    }

    private void afterAPIResponse(String result) {
        try {
            JSONObject response = new JSONObject(result);
            if (response.has("error")) {
                View parentLayout = mainBinding.contentFrame;
                Snackbar sb = ((MainActivity) Objects.requireNonNull(getActivity())).getCustomSnackBar(parentLayout, response.getString("message"), BaseActivity.MY_SNACK_DURATION);
                sb.setAction(getResources().getString(R.string.retry), new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        getHomepageData();
                    }
                });
            } else {
                if (mainBinding.productLayout.getChildCount() > 0)
                    mainBinding.productLayout.removeAllViews();
                landingPageResponseObject = new JSONObject(response.toString());
                loadMainUI(result);
            }
            mainBinding.contentFrame.setVisibility(View.VISIBLE);
            mainBinding.swipeRefreshLayout.setRefreshing(false);
        } catch (JSONException e) {
            e.printStackTrace();
            BaseActivity.trackerObject.trackException(e, getActivity());
        }
    }

    @Override
    public void onResponse(Call<HomepageData> call, Response<HomepageData> response) {
        if (response.isSuccessful() && response.body() != null) {
            Gson gson = new Gson();
            afterAPIResponse(gson.toJson(response.body()));
        }
    }

    @Override
    public void onFailure(Call<HomepageData> call, Throwable t) {
        t.printStackTrace();
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        if (call != null) {
            call.cancel();
        }
    }

    public class DepthPageTransformer implements ViewPager.PageTransformer {
        private static final float MIN_SCALE = 0.75f;

        public void transformPage(View view, float position) {
            int pageWidth = view.getWidth();

            if (position < -1) { // [-Infinity,-1)
                // This page is way off-screen to the left.
                view.setAlpha(0);

            } else if (position <= 0) { // [-1,0]
                // Use the default slide transition when moving to the left page
                view.setAlpha(1);
                view.setTranslationX(0);
                view.setScaleX(1);
                view.setScaleY(1);

            } else if (position <= 1) { // (0,1]
                // Fade the page out.
                view.setAlpha(1 - position);

                // Counteract the default slide transition
                view.setTranslationX(pageWidth * -position);

                // Scale the page down (between MIN_SCALE and 1)
                float scaleFactor = MIN_SCALE
                        + (1 - MIN_SCALE) * (1 - Math.abs(position));
                view.setScaleX(scaleFactor);
                view.setScaleY(scaleFactor);

            } else { // (1,+Infinity]
                // This page is way off-screen to the right.
                view.setAlpha(0);
            }
        }
    }

    class RemindTask extends TimerTask {
        int nextPage = 0;
        int noOfBanners;
        private int page;


        RemindTask(int noOfBanners) {
            this.noOfBanners = noOfBanners;
        }

        @Override
        public void run() {
            mContext.runOnUiThread(new Runnable() {
                public void run() {
                    page = listener.getCurrentPage();
                    nextPage = page + 1;
                    if (firstTime) {
                        nextPage = page;
                        firstTime = false;
                    }
                    if (page > noOfBanners) timer.cancel();
                    else if (page == mainData.getBanner().size() - 1)
                        mainBinding.bannerPager.setCurrentItem(0);
                    else mainBinding.bannerPager.setCurrentItem(nextPage);
                }
            });
        }
    }

    public class DetailOnPageChangeListener implements ViewPager.OnPageChangeListener {
        private int currentPage;

        @Override
        public void onPageSelected(int position) {
            currentPage = position;
            for (int i = 0; i < mainData.getBanner().size(); i++) {
                if (i == position)
                    dotList[i].setBackgroundResource(R.drawable.selected_dot_icon);
                else
                    dotList[i].setBackgroundResource(R.drawable.unselected_dot_icon);
            }
        }

        public int getCurrentPage() {
            return currentPage;
        }

        @Override
        public void onPageScrollStateChanged(int arg0) {
        }

        @Override
        public void onPageScrolled(int arg0, float Offset, int positionOffsetPixels) {
            if (Offset > 0.5f) {
            }
        }
    }
}
