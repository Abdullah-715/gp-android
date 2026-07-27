package com.gp.customer.activity;

import android.annotation.SuppressLint;
import android.app.AlertDialog;
import android.app.SearchManager;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.database.MatrixCursor;
import android.graphics.Color;
import android.graphics.Point;
import android.graphics.drawable.LayerDrawable;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Bundle;
import android.provider.BaseColumns;

import com.google.android.material.snackbar.Snackbar;

import androidx.core.app.ActivityOptionsCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import androidx.core.util.Pair;
import androidx.core.view.MenuItemCompat;
import androidx.cursoradapter.widget.CursorAdapter;
import androidx.cursoradapter.widget.SimpleCursorAdapter;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.SearchView;

import android.text.Html;
import android.util.Log;
import android.util.TypedValue;
import android.view.Display;
import android.view.Gravity;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.gp.customer.R;
import com.gp.customer.activity.new_otp.MobileInputActivity;
import com.gp.customer.analytics.SmartApplication;
import com.gp.customer.connection.RetrofitCalls;
import com.gp.customer.connection.RetrofitClient;
import com.gp.customer.fragments.MyOrders;
import com.gp.customer.fragments.MyWishlistFragment;
import com.gp.customer.handler.DataBaseHandler;
import com.gp.customer.helper.AppSharedPref;
import com.gp.customer.helper.TransitionHelper;
import com.gp.customer.model.BaseActivityModel;
import com.gp.customer.model.SearchData;
import com.gp.customer.model.SearchSuggestionModel;
import com.gp.customer.utility.Utils;
import com.google.android.gms.analytics.HitBuilders;
import com.google.android.gms.analytics.StandardExceptionParser;
import com.google.android.gms.analytics.Tracker;

import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import io.github.inflationx.calligraphy3.CalligraphyConfig;
import io.github.inflationx.calligraphy3.CalligraphyInterceptor;
import io.github.inflationx.viewpump.ViewPump;
import io.reactivex.disposables.CompositeDisposable;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

import static com.gp.customer.handler.main.HomeProductImageClickHandler.ARG_REVEAL_START_LOCATION;

@SuppressLint("Registered")
public class BaseActivity extends AppCompatActivity {

    protected static final int INTENT_LOGIN = 0;
    protected static final int INTENT_CHECKOUT = 1;
    public static Tracker mTracker;
    public static BaseActivity trackerObject;
    public static int MY_SNACK_DURATION = 10000;
    public SmartApplication mSmartApplication;
    public SearchView searchView;
    public MenuItem itemCart, itemShare;
    public boolean isInternetAvailable;
    public BaseActivityModel baseModelObj;
    public CompositeDisposable mCompositeDisposable = new CompositeDisposable();
    protected MenuItem itemBell;
    protected Menu menu;
    private BroadcastReceiver mMessageReceiver = new BroadcastReceiver() {
        @Override
        public void onReceive(Context context, Intent intent) {
        }
    };

    public void changeTextStatus(boolean isConnected) {
        // Change status according to boolean value
        if (isConnected) {
            Log.d("TAG", "changeTextStatus: " + "Connected");
        } else {
            Log.d("TAG", "changeTextStatus: " + "Disconnected");
        }
    }

    public void setToolBarTitle(ActionBar actionBar, String title) {
        if (actionBar != null) {
            TextView tv = new TextView(getApplicationContext());
            RelativeLayout.LayoutParams lp = new RelativeLayout.LayoutParams(
                    RelativeLayout.LayoutParams.MATCH_PARENT, // Width of TextView
                    RelativeLayout.LayoutParams.WRAP_CONTENT); // Height of TextView
            tv.setLayoutParams(lp);
            tv.setText(title);
            tv.setGravity(Gravity.LEFT | Gravity.START);
            tv.setTextColor(Color.WHITE);
            tv.setTextSize(TypedValue.COMPLEX_UNIT_SP, 15);
            actionBar.setDisplayOptions(ActionBar.DISPLAY_SHOW_CUSTOM);
            actionBar.setDisplayHomeAsUpEnabled(true);
            actionBar.setCustomView(tv);
        }
    }

    /*@Override
    protected void attachBaseContext(Context newBase) {
//        super.attachBaseContext(CalligraphyContextWrapper.wrap(newBase));
        super.attachBaseContext(ViewPumpContextWrapper.wrap(newBase));
    }
*/
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getResources().getBoolean(R.bool.is_right_to_left)) {
          /*  ViewPump.init(ViewPump.builder()
                    .addInterceptor(new CalligraphyInterceptor(
                            new CalligraphyConfig.Builder()

                                    .setDefaultFontPath("fonts/Cairo-Regular.ttf")
                                    .setFontAttrId(R.attr.fontPath)
                                    .build()))
                    .build());
*/
            ViewPump.init(ViewPump.builder()
                    .addInterceptor(new CalligraphyInterceptor(
                            new CalligraphyConfig.Builder()
                                    .setDefaultFontPath("fonts/Cairo-Regular.ttf")
                                    .setFontAttrId(io.github.inflationx.calligraphy3.R.attr.fontPath)
                                    .build()))
                    .build());
           /* CalligraphyConfig.initDefault(new CalligraphyConfig.Builder()
                    .setDefaultFontPath("fonts/Cairo-Regular.ttf")
                    .setFontAttrId(R.attr.fontPath)
                    .build()
            );*/
        }
        baseModelObj = new BaseActivityModel();
        mSmartApplication = (SmartApplication) getApplication();
        if (trackerObject == null)
            trackerObject = new BaseActivity();
        if (mTracker == null)
            mTracker = mSmartApplication.getDefaultTracker();

        mTracker.send(new HitBuilders.ExceptionBuilder().build());
        trackScreen();
    }

    private void trackScreen() {
        String name = this.getClass().getName();
        mTracker.setScreenName("" + name);
        mTracker.send(new HitBuilders.ScreenViewBuilder().build());
    }

    public void hideSoftKeyboard(View v) {
        if (getCurrentFocus() != null) {
            InputMethodManager inputMethodManager = (InputMethodManager) getSystemService(INPUT_METHOD_SERVICE);
            if (inputMethodManager != null) {
                inputMethodManager.hideSoftInputFromWindow(getCurrentFocus().getWindowToken(), 0);
            }
        }
    }

    public void showSoftKeyboard(View view) {
        InputMethodManager inputMethodManager = (InputMethodManager) getSystemService(INPUT_METHOD_SERVICE);
        view.requestFocus();
        if (inputMethodManager != null) {
            inputMethodManager.showSoftInput(view, 0);
        }
    }

    public void deleteNotificationIdFromDataBase(String notificationId) {
        DataBaseHandler db = new DataBaseHandler(this);
        Log.d("DEBUG", "deleteNotificationIdFromDataBase notificationId " + notificationId);
        db.deleteNotification(notificationId);
        db.close();
    }

    protected void setNotificationIconBadge() {
        DataBaseHandler db = new DataBaseHandler(this);
        Log.d("DEBUG: ", "DataBaseHandler.. BaseACtivity");
        // Reading all notificationId
        Log.d("DEBUG: ", "Reading all notificationId..");
        List<String> notificationIdList = db.getAllNotification();
        for (String str : notificationIdList) {
            // Writing Contacts to log
            Log.d("DEBUG notificationId: ", str);
            //
        }
        db.close();
        LayerDrawable icon = (LayerDrawable) itemBell.getIcon();
        Utils.setBadgeCount(this, icon, "" + notificationIdList.size());
        baseModelObj.setNotificationCount("" + notificationIdList.size());
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (itemCart != null) {
            LayerDrawable icon = (LayerDrawable) itemCart.getIcon();
            // Update LayerDrawable's BadgeDrawable
            Utils.setBadgeCount(this, icon, AppSharedPref.getCartCount(this));
        }
        LocalBroadcastManager.getInstance(this).registerReceiver(mMessageReceiver, new IntentFilter("my-event"));
    }

    //Must unregister onPause()
    @Override
    protected void onPause() {
        super.onPause();
        LocalBroadcastManager.getInstance(this).unregisterReceiver(mMessageReceiver);
    }

    @Override
    public void onBackPressed() {
        FragmentManager fm = getSupportFragmentManager();
        if (fm.getBackStackEntryCount() > 0) {
            fm.popBackStack();
        } else {
            super.onBackPressed();
        }
    }

    public void trackException(Exception e, Context ctx) {
        if (e != null) {
            mTracker.send(new HitBuilders.ExceptionBuilder()
                    .setDescription(
                            new StandardExceptionParser(ctx, null)
                                    .getDescription(Arrays.toString(Thread.currentThread().getStackTrace()), e))
                    .setFatal(false)
                    .build()
            );
        }
    }

    public Snackbar getCustomSnackBar(View view, String msg, int duration) {
        Snackbar snackBarView = Snackbar.make(view, Html.fromHtml(msg) + "", Snackbar.LENGTH_LONG)
                .setDuration(duration);
        snackBarView.show();
        View mySnackBarView = snackBarView.getView();
        TextView tv = mySnackBarView.findViewById(com.google.android.material.R.id.snackbar_text);
        if (tv != null) {
            tv.setTextColor(Color.WHITE);
            tv.setSingleLine(false);
        }
        return snackBarView;
    }

    public void retryConnection(View v) {
        Intent intent = getIntent();
        intent.putExtra("Reload", "");
        intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
        startActivity(intent);
        finish();
    }

    public void onCancel(View v) {
        finish();
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();
        if (id == android.R.id.home) {
            onBackPressed();
            return true;
        }
        if (id == R.id.action_settings) {
            MenuItem loginMenuItem = menu.findItem(R.id.login);
            MenuItem signupMenuItem = menu.findItem(R.id.signup);
            MenuItem profileMenuItem = menu.findItem(R.id.accountinfo);
            if (AppSharedPref.isLoggedIn(this)) {
                loginMenuItem.setTitle(getResources().getString(R.string.logout_title));
                signupMenuItem.setVisible(false);
                profileMenuItem.setVisible(true);

            } else {
                loginMenuItem.setTitle(getResources().getString(R.string.login_title));
                signupMenuItem.setVisible(true);
                profileMenuItem.setVisible(false);
            }
        }
        if (id == R.id.login) {
            if (AppSharedPref.isLoggedIn(this)) {
                showToast(getString(R.string.logout_msg));
            }
            onCLickLoginButton();
        }

        if (id == R.id.action_bell) {
            Intent intent = new Intent(this, NotificationActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
            startActivity(intent);
        }

        if (id == R.id.accountinfo) {
            Intent i = new Intent(this, EditAccountActivity.class);
            i.putExtra("accountinfo", "accountinfo");
            i.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
            startActivity(i);
        }
        if (id == R.id.mywishlist) {
            Intent i = new Intent(this, MainActivity.class);
            i.putExtra("wishList", "wishList");
            i.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
            startActivity(i);
        }
        if (id == R.id.myorders) {
            Intent i = new Intent(this, MainActivity.class);
            i.putExtra("myorders", "myorders");
            i.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
            startActivity(i);
        }
//        if (id == R.id.allVender) {
//            Intent i = new Intent(this, mSmartApplication.viewAllVendors());
//            i.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
//            startActivity(i);
//        }
        if (id == R.id.signup) {
            startActivity(new Intent(this, NewSignUpActivity.class).putExtra("signup", ""));
        }
        return true;
    }

    protected void onCLickLoginButton() {
        if (AppSharedPref.isLoggedIn(this)) {
            AppSharedPref.clearCustomerData(this);
            baseModelObj.setLogin(false);
            Intent i = new Intent(this, MainActivity.class);
            i.putExtra("logout", "logout");
//            i.setFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP | Intent.FLAG_ACTIVITY_CLEAR_TOP);
            startActivity(i);
            finish();
            Log.d("DEBUG", "DATA CLEARED");
        } else {
            startActivityForResult(new Intent(this, MobileInputActivity.class), INTENT_LOGIN);
        }
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.main, menu);
        this.menu = menu;

        MenuItem searchItem = menu.findItem(R.id.search);
        searchView = (SearchView) MenuItemCompat.getActionView(searchItem);
        SearchManager searchManager = (SearchManager) getSystemService(Context.SEARCH_SERVICE);
        if (searchManager != null) {
            searchView.setSearchableInfo(searchManager.getSearchableInfo(new ComponentName(this, CategoryActivity.class)));
        }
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
                String id = searchDataList.get(position).getProductId();
                String name = searchDataList.get(position).getProduct();
                Intent in = new Intent(BaseActivity.this, ViewProductSimple1.class);
                in.putExtra("idOfProduct", id);
                in.putExtra("nameOfProduct", name);
                int[] startingLocation = new int[2];
                startingLocation[0] += 330;
                startingLocation[1] += 300;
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
                    RetrofitCalls.getSearchSuggestion(BaseActivity.this, new Callback<SearchSuggestionModel>() {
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
                            t.printStackTrace();
                        }
                    }, newText);
                }
                return true;
            }
        });


//        if (mSmartApplication.viewAllVendors() != null) {
//            menu.findItem(R.id.allVender).setVisible(true);
//        }

        itemCart = menu.findItem(R.id.action_cart);
        LayerDrawable icon2 = (LayerDrawable) itemCart.getIcon();
        Utils.setBadgeCount(this, icon2, AppSharedPref.getCartCount(this));

        itemCart.setOnMenuItemClickListener(item -> {
            Intent menuIntent = new Intent(BaseActivity.this, Cart.class);
            menuIntent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
            Fragment f = getSupportFragmentManager().findFragmentByTag("myOreder");
            Fragment f1 = getSupportFragmentManager().findFragmentByTag("myWishlist");

            if ((f != null && f instanceof MyOrders) || (f1 != null && f1 instanceof MyWishlistFragment)) {
                startActivityForResult(menuIntent, 1);
            } else
                startActivity(menuIntent);
            return true;
        });

        MenuItemCompat.setOnActionExpandListener(searchItem,
                new MenuItemCompat.OnActionExpandListener() {
                    @Override
                    public boolean onMenuItemActionCollapse(MenuItem item) {
                        itemCart.setVisible(true);
                        return true; // Return true to collapse action view
                    }

                    @Override
                    public boolean onMenuItemActionExpand(MenuItem item) {
                        itemCart.setVisible(false);
                        return true; // Return true to expand action view
                    }
                });
        return true;
    }

    public void isOnline() {
        ConnectivityManager conMgr = (ConnectivityManager) getApplicationContext().getSystemService(Context.CONNECTIVITY_SERVICE);
        NetworkInfo netInfo = null;
        if (conMgr != null) {
            netInfo = conMgr.getActiveNetworkInfo();
        }

        if (!(netInfo == null || !netInfo.isConnected() || !netInfo.isAvailable())) {
            isInternetAvailable = true;
        } else {
            isInternetAvailable = false;
            setContentView(R.layout.connection_not_available);
        }
    }

    protected void showDialog(Context mContext) {
        DialogInterface.OnClickListener dialogClickListener = new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                switch (which) {
                    case DialogInterface.BUTTON_POSITIVE:
                        Intent intent = getIntent();
                        intent.putExtra("Reload", "");
                        intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                        overridePendingTransition(0, 0);
                        startActivity(intent);
                        finish();
                        break;

                    case DialogInterface.BUTTON_NEGATIVE:
                        //No button clicked
                        finish();
                        break;
                }
            }
        };
        AlertDialog.Builder builder = new AlertDialog.Builder(mContext);
        builder.setCancelable(false);
        builder.setMessage(getResources().getString(R.string.intenet_unavailable)).setNegativeButton(getResources().getString(android.R.string.cancel)
                , dialogClickListener).setPositiveButton(getResources().getString(R.string.retry), dialogClickListener);
    }

    public int getScreenWidth(AppCompatActivity myActivity) {
        Display display = myActivity.getWindowManager().getDefaultDisplay();
        Point size = new Point();
        display.getSize(size);
        return size.x;
    }

    protected int getScreenHeight() {
        Display display = getWindowManager().getDefaultDisplay();
        Point size = new Point();
        display.getSize(size);
        return size.y;
    }

    protected int GetPixelFromDips(float pixels) {
        final float scale = getResources().getDisplayMetrics().density;
        return (int) (pixels * scale + 0.5f);
    }

    public void showToast(String text) {
        Toast.makeText(getApplicationContext(), text + "", Toast.LENGTH_SHORT).show();
    }

    public void updateCartItem(String count, Context context) {
        LayerDrawable icon = (LayerDrawable) itemCart.getIcon();
        // Update LayerDrawable's BadgeDrawable
        Utils.setBadgeCount(context, icon, count);
    }

    public @SuppressWarnings("unchecked")
    void transitionTo(Intent i) {
        final Pair<View, String>[] pairs = TransitionHelper.createSafeTransitionParticipants(this, true);
        ActivityOptionsCompat transitionActivityOptions = ActivityOptionsCompat.makeSceneTransitionAnimation(this, pairs);
        startActivity(i, transitionActivityOptions.toBundle());
    }

    @Override
    protected void onStop() {
        super.onStop();
        mCompositeDisposable.clear();
        RetrofitClient.getDispatcher().cancelAll();
    }
}