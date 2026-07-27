package com.gp.customer.connection;

import com.gp.customer.handler.checkout.SubmitPaytabOrderRequestData;
import com.gp.customer.handler.order.ReorderRequestData;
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
import com.gp.customer.model.login.RegistrationModel;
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
import com.gp.customer.model.requestmodel.ProductData;
import com.gp.customer.model.requestmodel.RegisterAccountRequest;
import com.gp.customer.model.requestmodel.SocialLoginRequest;
import com.gp.customer.model.requestmodel.SubmitOrderRequestData;
import com.gp.customer.model.requestmodel.SubmitReviewRequest;
import com.gp.customer.model.requestmodel.UpdateCartRequest;
import com.gp.customer.model.wishlist.WishlistModel;

import java.util.List;
import java.util.Map;

import io.reactivex.Observable;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.DELETE;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.POST;
import retrofit2.http.PUT;
import retrofit2.http.Path;
import retrofit2.http.Query;
import retrofit2.http.QueryMap;


public interface ApiInterface {

    String SMARTAPP_HOME_PAGE_DATA = "api/homepage/{customerId}";
    String SMARTAPP_SEARCH_SUGGESTION = "api/GetSearchSuggestion/";
    String SMARTAPP_CATEGORY_BY_ID = "api/CategoriesApi/{categoryId}";
    String SMARTAPP_HOME_PAGE_PRODUCT_DATA = "api/HomepageProducts/{pageId}";
    String SMARTAPP_CATEGORY_PAGE_DATA = "api/Extendedproducts/";
    String SMARTAPP_CHANGE_OPTION_DATA = "api/Extendedproducts/";
    String SMARTAPP_CATEGORY_FILTER_DATA = "api/Filters?scope=category_product_filter";
    String SMARTAPP_SEARCH_DATA = "api/Extendedproducts/?subcats=Y&pcode_from_q=Y&pshort=Y&pfull=Y&pname=Y&pkeywords=Y&search_performed=Y&";
    String SMARTAPP_VENDOR_DATA = "api/VendorStores/{company_id}";
    String SMARTAPP_CART_PAGE_DATA = "api/viewcart/{customerId}?view=cart";
    String SMARTAPP_ADD_TO_CART_DATA = "api/Addtocart/{customerId}";
    String SMARTAPP_ADD_TO_WISHLIST_DATA = "api/Addtowishlist/{customerId}";
    String SMARTAPP_PRODUCT_PAGE_DATA = "api/Extendedproducts/{productId}";
    String SMARTAPP_ADD_OFFLINE_CART_DATA = "api/Addofflinecart/";


    String SMARTAPP_CHECKOUT_BILL_SHIPPING_DATA = "api/extendedusers/{customerId}?get_user_profiles=Y";
    String SMARTAPP_GUEST_CHECKOUT_BILL_SHIPPING_DATA = "api/extendedusers/{customerId}";
    String SMARTAPP_CHECKOUT_SHIPPING_DATA = "api/Extendedcheckout/{customerId}";
    String SMARTAPP_CHECKOUT_PAYMENT_METHOD_DATA = "api/Extendedcheckout/{customerId}?view=checkout&edit_step=step_four";
    String SMARTAPP_CHECKOUT_CONFIRM_ORDER = "api/Extendedcheckout/";

    String SMARTAPP_GET_SAVE_ACCOUNT_ADDRESS_DATA = "api/extendedusers/{customerId}";
    String SMARTAPP_GET_ACCOUNT_ADDRESS_DATA = "api/extendedusers/{customerId}";
    String SMARTAPP_GET_ORDERS_DATA = "api/extendedorders/";
    String SMARTAPP_GET_GUEST_ORDERS_DATA = "api/extendedorders/";
    String SMARTAPP_GET_WISHLIST_DATA = "api/Getwishlistproduct/";
    String SMARTAPP_DELETE_WISHLIST_ITEM = "api/Addtowishlist/{customerId}?scope=wishlist_product_delete";
    String SMARTAPP_GET_CHECK_RE_ORDER_DATA = "api/orderstockcheck";
    String SMARTAPP_GET_ORDER_DETAIL_DATA = "api/extendedorders/{orderId}";
    String SMARTAPP_CREATE_MULTY_PROFILE_DATA = "api/MultipleProfiles";
    String SMARTAPP_SELECT_MULTY_PROFILE_DATA = "api/MultipleProfiles/{profileId}";
    String SMARTAPP_DELETE_MULTY_PROFILE_DATA = "api/MultipleProfiles/{profileId}";

    String SMARTAPP_LOGIN_REGISTER_DATA = "api/login/";
    String SMARTAPP_SOCIAL_LOGIN_DATA = "api/Sociallogin/";
    String SMARTAPP_FORGOT_PASSWORD_DATA = "api/extendedusers/";

    String SMARTAPP_NOTIFICATION_DATA = "api/Notification";
    String SMARTAPP_GET_ORDER_DISCUSSION_DATA = "api/ExtendedDiscussion/?view=initiate_discussion";
    String SMARTAPP_PUT_ORDER_DISCUSSION_DATA = "api/ExtendedDiscussion/";
    String SMARTAPP_GET_SUBMIT_PRODUCT_REVIEWS = "api/Extendedproducts/{productId}";
    String SMARTAPP_GET_MORE_PAGE_DATA = "api/pages/{pageId}";
    String SMARTAPP_SET_ORDER_TRACK = "api/OrderTracker/";
    String SMARTAPP_GDPR_REGISTERATION_PAGE = "api/wk_Gdpr/?page=user_registration";

    String SMARTAPP_PAYMENT_NOTIFICATION = "api/EcPaymentNotification/{order_id}";
    String SMART_APP_SELECT_MULTY_PROFILE_DATA = "api/MultipleProfiles/{profileId}";
    String SMART_APP_GET_ACCOUNT_ADDRESS_DATA = "api/extendedusers/{customerId}";
    String ADVANCE_LOGIN_MOBILE = "api/AdvanceLogin";
//    String ADVANCE_LOGIN_OTP_MOBILE = "api/AdvanceLogin/{any_int_val}";
    String ADVANCE_LOGIN_OTP_MOBILE = "api/NewAdvanceLogin/{any_int_val}";


    @GET(SMARTAPP_HOME_PAGE_DATA)
    Call<HomepageData> getHomePageData(
            @Header("Authorization") String authkey
            , @Path("customerId") String customerId
            , @Query("width") int width
            , @Query("lang_code") String langCode
            , @Query("currency_code") String currencyCode
            , @Query("platform") String platform
            , @Query("version") double version
    );

    @GET(SMARTAPP_SEARCH_SUGGESTION)
    Call<SearchSuggestionModel> getSearchSuggestion(
            @Header("Authorization") String authkey
            , @Query(value = "pname", encoded = true) String searchKey
            , @Query("user_id") String userId
            , @Query("lang_code") String langCode
    );

    @GET(SMARTAPP_SEARCH_SUGGESTION)
    Observable<SearchSuggestionModel> getSearchSuggestionRX(
            @Header("Authorization") String authkey
            , @Query("pname") String searchKey
            , @Query("user_id") String userId
            , @Query("lang_code") String langCode
    );

    @GET(SMARTAPP_CATEGORY_BY_ID)
    Call<SubCategoryModel> getCategoryById(
            @Header("Authorization") String authkey
            , @Path("categoryId") String categoryId
            , @Query("width") int width
            , @Query("lang_code") String langCode
            , @Query("currency_code") String currencyCode
    );

    @GET(SMARTAPP_HOME_PAGE_PRODUCT_DATA)
    Call<CategoryModel> getHomePageProduct(
            @Header("Authorization") String authkey
            , @Path("pageId") String customerId
            , @Query("user_id") String userId
            , @Query("width") int width
            , @Query("lang_code") String langCode
            , @Query("currency_code") String currencyCode
            , @Query("page") int page
            , @Query("sort_by") String sort_by
            , @Query("sort_order") String sort_order
            , @Query("features_hash") String features_hash
    );

    @GET(SMARTAPP_CATEGORY_PAGE_DATA)
    Call<CategoryModel> getCategoryData(
            @Header("Authorization") String authkey
            , @Query("cid") String categoryId
            , @Query("user_id") String userId
            , @Query("width") int width
            , @Query("page") int page
            , @Query("sort_by") String sort_by
            , @Query("sort_order") String sort_order
            , @Query("features_hash") String features_hash
            , @Query("lang_code") String langCode
            , @Query("currency_code") String currencyCode
    );

    @GET(SMARTAPP_CATEGORY_FILTER_DATA)
    Call<FilterDataModel> getCategoryFilterData(
            @Header("Authorization") String authkey
            , @Query("cid") String categoryId
            , @Query("width") int width
            , @Query("lang_code") String langCode
            , @Query("currency_code") String currencyCode
    );

    @GET(SMARTAPP_PRODUCT_PAGE_DATA)
    Call<ViewProductSimpleModel> getProductData(
            @Header("Authorization") String authkey
            , @Path("productId") String productId
            , @Query("user_id") String userId
            , @Query("width") int width
            , @Query("lang_code") String langCode
            , @Query("currency_code") String currencyCode
    );

    @GET(SMARTAPP_SEARCH_DATA)
    Call<CategoryModel> getSearchData(
            @Header("Authorization") String authkey
            , @Query("cid") String customerId
            , @Query("user_id") String userId
            , @Query("width") int width
            , @Query("page") int page
            , @Query("sort_by") String sort_by
            , @Query("sort_order") String sort_order
            , @Query(value = "q", encoded = true) String query
            , @Query("lang_code") String langCode
            , @Query("currency_code") String currencyCode
    );

    @GET(SMARTAPP_VENDOR_DATA)
    Call<CategoryModel> getVendroData(
            @Header("Authorization") String authkey
            , @Path("company_id") String companyId
            , @Query("user_id") String userId
            , @Query("width") int width
            , @Query("page") int page
            , @Query("sort_by") String sort_by
            , @Query("sort_order") String sort_order
            , @Query("features_hash") String features_hash
            , @Query("lang_code") String langCode
            , @Query("currency_code") String currencyCode
    );

    @GET(SMARTAPP_CATEGORY_PAGE_DATA)
    Call<CategoryModel> getBrandData(
            @Header("Authorization") String authkey
            , @Query("variant_id") String variantId
            , @Query("user_id") String userId
            , @Query("width") int width
            , @Query("page") int page
            , @Query("sort_by") String sort_by
            , @Query("sort_order") String sort_order
            , @Query("features_hash") String features_hash
            , @Query("lang_code") String langCode
            , @Query("currency_code") String currencyCode
    );

    @GET(SMARTAPP_CART_PAGE_DATA)
    Call<CartModel> getCartData(
            @Header("Authorization") String authkey
            , @Path("customerId") String customerId
            , @Query("width") int width
            , @Query("gc") String giftCode
            , @Query("lang_code") String langCode
            , @Query("currency_code") String currencyCode
    );

    @GET(SMARTAPP_CART_PAGE_DATA)
    Call<CartModel> deleteItemFromCart(
            @Header("Authorization") String authkey
            , @Path("customerId") String customerId
            , @Query("width") int width
            , @Query("gc") String giftCode
            , @Query("scope") String scope
            , @Query("item_id") String itemId
            , @Query("lang_code") String langCode
            , @Query("currency_code") String currencyCode
    );

    @GET(SMARTAPP_CART_PAGE_DATA)
    Call<CartModel> applyCoupanCode(
            @Header("Authorization") String authkey
            , @Path("customerId") String customerId
            , @Query("width") int width
            , @Query("gc") String giftCode
            , @Query("lang_code") String langCode
            , @Query("currency_code") String currencyCode
    );

    @GET(SMARTAPP_CART_PAGE_DATA)
    Call<CartModel> deleteCart(
            @Header("Authorization") String authkey
            , @Path("customerId") String customerId
            , @Query("width") int width
            , @Query("gc") String giftCode
            , @Query("scope") String scope
            , @Query("lang_code") String langCode
            , @Query("currency_code") String currencyCode
    );

    //    @FormUrlEncoded
    @PUT(SMARTAPP_CART_PAGE_DATA)
    Call<CartModel> updateCart(
            @Header("Authorization") String authkey
            , @Header("Content-Type") String contentType
            , @Path("customerId") String customerId
            , @Body UpdateCartRequest cartRequest
    );


    //    @FormUrlEncoded
    @PUT(SMARTAPP_ADD_TO_CART_DATA)
    Call<AddToCartResponseModel> addtoCartPut(
            @Header("Authorization") String authkey
            , @Header("Content-Type") String contentType
            , @Path("customerId") String customerId
            , @Query("width") int width
            , @Query("lang_code") String langCode
            , @Query("currency_code") String currencyCode
            , @Body AddToCartRequest request

    );

    @POST(SMARTAPP_ADD_TO_CART_DATA)
    Call<AddToCartResponseModel> addtoCartPost(
            @Header("Authorization") String authkey
            , @Header("Content-Type") String contentType
            , @Path("customerId") String customerId
            , @Query("width") int width
            , @Query("lang_code") String langCode
            , @Query("currency_code") String currencyCode
            , @Body AddToCartRequest request

    );

    @PUT(SMARTAPP_ADD_TO_WISHLIST_DATA)
    Call<AddToCartResponseModel> addtoWishlistPut(
            @Header("Authorization") String authkey
            , @Header("Content-Type") String contentType
            , @Path("customerId") String customerId
            , @Query("width") int width
            , @Query("lang_code") String langCode
            , @Query("currency_code") String currencyCode
            , @Body AddToCartRequest request

    );

    @POST(SMARTAPP_ADD_OFFLINE_CART_DATA)
    Call<AddToCartResponseModel> addOfflineCartData(
            @Header("Authorization") String authkey
            , @Header("Content-Type") String contentType
            , @Query("width") int width
            , @Query("lang_code") String langCode
            , @Query("currency_code") String currencyCode
            , @Body OfflineCartRequestData request
    );

    @POST(SMARTAPP_ADD_TO_WISHLIST_DATA)
    Call<AddToCartResponseModel> addtoWishlistPost(
            @Header("Authorization") String authkey
            , @Header("Content-Type") String contentType
            , @Path("customerId") String customerId
            , @Query("width") int width
            , @Query("lang_code") String langCode
            , @Query("currency_code") String currencyCode
            , @Body AddToCartRequest request

    );

    @GET(SMARTAPP_CHECKOUT_CONFIRM_ORDER)
    Call<AskGuestCheckoutResModel> askForGuestCheckout(
            @Header("Authorization") String authkey
            , @Query("width") int width
            , @Query("lang_code") String langCode
            , @Query("currency_code") String currencyCode
    );

    @GET(SMARTAPP_CHECKOUT_BILL_SHIPPING_DATA)
    Call<Profiles> getBillShipData(
            @Header("Authorization") String authkey
            , @Path("customerId") String customerId
            , @Query("width") int width
            , @Query("lang_code") String langCode
            , @Query("currency_code") String currencyCode
    );

    @GET(SMARTAPP_GUEST_CHECKOUT_BILL_SHIPPING_DATA)
    Call<Profiles> getGuestBillShipData(
            @Header("Authorization") String authkey
            , @Path("customerId") String customerId
            , @Query("width") int width
            , @Query("lang_code") String langCode
            , @Query("currency_code") String currencyCode
    );

    @PUT(SMARTAPP_CHECKOUT_SHIPPING_DATA)
    Call<ShippingMethodInfoModel> getShippingMethodData(
            @Header("Authorization") String authkey
            , @Header("Content-Type") String contentType
            , @Path("customerId") String customerId
            , @Query("width") int width
            , @Query("lang_code") String langCode
            , @Query("currency_code") String currencyCode
            , @Body BillingShippingRequestModel requestModel
    );

    @GET(SMARTAPP_CHECKOUT_PAYMENT_METHOD_DATA)
    Call<PaymentMethodFragModel> getPaymentMethodData(
            @Header("Authorization") String authkey
            , @Path("customerId") String customerId
            , @Query("width") int width
            , @Query("lang_code") String langCode
            , @Query("currency_code") String currencyCode
            , @Query("shipping_id") String[] shippingId
            , @Query("ship_to_another") String shipToAnother
            , @Query("gc") String giftCode
            , @Query("after_coupon_code_total") String afterCoupanCodeTotal
            , @QueryMap Map<String, String> userMap
    );

    @POST(SMARTAPP_CHECKOUT_CONFIRM_ORDER)
    Call<SubmitOrderResponseData> submitOrderData(
            @Header("Authorization") String authkey
            , @Query("width") int width
            , @Query("lang_code") String langCode
            , @Query("currency_code") String currencyCode
            , @Body SubmitOrderRequestData requestData
    );

    @GET(SMARTAPP_GET_ACCOUNT_ADDRESS_DATA)
    Call<com.gp.customer.model.dashboard.Profiles> getAccountAndAddressInfo(
            @Header("Authorization") String authkey
            , @Path("customerId") String customerId
            , @Query("lang_code") String langCode
            , @Query("currency_code") String currencyCode
    );

    @GET(SMARTAPP_GET_ORDERS_DATA)
    Call<MyOrdersModel> getCustomerOrders(
            @Header("Authorization") String authkey
            , @Query("user_id") String customerId
            , @Query("page") int pageNumber
            , @Query("lang_code") String langCode
            , @Query("currency_code") String currencyCode
    );

    @GET(SMARTAPP_GET_GUEST_ORDERS_DATA)
    Call<MyOrdersModel> getGuestOrders(
            @Header("Authorization") String authkey
            , @Query("order_id") String guestOrderId
            , @Query("page") int pageNumber
            , @Query("lang_code") String langCode
            , @Query("currency_code") String currencyCode
    );

    @GET(SMARTAPP_GET_WISHLIST_DATA)
    Call<WishlistModel> getWishListProducts(
            @Header("Authorization") String authkey
            , @Query("user_id") String customerId
            , @Query("width") int width
            , @Query("lang_code") String langCode
            , @Query("currency_code") String currencyCode
    );

    @GET(SMARTAPP_DELETE_WISHLIST_ITEM)
    Call<NormalResponse> deleteWishlistItem(
            @Header("Authorization") String authkey
            , @Path("customerId") String customerId
            , @Query("item_id") String itemId
            , @Query("width") int width
            , @Query("lang_code") String langCode
            , @Query("currency_code") String currencyCode
    );

    @GET(SMARTAPP_GET_ORDER_DETAIL_DATA)
    Call<OrderDetailsModel> getOrderDetails(
            @Header("Authorization") String authkey
            , @Path("orderId") String customerId
            , @Query("lang_code") String langCode
            , @Query("currency_code") String currencyCode
    );

    @POST(ADVANCE_LOGIN_MOBILE)
    Call<AdvanceLoginResponse> advanceLoginMobile(
            @Header("Authorization") String authkey,
            @Body LoginRequest loginRequest
    );

    @PUT(ADVANCE_LOGIN_OTP_MOBILE)
    Call<AdvanceOtpResponse> advanceLoginOTPMobile(
            @Header("Authorization") String authkey,
            @Path("any_int_val") int anyValue,
            @Body LoginRequest loginRequest
    );

    @GET(SMARTAPP_LOGIN_REGISTER_DATA)
    Call<LoginResponse> customerLogin(
            @Header("Authorization") String authkey
            , @Query("user_login") String userId
            , @Query("password") String userPassword
            , @Query("g_id") String guestId
            , @Query("chat_token") String chatToken
            , @Query("lang_code") String langCode
            , @Query("currency_code") String currencyCode
            , @Query("get_user_profiles") String y
    );

    @POST(SMARTAPP_SOCIAL_LOGIN_DATA)
    Call<LoginResponse> customerSocialLogin(
            @Header("Authorization") String authkey
            , @Header("Content-Type") String contentType
            , @Query("lang_code") String langCode
            , @Query("currency_code") String currencyCode
            , @Body SocialLoginRequest request
    );

    //    @FormUrlEncoded
    @POST(SMARTAPP_FORGOT_PASSWORD_DATA)
    Call<LoginResponse> forgotCustomerPassword(
            @Header("Authorization") String authkey
            , @Header("Content-Type") String contentType
            , @Body ForgotPasswordRequest request
            , @Query("lang_code") String langCode
            , @Query("currency_code") String currencyCode
    );

    @POST(SMARTAPP_LOGIN_REGISTER_DATA)
    Call<LoginResponse> registerAccount(
            @Header("Authorization") String authkey
            , @Header("Content-Type") String contentType
            , @Body RegisterAccountRequest request
            , @Query("lang_code") String langCode
            , @Query("currency_code") String currencyCode
    );

    @GET(SMARTAPP_NOTIFICATION_DATA)
    Call<List<NotificationResponse>> getNotificationData(
            @Header("Authorization") String authkey
            , @Query("lang_code") String langCode
            , @Query("currency_code") String currencyCode
    );


    @GET(SMARTAPP_GET_ORDER_DISCUSSION_DATA)
    Call<OrderCommunicationModel> orderDiscussion(
            @Header("Authorization") String authkey
            , @Query("order_id") String orderId
            , @Query("lang_code") String langCode
    );

    @POST(SMARTAPP_GET_ORDER_DISCUSSION_DATA)
    Call<OrderDiscussionMSGModel> sendOrderDiscussionMsg(
            @Header("Authorization") String authkey
            , @Body OrderCommunicationMSGRequest msgrequest
    );

    // multiprofile for
    @PUT(SMARTAPP_GET_SAVE_ACCOUNT_ADDRESS_DATA)
    Call<com.gp.customer.model.dashboard.Profiles> saveProfileData(
            @Header("Authorization") String authkey
            , @Path("customerId") String customerId
            , @Query("lang_code") String langCode
            , @Query("currency_code") String currencyCode
            , @Body CreateProfileRequest requestData
    );

    @POST(SMARTAPP_CREATE_MULTY_PROFILE_DATA)
    Call<com.gp.customer.model.dashboard.Profiles> createMultyProfiles(
            @Header("Authorization") String authkey
            , @Query("lang_code") String langCode
            , @Query("currency_code") String currencyCode
            , @Body CreateProfileRequestData requestData
    );

    @POST(SMARTAPP_CREATE_MULTY_PROFILE_DATA)
    Call<MultiProfileResponse> checkoutCreateMultyProfiles(
            @Header("Authorization") String authkey
            , @Query("lang_code") String langCode
            , @Query("currency_code") String currencyCode
            , @Body com.gp.customer.model.checkout.CreateProfileRequestData requestData
    );

    @GET(SMARTAPP_SELECT_MULTY_PROFILE_DATA)
    Call<com.gp.customer.model.dashboard.Profiles> selectProfile(
            @Header("Authorization") String authkey
            , @Path("profileId") String profileId
            , @Query("user_id") String userId
            , @Query("lang_code") String langCode
            , @Query("currency_code") String currencyCode
    );

    @GET(SMARTAPP_CREATE_MULTY_PROFILE_DATA)
    Call<MultipleProfileData> getProfileList(
            @Header("Authorization") String authkey
            , @Query("user_id") String userId
            , @Query("lang_code") String langCode
            , @Query("currency_code") String currencyCode
    );

    @GET(SMARTAPP_SELECT_MULTY_PROFILE_DATA)
    Call<Profiles> selectCheckoutMultiProfile(
            @Header("Authorization") String authkey
            , @Path("profileId") String profileId
            , @Query("user_id") String userId
            , @Query("lang_code") String langCode
            , @Query("currency_code") String currencyCode
    );

    @DELETE(SMARTAPP_DELETE_MULTY_PROFILE_DATA)
    Call<com.gp.customer.model.dashboard.Profiles> deleteProfile(
            @Header("Authorization") String authkey
            , @Path("profileId") String profileId
            , @Query("user_id") String userId
            , @Query("lang_code") String langCode
            , @Query("currency_code") String currencyCode
    );

    @PUT(SMARTAPP_GET_SUBMIT_PRODUCT_REVIEWS)
    Call<ReviewResponse> submitproductReview(
            @Header("Authorization") String authkey
            , @Path("productId") String productId
            , @Body SubmitReviewRequest reviewRequest
    );

    @GET(SMARTAPP_GET_SUBMIT_PRODUCT_REVIEWS)
    Call<ReviewsData> getReviewData(
            @Header("Authorization") String authkey
            , @Path("productId") int productId
            , @Query("page") int pageNo
            , @Query("scope") String scope
    );

    @GET(SMARTAPP_GET_MORE_PAGE_DATA)
    Call<PageDataModel> getMorePageData(
            @Header("Authorization") String authkey
            , @Path("pageId") String pageId
            , @Query("width") int width
            , @Query("lang_code") String langCode
    );

    @GET(SMARTAPP_SET_ORDER_TRACK)
    Call<OrderTrackModel> setOrderTrack(
            @Header("Authorization") String authkey
            , @Query("track_data") String trackId
            , @Query("lang_code") String langCode
    );

    @GET(SMARTAPP_GDPR_REGISTERATION_PAGE)
    Call<RegistrationModel> getGDPRData(
            @Header("Authorization") String authkey
            , @Query("lang_code") String langCode
    );

    @POST(SMARTAPP_CHANGE_OPTION_DATA)
    Call<RegistrationModel> changeOption(
            @Header("Authorization") String authkey
            , @Body ProductData productData
    );

    @PUT(SMARTAPP_PAYMENT_NOTIFICATION)
    Call<SubmitOrderResponseData> sendPaymentNotification(
            @Header("Authorization") String authkey
            , @Path("order_id") String order_id
            , @Query("lang_code") String langCode
            , @Query("currency_code") String currencyCode
            , @Body SubmitPaytabOrderRequestData requestData
    );

    @GET(SMART_APP_SELECT_MULTY_PROFILE_DATA)
    Call<SelectMultipleProfileResponse> selectProfileEdit(  // edit on land
                                                            @Header("Authorization") String authkey
            , @Path("profileId") String profileId
            , @Query("user_id") String userId
            , @Query("lang_code") String langCode
            , @Query("currency_code") String currencyCode
    );


    @GET(SMART_APP_GET_ACCOUNT_ADDRESS_DATA)
    Call<GetProfileCountryResponse> getCountryCityList(
            @Header("Authorization") String authkey
            , @Path("customerId") String customerId
            , @Query("lang_code") String langCode
            , @Query("currency_code") String currencyCode
    );

    @PUT(SMARTAPP_GET_ORDER_DETAIL_DATA)
    Call<NormalResponse> reorderExtendOrder(
            @Header("Authorization") String authkey
            , @Path("orderId") String orderId
            , @Body ReorderRequestData requestData
            );
@GET(SMARTAPP_GET_CHECK_RE_ORDER_DATA)
Call<ReorderResponse> reorder(
        @Header("Authorization") String authkey
        , @Query("order_id") String orderId
//        , @Body ReorderRequestData requestData
);

}


