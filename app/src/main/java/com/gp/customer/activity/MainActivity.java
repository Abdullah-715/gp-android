package com.gp.customer.activity;


import android.annotation.SuppressLint;
import android.app.Dialog;
import android.app.ProgressDialog;
import android.app.SearchManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.database.MatrixCursor;

import androidx.databinding.DataBindingUtil;

import android.graphics.Color;
import android.graphics.drawable.LayerDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.provider.BaseColumns;
import android.speech.RecognizerIntent;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.core.content.ContextCompat;
import androidx.core.view.GravityCompat;
import androidx.core.view.MenuItemCompat;
import androidx.cursoradapter.widget.CursorAdapter;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.cursoradapter.widget.SimpleCursorAdapter;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.appcompat.widget.SearchView;
import androidx.appcompat.widget.Toolbar;

import android.transition.Slide;
import android.util.Log;
import android.view.Gravity;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.gp.customer.ApplicationConstant;
import com.gp.customer.NavDrawerCategoryAdapter;
import com.gp.customer.NavDrawerCurrencyAdapter;
import com.gp.customer.NavDrawerLanguageAdapter;
import com.gp.customer.R;
import com.gp.customer.activity.new_otp.MobileInputActivity;
import com.gp.customer.adapters.NavDrawerPagesAdapter;
import com.gp.customer.connection.RetrofitCalls;
import com.gp.customer.databasehandler.OfflineDataBaseHandler;
import com.gp.customer.databinding.ActivitySmartappLandingPageBinding;
import com.gp.customer.fragments.CategoriesFragment;
import com.gp.customer.fragments.MyAccountFragment;
import com.gp.customer.fragments.MyOrders;
import com.gp.customer.fragments.SmartApphomeFragment;
import com.gp.customer.handler.SocialLoginHandler;
import com.gp.customer.handler.main.HomeActvityClickHandler;
import com.gp.customer.helper.AppSharedPref;
import com.gp.customer.helper.Helper;
import com.gp.customer.model.SearchData;
import com.gp.customer.model.SearchSuggestionModel;
import com.gp.customer.model.main.ActiveCurrency;
import com.gp.customer.model.main.ActiveLanguage;
import com.gp.customer.model.main.Category;
import com.gp.customer.utility.Utils;
import com.google.android.gms.auth.api.Auth;
import com.google.android.gms.auth.api.signin.GoogleSignInResult;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.GoogleApiClient;

import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

import static com.gp.customer.fragments.SmartApphomeFragment.mainData;
import static com.gp.customer.handler.main.HomeProductImageClickHandler.ARG_REVEAL_START_LOCATION;
import static com.gp.customer.helper.AnimationHelper.ANIMATION_DURATION_SHORT;
import static com.gp.customer.helper.AnimationHelper.ANIMATION_DURATION_SHORTEST;
import static com.gp.customer.view.MaterialSearchView.RC_CODE;

@SuppressLint("UseSparseArrays")
public class MainActivity extends BaseActivity implements GoogleApiClient.OnConnectionFailedListener, View.OnClickListener {

    public static Dialog progress;
    public static List<ActiveLanguage> languages;
    public static List<ActiveCurrency> currences;
    public List<Category> categoriesList;
    public TextView productName, price;
    public boolean isNavigationViewInflated = false;
    public ActivitySmartappLandingPageBinding mobikulLandingPageBinding;
    public Toolbar toolbar;
    protected ProgressDialog progressdialog;
    protected ActionBarDrawerToggle mDrawerToggle;
    protected ActionBar actionBar;
    Object response = null;
    private long backPressedTime = 0;
    private FragmentManager fragmentManager;
//    private CallbackManager callbackManager;
    private GoogleApiClient mGoogleApiClient;
    private SocialLoginHandler socialLoginHandler;
    private int RC_SIGN_IN = 9001;

    @Override
    public void onBackPressed() {
        super.onBackPressed();
        Fragment f = getSupportFragmentManager().findFragmentById(R.id.fragment);
        if (mobikulLandingPageBinding.drawerLayout != null && mobikulLandingPageBinding.drawerLayout.isDrawerOpen(GravityCompat.START)) {
            mobikulLandingPageBinding.drawerLayout.closeDrawer(GravityCompat.START);
        } else if (mobikulLandingPageBinding.drawerLayout != null && mobikulLandingPageBinding.drawerLayout.isDrawerOpen(GravityCompat.END)) {
            mobikulLandingPageBinding.drawerLayout.closeDrawer(GravityCompat.END);
        } else if (fragmentManager != null && fragmentManager.getBackStackEntryCount() > 0 && !(f instanceof SmartApphomeFragment)) {
            fragmentManager.popBackStack();
        } else if (mobikulLandingPageBinding.searchView.isOpen()) {
            mobikulLandingPageBinding.searchView.closeSearch();
            Utils.hideKeyboard(this);
        } else {
            long time = System.currentTimeMillis();
            if (time - backPressedTime > 2000) {
                backPressedTime = time;
                Toast.makeText(this, getResources().getString(R.string.press_back_to_exit), Toast.LENGTH_SHORT).show();
            } else {
                finish();
            }
        }
    }

    public void getIntentForShare() {
        Intent intent1 = getIntent();
        String action = intent1.getAction();
        Uri data = intent1.getData();
        Log.d(ApplicationConstant.TAG, "getIntentData: data =>" + data + " action=" + action);
        if (intent1.getAction() == Intent.ACTION_VIEW && data != null && data.getQueryParameter("productId") != null && data.getQueryParameter("productName") != null) {
            Intent intent;
            intent = new Intent(this, ViewProductSimple1.class);
            intent.putExtra("idOfProduct", data.getQueryParameter("productId") + "");
            intent.putExtra("nameOfProduct", data.getQueryParameter("productName"));
            intent.putExtra("isFromShare", "");
            int[] startingLocation = new int[2];
            startingLocation[0] += 330;
            startingLocation[1] += 300;
            Log.d("NotificationHandler", "onClickNotificationItem: " + startingLocation[0] + " " + startingLocation[1]);
            intent.putExtra(ARG_REVEAL_START_LOCATION, startingLocation);
            startActivity(intent);
            this.finish();
        }
    }

    /*On create method of main activity*/
    @Override
    protected void onCreate(Bundle savedInstanceState) {
//        FacebookSdk.sdkInitialize(this.getApplicationContext());
        super.onCreate(savedInstanceState);
        mobikulLandingPageBinding = DataBindingUtil.setContentView(MainActivity.this, R.layout.activity_smartapp_landing_page);
//        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
//            setupWindowAnimations();
//        }
//        setTitle(R.string.app_name);
        toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        actionBar = getSupportActionBar();
        assert actionBar != null;
        actionBar.setDisplayHomeAsUpEnabled(true);
//        setToolBarTitle(actionBar, getResources().getString(R.string.app_name));
//        setToolBarTitle(actionBar, "");
//        setTitle("");1q
//        actionBar.setIcon(getResources().getDrawable(R.drawable.app_logo));
        setBottomBarLayout();
        initializeConfiguration();
        setTitleColor(Color.parseColor("#FFFFFF"));
        // Clearing offline DataBas
        clearOffLineDataBase();

        getIntentForShare();
    }

    private void setBottomBarLayout() {
        mobikulLandingPageBinding.llBottomBar.llAccount.setOnClickListener(this);
        mobikulLandingPageBinding.llBottomBar.llHome.setOnClickListener(this);
        mobikulLandingPageBinding.llBottomBar.llCart.setOnClickListener(this);
        mobikulLandingPageBinding.llBottomBar.llCategories.setOnClickListener(this);

    }

    // Clearing offline DataBase for 30 recards.
    private void clearOffLineDataBase() {
        OfflineDataBaseHandler offLineDBHandler = new OfflineDataBaseHandler(this);
        Log.d("TAG3", "clearOffLineDataBase: " + offLineDBHandler.getAllRecards());
        if (offLineDBHandler.getAllRecards() > 30) {
            offLineDBHandler.deleteDataBase();
        }
    }

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    private void setupWindowAnimations() {
        // Re-enter transition is executed when returning to this activity
        Slide slideTransition = new Slide();
        slideTransition.setSlideEdge(Gravity.LEFT);
        slideTransition.setDuration(getResources().getInteger(R.integer.anim_duration_long));
        getWindow().setReenterTransition(slideTransition);
        getWindow().setExitTransition(slideTransition);
    }

    @Override
    protected void onNewIntent(Intent intent) {
        setIntent(intent);
        getIntentForShare();
        Bundle extras = intent.getExtras();
        if (extras != null) {
            if (extras.containsKey("logout") || extras.containsKey("facebookLogin")) {
//                mobikulLandingPageBinding.llBottomBar.llHome.performClick();
                super.onNewIntent(intent);
            }
        }
//        initNavigationHeader();
    }

    private void initializeConfiguration() {
        try {

            // Gmail Login
            GoogleSignInOptions gso = new GoogleSignInOptions.Builder(GoogleSignInOptions.DEFAULT_SIGN_IN)
                    .requestEmail()
                    .build();

            mGoogleApiClient = new GoogleApiClient.Builder(this)
                    .enableAutoManage(this /* FragmentActivity */, this /* OnConnectionFailedListener */)
                    .addApi(Auth.GOOGLE_SIGN_IN_API, gso)
                    .build();
            RecyclerView.LayoutManager layoutManager = new LinearLayoutManager(this);
            layoutManager.setAutoMeasureEnabled(true);
            mobikulLandingPageBinding.navDrawerRecyclerView.setLayoutManager(layoutManager);
            mobikulLandingPageBinding.navDrawerLanguageRecyclerView.setLayoutManager(new LinearLayoutManager(this));
            mobikulLandingPageBinding.navDrawerCurrencyRecyclerView.setLayoutManager(new LinearLayoutManager(this));
            mobikulLandingPageBinding.navDrawerViewPagesRecyclerView.setLayoutManager(new LinearLayoutManager(this));
            mobikulLandingPageBinding.navDrawerRecyclerView.setNestedScrollingEnabled(false);
            mobikulLandingPageBinding.navDrawerLanguageRecyclerView.setNestedScrollingEnabled(false);
            mobikulLandingPageBinding.navDrawerCurrencyRecyclerView.setNestedScrollingEnabled(false);
            mobikulLandingPageBinding.navDrawerViewPagesRecyclerView.setNestedScrollingEnabled(false);
//            initNavigationHeader();

            mobikulLandingPageBinding.drawerLayout.setDrawerShadow(R.drawable.navbar_shadow, Gravity.LEFT);
            mobikulLandingPageBinding.drawerLayout.setScrimColor(Color.parseColor("#80000000"));
            mDrawerToggle = setupDrawerToggle();
            mDrawerToggle.setHomeAsUpIndicator(R.drawable.ic_menu);
            actionBar.setDisplayHomeAsUpEnabled(true);
//            actionBar.setDefaultDisplayHomeAsUpEnabled(false);
            mDrawerToggle.setDrawerIndicatorEnabled(false);
            mDrawerToggle.setHomeAsUpIndicator(R.drawable.ic_drawer_new);

            mDrawerToggle.setToolbarNavigationClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {

                    DrawerLayout drawer = findViewById(R.id.drawer_layout);
                    if (mobikulLandingPageBinding.searchView.getVisibility() == View.VISIBLE) {
                        mobikulLandingPageBinding.searchView.closeSearch();
                        Utils.hideKeyboard(MainActivity.this);
                    }
                    if (drawer.isDrawerOpen(GravityCompat.START)) {
                        drawer.closeDrawer(GravityCompat.START);
                    } else {
                        drawer.openDrawer(GravityCompat.START);
                    }
                }
            });
            mobikulLandingPageBinding.drawerLayout.setDrawerListener(mDrawerToggle);
            // user drawer animation

//            callbackManager = CallbackManager.Factory.create();
//            socialLoginHandler = new SocialLoginHandler(this, callbackManager, mGoogleApiClient);
            socialLoginHandler = new SocialLoginHandler(this,  mGoogleApiClient);
            mobikulLandingPageBinding.setBaseModelobject(baseModelObj);
            mobikulLandingPageBinding.setHandler(new HomeActvityClickHandler(MainActivity.this));
            mobikulLandingPageBinding.setSocialLoginHandler(socialLoginHandler);
            mobikulLandingPageBinding.setMainActivityObj(this);
            mobikulLandingPageBinding.llBottomBar.llHome.performClick();
           /* SmartApphomeFragment home = new SmartApphomeFragment();
            fragmentManager = getSupportFragmentManager();
            fragmentManager.beginTransaction().replace(R.id.fragment, home).commit();*/
        } catch (Exception e) {
            e.printStackTrace();
            trackException(e, MainActivity.this);
        }
    }


    @Override
    protected void onCLickLoginButton() {
        if (AppSharedPref.isLoggedIn(this)) {
            AppSharedPref.clearCustomerData(this);
            Intent i = new Intent(this, MainActivity.class);
            i.putExtra("logout", "logout");
            i.setFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP | Intent.FLAG_ACTIVITY_CLEAR_TOP);
            startActivity(i);
            FragmentManager fm = getSupportFragmentManager();
            for (int j = 1; j < fm.getBackStackEntryCount(); ++j) {
                fm.popBackStack();
            }
//            initNavigationHeader();
        } else {
            startActivityForResult(new Intent(this, MobileInputActivity.class), INTENT_LOGIN);
        }
    }

    private ActionBarDrawerToggle setupDrawerToggle() {
        return new ActionBarDrawerToggle(this, mobikulLandingPageBinding.drawerLayout, toolbar, R.string.drawer_open, R.string.drawer_close);
    }

    public void home(View v) {
        Intent homeIntent = new Intent(this, MainActivity.class);
        homeIntent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
        startActivity(homeIntent);
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {

        super.onActivityResult(requestCode, resultCode, data);
        Log.d("Token", "result find after callback");
//        callbackManager.onActivityResult(requestCode, resultCode, data);

        // Result returned from launching the Intent from GoogleSignInApi.getSignInIntent(...);
        if (requestCode == RC_SIGN_IN) {
            GoogleSignInResult result = Auth.GoogleSignInApi.getSignInResultFromIntent(data);
            socialLoginHandler.handleSignInResult(result);
        }

        if (requestCode == INTENT_LOGIN) {
            if (resultCode == RESULT_OK) {
//                initNavigationHeader();
            }
        }
        if (requestCode == RC_CODE && resultCode == RESULT_OK) {
            ArrayList<String> result1 = data.getStringArrayListExtra(RecognizerIntent.EXTRA_RESULTS);
            assert result1 != null;
            mobikulLandingPageBinding.searchView.setQuery(result1.get(0), false);
        }
    }

    public int GetPixelFromDips(float pixels) {
        final float scale = getResources().getDisplayMetrics().density;
        return (int) (pixels * scale + 0.5f);
    }

    @Override
    protected void onPostCreate(Bundle savedInstanceState) {
        super.onPostCreate(savedInstanceState);
        if (isInternetAvailable)
            mDrawerToggle.syncState();
    }

//    @Override
//    public void onConfigurationChanged(@NonNull Configuration newConfig) {
//
//        mDrawerToggle.onConfigurationChanged(newConfig);
//        super.onConfigurationChanged(newConfig);
//
//    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (mDrawerToggle.onOptionsItemSelected(item)) {
            return true;
        } /*else if (item.getItemId() == R.id.menu_item_customer) {
            if (mobikulLandingPageBinding.searchView.getVisibility() == View.VISIBLE) {
                mobikulLandingPageBinding.searchView.closeSearch();
                Utils.hideKeyboard(MainActivity.this);
            }
            mobikulLandingPageBinding.drawerLayout.openDrawer(GravityCompat.END);
        }*/
        return super.onOptionsItemSelected(item);
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_home, menu);
        itemCart = menu.findItem(R.id.menu_item_cart);
        LayerDrawable icon2 = (LayerDrawable) itemCart.getIcon();
        // Update LayerDrawable's BadgeDrawable
        Utils.setBadgeCount(this, icon2, AppSharedPref.getCartCount(this));
        MenuItem searchItem = menu.findItem(R.id.search);
        searchItem.setVisible(false);
//        searchItem.setVisible(false);
        searchView = (SearchView) MenuItemCompat.getActionView(searchItem);
        SearchManager searchManager = (SearchManager) getSystemService(Context.SEARCH_SERVICE);
        searchView.setSearchableInfo(searchManager.getSearchableInfo(new ComponentName(this, CategoryActivity.class)));

        final CursorAdapter suggestionAdapter = new SimpleCursorAdapter(this,
                R.layout.suggestion_list,
                null,
                new String[]{SearchManager.SUGGEST_COLUMN_TEXT_1},
                new int[]{android.R.id.text1},
                0);

        final List<SearchData> searchDataList = new ArrayList<>();
        searchView.setSuggestionsAdapter(suggestionAdapter);
        searchView.setOnSuggestionListener(new SearchView.OnSuggestionListener() {
            @Override
            public boolean onSuggestionSelect(int position) {
                return false;
            }

            @Override
            public boolean onSuggestionClick(int position) {
//                if(suggestions.size() >= position) {
                String id = searchDataList.get(position).getProductId();
                String name = searchDataList.get(position).getProduct();
                Intent in = new Intent(MainActivity.this, ViewProductSimple1.class);
                in.putExtra("idOfProduct", id);
                in.putExtra("nameOfProduct", name);
                int[] startingLocation = new int[2];
                startingLocation[0] += 330;
                startingLocation[1] += 300;
                Log.d("NotificationHandler", "onClickNotificationItem: " + startingLocation[0] + " " + startingLocation[1]);
                in.putExtra(ARG_REVEAL_START_LOCATION, startingLocation);
                overridePendingTransition(0, 0);
                startActivity(in);
                return true;
            }
        });
        searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {
                return false;
            }

            @Override
            public boolean onQueryTextChange(String newText) {
                try {
                    newText = URLEncoder.encode(newText, "UTF-8");
                } catch (UnsupportedEncodingException e) {
                    e.printStackTrace();
                }
                if (newText.length() > 2) {
                    RetrofitCalls.getSearchSuggestion(MainActivity.this, new Callback<SearchSuggestionModel>() {
                        @Override
                        public void onResponse(Call<SearchSuggestionModel> call, Response<SearchSuggestionModel> response) {
                            if (response.body() != null) {
                                SearchSuggestionModel suggestionModel = response.body();
                                if (suggestionModel.getSearchData() != null && suggestionModel.getSearchData().size() != 0) {
                                    searchDataList.clear();
                                    searchDataList.addAll(suggestionModel.getSearchData());
                                    String[] columns = {
                                            BaseColumns._ID,
                                            SearchManager.SUGGEST_COLUMN_TEXT_1,
                                            SearchManager.SUGGEST_COLUMN_INTENT_DATA,
                                    };
                                    MatrixCursor cursor = new MatrixCursor(columns);
                                    for (int i = 0; i < searchDataList.size(); i++) {
                                        String[] tmp = {Integer.toString(i), searchDataList.get(i).getProduct(), searchDataList.get(i).getProduct()};
                                        cursor.addRow(tmp);
                                    }
                                    suggestionAdapter.swapCursor(cursor);
                                }
                            }
                        }

                        @Override
                        public void onFailure(Call<SearchSuggestionModel> call, Throwable t) {

                        }
                    }, newText);
                }
                return true;
            }
        });
        itemCart.setOnMenuItemClickListener(new MenuItem.OnMenuItemClickListener() {

            @Override
            public boolean onMenuItemClick(MenuItem item) {

                Intent menuIntent = new Intent(MainActivity.this, Cart.class);
                menuIntent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
                Fragment f = getSupportFragmentManager().findFragmentByTag("myOreder");
                Fragment f1 = getSupportFragmentManager().findFragmentByTag("myWishlist");

                if ((f != null && f instanceof MyOrders)) {
                    startActivityForResult(menuIntent, 1);
                } else
                    startActivity(menuIntent);
                return true;
            }
        });
//        menu.findItem(R.id.menu_item_customer).setVisible(true);
        return true;
    }

    @Override
    public void onResume() {
        if (itemCart != null) {
            LayerDrawable icon = (LayerDrawable) itemCart.getIcon();
            Utils.setBadgeCount(this, icon, AppSharedPref.getCartCount(this));
        }
//        configSharedEditor.putBoolean("isMainCreated", true);
//        configSharedEditor.apply();
//        initNavigationHeader();
        super.onResume();
    }

    @Override
    public void onStop() {
//        configSharedEditor.putBoolean("isMainCreated", false);
//        configSharedEditor.apply();
        super.onStop();

    }

    private void initNavigationHeader() {
        if (AppSharedPref.isLoggedIn(this)) {
//                if (customerDataShared.contains("customerProfileImage") && !customerDataShared.getString("customerProfileImage", "").isEmpty()) {
//                    Picasso.with(this).load(customerDataShared.getString("customerProfileImage", "")).into(mobikulLandingPageBinding.includedHeaderView.profileImage);
//                }
            baseModelObj.setLogin(true);
            baseModelObj.setCustomerName(AppSharedPref.getCustomerName(this));
            baseModelObj.setCustomerEmail(AppSharedPref.getCustomerEmail(this));
        } else {
            baseModelObj.setLogin(false);
            baseModelObj.setCustomerName(AppSharedPref.getCustomerName(this));
            baseModelObj.setCustomerEmail(AppSharedPref.getCustomerEmail(this));
            mobikulLandingPageBinding.includedHeaderView.profileImage.setImageResource(R.drawable.profile_placeholder);
        }
    }

    public void initNavDrawerRecyclerViewGuestMenu() {
        try {
            mobikulLandingPageBinding.navDrawerRecyclerView.setAdapter(new NavDrawerCategoryAdapter(this, mainData.getCategories()));
            mobikulLandingPageBinding.navDrawerLanguageRecyclerView.setAdapter(new NavDrawerLanguageAdapter(this, mainData.getActiveLanguages()));
            mobikulLandingPageBinding.navDrawerCurrencyRecyclerView.setAdapter(new NavDrawerCurrencyAdapter(this, mainData.getActiveCurrencies()));
            mobikulLandingPageBinding.navDrawerViewPagesRecyclerView.setAdapter(new NavDrawerPagesAdapter(this, mainData.getPages()));
            /////////////// Layout Visibility ////////////////////////////
            mobikulLandingPageBinding.setIsCurrencyVisible(Helper.isListEmpty(mainData.getActiveCurrencies(), 1));
            mobikulLandingPageBinding.setIsLanguageVisible(Helper.isListEmpty(mainData.getActiveLanguages(), 1));
            mobikulLandingPageBinding.setIsViewPagesVisible(Helper.isListEmpty(mainData.getPages(), 0));
            mobikulLandingPageBinding.setIsAllVendorVisible(false);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

//    protected void initNavDrawerRecyclerViewGuestMenu() {
//        try {
//            mobikulLandingPageBinding.navDrawerRecyclerView.setAdapter(new NavDrawerCategoryAdapter(this, mainData.getCategories()));
//            if(mainData.getActiveLanguages() == null || mainData.getActiveLanguages().size() <= 1){
//                mobikulLandingPageBinding.navDrawerLanguageRecyclerView.setVisibility(View.GONE);
//                mobikulLandingPageBinding.languageHeading.setVisibility(View.GONE);
//            }else{
//                mobikulLandingPageBinding.navDrawerLanguageRecyclerView.setAdapter(new NavDrawerLanguageAdapter(this, mainData.getActiveLanguages()));
//            }
//            if(mainData.getActiveCurrencies() == null || mainData.getActiveCurrencies().size() <= 1){
//                mobikulLandingPageBinding.languageHeading.setVisibility(View.GONE);
//                mobikulLandingPageBinding.navDrawerCurrencyRecyclerView.setVisibility(View.GONE);
//            }else{
//                mobikulLandingPageBinding.navDrawerCurrencyRecyclerView.setAdapter(new NavDrawerCurrencyAdapter(this, mainData.getActiveCurrencies()));
//            }
//            if( mainData.getPages() == null || mainData.getPages().size() < 1){
//                mobikulLandingPageBinding.viewMoreTitle.setVisibility(View.GONE);
//            }else{
//                mobikulLandingPageBinding.viewMoreTitle.setVisibility(View.VISIBLE);
//                mobikulLandingPageBinding.navDrawerViewPagesRecyclerView.setAdapter(new NavDrawerPagesAdapter(this, mainData.getPages()));
//            }
//
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//    }

    public void closeDrawer() {
        if (mobikulLandingPageBinding.drawerLayout != null && mobikulLandingPageBinding.drawerLayout.isDrawerOpen(GravityCompat.START)) {
            mobikulLandingPageBinding.drawerLayout.closeDrawer(GravityCompat.START);
        } else if (mobikulLandingPageBinding.drawerLayout != null && mobikulLandingPageBinding.drawerLayout.isDrawerOpen(GravityCompat.END)) {
            mobikulLandingPageBinding.drawerLayout.closeDrawer(GravityCompat.END);
        }
    }

    @Override
    public void onConnectionFailed(@NonNull ConnectionResult connectionResult) {

    }

    public void onClickSearch(View view) {
        mobikulLandingPageBinding.searchView.openSearch();
    }

//    @Override
//    public void onBackPressed() {
//        FragmentManager fragmentManager = getSupportFragmentManager();
//        if (fragmentManager.getBackStackEntryCount() >= 2){
////            mobikulLandingPageBinding.searchView.closeSearch();
//            Utils.hideKeyboard(this);
//            fragmentManager.popBackStack();
//        }else {
////        if (mBinding.searchView.isOpen()) {
////
////        }
//            super.onBackPressed();
//        }
//    }

    public void onSearchOpened() {
//        setActionbarHide(true);
        mobikulLandingPageBinding.searchView.setVisibility(View.VISIBLE);
        mobikulLandingPageBinding.fragment.setVisibility(View.GONE);
        mobikulLandingPageBinding.search.setVisibility(View.GONE);
    }

    public void onSearchClosed() {
        /* Delaying visibility based on the animation of Material Search View...*/
        long delayMillis;
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
            delayMillis = ANIMATION_DURATION_SHORT;
        } else {
            delayMillis = ANIMATION_DURATION_SHORTEST;
        }

        final Handler handler = new Handler();
        handler.postDelayed(() -> {
//            setActionbarHide(false);
            mobikulLandingPageBinding.fragment.setVisibility(View.VISIBLE);
            mobikulLandingPageBinding.search.setVisibility(View.VISIBLE);
            mobikulLandingPageBinding.searchView.setVisibility(View.GONE);

        }, delayMillis);
    }

    @Override
    public void onClick(View v) {
        int id = v.getId();

        Fragment f = getSupportFragmentManager().findFragmentById(R.id.fragment);

        if (id == R.id.llAccount) {
            setHighlight(mobikulLandingPageBinding.llBottomBar.llAccount);
            if (!(f instanceof MyAccountFragment)) {
                MyAccountFragment myAccountFragment = new MyAccountFragment();
                fragmentManager = getSupportFragmentManager();
                mobikulLandingPageBinding.search.setVisibility(View.GONE);
                fragmentManager.beginTransaction().replace(R.id.fragment, myAccountFragment).commit();
            }
        } else if (id == R.id.llHome) {
            mobikulLandingPageBinding.search.setVisibility(View.VISIBLE);
            setHighlight(mobikulLandingPageBinding.llBottomBar.llHome);
            if (!(f instanceof SmartApphomeFragment)) {
                SmartApphomeFragment home = new SmartApphomeFragment();
                fragmentManager = getSupportFragmentManager();
                fragmentManager.beginTransaction().replace(R.id.fragment, home).commit();
            }
        } else if (id == R.id.llCategories) {
            setHighlight(mobikulLandingPageBinding.llBottomBar.llCategories);
            if (!(f instanceof CategoriesFragment)) {
                CategoriesFragment categoriesFragment = new CategoriesFragment();
                fragmentManager = getSupportFragmentManager();
                mobikulLandingPageBinding.search.setVisibility(View.GONE);
                fragmentManager.beginTransaction().replace(R.id.fragment, categoriesFragment).commit();
            }
        } else if (id == R.id.llCart) {
            Intent menuIntent = new Intent(MainActivity.this, Cart.class);
            menuIntent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
            startActivity(menuIntent);
        }
//        switch (id) {
//            case (id== R.id.llAccount):
//                setHighlight(mobikulLandingPageBinding.llBottomBar.llAccount);
//                if (!(f instanceof MyAccountFragment)) {
//                    MyAccountFragment myAccountFragment = new MyAccountFragment();
//                    fragmentManager = getSupportFragmentManager();
//                    mobikulLandingPageBinding.search.setVisibility(View.GONE);
//                    fragmentManager.beginTransaction().replace(R.id.fragment, myAccountFragment).commit();
//                }
//                break;
//            case R.id.llHome:
//                mobikulLandingPageBinding.search.setVisibility(View.VISIBLE);
//                setHighlight(mobikulLandingPageBinding.llBottomBar.llHome);
//                if (!(f instanceof SmartApphomeFragment)) {
//                    SmartApphomeFragment home = new SmartApphomeFragment();
//                    fragmentManager = getSupportFragmentManager();
//                    fragmentManager.beginTransaction().replace(R.id.fragment, home).commit();
////                    fragmentManager.tr.commitAllowingStateLoss();
//
//                }
//                break;
//            case R.id.llCategories:
//             /*   Intent intent = new Intent(MainActivity.this, Subcategory.class);
//                intent.putExtra("menuId", 0);
//                intent.putExtra("categoryList", new Gson().toJson(categoriesList));
//                   startActivity(intent);
//*/
//                setHighlight(mobikulLandingPageBinding.llBottomBar.llCategories);
//                if (!(f instanceof CategoriesFragment)) {
//                    CategoriesFragment categoriesFragment = new CategoriesFragment();
//                    fragmentManager = getSupportFragmentManager();
//                    mobikulLandingPageBinding.search.setVisibility(View.GONE);
//                    fragmentManager.beginTransaction().replace(R.id.fragment, categoriesFragment).commit();
//                }
//                break;
//            case R.id.llCart:
//                Intent menuIntent = new Intent(MainActivity.this, Cart.class);
//                menuIntent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
//                Fragment f1 = getSupportFragmentManager().findFragmentByTag("myOreder");
//                Fragment f2 = getSupportFragmentManager().findFragmentByTag("myWishlist");
//
//                if ((f1 != null && f1 instanceof MyOrders)) {
//                    startActivityForResult(menuIntent, 1);
//                } else
//                    startActivity(menuIntent);
//                break;
//            default:
//                break;
//        }
    }

    private void setHighlight(View view) {

        mobikulLandingPageBinding.llBottomBar.tvHome.setTextColor(ContextCompat.getColor(this, R.color.black));
        mobikulLandingPageBinding.llBottomBar.tvHome.setCompoundDrawablesWithIntrinsicBounds(0, R.drawable.ic_home_new, 0, 0);

        mobikulLandingPageBinding.llBottomBar.tvCategories.setTextColor(ContextCompat.getColor(this, R.color.black));
        mobikulLandingPageBinding.llBottomBar.tvCategories.setCompoundDrawablesWithIntrinsicBounds(0, R.drawable.ic_categories_new, 0, 0);

        mobikulLandingPageBinding.llBottomBar.tvCart.setTextColor(ContextCompat.getColor(this, R.color.black));
        mobikulLandingPageBinding.llBottomBar.tvCart.setCompoundDrawablesWithIntrinsicBounds(0, R.drawable.ic_cart_new, 0, 0);

        mobikulLandingPageBinding.llBottomBar.tvAccount.setTextColor(ContextCompat.getColor(this, R.color.black));
        mobikulLandingPageBinding.llBottomBar.tvAccount.setCompoundDrawablesWithIntrinsicBounds(0, R.drawable.ic_account_new, 0, 0);
        if (view.getId() == R.id.llHome) {
            mobikulLandingPageBinding.llBottomBar.tvHome.setTextColor(ContextCompat.getColor(this, R.color.primary_color));
            mobikulLandingPageBinding.llBottomBar.tvHome.setCompoundDrawablesWithIntrinsicBounds(0, R.drawable.ic_home_new_selected, 0, 0);

        } else if (view.getId() == R.id.llCategories) {
            mobikulLandingPageBinding.llBottomBar.tvCategories.setTextColor(ContextCompat.getColor(this, R.color.primary_color));
            mobikulLandingPageBinding.llBottomBar.tvCategories.setCompoundDrawablesWithIntrinsicBounds(0, R.drawable.ic_categories_selected, 0, 0);

        } else if (view.getId() == R.id.llCart) {
            mobikulLandingPageBinding.llBottomBar.tvCart.setTextColor(ContextCompat.getColor(this, R.color.primary_color));
            mobikulLandingPageBinding.llBottomBar.tvCart.setCompoundDrawablesWithIntrinsicBounds(0, R.drawable.ic_cart_new_selected, 0, 0);

        } else if (view.getId() == R.id.llAccount) {
            mobikulLandingPageBinding.llBottomBar.tvAccount.setTextColor(ContextCompat.getColor(this, R.color.primary_color));
            mobikulLandingPageBinding.llBottomBar.tvAccount.setCompoundDrawablesWithIntrinsicBounds(0, R.drawable.ic_my_account_selected, 0, 0);

        }
    }
}