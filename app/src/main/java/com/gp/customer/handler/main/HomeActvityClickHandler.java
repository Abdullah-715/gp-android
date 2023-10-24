package com.gp.customer.handler.main;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;

import androidx.fragment.app.FragmentTransaction;
import androidx.appcompat.app.AppCompatActivity;

import android.util.Log;
import android.view.View;

import com.gp.customer.ApplicationConstant;
import com.gp.customer.R;
import com.gp.customer.activity.MainActivity;
import com.gp.customer.activity.NewLoginActivity;
import com.gp.customer.activity.NotificationActivity;
import com.gp.customer.activity.TrackOrder;
import com.gp.customer.fragments.MyOrders;
import com.gp.customer.fragments.MyWishlistFragment;
import com.gp.customer.helper.AppSharedPref;

/**
 * Created by ashwini.gupta on 10/2/17.
 */

public class HomeActvityClickHandler {
    protected final int INTENT_LOGIN = 0;
    Context mContext;
//    CallbackManager mCallbackManager;
    String TAG = "HomeActvityClickHandler";
    String email = "";
    String firstName = "";
    String lastName = "";
    boolean flag = false;

    public HomeActvityClickHandler(Context context) {
        mContext = context;
    }

    public void onClickMorePage(View view, MainActivity obj) {
      /*  if (obj.mobikulLandingPageBinding.navDrawerViewPagesRecyclerView.getVisibility() == View.VISIBLE) {
            obj.mobikulLandingPageBinding.navDrawerViewPagesRecyclerView.setVisibility(View.GONE);
            flag = false;
        }else {
            obj.mobikulLandingPageBinding.navDrawerViewPagesRecyclerView.setVisibility(View.VISIBLE);
            Helper.scrollToBottomView(obj.mobikulLandingPageBinding.leftdrawerScrollView
                    ,obj.mobikulLandingPageBinding.navDrawerViewPagesRecyclerView);
            flag = true;
        }*/
    }

    public void onNotificatonClick(View view, MainActivity obj) {
        Intent intent = new Intent(view.getContext(), NotificationActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
//        ((MainActivity) view.getContext()).closeDrawer();
//        obj.closeDrawer();
        view.getContext().startActivity(intent);
    }

    public void onAccounInfoClick(View view, MainActivity obj) {
        Intent i = new Intent(view.getContext(), MainActivity.class);
        i.putExtra("accountinfo", "accountinfo");
//        i.setFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP /*| Intent.FLAG_ACTIVITY_CLEAR_TOP*/);
        obj.closeDrawer();
        view.getContext().startActivity(i);
    }


    public void onMyWishlistClick(View view, MainActivity obj) {
        FragmentTransaction fragmentTransaction;
        fragmentTransaction = ((AppCompatActivity) mContext).getSupportFragmentManager().beginTransaction();
        Log.d("TAG", "onClickViewOrderDetail: " + fragmentTransaction.toString());
        fragmentTransaction.setCustomAnimations(android.R.anim.slide_in_left, android.R.anim.slide_out_right, android.R.anim.slide_in_left, android.R.anim.slide_out_right);
        MyWishlistFragment myOrders = MyWishlistFragment.newInstance("mywishlist", "");
        fragmentTransaction.replace(android.R.id.content, myOrders, MyWishlistFragment.class.getSimpleName());
        fragmentTransaction.addToBackStack(MyWishlistFragment.class.getSimpleName() + "BackStack");
        fragmentTransaction.commit();

//        MyWishlistFragment myAccountFragment = new MyWishlistFragment();
//        FragmentManager fragmentManager = ((AppCompatActivity)obj).getSupportFragmentManager();
//        fragmentManager.beginTransaction().replace(R.id.fragment, myAccountFragment).commit();
//        Intent i = new Intent(view.getContext(), MainActivity.class);
//        i.putExtra("wishList", "wishList");
//        i.setFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP/* | Intent.FLAG_ACTIVITY_CLEAR_TOP*/);
//        view.getContext().startActivity(i);
    }

    public void onSocialClick(View view) {
        String url = "";
        switch (view.getId()) {
            case R.id.fb_icon:
                url = ApplicationConstant.FACEBOOK_LINK;
                break;
            case R.id.lkdn_icon:
                url = ApplicationConstant.LINKEDLN_LINK;
                break;
            case R.id.tw_icon:
                url = ApplicationConstant.TWITTER_LINK;
                break;
            case R.id.inst_icon:
                url = ApplicationConstant.INSTAGRAM_LINK;
                break;
        }
        if (url.isEmpty()) {
            return;
        }
        Intent i = new Intent(Intent.ACTION_VIEW);
        i.setData(Uri.parse(url));
        view.getContext().startActivity(i);
    }

    public void onMyOrderClick(View view, MainActivity obj) {
        FragmentTransaction fragmentTransaction;
        fragmentTransaction = ((AppCompatActivity) mContext).getSupportFragmentManager().beginTransaction();
        Log.d("TAG", "onClickViewOrderDetail: " + fragmentTransaction.toString());
        fragmentTransaction.setCustomAnimations(android.R.anim.slide_in_left, android.R.anim.slide_out_right, android.R.anim.slide_in_left, android.R.anim.slide_out_right);
        MyOrders myOrders = MyOrders.newInstance("editBillingAddress", "");
        fragmentTransaction.replace(android.R.id.content, myOrders, MyOrders.class.getSimpleName());
        fragmentTransaction.addToBackStack(MyOrders.class.getSimpleName() + "BackStack");
        fragmentTransaction.commit();
//        Intent i = new Intent(view.getContext(), MainActivity.class);
//        i.putExtra("myorders", "myorders");
//        i.setFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP/* | Intent.FLAG_ACTIVITY_CLEAR_TOP*/);
//        view.getContext().startActivity(i);
//        MyOrders myAccountFragment = new MyOrders();
//        FragmentManager fragmentManager = mContext.getSupportFragmentManager();
//        fragmentManager.beginTransaction().replace(R.id.fragment, myAccountFragment).commit();
    }

    public void onMyAddressClick(View view, MainActivity obj) {
        Intent intent = new Intent(view.getContext(), MainActivity.class);
        intent.putExtra("myaddress", "myaddres");
        intent.setFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP/* | Intent.FLAG_ACTIVITY_SINGLE_TOP*/);
        view.getContext().startActivity(intent);

    }

    public void onLogoutClick(View view, MainActivity obj) {
        AppSharedPref.clearCustomerData(obj);
        Intent i = new Intent(view.getContext(), MainActivity.class);
        i.putExtra("logout", "logout");
        i.setFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP | Intent.FLAG_ACTIVITY_CLEAR_TOP);
        view.getContext().startActivity(i);
    }

    public void onSignUpClick(View view, MainActivity obj) {
        obj.closeDrawer();
        view.getContext().startActivity(new Intent(view.getContext(), NewLoginActivity.class).putExtra("signup", ""));
    }

    public void onLoginClick(View v) {
        ((MainActivity) mContext).startActivityForResult(new Intent(mContext, NewLoginActivity.class), INTENT_LOGIN);
    }

    public void onClickAllVendor(View v) {
        Intent i = new Intent(mContext, ((MainActivity) mContext).mSmartApplication.viewAllVendors());
        i.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
        mContext.startActivity(i);
    }

    public void onClickTrackOrder(View view, MainActivity obj) {
        Intent intent = new Intent(mContext, TrackOrder.class);
        mContext.startActivity(intent);
    }
}
