package com.gp.customer;

public interface ApplicationConstant {
//DEV
//    String BASE_URL = "https://www.gpq.qa/dev/";
//? PRODUCTION
    String BASE_URL = "https://www.gpq.qa/";
//? Test
//    String BASE_URL = "https://www.gpq.qa/dev";

    //String BASE_URL = "https://www.gpq.qa/";//https://general-products.ecarter.co/";
    String API_PASSWORD = "0iWH02utKIdGN547M9cV5s9q1YN49781";//"WDs8GJ4Xv4oUX346aOO2pI5rj755Sumq";//ih133Z237h9f7U2PlsM5T612Hyu099a3

//    String API_PASSWORD = "Nc0RJgm4UkQnlye32Ob517Uu619t51G9";
    String API_USER_NAME = "apiuser@gpq.qa";//api@gpq.qa
//    String API_USER_NAME = "api-auth@gpq.qa";
    String APP_PLAYSTORE_URL = "https://play.google.com/store/apps/details?id=com.gp.smartapp";
    String DEFAULT_FCM_TOPICS = "CS-Cart-MV";

    String TAG = "DEBUG";
    String PLATFORM = "android";
    /*  CheckoutActivity related constants  */
    String DEFAULT_CUSTOMER_ID = "";
    String DEFAULT_CUSTOMER_TYPE = "C";
    int DEFAULT_STORE_ID = 0;
    String DEFAULT_LANG_CODE = "";
    String DEFAULT_CURRENCY_CODE = "";
    String DEFAULT_GIFT_CODE = "";
    String DEFAULT_COMPANY_ID = "0";

    int DEFAULT_CONNECT_TIMEOUT_IN_MIN = 2;
    int DEFAULT_WRITE_TIMEOUT_IN_MIN = 2;
    int DEFAULT_READ_TIMEOUT_IN_MIN = 2;

    String CUSTOMER_PREF = "customerData";
    String CONFIGURATION_PREF = "configurationPreference";
    String FINGERPRINT_PREF = "fingerprintPreference";
    String CATEGORY_PREF = "categoryView";

    String KEY_COMPANY_ID = "companyId";
    String KEY_LANG_CODE = "langCode";
    String KEY_CURRENCY_CODE = "currencyCode";
    String KEY_GIFT_CODE = "giftCodeHash";
    String IS_FIRST_LAUNCH = "isFirstLaunch";
    String KEY_STORE_ID = "storeId";
    String KEY_IS_MOBILE_LOGIN_ENABLED = "isMobileLoginEnabled";
    String KEY_CART_COUNT = "cartCount";

    String KEY_CUSTOMER_NAME = "customerName";
    String KEY_CUSTOMER_EMAIL = "customerEmail";
    String KEY_CUSTOMER_PROFILE_IMAGE = "customerProfileImage";
    String KEY_CUSTOMER_BANNER_IMAGE = "customerBannerImage";
    String KEY_CUSTOMER_ID = "customerId";
    String KEY_ORDER_COUNT = "orderCount";
    String KEY_CUSTOMER_TYPE = "customerType";
    String KEY_CUSTOMER_IS_LOGGED_IN = "isLoggedIn";
    String KEY_CUSTOMER_FINGER_Enable = "fingerEnable";
    String KEY_CUSTOMER_FINGER_USER_NAME = "fingerUsername";
    String KEY_CUSTOMER_FINGER_PASSWORD = "fingerPassword";
    String KEY_CUSTOMER_IS_SELLER = "isSeller";
    String KEY_FCM = "fcmToken";
    String IS_FROM = "is_from";
    String USER_ID = "user_id";
    String MOBILE_NUMBER = "mobile_number";

//    /*Vendor Constant*/
//    String KEY_IS_VENDOR = "isVendor";

//    /*WalletConstant*/
//    String KEY_CUSTOMER_WALLET_ENABLE = "isWalletEnable";
//    String KEY_CUSTOMER_WALLET_TRANSFER = "isWalletTransfer";
//    String KEY_CUSTOMER_WALLET_AMOUNT = "walletAmount";
//    String KEY_CUSTOMER_WALLET_FORMATED_AMOUNT = "walletFormatedAmount";
//    String KEY_CUSTOMER_WALLET_CART_FORMATED_SUBTOTAL = "walletCartFormatedSubtotal";
//    String KEY_CUSTOMER_WALLET_CART_SUBTOTAL = "waletCartSubtotal";
//    String KEY_CUSTOMER_WALLET_CART_ID = "walletCartId";
//    String KEY_CUSTOMER_WALLET_CART_RECHARGE_AMOUNT = "rechargeAmount";
//    String KEY_CUSTOMER_WALLET_CART_SYSTEM = "walletCartSystem";
//    String KEY_CUSTOMER_WALLET_CART_TOTAL = "walletCashTotal";

    boolean DEFAULT_MOILE_LOGIN_VALUE = false;
    String DEFAULT_CART_COUNT = "0";

    String GUEST_ORDER_ID = "";
    String AFTER_COUPAN_CODE_TOTAL = "afterCouponCodeTotal";

    /*Category Pref */
    String ISGRID = "isGrid";
    double VERSION_NUMBER = 1.23;
    String FACEBOOK_LINK = "";
    String TWITTER_LINK = "";
    String INSTAGRAM_LINK = "";
    String PINTEREST_LINK = "";
    String GOOGLE_LINK = "";
    String LINKEDLN_LINK = "";

    enum StockTracking {
        TRACK_WITH_OPTION, TRACK_WITHOUT_OPTION, DO_NOT_TRACK
    }
}