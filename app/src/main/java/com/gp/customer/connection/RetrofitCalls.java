package com.gp.customer.connection;

import android.content.Context;
import android.util.Log;

import com.gp.customer.ApplicationConstant;
//import com.gp.customer.BuildConfig;
import com.gp.customer.databasehandler.DataBaseConstant;
import com.gp.customer.handler.checkout.SubmitPaytabOrderRequestData;
import com.gp.customer.handler.order.ReorderRequestData;
import com.gp.customer.helper.AppSharedPref;
import com.gp.customer.helper.Helper;
import com.gp.customer.model.AddToCartResponseModel;
import com.gp.customer.model.AdvanceLoginResponse;
import com.gp.customer.model.GetProfileCountryResponse;
import com.gp.customer.model.LoginRequest;
import com.gp.customer.model.MultipleProfileData;
import com.gp.customer.model.NormalResponse;
import com.gp.customer.model.OrderTrackModel;
import com.gp.customer.model.ReorderResponse;
import com.gp.customer.model.ReviewResponse;
import com.gp.customer.model.ReviewsData;
import com.gp.customer.model.SearchSuggestionModel;
import com.gp.customer.model.SelectMultipleProfileResponse;
import com.gp.customer.model.ViewProductSimpleModel;
import com.gp.customer.model.cart.AskGuestCheckoutResModel;
import com.gp.customer.model.cart.CartModel;
import com.gp.customer.model.category.CategoryModel;
import com.gp.customer.model.category.FilterDataModel;
import com.gp.customer.model.checkout.MultiProfileResponse;
import com.gp.customer.model.checkout.PaymentMethodFragModel;
import com.gp.customer.model.checkout.Profiles;
import com.gp.customer.model.checkout.ShippingMethodInfoModel;
import com.gp.customer.model.checkout.SubmitOrderResponseData;
import com.gp.customer.model.login.AdvanceOtpResponse;
import com.gp.customer.model.login.LoginResponse;
import com.gp.customer.model.main.HomepageData;
import com.gp.customer.model.main.PageDataModel;
import com.gp.customer.model.main.SubCategoryModel;
import com.gp.customer.model.notification.NotificationResponse;
import com.gp.customer.model.orders.MyOrdersModel;
import com.gp.customer.model.orders.OrderCommunicationModel;
import com.gp.customer.model.orders.OrderDetailsModel;
import com.gp.customer.model.orders.OrderDiscussionMSGModel;
import com.gp.customer.model.requestmodel.AddToCartRequest;
import com.gp.customer.model.requestmodel.BillingShippingRequestModel;
import com.gp.customer.model.requestmodel.CreateProfileRequest;
import com.gp.customer.model.requestmodel.CreateProfileRequestData;
import com.gp.customer.model.requestmodel.ForgotPasswordRequest;
import com.gp.customer.model.requestmodel.OfflineCartRequestData;
import com.gp.customer.model.requestmodel.OrderCommunicationMSGRequest;
import com.gp.customer.model.requestmodel.RegisterAccountRequest;
import com.gp.customer.model.requestmodel.SocialLoginRequest;
import com.gp.customer.model.requestmodel.SubmitOrderRequestData;
import com.gp.customer.model.requestmodel.SubmitReviewRequest;
import com.gp.customer.model.requestmodel.UpdateCartRequest;

import com.gp.customer.model.wishlist.WishlistModel;
import com.gp.customer.utility.Utils;

import java.util.HashMap;
import java.util.List;

import io.reactivex.Observable;
import retrofit2.Call;
import retrofit2.Callback;

public class RetrofitCalls {
    public static Call<HomepageData> getHomePage(Context mContext, Callback<HomepageData> callback, RetrofitCustomCallback.RetrofitCallback retrofitCallback) {
        Call<HomepageData> call = RetrofitClient.getClient(mContext).create(ApiInterface.class).getHomePageData(
                Helper.getAuthToken()
                , AppSharedPref.getCustomerId(mContext)
                , Utils.getScreenWidth()
                , AppSharedPref.getLanguageCode(mContext)
                , AppSharedPref.getCurrencyCode(mContext)
                , ApplicationConstant.PLATFORM
                , ApplicationConstant.VERSION_NUMBER
        );
        call.enqueue(new RetrofitCustomCallback(mContext, callback, null, "getHomepage", retrofitCallback));
        return call;
    }

    public static void getSearchSuggestion(Context mContext, Callback<SearchSuggestionModel> callback, String searchKey) {
        Call<SearchSuggestionModel> call = RetrofitClient.getClient(mContext).create(ApiInterface.class).getSearchSuggestion(
                Helper.getAuthToken()
                , searchKey.replaceAll(" ", "%20")
                , AppSharedPref.getCustomerId(mContext)
                , AppSharedPref.getLanguageCode(mContext)
        );
        call.enqueue(callback);
    }

    public static Observable<SearchSuggestionModel> getSearchSuggestionRX(Context mContext, String searchKey) {
        return RetrofitClient.getUpdatedClient(mContext).create(ApiInterface.class).getSearchSuggestionRX(
                Helper.getAuthToken()
                , searchKey
                , AppSharedPref.getCustomerId(mContext)
                , AppSharedPref.getLanguageCode(mContext)
        );

    }

    public static void getHomePageProduct(Context mContext, Callback<CategoryModel> callback, RetrofitCustomCallback.RetrofitCallback retrofitCallback,
                                          String pageId, int pageNumber, String sortType, String sortOrder, String featuresHash) {
        Call<CategoryModel> call = RetrofitClient.getClient(mContext).create(ApiInterface.class).getHomePageProduct(
                Helper.getAuthToken()
                , pageId
                , AppSharedPref.getCustomerId(mContext)
                , Utils.getScreenWidth()
                , AppSharedPref.getLanguageCode(mContext)
                , AppSharedPref.getCurrencyCode(mContext)
                , pageNumber
                , sortType
                , sortOrder
                , featuresHash
        );
        call.enqueue(new RetrofitCustomCallback(mContext, callback, pageId, DataBaseConstant.GETHOMEPAGEPRODUCT, retrofitCallback));
    }


    public static void getCategoryById(Context mContext, Callback<SubCategoryModel> callback, RetrofitCustomCallback.RetrofitCallback retrofitCallback, String categoryId) {
        Call<SubCategoryModel> call = RetrofitClient.getClient(mContext).create(ApiInterface.class).getCategoryById(
                Helper.getAuthToken()
                , categoryId
                , Utils.getScreenWidth()
                , AppSharedPref.getLanguageCode(mContext)
                , AppSharedPref.getCurrencyCode(mContext)
        );
        call.enqueue(new RetrofitCustomCallback(mContext, callback, categoryId, "categoryById", retrofitCallback));
    }

    public static void getProductPage(Context mContext, Callback<ViewProductSimpleModel> callback, RetrofitCustomCallback.RetrofitCallback retrofitCallback, String productId) {
        Call<ViewProductSimpleModel> call = RetrofitClient.getClient(mContext).create(ApiInterface.class).getProductData(
                Helper.getAuthToken()
                , productId
                , AppSharedPref.getCustomerId(mContext)
                , Utils.getScreenWidth()
                , AppSharedPref.getLanguageCode(mContext)
                , AppSharedPref.getCurrencyCode(mContext)
        );
        call.enqueue(new RetrofitCustomCallback(mContext, callback, productId, "getProduct", retrofitCallback));
    }

    public static void getCategoryData(Context mContext, Callback<CategoryModel> callback, RetrofitCustomCallback.RetrofitCallback retrofitCallback,
                                       String cId, int page, String sort_by, String sort_order, String features_hash) {

        Call<CategoryModel> call = RetrofitClient.getClient(mContext).create(ApiInterface.class).getCategoryData(
                Helper.getAuthToken()
                , cId
                , AppSharedPref.getCustomerId(mContext)
                , Utils.getScreenWidth()
                , page
                , sort_by
                , sort_order
                , features_hash
                , AppSharedPref.getLanguageCode(mContext)
                , AppSharedPref.getCurrencyCode(mContext)
        );
        if (retrofitCallback != null) {
            call.enqueue(new RetrofitCustomCallback(mContext, callback, cId, "productCategory", retrofitCallback));
        } else
            call.enqueue(callback);
    }

    public static void getFilterData(Context mContext, Callback<FilterDataModel> callback, String categoryId) {
        Call<FilterDataModel> call = RetrofitClient.getClient(mContext).create(ApiInterface.class).getCategoryFilterData(
                Helper.getAuthToken()
                , categoryId
                , Utils.getScreenWidth()
                , AppSharedPref.getLanguageCode(mContext)
                , AppSharedPref.getCurrencyCode(mContext)
        );
        call.enqueue(callback);
    }

    public static void getSearchData(Context mContext, Callback<CategoryModel> callback, RetrofitCustomCallback.RetrofitCallback retrofitCallback,
                                     String cId, int page, String sort_by, String sort_order, String query) {
        Call<CategoryModel> call = RetrofitClient.getClient(mContext).create(ApiInterface.class).getSearchData(
                Helper.getAuthToken()
                , cId
                , AppSharedPref.getCustomerId(mContext)
                , Utils.getScreenWidth()
                , page
                , sort_by
                , sort_order
                , query.replaceAll(" ", "%20")
                , AppSharedPref.getLanguageCode(mContext)
                , AppSharedPref.getCurrencyCode(mContext)
        );
        if (retrofitCallback != null) {
            call.enqueue(new RetrofitCustomCallback(mContext, callback, cId, "productCategory", retrofitCallback));
        } else
            call.enqueue(callback);
    }

    public static void getVendorStore(Context mContext, Callback<CategoryModel> callback, String companyId, int page, String sort_by, String sort_order, String features_hash) {
        Call<CategoryModel> call = RetrofitClient.getClient(mContext).create(ApiInterface.class).getVendroData(
                Helper.getAuthToken()
                , companyId
                , AppSharedPref.getCustomerId(mContext)
                , Utils.getScreenWidth()
                , page
                , sort_by
                , sort_order
                , features_hash
                , AppSharedPref.getLanguageCode(mContext)
                , AppSharedPref.getCurrencyCode(mContext)
        );
        call.enqueue(callback);
    }

    public static void getBrandData(Context mContext, Callback<CategoryModel> callback, RetrofitCustomCallback.RetrofitCallback retrofitCallback,
                                    String variantId, int page, String sort_by, String sort_order, String features_hash) {
        Call<CategoryModel> call = RetrofitClient.getClient(mContext).create(ApiInterface.class).getBrandData(
                Helper.getAuthToken()
                , variantId
                , AppSharedPref.getCustomerId(mContext)
                , Utils.getScreenWidth()
                , page
                , sort_by
                , sort_order
                , features_hash
                , AppSharedPref.getLanguageCode(mContext)
                , AppSharedPref.getCurrencyCode(mContext)
        );
        if (retrofitCallback != null) {
            call.enqueue(new RetrofitCustomCallback(mContext, callback, variantId, "productBrand", retrofitCallback));
        } else
            call.enqueue(callback);
    }

    public static void getCartData(Context mContext, Callback<CartModel> callback) {
        Call<CartModel> call = RetrofitClient.getClient(mContext).create(ApiInterface.class).getCartData(
                Helper.getAuthToken()
                , AppSharedPref.getCustomerId(mContext)
                , Utils.getScreenWidth()
                , AppSharedPref.getGiftCode(mContext).toString().replaceAll(", ", ",")
                , AppSharedPref.getLanguageCode(mContext)
                , AppSharedPref.getCurrencyCode(mContext)
        );
        call.enqueue(callback);
    }

    public static void deleteItemFromCart(Context mContext, Callback<CartModel> callback, String Scope, String itemId) {
        Call<CartModel> call = RetrofitClient.getClient(mContext).create(ApiInterface.class).deleteItemFromCart(
                Helper.getAuthToken()
                , AppSharedPref.getCustomerId(mContext)
                , Utils.getScreenWidth()
                , AppSharedPref.getGiftCode(mContext).toString().replaceAll(", ", ",")
                , Scope
                , itemId
                , AppSharedPref.getLanguageCode(mContext)
                , AppSharedPref.getCurrencyCode(mContext)
        );
        call.enqueue(callback);
    }

    public static void updateCart(Context mContext, Callback<CartModel> callback, UpdateCartRequest cartRequest) {
        Call<CartModel> call = RetrofitClient.getClient(mContext).create(ApiInterface.class).updateCart(
                Helper.getAuthToken()
                , "application/json"
                , AppSharedPref.getCustomerId(mContext)
                , cartRequest
        );
        call.enqueue(callback);
    }

    public static void deleteCart(Context mContext, Callback<CartModel> callback, String Scope) {
        Call<CartModel> call = RetrofitClient.getClient(mContext).create(ApiInterface.class).deleteCart(
                Helper.getAuthToken()
                , AppSharedPref.getCustomerId(mContext)
                , Utils.getScreenWidth()
                , AppSharedPref.getGiftCode(mContext).toString().replaceAll(", ", ",")
                , Scope
                , AppSharedPref.getLanguageCode(mContext)
                , AppSharedPref.getCurrencyCode(mContext)
        );
        call.enqueue(callback);
    }

    public static void applyCoupanCode(Context mContext, Callback<CartModel> callback) {
        Call<CartModel> call = RetrofitClient.getClient(mContext).create(ApiInterface.class).applyCoupanCode(
                Helper.getAuthToken()
                , AppSharedPref.getCustomerId(mContext)
                , Utils.getScreenWidth()
                , AppSharedPref.getGiftCode(mContext).toString().replaceAll(", ", "")
                , AppSharedPref.getLanguageCode(mContext)
                , AppSharedPref.getCurrencyCode(mContext)
        );
        call.enqueue(callback);
    }

    public static void addToCartPut(Context mContext, Callback<AddToCartResponseModel> callback, AddToCartRequest request) {
        request.setLanguageCode(AppSharedPref.getLanguageCode(mContext));
        request.setCurrencyCode(AppSharedPref.getCurrencyCode(mContext));
        Call<AddToCartResponseModel> call = RetrofitClient.getClient(mContext).create(ApiInterface.class).addtoCartPut(
                Helper.getAuthToken()
                , "application/json"
                , AppSharedPref.getCustomerId(mContext)
                , Utils.getScreenWidth()
                , AppSharedPref.getLanguageCode(mContext)
                , AppSharedPref.getCurrencyCode(mContext)
                , request
        );
        call.enqueue(callback);

    }

    public static void addToCartPost(Context mContext, Callback<AddToCartResponseModel> callback, AddToCartRequest request) {
        request.setLanguageCode(AppSharedPref.getLanguageCode(mContext));
        request.setCurrencyCode(AppSharedPref.getCurrencyCode(mContext));
        Call<AddToCartResponseModel> call = RetrofitClient.getClient(mContext).create(ApiInterface.class).addtoCartPost(
                Helper.getAuthToken()
                , "application/json"
                , AppSharedPref.getCustomerId(mContext)
                , Utils.getScreenWidth()
                , AppSharedPref.getLanguageCode(mContext)
                , AppSharedPref.getCurrencyCode(mContext)
                , request
        );
        call.enqueue(callback);
    }

    public static void addToWishlistPut(Context mContext, Callback<AddToCartResponseModel> callback, AddToCartRequest request) {
        request.setLanguageCode(AppSharedPref.getLanguageCode(mContext));
        Call<AddToCartResponseModel> call = RetrofitClient.getClient(mContext).create(ApiInterface.class).addtoWishlistPut(
                Helper.getAuthToken()
                , "application/json"
                , AppSharedPref.getCustomerId(mContext)
                , Utils.getScreenWidth()
                , AppSharedPref.getLanguageCode(mContext)
                , AppSharedPref.getCurrencyCode(mContext)
                , request
        );
        call.enqueue(callback);
    }

    public static void addOfflineCartData(Context mContext, Callback<AddToCartResponseModel> callback, OfflineCartRequestData requestData) {
        requestData.setLanguageCode(AppSharedPref.getLanguageCode(mContext));
        requestData.setCurrencyCode(AppSharedPref.getCurrencyCode(mContext));
        Call<AddToCartResponseModel> call = RetrofitClient.getClient(mContext).create(ApiInterface.class).addOfflineCartData(
                Helper.getAuthToken()
                , "application/json"
                , Utils.getScreenWidth()
                , AppSharedPref.getLanguageCode(mContext)
                , AppSharedPref.getCurrencyCode(mContext)
                , requestData
        );
        call.enqueue(callback);
    }

    public static void addToWishlistPost(Context mContext, Callback<AddToCartResponseModel> callback, AddToCartRequest request) {
        request.setLanguageCode(AppSharedPref.getLanguageCode(mContext));
        Call<AddToCartResponseModel> call = RetrofitClient.getClient(mContext).create(ApiInterface.class).addtoWishlistPost(
                Helper.getAuthToken()
                , "application/json"
                , AppSharedPref.getCustomerId(mContext)
                , Utils.getScreenWidth()
                , AppSharedPref.getLanguageCode(mContext)
                , AppSharedPref.getCurrencyCode(mContext)
                , request
        );
        call.enqueue(callback);
    }

    public static void askForGuestCheckout(Context mContext, Callback<AskGuestCheckoutResModel> callback) {
        Call<AskGuestCheckoutResModel> call = RetrofitClient.getClient(mContext).create(ApiInterface.class).askForGuestCheckout(
                Helper.getAuthToken()
                , Utils.getScreenWidth()
                , AppSharedPref.getLanguageCode(mContext)
                , AppSharedPref.getCurrencyCode(mContext)
        );
        call.enqueue(callback);
    }

    public static void getBillShipData(Context mContext, Callback<Profiles> callback) {
        Call<Profiles> call = RetrofitClient.getClient(mContext).create(ApiInterface.class).getBillShipData(
                Helper.getAuthToken()
                , AppSharedPref.getCustomerId(mContext)
                , Utils.getScreenWidth()
                , AppSharedPref.getLanguageCode(mContext)
                , AppSharedPref.getCurrencyCode(mContext)
        );
        call.enqueue(callback);
    }

    public static void getShippingMethodData(Context mContext, Callback<ShippingMethodInfoModel> callback, BillingShippingRequestModel request) {
        Call<ShippingMethodInfoModel> call = RetrofitClient.getClient(mContext).create(ApiInterface.class).getShippingMethodData(
                Helper.getAuthToken()
                , "application/json"
                , AppSharedPref.getCustomerId(mContext)
                , Utils.getScreenWidth()
                , AppSharedPref.getLanguageCode(mContext)
                , AppSharedPref.getCurrencyCode(mContext)
                , request
        );
        call.enqueue(callback);
    }

    public static void getPaymentMethodData(Context mContext, String[] shippingId, String shipToAnother, String giftCode, Callback<PaymentMethodFragModel> callback, HashMap<String, String> userMap) {
        Call<PaymentMethodFragModel> call = RetrofitClient.getClient(mContext).create(ApiInterface.class).getPaymentMethodData(
                Helper.getAuthToken()
                , AppSharedPref.getCustomerId(mContext)
                , Utils.getScreenWidth()
                , AppSharedPref.getLanguageCode(mContext)
                , AppSharedPref.getCurrencyCode(mContext)
                , shippingId
                , shipToAnother
                , giftCode
                , AppSharedPref.getCoupanCodeTotal(mContext)
                , userMap
        );
        call.enqueue(callback);
    }

    public static void submitOrder(Context mContext, Callback<SubmitOrderResponseData> callback, SubmitOrderRequestData requestData) {
        requestData.setLanguageCode(AppSharedPref.getLanguageCode(mContext));
        Call<SubmitOrderResponseData> call = RetrofitClient.getClient(mContext).create(ApiInterface.class).submitOrderData(
                Helper.getAuthToken()
                , Utils.getScreenWidth()
                , AppSharedPref.getLanguageCode(mContext)
                , AppSharedPref.getCurrencyCode(mContext)
                , requestData
        );
        call.enqueue(callback);
    }

    public static void getAccountAndAddressInfo(Context mContext, Callback<com.gp.customer.model.dashboard.Profiles> callback) {
        Log.d("TEst", "onCreateView: 2");
        Call<com.gp.customer.model.dashboard.Profiles> call = RetrofitClient.getClient(mContext).create(ApiInterface.class).getAccountAndAddressInfo(
                Helper.getAuthToken()
                , AppSharedPref.getCustomerId(mContext)
                , AppSharedPref.getLanguageCode(mContext)
                , AppSharedPref.getCurrencyCode(mContext)
        );
        call.enqueue(callback);
    }

    public static void getCustomerOrders(Context mContext, Callback<MyOrdersModel> callback, int pageNumber) {
        Call<MyOrdersModel> call = RetrofitClient.getClient(mContext).create(ApiInterface.class).getCustomerOrders(
                Helper.getAuthToken()
                , AppSharedPref.getCustomerId(mContext)
                , pageNumber
                , AppSharedPref.getLanguageCode(mContext)
                , AppSharedPref.getCurrencyCode(mContext)
        );
        call.enqueue(callback);
    }

    public static void getGuestOrders(Context mContext, Callback<MyOrdersModel> callback, int pageNo) {
        Call<MyOrdersModel> call = RetrofitClient.getClient(mContext).create(ApiInterface.class).getGuestOrders(
                Helper.getAuthToken()
                , AppSharedPref.getGuestOrderID(mContext)
                , pageNo
                , AppSharedPref.getLanguageCode(mContext)
                , AppSharedPref.getCurrencyCode(mContext)
        );
        call.enqueue(callback);
    }

    public static void getWishListProducts(Context mContext, Callback<WishlistModel> callback) {
        Call<WishlistModel> call = RetrofitClient.getClient(mContext).create(ApiInterface.class).getWishListProducts(
                Helper.getAuthToken()
                , AppSharedPref.getCustomerId(mContext)
                , Utils.getScreenWidth()
                , AppSharedPref.getLanguageCode(mContext)
                , AppSharedPref.getCurrencyCode(mContext)
        );
        call.enqueue(callback);
    }

    public static void deleteWishlistItem(Context mContext, Callback<NormalResponse> callback, String itemId) {
        Call<NormalResponse> call = RetrofitClient.getClient(mContext).create(ApiInterface.class).deleteWishlistItem(
                Helper.getAuthToken()
                , AppSharedPref.getCustomerId(mContext)
                , itemId
                , Utils.getScreenWidth()
                , AppSharedPref.getLanguageCode(mContext)
                , AppSharedPref.getCurrencyCode(mContext)
        );
        call.enqueue(callback);
    }

    public static void getOrderDetails(Context mContext, Callback<OrderDetailsModel> callback, String orderId) {
        Call<OrderDetailsModel> call = RetrofitClient.getClient(mContext).create(ApiInterface.class).getOrderDetails(
                Helper.getAuthToken()
                , orderId
                , AppSharedPref.getLanguageCode(mContext)
                , AppSharedPref.getCurrencyCode(mContext)
        );
        call.enqueue(callback);
    }

    public static void customerLogin(Context mContext, Callback<LoginResponse> callback, String userEmail, String password) {
        Call<LoginResponse> call = RetrofitClient.getClient(mContext).create(ApiInterface.class).customerLogin(
                Helper.getAuthToken()
                , userEmail
                , password
                , AppSharedPref.getCustomerId(mContext)
                , AppSharedPref.getFCMToken(mContext)
                , AppSharedPref.getLanguageCode(mContext)
                , AppSharedPref.getCurrencyCode(mContext), "Y"
        );
        call.enqueue(callback);
    }


    public static void advanceLoginNew(Context mContext, Callback<AdvanceLoginResponse> callback, LoginRequest loginRequest) {
        Call<AdvanceLoginResponse> call = RetrofitClient.getClient(mContext).create(ApiInterface.class).advanceLoginMobile(
                Helper.getAuthToken()
                , loginRequest
        );
        call.enqueue(callback);
    }


    public static void advanceLoginOtpNew(Context mContext, Callback<AdvanceOtpResponse> callback, LoginRequest loginRequest) {
        Call<AdvanceOtpResponse> call = RetrofitClient.getClient(mContext).create(ApiInterface.class).advanceLoginOTPMobile(
                Helper.getAuthToken()
                , 2, loginRequest
        );
        call.enqueue(callback);
    }

    public static void customerSocialLogin(Context mContext, Callback<LoginResponse> callback, SocialLoginRequest request) {
        request.setCurrencyCode(AppSharedPref.getCurrencyCode(mContext));
        request.setLanguageCode(AppSharedPref.getLanguageCode(mContext));
        Call<LoginResponse> call = RetrofitClient.getClient(mContext).create(ApiInterface.class).customerSocialLogin(
                Helper.getAuthToken()
                , "application/json"
                , AppSharedPref.getLanguageCode(mContext)
                , AppSharedPref.getCurrencyCode(mContext)
                , request
        );
        call.enqueue(callback);
    }

    public static void forgotCustomerPassword(Context mContext, Callback<LoginResponse> callback, ForgotPasswordRequest request) {
        request.setLanguageCode(AppSharedPref.getLanguageCode(mContext));
        Call<LoginResponse> call = RetrofitClient.getClient(mContext).create(ApiInterface.class).forgotCustomerPassword(
                Helper.getAuthToken()
                , "application/json"
                , request
                , AppSharedPref.getLanguageCode(mContext)
                , AppSharedPref.getCurrencyCode(mContext)
        );
        call.enqueue(callback);
    }

    public static void registerAccount(Context mContext, Callback<LoginResponse> callback, RegisterAccountRequest request) {
        request.setCurrencyCode(AppSharedPref.getCurrencyCode(mContext));
        request.setLanguageCode(AppSharedPref.getLanguageCode(mContext));
        request.setCompanyId(AppSharedPref.getCompanyId(mContext));
        Call<LoginResponse> call = RetrofitClient.getClient(mContext).create(ApiInterface.class).registerAccount(
                Helper.getAuthToken()
                , "application/json"
                , request
                , AppSharedPref.getLanguageCode(mContext)
                , AppSharedPref.getCurrencyCode(mContext)
        );
        call.enqueue(callback);
    }

    public static void getNotificationData(Context mContext, Callback<List<NotificationResponse>> callback) {
        Call<List<NotificationResponse>> call = RetrofitClient.getClient(mContext).create(ApiInterface.class).getNotificationData(
                Helper.getAuthToken()
                , AppSharedPref.getLanguageCode(mContext)
                , AppSharedPref.getCurrencyCode(mContext)
        );
        call.enqueue(callback);
    }


    public static void orderDiscussion(Context mContext, Callback<OrderCommunicationModel> callback, String orderId) {
        Call<OrderCommunicationModel> call = RetrofitClient.getClient(mContext).create(ApiInterface.class).orderDiscussion(
                Helper.getAuthToken()
                , orderId
                , AppSharedPref.getLanguageCode(mContext)
        );
        call.enqueue(callback);
    }

    public static void sendOrderDiscussionMsg(Context mContext, Callback<OrderDiscussionMSGModel> callback, OrderCommunicationMSGRequest request) {
        Call<OrderDiscussionMSGModel> call = RetrofitClient.getClient(mContext).create(ApiInterface.class).sendOrderDiscussionMsg(
                Helper.getAuthToken()
                , request
        );
        call.enqueue(callback);
    }
    // multiProfile for multivendor app

    public static void saveProfileData(Context mContext, Callback<com.gp.customer.model.dashboard.Profiles> callback, CreateProfileRequest requestData) {
        requestData.setLanguageCode(AppSharedPref.getLanguageCode(mContext));
        requestData.setCompanyId(AppSharedPref.getCompanyId(mContext));
        Call<com.gp.customer.model.dashboard.Profiles> call = RetrofitClient.getClient(mContext).create(ApiInterface.class).saveProfileData(
                Helper.getAuthToken()
                , requestData.getUserId()
                , AppSharedPref.getLanguageCode(mContext)
                , AppSharedPref.getCurrencyCode(mContext)
                , requestData
        );
        call.enqueue(callback);
    }

    public static void createMultiProfile(Context mContext, Callback<com.gp.customer.model.dashboard.Profiles> callback, CreateProfileRequestData requestData) {
        requestData.setLanguageCode(AppSharedPref.getLanguageCode(mContext));
        Call<com.gp.customer.model.dashboard.Profiles> call = RetrofitClient.getClient(mContext).create(ApiInterface.class).createMultyProfiles(
                Helper.getAuthToken()
                , AppSharedPref.getLanguageCode(mContext)
                , AppSharedPref.getCurrencyCode(mContext)
                , requestData
        );
        call.enqueue(callback);
    }

    public static void createMultiProfile(Context mContext, Callback<MultiProfileResponse> callback, com.gp.customer.model.checkout.CreateProfileRequestData requestData) {
        requestData.setLanguageCode(AppSharedPref.getLanguageCode(mContext));
        Call<MultiProfileResponse> call = RetrofitClient.getClient(mContext).create(ApiInterface.class).checkoutCreateMultyProfiles(
                Helper.getAuthToken()
                , AppSharedPref.getLanguageCode(mContext)
                , AppSharedPref.getCurrencyCode(mContext)
                , requestData
        );
        call.enqueue(callback);
    }

    public static void selectMultiProfile(Context mContext, Callback<com.gp.customer.model.dashboard.Profiles> callback, String profileId) {
        Call<com.gp.customer.model.dashboard.Profiles> call = RetrofitClient.getClient(mContext).create(ApiInterface.class).selectProfile(
                Helper.getAuthToken()
                , profileId
                , AppSharedPref.getCustomerId(mContext)
                , AppSharedPref.getLanguageCode(mContext)
                , AppSharedPref.getCurrencyCode(mContext)
        );
        call.enqueue(callback);
    }

    public static void selectCheckoutMultiProfile(Context mContext, Callback<Profiles> callback, String profileId) {
        Call<Profiles> call = RetrofitClient.getClient(mContext).create(ApiInterface.class).selectCheckoutMultiProfile(
                Helper.getAuthToken()
                , profileId
                , AppSharedPref.getCustomerId(mContext)
                , AppSharedPref.getLanguageCode(mContext)
                , AppSharedPref.getCurrencyCode(mContext)
        );
        call.enqueue(callback);
    }

    public static void deleteMultiProfile(Context mContext, Callback<com.gp.customer.model.dashboard.Profiles> callback, String profileId) {
        Call<com.gp.customer.model.dashboard.Profiles> call = RetrofitClient.getClient(mContext).create(ApiInterface.class).deleteProfile(
                Helper.getAuthToken()
                , profileId
                , AppSharedPref.getCustomerId(mContext)
                , AppSharedPref.getLanguageCode(mContext)
                , AppSharedPref.getCurrencyCode(mContext)
        );
        call.enqueue(callback);
    }

    public static void submitProductReview(Context mContext, Callback<ReviewResponse> callback, SubmitReviewRequest reviewRequest, String productId) {
        Call<ReviewResponse> call = RetrofitClient.getClient(mContext).create(ApiInterface.class).submitproductReview(
                Helper.getAuthToken()
                , productId
                , reviewRequest
        );
        call.enqueue(callback);
    }

    public static void getReviewData(Context mContext, Callback<ReviewsData> callback, int productId, int pageNo) {
        Call<ReviewsData> call = RetrofitClient.getClient(mContext).create(ApiInterface.class).getReviewData(
                Helper.getAuthToken()
                , productId
                , pageNo
                , "review_data"
        );
        call.enqueue(callback);
    }

    public static void getMorePageData(Context mContext, Callback<PageDataModel> callback, String pageId) {
        Call<PageDataModel> call = RetrofitClient.getClient(mContext).create(ApiInterface.class).getMorePageData(
                Helper.getAuthToken()
                , pageId
                , Utils.getScreenWidth()
                , AppSharedPref.getLanguageCode(mContext)
        );
        call.enqueue(callback);
    }

    public static void setOrderTrack(Context mContext, Callback<OrderTrackModel> callback, String trackId) {
        Call<OrderTrackModel> call = RetrofitClient.getClient(mContext).create(ApiInterface.class).setOrderTrack(
                Helper.getAuthToken()
                , trackId
                , AppSharedPref.getLanguageCode(mContext)
        );
        call.enqueue(callback);
    }


    public static void sendPaymentNotification(Context mContext, Callback<SubmitOrderResponseData> callBack, SubmitPaytabOrderRequestData request) {
        Call<SubmitOrderResponseData> call = RetrofitClient.getClient(mContext).create(ApiInterface.class).sendPaymentNotification(
                Helper.getAuthToken()
                , request.getOrderId()
                , AppSharedPref.getLanguageCode(mContext)
                , AppSharedPref.getCurrencyCode(mContext)
                , request

        );
        call.enqueue(callBack);
    }

    public static Call<MultipleProfileData> getMultipleProfile(Context mContext, Callback<MultipleProfileData> callback) {
        Call<MultipleProfileData> call = RetrofitClient.getClient(mContext).create(ApiInterface.class).getProfileList(
                Helper.getAuthToken()
                , AppSharedPref.getCustomerId(mContext)
                , AppSharedPref.getLanguageCode(mContext)
                , AppSharedPref.getCurrencyCode(mContext)
        );
        call.enqueue(callback);
        return call;
    }

    public static void selectMultiProfileEdit(Context mContext, Callback<SelectMultipleProfileResponse> callback, String profileId) {
        Call<SelectMultipleProfileResponse> call = RetrofitClient.getClient(mContext).create(ApiInterface.class).selectProfileEdit(
                Helper.getAuthToken()
                , profileId
                , AppSharedPref.getCustomerId(mContext)
                , AppSharedPref.getLanguageCode(mContext)
                , AppSharedPref.getCurrencyCode(mContext)
        );
        call.enqueue(callback);
    }


    public static void getCountryList(Context mContext, Callback<GetProfileCountryResponse> callback) {
        Log.d("TEst", "onCreateView: 2");
        Call<GetProfileCountryResponse> call = RetrofitClient.getClient(mContext).create(ApiInterface.class).getCountryCityList(
                Helper.getAuthToken()
                , AppSharedPref.getCustomerId(mContext)
                , AppSharedPref.getLanguageCode(mContext)
                , AppSharedPref.getCurrencyCode(mContext)
        );
        call.enqueue(callback);
    }

    public static void addNewMultipleProfile(Context mContext, Callback<com.gp.customer.model.dashboard.Profiles> callback, CreateProfileRequestData requestData) {
        requestData.setLanguageCode(AppSharedPref.getLanguageCode(mContext));
        Call<com.gp.customer.model.dashboard.Profiles> call = RetrofitClient.getClient(mContext).create(ApiInterface.class).createMultyProfiles(
                Helper.getAuthToken()
                , AppSharedPref.getLanguageCode(mContext)
                , AppSharedPref.getCurrencyCode(mContext)
                , requestData
        );
        call.enqueue(callback);
    }

    public static void reorder(Context mContext, Callback<ReorderResponse> callback, ReorderRequestData requestData, String orderId){
        requestData.setLangCode(AppSharedPref.getLanguageCode(mContext));
        requestData.setCurrencyCode(AppSharedPref.getCurrencyCode(mContext));
        requestData.setUserId(AppSharedPref.getCustomerId(mContext));

        Call<ReorderResponse> call = RetrofitClient.getClient(mContext).create(ApiInterface.class).reorder(
                Helper.getAuthToken(),
                orderId
//                requestData
        );

        call.enqueue(callback);
    }
    public static void reorderExtendOrder(Context mContext, Callback<NormalResponse> callback, ReorderRequestData requestData, String orderId){
        requestData.setLangCode(AppSharedPref.getLanguageCode(mContext));
        requestData.setCurrencyCode(AppSharedPref.getCurrencyCode(mContext));
        requestData.setUserId(AppSharedPref.getCustomerId(mContext));

        Call<NormalResponse> call = RetrofitClient.getClient(mContext).create(ApiInterface.class).reorderExtendOrder(
                Helper.getAuthToken(),
                orderId,
                requestData
        );

        call.enqueue(callback);
    }

}
