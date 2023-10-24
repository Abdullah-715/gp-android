package com.gp.customer.helper;

import android.content.Context;
import android.content.SharedPreferences;

import java.util.HashSet;
import java.util.Set;

import static android.content.Context.MODE_PRIVATE;
import static com.gp.customer.ApplicationConstant.AFTER_COUPAN_CODE_TOTAL;
import static com.gp.customer.ApplicationConstant.CATEGORY_PREF;
import static com.gp.customer.ApplicationConstant.CONFIGURATION_PREF;
import static com.gp.customer.ApplicationConstant.CUSTOMER_PREF;
import static com.gp.customer.ApplicationConstant.DEFAULT_CART_COUNT;
import static com.gp.customer.ApplicationConstant.DEFAULT_COMPANY_ID;
import static com.gp.customer.ApplicationConstant.DEFAULT_CURRENCY_CODE;
import static com.gp.customer.ApplicationConstant.DEFAULT_CUSTOMER_ID;
import static com.gp.customer.ApplicationConstant.DEFAULT_CUSTOMER_TYPE;
import static com.gp.customer.ApplicationConstant.DEFAULT_LANG_CODE;
import static com.gp.customer.ApplicationConstant.DEFAULT_MOILE_LOGIN_VALUE;
import static com.gp.customer.ApplicationConstant.DEFAULT_STORE_ID;
import static com.gp.customer.ApplicationConstant.FINGERPRINT_PREF;
import static com.gp.customer.ApplicationConstant.GUEST_ORDER_ID;
import static com.gp.customer.ApplicationConstant.ISGRID;
import static com.gp.customer.ApplicationConstant.KEY_CART_COUNT;
import static com.gp.customer.ApplicationConstant.KEY_COMPANY_ID;
import static com.gp.customer.ApplicationConstant.KEY_CURRENCY_CODE;
import static com.gp.customer.ApplicationConstant.KEY_CUSTOMER_BANNER_IMAGE;
import static com.gp.customer.ApplicationConstant.KEY_CUSTOMER_EMAIL;
import static com.gp.customer.ApplicationConstant.KEY_CUSTOMER_FINGER_Enable;
import static com.gp.customer.ApplicationConstant.KEY_CUSTOMER_FINGER_PASSWORD;
import static com.gp.customer.ApplicationConstant.KEY_CUSTOMER_FINGER_USER_NAME;
import static com.gp.customer.ApplicationConstant.KEY_CUSTOMER_ID;
import static com.gp.customer.ApplicationConstant.KEY_CUSTOMER_IS_LOGGED_IN;
import static com.gp.customer.ApplicationConstant.KEY_CUSTOMER_IS_SELLER;
import static com.gp.customer.ApplicationConstant.KEY_CUSTOMER_NAME;
import static com.gp.customer.ApplicationConstant.KEY_CUSTOMER_PROFILE_IMAGE;
import static com.gp.customer.ApplicationConstant.KEY_CUSTOMER_TYPE;
//import static com.general_products.smartapp.ApplicationConstant.KEY_CUSTOMER_WALLET_AMOUNT;
//import static com.general_products.smartapp.ApplicationConstant.KEY_CUSTOMER_WALLET_CART_FORMATED_SUBTOTAL;
//import static com.general_products.smartapp.ApplicationConstant.KEY_CUSTOMER_WALLET_CART_ID;
//import static com.general_products.smartapp.ApplicationConstant.KEY_CUSTOMER_WALLET_CART_RECHARGE_AMOUNT;
//import static com.general_products.smartapp.ApplicationConstant.KEY_CUSTOMER_WALLET_CART_SUBTOTAL;
//import static com.general_products.smartapp.ApplicationConstant.KEY_CUSTOMER_WALLET_CART_SYSTEM;
//import static com.general_products.smartapp.ApplicationConstant.KEY_CUSTOMER_WALLET_CART_TOTAL;
//import static com.general_products.smartapp.ApplicationConstant.KEY_CUSTOMER_WALLET_ENABLE;
//import static com.general_products.smartapp.ApplicationConstant.KEY_CUSTOMER_WALLET_FORMATED_AMOUNT;
//import static com.general_products.smartapp.ApplicationConstant.KEY_CUSTOMER_WALLET_TRANSFER;
import static com.gp.customer.ApplicationConstant.KEY_FCM;
import static com.gp.customer.ApplicationConstant.KEY_GIFT_CODE;
import static com.gp.customer.ApplicationConstant.KEY_IS_MOBILE_LOGIN_ENABLED;
//import static com.general_products.smartapp.ApplicationConstant.KEY_IS_VENDOR;
import static com.gp.customer.ApplicationConstant.KEY_LANG_CODE;
import static com.gp.customer.ApplicationConstant.KEY_ORDER_COUNT;
import static com.gp.customer.ApplicationConstant.KEY_STORE_ID;

/**
 * Created by Aman Gupta on 11/07/17. @Webkul Software Private limited
 */


//IN THIS FILE RETURN TYPE OF VARIOUS HAS BEEN TYPECASTED DUE TO CONFLICTS IN SOME DEVICES

public class AppSharedPref {

    public static SharedPreferences getSharedPreference(Context context, String preferenceFile) {
        return context.getSharedPreferences(preferenceFile, MODE_PRIVATE);
    }

    public static SharedPreferences.Editor getSharedPreferenceEditor(Context context, String preferenceFile) {
        return context.getSharedPreferences(preferenceFile, MODE_PRIVATE).edit();
    }


    public static String getLanguageCode(Context context) {
        return getSharedPreference(context, CONFIGURATION_PREF).getString(KEY_LANG_CODE, DEFAULT_LANG_CODE);
    }

    public static void setLanguageCode(Context context, String languageCode) {
        getSharedPreferenceEditor(context, CONFIGURATION_PREF).putString(KEY_LANG_CODE, languageCode).commit();
    }

    public static String getCurrencyCode(Context context) {
        return getSharedPreference(context, CONFIGURATION_PREF).getString(KEY_CURRENCY_CODE, DEFAULT_CURRENCY_CODE);
    }

    public static void setCurrencyCode(Context context, String currencyCode) {
        getSharedPreferenceEditor(context, CONFIGURATION_PREF).putString(KEY_CURRENCY_CODE, currencyCode).commit();
    }


    public static Set<String> getGiftCode(Context context) {
        return getSharedPreference(context, CUSTOMER_PREF).getStringSet(KEY_GIFT_CODE, new HashSet<String>());
    }

    public static void setGiftCode(Context context, Set<String> giftCode) {
//        getSharedPreferenceEditor(context, CUSTOMER_PREF).putString(KEY_GIFT_CODE, giftCode).commit();
        getSharedPreferenceEditor(context, CUSTOMER_PREF).putStringSet(KEY_GIFT_CODE, giftCode).commit();
    }


    public static int getStoreId(Context context) {
        try {
            return getSharedPreference(context, CONFIGURATION_PREF).getInt(KEY_STORE_ID, DEFAULT_STORE_ID);
        } catch (ClassCastException e) {
            return Integer.parseInt(getSharedPreference(context, CONFIGURATION_PREF).getString(KEY_STORE_ID, String.valueOf(DEFAULT_STORE_ID)));
        }
    }

    public static void setStoreId(Context context, String storeId) {
        getSharedPreferenceEditor(context, CONFIGURATION_PREF).putString(KEY_STORE_ID, storeId).commit();
    }

    public static void clearCustomerData(Context context) {
        getSharedPreferenceEditor(context, CUSTOMER_PREF).clear().commit();
    }

    public static boolean isLoggedIn(Context context) {
        try {
            return getSharedPreference(context, CUSTOMER_PREF).getBoolean(KEY_CUSTOMER_IS_LOGGED_IN, false);
        } catch (ClassCastException e) {
            return Boolean.parseBoolean(getSharedPreference(context, CUSTOMER_PREF).getString(KEY_CUSTOMER_IS_LOGGED_IN, String.valueOf(false)));
        }
    }

    public static void setLoggedIn(Context context, boolean login) {
        getSharedPreferenceEditor(context, CUSTOMER_PREF).putBoolean(KEY_CUSTOMER_IS_LOGGED_IN, login).commit();
    }

    public static void setCustomerName(Context context, String customerName) {
        getSharedPreferenceEditor(context, CUSTOMER_PREF).putString(KEY_CUSTOMER_NAME, customerName).commit();
    }

    public static String getCustomerName(Context context) {
        return getSharedPreference(context, CUSTOMER_PREF).getString(KEY_CUSTOMER_NAME, "");
    }

    public static void setCustomerEmail(Context context, String customerEmail) {
        getSharedPreferenceEditor(context, CUSTOMER_PREF).putString(KEY_CUSTOMER_EMAIL, customerEmail).commit();
    }

    public static String getCustomerEmail(Context context) {
        return getSharedPreference(context, CUSTOMER_PREF).getString(KEY_CUSTOMER_EMAIL, "");
    }


    public static String getCustomerId(Context context) {
        try {

            return getSharedPreference(context, CUSTOMER_PREF).getString(KEY_CUSTOMER_ID, DEFAULT_CUSTOMER_ID);
        } catch (ClassCastException e) {
            return getSharedPreference(context, CUSTOMER_PREF).getString(KEY_CUSTOMER_ID, DEFAULT_CUSTOMER_ID);
        }
    }

    public static void setCustomerId(Context context, String customerId) {
        getSharedPreferenceEditor(context, CUSTOMER_PREF).putString(KEY_CUSTOMER_ID, customerId).commit();
    }


    public static void setOrderCount(Context context, String orderTotal) {
        getSharedPreferenceEditor(context, CUSTOMER_PREF).putString(KEY_ORDER_COUNT, orderTotal).apply();
    }

    public static String getOrderCount(Context context) {
        return getSharedPreference(context, CUSTOMER_PREF).getString(KEY_ORDER_COUNT, "0");
    }

    public static String getCustomerType(Context context) {
        try {

            return getSharedPreference(context, CUSTOMER_PREF).getString(KEY_CUSTOMER_TYPE, DEFAULT_CUSTOMER_TYPE);
        } catch (ClassCastException e) {
            return getSharedPreference(context, CUSTOMER_PREF).getString(KEY_CUSTOMER_TYPE, DEFAULT_CUSTOMER_TYPE);
        }
    }

    public static void setCustomerType(Context context, String customerType) {
        getSharedPreferenceEditor(context, CUSTOMER_PREF).putString(KEY_CUSTOMER_TYPE, customerType).commit();
    }


    public static String getCustomerProfileImage(Context context, String defaultValue) {
        return getSharedPreference(context, CUSTOMER_PREF).getString(KEY_CUSTOMER_PROFILE_IMAGE, defaultValue);
    }

    public static String getCustomerBannerImage(Context context, String defaultValue) {
        return getSharedPreference(context, CUSTOMER_PREF).getString(KEY_CUSTOMER_BANNER_IMAGE, defaultValue);
    }

    public static int getCartCount(Context context, int defaultValue) {
        try {
            return getSharedPreference(context, CUSTOMER_PREF).getInt(KEY_CART_COUNT, defaultValue);
        } catch (ClassCastException e) {
            return Integer.parseInt(getSharedPreference(context, CUSTOMER_PREF).getString(KEY_CART_COUNT, String.valueOf(defaultValue)));
        }
    }

    public static void setMobileLoginEnabled(Context context, boolean isMobileLoginEnabled) {
        getSharedPreferenceEditor(context, CONFIGURATION_PREF).putBoolean(KEY_IS_MOBILE_LOGIN_ENABLED, isMobileLoginEnabled).commit();
    }

    public static boolean getMobileLoginEnabled(Context context) {
        try {

            return getSharedPreference(context, CONFIGURATION_PREF).getBoolean(KEY_IS_MOBILE_LOGIN_ENABLED, DEFAULT_MOILE_LOGIN_VALUE);
        } catch (ClassCastException e) {
            return Boolean.parseBoolean(getSharedPreference(context, CONFIGURATION_PREF).getString(KEY_IS_MOBILE_LOGIN_ENABLED, String.valueOf(DEFAULT_MOILE_LOGIN_VALUE)));
        }
    }

    public static void setCompanyId(Context context, String companyId) {
        companyId = "0";
        getSharedPreferenceEditor(context, CONFIGURATION_PREF).putString(KEY_COMPANY_ID, companyId).commit();
    }

    public static String getCompanyId(Context context) {
        return getSharedPreference(context, CONFIGURATION_PREF).getString(KEY_COMPANY_ID, DEFAULT_COMPANY_ID);
    }

    public static void setCartCount(Context context, String cartTotal) {
        getSharedPreferenceEditor(context, CUSTOMER_PREF).putString(KEY_CART_COUNT, cartTotal).apply();
    }

    public static String getCartCount(Context context) {
        return getSharedPreference(context, CUSTOMER_PREF).getString(KEY_CART_COUNT, DEFAULT_CART_COUNT);
    }

    public static void setCustomerFingerEnable(Context context, boolean enable) {
        getSharedPreferenceEditor(context, FINGERPRINT_PREF).putBoolean(KEY_CUSTOMER_FINGER_Enable, enable).apply();
    }

    public static boolean isCustomerFingerEnable(Context context) {
        return getSharedPreference(context, FINGERPRINT_PREF).getBoolean(KEY_CUSTOMER_FINGER_Enable, false);
    }

    public static void setCustomerFingreUserName(Context context, String userName) {
        getSharedPreferenceEditor(context, FINGERPRINT_PREF).putString(KEY_CUSTOMER_FINGER_USER_NAME, userName).apply();
    }

    public static String getCustomerFingerUserName(Context context) {
        return getSharedPreference(context, FINGERPRINT_PREF).getString(KEY_CUSTOMER_FINGER_USER_NAME, "");
    }

    public static void setCustomerFingrePassword(Context context, String userPassword) {
        getSharedPreferenceEditor(context, FINGERPRINT_PREF).putString(KEY_CUSTOMER_FINGER_PASSWORD, userPassword).apply();
    }

    public static String getCustomerFingerPassword(Context context) {
        return getSharedPreference(context, FINGERPRINT_PREF).getString(KEY_CUSTOMER_FINGER_PASSWORD, "");
    }

    /*Seller*/

    public static boolean isSeller(Context context) {
        try {
            return getSharedPreference(context, CUSTOMER_PREF).getBoolean(KEY_CUSTOMER_IS_SELLER, false);
        } catch (ClassCastException e) {
            return Boolean.parseBoolean(getSharedPreference(context, CUSTOMER_PREF).getString(KEY_CUSTOMER_IS_SELLER, String.valueOf(false)));
        }
    }

    public static void setIsSeller(Context context, boolean isSeller) {
        getSharedPreferenceEditor(context, CUSTOMER_PREF).putBoolean(KEY_CUSTOMER_IS_SELLER, isSeller).commit();
    }

    public static void setFCMToken(Context context, String token) {
        getSharedPreferenceEditor(context, CONFIGURATION_PREF).putString(KEY_FCM, token).commit();
    }

    public static String getFCMToken(Context context) {
        return getSharedPreference(context, CONFIGURATION_PREF).getString(KEY_FCM, "");
    }

    /*GuestOrder*/
    public static void setGuestOrderID(Context context, String guestOrderId) {
        getSharedPreferenceEditor(context, CUSTOMER_PREF).putString(GUEST_ORDER_ID, guestOrderId).commit();
    }

    public static String getGuestOrderID(Context context) {
        return getSharedPreference(context, CUSTOMER_PREF).getString(GUEST_ORDER_ID, "");
    }

    /*CoupanCodeToal*/
    public static void setAfterCoupanCodeTotal(Context context, String afterCoupanCodeTotal) {
        getSharedPreferenceEditor(context, CUSTOMER_PREF).putString(AFTER_COUPAN_CODE_TOTAL, afterCoupanCodeTotal).commit();
    }

    public static String getCoupanCodeTotal(Context context) {
        return getSharedPreference(context, CUSTOMER_PREF).getString(AFTER_COUPAN_CODE_TOTAL, "");
    }

//    /*WalletInfomation*/
//    public static void setWalletEnable(Context context, boolean enable){
//        getSharedPreferenceEditor(context, CUSTOMER_PREF).putBoolean(KEY_CUSTOMER_WALLET_ENABLE, enable).commit();
//    }
//    public static boolean isWalletEnable(Context context){
//        return getSharedPreference(context, CUSTOMER_PREF).getBoolean(KEY_CUSTOMER_WALLET_ENABLE, false);
//    }
//    public static void setWalletTransfer(Context context, boolean transfer){
//        getSharedPreferenceEditor(context, CUSTOMER_PREF).putBoolean(KEY_CUSTOMER_WALLET_TRANSFER, transfer).commit();
//    }
//    public static boolean isWalletTransfer(Context context){
//        return getSharedPreference(context, CUSTOMER_PREF).getBoolean(KEY_CUSTOMER_WALLET_TRANSFER, false);
//    }
//    public static void setWalletAmount(Context context, double amount){
//        getSharedPreferenceEditor(context, CUSTOMER_PREF).putFloat(KEY_CUSTOMER_WALLET_AMOUNT, (float)amount).commit();
//    }
//    public static float getWalletAmount(Context context){
//        return getSharedPreference(context, CUSTOMER_PREF).getFloat(KEY_CUSTOMER_WALLET_AMOUNT, 0.0f);
//    }
//    public static void setWalletFormatedAmount(Context context, String amount){
//        getSharedPreferenceEditor(context, CUSTOMER_PREF).putString(KEY_CUSTOMER_WALLET_FORMATED_AMOUNT, amount).commit();
//    }
//    public static String getWalletFormatedAmount(Context context){
//        return getSharedPreference(context, CUSTOMER_PREF).getString(KEY_CUSTOMER_WALLET_FORMATED_AMOUNT, "0.0" + AppSharedPref.getCurrencyCode(context));
//    }
//
//    ////
//    public static void setWalletCartFormatedSubtotal(Context context, String amount){
//        getSharedPreferenceEditor(context, CUSTOMER_PREF).putString(KEY_CUSTOMER_WALLET_CART_FORMATED_SUBTOTAL, amount).commit();
//    }
//    public static String getWalletCartFormatedSubtotal(Context context){
//        return getSharedPreference(context, CUSTOMER_PREF).getString(KEY_CUSTOMER_WALLET_CART_FORMATED_SUBTOTAL, "0.0" + AppSharedPref.getCurrencyCode(context));
//    }
//    public static void setWalletCartSubtotal(Context context, float amount){
//        getSharedPreferenceEditor(context, CUSTOMER_PREF).putFloat(KEY_CUSTOMER_WALLET_CART_SUBTOTAL, amount).commit();
//    }
//    public static float getWalletCartSubtotal(Context context){
//        return getSharedPreference(context, CUSTOMER_PREF).getFloat(KEY_CUSTOMER_WALLET_CART_SUBTOTAL, 0.0f);
//    }
//    public static void setWalletCartId(Context context, String cartId){
//        getSharedPreferenceEditor(context, CUSTOMER_PREF).putString(KEY_CUSTOMER_WALLET_CART_ID, cartId).commit();
//    }
//    public static String getWalletCartId(Context context){
//        return getSharedPreference(context, CUSTOMER_PREF).getString(KEY_CUSTOMER_WALLET_CART_ID, "");
//    }
//    public static void setWalletCartRechargeAmount(Context context, String amount){
//        getSharedPreferenceEditor(context, CUSTOMER_PREF).putString(KEY_CUSTOMER_WALLET_CART_RECHARGE_AMOUNT, amount).commit();
//    }
//    public static String getWalletCartRechargeAmount(Context context){
//        return getSharedPreference(context, CUSTOMER_PREF).getString(KEY_CUSTOMER_WALLET_CART_RECHARGE_AMOUNT, "0.0" + AppSharedPref.getCurrencyCode(context));
//    }
//    public static void setWalletCartSystem(Context context, int system){
//        getSharedPreferenceEditor(context, CUSTOMER_PREF).putInt(KEY_CUSTOMER_WALLET_CART_SYSTEM, system).commit();
//    }
//    public static int getWalletCartSystem(Context context){
//        return getSharedPreference(context, CUSTOMER_PREF).getInt(KEY_CUSTOMER_WALLET_CART_SYSTEM, 0);
//    }
//
//    public static void setWalletCartTotal(Context context, String total){
//        getSharedPreferenceEditor(context, CUSTOMER_PREF).putString(KEY_CUSTOMER_WALLET_CART_TOTAL, total).commit();
//    }
//    public static String getWalletCartTotal(Context context){
//        return getSharedPreference(context, CUSTOMER_PREF).getString(KEY_CUSTOMER_WALLET_CART_TOTAL, "0");
//    }
////     ADDintional Shared DATA
////    public static isMainCreated()

    public static boolean isGridView(Context context) {
        return getSharedPreference(context, CATEGORY_PREF).getBoolean(ISGRID, false);
    }

    public static void setGridView(Context context, boolean isGrid) {
        getSharedPreferenceEditor(context, CATEGORY_PREF).putBoolean(ISGRID, isGrid).apply();
    }
}