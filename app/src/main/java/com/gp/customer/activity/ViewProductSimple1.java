package com.gp.customer.activity;

import android.Manifest;
import android.app.AlertDialog;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;

import androidx.annotation.RequiresApi;
import androidx.databinding.DataBindingUtil;

import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Typeface;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.os.Bundle;

import com.google.android.material.tabs.TabLayout;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.viewpager.widget.ViewPager;
import androidx.appcompat.app.ActionBar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.appcompat.widget.Toolbar;

import android.text.Html;
import android.text.InputType;
import android.util.Log;
import android.view.Display;
import android.view.Gravity;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.widget.Adapter;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TableLayout;
import android.widget.TableRow;
import android.widget.TextView;

import com.bumptech.glide.Glide;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.gp.customer.ApplicationConstant;
import com.gp.customer.R;
import com.gp.customer.SweetAlertDialogUtil;
import com.gp.customer.adapters.CommonProductsAdapter;
import com.gp.customer.adapters.VarientFeatureAdapter;
import com.gp.customer.adapters.ViewProductPagerAdapter;
import com.gp.customer.connection.RetrofitCalls;
import com.gp.customer.connection.RetrofitCustomCallback;
import com.gp.customer.databasehandler.OfflineDataBaseHandler;
import com.gp.customer.databinding.ActivityViewSimpleProduct1Binding;
import com.gp.customer.databinding.LayoutProductDescElv1Binding;
import com.gp.customer.fragments.MyOrders;
import com.gp.customer.handler.DataBaseHandler;
import com.gp.customer.handler.ViewProductSimpleHandler;
import com.gp.customer.handler.viewproduct.AllReviewHandler;
import com.gp.customer.helper.AppSharedPref;
import com.gp.customer.helper.Helper;
import com.gp.customer.model.AddToCartResponseModel;
import com.gp.customer.model.CustomoptionData;
import com.gp.customer.model.FeatureValue;
import com.gp.customer.model.Image;
import com.gp.customer.model.ProductFeature;
import com.gp.customer.model.ProductOption;
import com.gp.customer.model.Variant;
import com.gp.customer.model.ViewProductSimpleModel;
import com.gp.customer.model.product.Attachments;
import com.gp.customer.model.product.CombinationOptionVariant;
import com.gp.customer.model.product.ProductCombinationData;
import com.gp.customer.model.product.ProductOptions;
import com.gp.customer.model.product.VarientFeatureVarient;
import com.gp.customer.model.requestmodel.AddToCartRequest;
import com.gp.customer.utility.FileDownloadUtils;
import com.gp.customer.utility.NetworkUtil;
import com.gp.customer.utility.Utils;
import com.gp.customer.view.RevealBackgroundView;
import com.google.gson.Gson;
import com.google.gson.JsonObject;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import cn.pedant.SweetAlert.SweetAlertDialog;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

import static com.gp.customer.handler.main.HomeProductImageClickHandler.ARG_REVEAL_START_LOCATION;

public class ViewProductSimple1 extends BaseActivity implements FragmentManager.OnBackStackChangedListener
        , RevealBackgroundView.OnStateChangeListener, Callback<ViewProductSimpleModel>, RetrofitCustomCallback.RetrofitCallback, VarientFeatureAdapter.SpinnerItemClick {

    //    private JSONArray ;
    private static final int USER_OPTIONS_ANIMATION_DELAY = 300;
    private static final Interpolator INTERPOLATOR = new DecelerateInterpolator();
    public static int INTENTCHECK = 1;
    public static int screen_width;
    public boolean canShowReqDialog;
    public boolean isAllReqOptnFilled;
    public ProgressDialog progress;
    public String mProductName;
    public Toolbar toolbar;
    public ActionBar actionBar;
    CharSequence[] Titles;
    ViewProductSimpleModel products;
    List<View> allViewInstance = new ArrayList<View>();
    int qtyOfproduct;
    JSONObject optionsObj = new JSONObject();
    Map<String, String> productOption = new HashMap<String, String>();
    private FileDownloadUtils fileDownloadUtils = new FileDownloadUtils();
    private Bundle extras;
    private DataBaseHandler db;
    private int productId;
    private LayoutProductDescElv1Binding productDescElv;
    private ActivityViewSimpleProduct1Binding headerView;
    private JSONObject response;
    private DetailOnPageChangeListener listener;
    private ImageView[] dotList;
    private ProductOptions customOptionList;
    private List<CustomoptionData> customOptnList = new ArrayList<CustomoptionData>();
    private ArrayList<Double> optionPriceList;
    private String currentRating;
    private SweetAlertDialog dialog;
    private SweetAlertDialog pDialog;
    private boolean isBuyNow, isWishlist = false;
    private Callback<AddToCartResponseModel> addToCartResponseModelCallback = new Callback<AddToCartResponseModel>() {
        @Override
        public void onResponse(Call<AddToCartResponseModel> call, Response<AddToCartResponseModel> response) {
            if (response.isSuccessful()) {
                if (dialog != null)
                    dialog.dismiss();
                AddToCartResponseModel responseModel = response.body();
                if (responseModel.getError()  /*|| !responseModel.getSuccess()*/) {
                    new SweetAlertDialogUtil(ViewProductSimple1.this).errorType(getString(R.string.opps), responseModel.getMsg());
                } else {
                    if (!isBuyNow)
                        if (responseModel.isWarning())
                            new SweetAlertDialogUtil(ViewProductSimple1.this).warningType(getString(R.string.opps), responseModel.getMsg());
                        else
                            new SweetAlertDialogUtil(ViewProductSimple1.this).successType(getString(R.string.success), responseModel.getMsg());


                    if (responseModel.getGId() != null) {
                        AppSharedPref.setCustomerId(ViewProductSimple1.this, responseModel.getGId());
                    }
                    if (!isWishlist) {
                        AppSharedPref.setCartCount(ViewProductSimple1.this, responseModel.getProductTotal().toString());
                        Log.d("TAG", "onResponse: " + responseModel.getProductTotal().toString());
                        updateCartItem(responseModel.getProductTotal().toString(), ViewProductSimple1.this);
                    } else if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
                        products.setProductInWishlist(true);
                        headerView.wishlist.setImageDrawable(getDrawable(R.drawable.ic_wishlist));
                    }

                    if (isBuyNow) {
                        Intent i = new Intent(ViewProductSimple1.this, Cart.class);
                        startActivity(i);
                    }

                }
            }
        }

        @Override
        public void onFailure(Call<AddToCartResponseModel> call, Throwable t) {

        }
    };
    private ViewProductPagerAdapter pagerAdapter;
    private int i;
    private int lastPage = -1;
    private String variant_id;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
//        ActivityCompat.postponeEnterTransition(this);
        extras = getIntent().getExtras();

        productDescElv = DataBindingUtil.setContentView(ViewProductSimple1.this, R.layout.layout_product_desc_elv1);
        toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        actionBar = getSupportActionBar();
        assert actionBar != null;
        actionBar.setDisplayHomeAsUpEnabled(true);
//        productDescElv.setProgressview(true);
        headerView = ActivityViewSimpleProduct1Binding.inflate(getLayoutInflater(), productDescElv.inflatorLinearLayout, true);
        if (extras != null) {
            if (extras.containsKey("isNotification")) {
                db = new DataBaseHandler(this);
                deleteNotificationIdFromDataBase(extras.getString("notificationId"));
            }
            productId = Integer.parseInt(extras.getString("idOfProduct"));
            mProductName = extras.getString("nameOfProduct");
            setToolBarTitle(actionBar, mProductName);
//            setToolBarTitle(actionBar, "");
//            actionBar.setIcon(getResources().getDrawable(R.drawable.dwaae_logo));
//            actionBar.
            //extras.getString("productImage")
            Glide.with(this)
                    .load(R.drawable.placeholder).placeholder(R.drawable.placeholder)
                    .diskCacheStrategy(DiskCacheStrategy.RESOURCE)
                    .skipMemoryCache(false)
                    .dontAnimate()
                    .into(headerView.tempImage);
        }
        setupRevealBackground(savedInstanceState);
        productDescElv.setAllowAddToCart(false);
        headerView.setIsProgress(true);
        headerView.setContext(this);
        Display display = getWindowManager().getDefaultDisplay();
        Point size = new Point();
        display.getSize(size);
        screen_width = size.x;
        getSupportFragmentManager().addOnBackStackChangedListener(this);// use for back button
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(
                screen_width, screen_width);
        headerView.bannerPager.setBackground(getResources().getDrawable(R.drawable.placeholder));
        headerView.bannerPager.setLayoutParams(layoutParams);
    }

    private void setupRevealBackground(Bundle savedInstanceState) {
        productDescElv.vRevealBackground.setOnStateChangeListener(this);
        if (savedInstanceState == null) {
            final int[] startingLocation = getIntent().getIntArrayExtra(ARG_REVEAL_START_LOCATION);
            productDescElv.vRevealBackground.getViewTreeObserver().addOnPreDrawListener(new ViewTreeObserver.OnPreDrawListener() {
                @Override
                public boolean onPreDraw() {
                    productDescElv.vRevealBackground.getViewTreeObserver().removeOnPreDrawListener(this);
                    productDescElv.vRevealBackground.startFromLocation(startingLocation);
                    return true;
                }
            });
        } else {
            productDescElv.vRevealBackground.setToFinishedFrame();
        }
    }

    @Override
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == INTENTCHECK) {
            headerView.shareProduct.setEnabled(true);
            headerView.shareProductId.setEnabled(true);
        }
    }

    @Override
    public void onBackPressed() {
        super.onBackPressed();
        if (extras.containsKey("isNotification") || extras.containsKey("isFromShare")) {
            Intent i = new Intent(ViewProductSimple1.this, MainActivity.class);
            i.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
            startActivity(i);
        }
    }

    @Override
    protected void onResume() {
        super.onResume();

    }

    @RequiresApi(api = Build.VERSION_CODES.M)
    public void onPostExecute(ViewProductSimpleModel product) {
        if (product.getProduct() == null || product.getProductId() == 0) {
            Helper.showErrorToast(this, getResources().getString(R.string.no_product_found));
            finish();
        }
        headerView.setIsProgress(false);
        products = product;/*(new Gson()).fromJson(result, ViewProductSimpleModel.class);*/
        if (products.getPrice() == 0d || !products.isAllowAddtoCart())
            productDescElv.setAllowAddToCart(false);
        else {
            productDescElv.setAllowAddToCart(true);
        }
//        setToolBarTitle(actionBar, product.getC);
        if (android.os.Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
            if (products.isProductInWishlist()) {
                headerView.wishlist.setImageDrawable(getDrawable(R.drawable.ic_wishlist));
            } else {
                headerView.wishlist.setImageDrawable(getDrawable(R.drawable.ic_wishlist_unselect));
            }
        }

        if (product.getMinQty() != 0)
            products.setQuantity(product.getMinQty());
        headerView.setProducts(products);
        headerView.setHandler(new ViewProductSimpleHandler(this, productId));
        headerView.setReviewHandler(new AllReviewHandler(this, productId, product.getGdpr()));

        if (products.getBrand() != null)
            headerView.setImage(products.getBrand().getImage());


        if (products.getImage() != null) {
            headerView.bannerPager.setBackgroundColor(getResources().getColor(android.R.color.white));
            loadBannerImages();
        } else {
//            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(
//                    screen_width, screen_width);
//            headerView.bannerPager.setBackground(getResources().getDrawable(R.drawable.placeholder));
//            headerView.bannerPager.setLayoutParams(layoutParams);
        }
        if (products.getHeaderFeatures() != null && products.getHeaderFeatures().size() > 0) {
            StringBuilder headerText = new StringBuilder();
            for (int i = 0; i < products.getHeaderFeatures().size(); i++) {
                if (i > 0) {
                    headerText.append(", ");
                }
                headerText.append(products.getHeaderFeatures().get(i).getValue());
            }
            headerView.headerFeature.setText(headerText);
        }
        setCartbadge();
        loadVarientFeature();
        loadCustomOptions();
        loadTabsData();
        loadCommonProducts();
    }

    private void loadVarientFeature() {
        if (products.getVariationFeaturesVariants() != null && products.getVariationFeaturesVariants().size() != 0) {
            headerView.llVarientFeature.setVisibility(View.VISIBLE);
            headerView.rvVarientFeature.setLayoutManager(new LinearLayoutManager(ViewProductSimple1.this, LinearLayoutManager.VERTICAL, false));
            Context context = ViewProductSimple1.this;
            headerView.rvVarientFeature.setAdapter(new VarientFeatureAdapter(context, products.getVariationFeaturesVariants(), this));
            updateProductStock(null, true);
        } else {
            headerView.llVarientFeature.setVisibility(View.GONE);
           findViewById(R.id.customOptionLL).setVisibility(View.GONE);
            updateProductStock(null, true);
        }
    }

//    private void animateUserProfileOptions() {
//        productDescElv.scrollView.setTranslationY(-productDescElv.scrollView.getHeight());
//        productDescElv.scrollView.animate().translationY(0).setDuration(300).setStartDelay(USER_OPTIONS_ANIMATION_DELAY).setInterpolator(INTERPOLATOR);
//    }

    @RequiresApi(api = Build.VERSION_CODES.M)
    private void loadCustomOptions() {
        if( products != null
                && products.getProductOption() != null
                && products.getProductOption().getOptions() != null
                && products.getProductOption().getOptions().size() > 0) {

            ProductOptions productOptionList = products.getProductOption();

            for (int noOfCustomOpt = 0; noOfCustomOpt < productOptionList.getOptions().size(); noOfCustomOpt++) {
                final ArrayList<Variant> dropDownJSONOpt = (ArrayList<Variant>) productOptionList.getOptions().get(noOfCustomOpt).getVariants();//customOptionsArr.getJSONObject(noOfCustomOpt).getJSONArray("variants");
                ArrayList<String> SpinnerOptions = new ArrayList<String>();

                SpinnerOptions.add(getString(R.string.select_an_item));

                for (int j = 0; j < dropDownJSONOpt.size(); j++) {
                    String optionString = dropDownJSONOpt.get(j).getVariantName();
                    SpinnerOptions.add(optionString);
                }

                ArrayAdapter<String> spinnerArrayAdapter = null;
                spinnerArrayAdapter = new ArrayAdapter<String>(ViewProductSimple1.this, R.layout.spiner_row, SpinnerOptions);
                Spinner spinner = new Spinner(ViewProductSimple1.this);
                allViewInstance.add(spinner);
                spinner.setTag( productOptionList.getOptions().get(noOfCustomOpt).getOptionId());
            /*
                productOptionList.getOptions().get(noOfCustomOpt).setId(spinner.getId());*/
                spinner.setAdapter(spinnerArrayAdapter);
                spinner.setSelection(Adapter.NO_SELECTION, false);

                spinner.setBackground(getResources().getDrawable(R.drawable.gradient_spinner));
                int finalNoOfCustomOpt = noOfCustomOpt;
                spinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                    @Override
                    public void onItemSelected(AdapterView<?> parentView, View selectedItemView, int position, long id) {
                        if(position != 0){
                            productOption.put(String.valueOf(products.getProductOption().getOptions().get(finalNoOfCustomOpt).getOptionId()), dropDownJSONOpt.get(position - 1).getVariantId());
                        }
                    }

                    @Override
                    public void onNothingSelected(AdapterView<?> parentView) {
//                                updatePrice();
                    }

                });
                LinearLayout parent = new LinearLayout(ViewProductSimple1.this);

                parent.setLayoutParams(new LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT));
                parent.setOrientation(LinearLayout.HORIZONTAL);

                TextView customOptionsName = new TextView(ViewProductSimple1.this);
                customOptionsName.setTextSize(18);
                customOptionsName.setText( productOptionList.getOptions().get(noOfCustomOpt).getOptionName());
                customOptionsName.setTextColor(getColor(R.color.primary_color));
                customOptionsName.setPadding(0, 15, 0, 15);
                parent.addView(customOptionsName);

                LinearLayout.LayoutParams lps = (LinearLayout.LayoutParams) customOptionsName.getLayoutParams();
                // Set spinner margin (Left Top Right Bottom)
                lps.setMargins(0,10,0,10);

                lps.gravity = Gravity.CENTER;
                lps.weight = 1;
                customOptionsName.setLayoutParams(lps);

                parent.addView(spinner);
                LinearLayout.LayoutParams lp = (LinearLayout.LayoutParams) spinner.getLayoutParams();
                // Set spinner margin (Left Top Right Bottom)
                lp.setMargins(0,10,0,10);
                lp.weight = 1;
                lp.gravity = Gravity.CENTER;
                parent.setLayoutParams(new LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT));

                // Update parameters to spinner
                spinner.setLayoutParams(lp);
                headerView.llmVariation.addView(parent);

                headerView.llmVariation.setVisibility(View.VISIBLE);

            }

        } else {
            headerView.llmVariation.setVisibility(View.GONE);
        }




        if (products.getProductOption() != null && products.getProductOption().getOptions().size() != 0) {

            headerView.listPrice.setPaintFlags(headerView.listPrice.getPaintFlags() | Paint.STRIKE_THRU_TEXT_FLAG);

            customOptionList = products.getProductOption();
            optionPriceList = new ArrayList<>(products.getProductOption().getOptions().size());

            // loop for loading product options
            for (int noOfCustomOpt = 0; noOfCustomOpt < customOptionList.getOptions().size(); noOfCustomOpt++) {
                final int optionPosition = noOfCustomOpt;
                optionPriceList.add(noOfCustomOpt, 0.0);
                customOptnList.add(new CustomoptionData(customOptionList.getOptions().get(noOfCustomOpt).getOptionName(),
                        customOptionList.getOptions().get(noOfCustomOpt).getOptionType(),
                        customOptionList.getOptions().get(noOfCustomOpt).getRequired(),
                        0d,
                        "",
                        "",
                        Integer.parseInt(customOptionList.getOptions().get(noOfCustomOpt).getOptionId()),
                        0,
                        0d
                ));

                String newCustomOptionLabel = customOptnList.get(noOfCustomOpt).getTitle();
                TextView customOptionsName = new TextView(ViewProductSimple1.this);
                customOptionsName.setTextSize(18);
                customOptionsName.setPadding(0, 15, 0, 15);

                //is affecting price if any custom option affect the price

                Boolean isAffectingPrice = false;
                if (customOptnList.get(noOfCustomOpt).getIsRequired().equalsIgnoreCase("Y")) {
                    newCustomOptionLabel += "<font color=\"#FF2107\">" + "*" + "</font></small></i>";
                }

                if (customOptnList.get(noOfCustomOpt).getUnformatedDefaultPrice() != 0d) {
                    isAffectingPrice = true;
                }
//
                if (isAffectingPrice) {
                    String formattedDefaultPrice = customOptnList.get(noOfCustomOpt).getFormatedDefaultPrice();
                    if (!customOptnList.get(noOfCustomOpt).getPriceType().equals("fixed")) {
                        Double price = products.getPrice();
                        Double unformatedDefaultPrice = customOptnList.get(noOfCustomOpt).getUnformatedDefaultPrice();
                        String pattern = products.getPriceFormat().getPattern();
                        int precision = products.getPriceFormat().getPrecision();
                        price = price * unformatedDefaultPrice / 100;
                        String precisionFormat = "%." + precision + "f";
                        String formatedPrice = String.format(precisionFormat, price);
                        String newPattern = pattern.replaceAll("%s", formatedPrice);
                        formattedDefaultPrice = newPattern;
                        newCustomOptionLabel += " +" + formattedDefaultPrice;
                    } else {
                        newCustomOptionLabel += "  +" + formattedDefaultPrice;
                    }

                }
                customOptionsName.setText(Html.fromHtml(newCustomOptionLabel));
                customOptionsName.setPadding(0, 10, 0, 10);

                //TODO: To remove below if condition to enable option type "File Attachment".
                if (!customOptnList.get(noOfCustomOpt).getType().equals("F"))
                    headerView.customOptionLL.addView(customOptionsName);

                //Getting Default selected options
                List<CombinationOptionVariant> selectedDefaultOptions = null;


//              /***********************************  DROPDOWN  *******************************************/
                if (customOptnList.get(noOfCustomOpt).getType().equals("S")) {

                    final ArrayList<Variant> dropDownJSONOpt = (ArrayList<Variant>) customOptionList.getOptions().get(noOfCustomOpt).getVariants();//customOptionsArr.getJSONObject(noOfCustomOpt).getJSONArray("variants");
                    ArrayList<String> SpinnerOptions = new ArrayList<String>();

                    for (int j = 0; j < dropDownJSONOpt.size(); j++) {
                        String optionString = dropDownJSONOpt.get(j).getVariantName();
                        if (Double.parseDouble(dropDownJSONOpt.get(j).getModifier()) > 0) {
                            optionString += "  +"
                                    + (dropDownJSONOpt.get(j).getModifierType().equals("P") ? Double.parseDouble(dropDownJSONOpt.get(j).getFormatmodifier()) : dropDownJSONOpt.get(j).getFormatmodifier())
                                    + (dropDownJSONOpt.get(j).getModifierType().equals("P") ? "%" : "");
                        }
                        SpinnerOptions.add(optionString);
                    }

                    if (dropDownJSONOpt.size() == 0) {
                        SpinnerOptions.add("N/A");
                    }
                    int finalNoOfCustomOpt2 = noOfCustomOpt;
                    ArrayAdapter<String> spinnerArrayAdapter = null;
                    spinnerArrayAdapter = new ArrayAdapter<String>(ViewProductSimple1.this, R.layout.spiner_row, SpinnerOptions);
                    Spinner spinner = new Spinner(ViewProductSimple1.this);
                    allViewInstance.add(spinner);
                    spinner.setTag(customOptnList.get(finalNoOfCustomOpt2).getOptionId());
                    customOptnList.get(noOfCustomOpt).setId(spinner.getId());
                    spinner.setAdapter(spinnerArrayAdapter);
                    spinner.setSelection(0, false);

                    if (dropDownJSONOpt.size() > 0) {
                        updateProductPrice(dropDownJSONOpt.get(0).getModifier(), optionPosition, spinner, customOptnList.get(finalNoOfCustomOpt2).getOptionId());
//                        optionPriceList.set(noOfCustomOpt, Double.parseDouble(dropDownJSONOpt.get(0).getModifier()));
                        productOption.put(String.valueOf(customOptnList.get(finalNoOfCustomOpt2).getOptionId()), dropDownJSONOpt.get(0).getVariantId());
                    }

                    if(selectedDefaultOptions != null){
                        for (int variantPosition = 0; variantPosition < selectedDefaultOptions.size(); variantPosition++) {
                            if (selectedDefaultOptions.get(variantPosition).getOptionId().equals(String.valueOf(customOptnList.get(finalNoOfCustomOpt2).getOptionId()))) {
                                String variantId = selectedDefaultOptions.get(variantPosition).getVariantId();
                                productOption.put(String.valueOf(customOptnList.get(finalNoOfCustomOpt2).getOptionId()), variantId);

                                for (int j = 0; j < dropDownJSONOpt.size(); j++) {
                                    if (variantId.equals(dropDownJSONOpt.get(j).getVariantId())) {
                                        spinner.setSelection(j, false);
//                                    optionPriceList.set(noOfCustomOpt, Double.parseDouble(dropDownJSONOpt.get(j).getModifier()));
                                        updateProductPrice(dropDownJSONOpt.get(j).getModifier(), optionPosition, spinner, customOptnList.get(finalNoOfCustomOpt2).getOptionId());

                                        break;
                                    }
                                }
                                break;
                            }
                        }
                    }
                    spinner.setBackground(getResources().getDrawable(R.drawable.gradient_spinner));
                    spinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                        @Override
                        public void onItemSelected(AdapterView<?> parentView, View selectedItemView, int position, long id) {
                            variant_id = dropDownJSONOpt.get(position).getVariantId();
                            updateProductPrice(dropDownJSONOpt.get(position).getModifier(), optionPosition, spinner, customOptnList.get(finalNoOfCustomOpt2).getOptionId());
                        }

                        @Override
                        public void onNothingSelected(AdapterView<?> parentView) {
//                                updatePrice();
                        }

                    });
                    headerView.customOptionLL.addView(spinner);
                }

//              /************************************  Radio  *****************************************/
                Log.d("custgetType()", customOptnList.get(noOfCustomOpt).getType() + "");
                if (customOptnList.get(noOfCustomOpt).getType().equals("R")) {
                    LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.FILL_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
                    params.topMargin = 3;
                    params.bottomMargin = 3;

//                    final JSONArray radioButtonJSONOpt = customOptionsArr.getJSONObject(noOfCustomOpt).getJSONArray("variants");
                    final ArrayList<Variant> radioButtonJSONOpt = (ArrayList<Variant>) customOptionList.getOptions().get(noOfCustomOpt).getVariants();
                    RadioGroup rg = new RadioGroup(ViewProductSimple1.this); //create the RadioGroup
                    customOptnList.get(noOfCustomOpt).setId(rg.getId());

                    allViewInstance.add(rg);
                    for (int j = 0; j < radioButtonJSONOpt.size(); j++) {

                        RadioButton rb = new RadioButton(ViewProductSimple1.this);
                        rg.addView(rb, params);
                        if (j == 0)
                            rb.setChecked(true);
                        rb.setLayoutParams(params);
                        rb.setTag(radioButtonJSONOpt.get(j).getVariantId());

                        rb.setBackgroundColor(Color.parseColor("#FFFFFF"));

                        String optionString = radioButtonJSONOpt.get(j).getVariantName();
                        Double priceToAdd = Double.parseDouble(radioButtonJSONOpt.get(j).getModifier());
                        if ((priceToAdd) != 0) {
                            optionString += "  (+" + (radioButtonJSONOpt.get(j).getModifierType().equals("P") ? Double.parseDouble(radioButtonJSONOpt.get(j).getFormatmodifier()) : radioButtonJSONOpt.get(j).getFormatmodifier())
                                    + (radioButtonJSONOpt.get(j).getModifierType().equals("P") ? "%" : "")
                                    + ")";
                        }
                        rb.setText(optionString);
                    }

                    int finalNoOfCustomOpt1 = noOfCustomOpt;
                    productOption.put(String.valueOf(customOptnList.get(finalNoOfCustomOpt1).getOptionId()), radioButtonJSONOpt.get(0).getVariantId());

//                    optionPriceList.set(noOfCustomOpt, Double.parseDouble(radioButtonJSONOpt.get(0).getModifier()));

                    rg.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {

                        @Override
                        public void onCheckedChanged(RadioGroup group, int checkedId) {
                            View radioButton = group.findViewById(checkedId);
                            String variant_id = radioButton.getTag().toString();

                            updateProductPrice("0", optionPosition, group, customOptnList.get(finalNoOfCustomOpt1).getOptionId());

                        }
                    });

                    headerView.customOptionLL.addView(rg, params);

                    if (radioButtonJSONOpt.size() > 0)
                        updateProductPrice("0", optionPosition, rg, customOptnList.get(finalNoOfCustomOpt1).getOptionId());


                    for (int variantPosition = 0; variantPosition < selectedDefaultOptions.size(); variantPosition++) {
                        if (selectedDefaultOptions.get(variantPosition).getOptionId().equals(String.valueOf(customOptnList.get(finalNoOfCustomOpt1).getOptionId()))) {
                            String variantId = selectedDefaultOptions.get(variantPosition).getVariantId();
                            productOption.put(String.valueOf(customOptnList.get(finalNoOfCustomOpt1).getOptionId()), variantId);

                            for (int j = 0; j < radioButtonJSONOpt.size(); j++) {
                                if (variantId.equals(radioButtonJSONOpt.get(j).getVariantId())) {
                                    rg.check(rg.getChildAt(j).getId());
//                                    optionPriceList.set(noOfCustomOpt, Double.parseDouble(dropDownJSONOpt.get(j).getModifier()));
//                                    updateProductPrice(dropDownJSONOpt.get(j).getModifier(), optionPosition, spinner, customOptnList.get(finalNoOfCustomOpt2).getOptionId());

                                    break;
                                }
                            }
                            break;
                        }
                    }


                }

//              /***********************************  CheckBox  ***********************************************/
                if (customOptnList.get(noOfCustomOpt).getType().equals("C") || customOptnList.get(noOfCustomOpt).getType().equals("multiple")) {

//                    JSONArray checkBoxJSONOpt = customOptionsArr.getJSONObject(noOfCustomOpt).getJSONArray("variants");
                    final ArrayList<Variant> checkBoxJSONOpt = (ArrayList<Variant>) customOptionList.getOptions().get(noOfCustomOpt).getVariants();
                    final CheckBox chk = new CheckBox(ViewProductSimple1.this);
                    int finalNoOfCustomOpt = noOfCustomOpt;


                    for (int j = 0; j < checkBoxJSONOpt.size(); j++) {

                        if (!(checkBoxJSONOpt.get(j).getVariantName().equalsIgnoreCase("NO"))) {
                            chk.setBackgroundColor(Color.parseColor("#FFFFFF"));
                            allViewInstance.add(chk);
                            Log.v("checkboxTag", checkBoxJSONOpt.get(j).getVariantId());
                            chk.setTag(checkBoxJSONOpt.get(j).getVariantId());
                            LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.FILL_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
                            params.topMargin = 3;
                            params.bottomMargin = 3;
                            String optionString = checkBoxJSONOpt.get(j).getVariantName();

                            final Double priceToAdd = Double.parseDouble(checkBoxJSONOpt.get(j).getModifier());

                            customOptnList.get(noOfCustomOpt).setId(chk.getId());

                            if ((priceToAdd) != 0) {
                                optionString += "  (+" + (checkBoxJSONOpt.get(j).getModifierType().equals("P") ? Double.parseDouble(checkBoxJSONOpt.get(j).getFormatmodifier()) : checkBoxJSONOpt.get(j).getFormatmodifier())
                                        + (checkBoxJSONOpt.get(j).getModifierType().equals("P") ? "%" : "")
                                        + ")";
                            }


                            if (checkBoxJSONOpt.get(j).getVariantName().equalsIgnoreCase("NO")) {
//                                optionPriceList.set(noOfCustomOpt, Double.parseDouble(checkBoxJSONOpt.get(j).getModifier()));
                                updateProductPrice("", optionPosition, chk, customOptnList.get(finalNoOfCustomOpt).getOptionId());

                            }

                            chk.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
                                @Override
                                public void onCheckedChanged(CompoundButton compoundButton, boolean b) {
//                                    if (b) {
//                                        updateProductPrice("", optionPosition, chk, customOptnList.get(finalNoOfCustomOpt).getOptionId());
//                                    } else {
                                    updateProductPrice("0.0", optionPosition, chk, customOptnList.get(finalNoOfCustomOpt).getOptionId());
//                                    }

                                }
                            });

                            chk.setText(optionString);
                            headerView.customOptionLL.addView(chk, params);


                        } else {
                            productOption.put(String.valueOf(customOptnList.get(noOfCustomOpt).getOptionId()), checkBoxJSONOpt.get(j).getVariantId());

                        }
                    }

                    for (int variantPosition = 0; variantPosition < selectedDefaultOptions.size(); variantPosition++) {
                        if (selectedDefaultOptions.get(variantPosition).getOptionId().equals(String.valueOf(customOptnList.get(finalNoOfCustomOpt).getOptionId()))) {
                            String variantId = selectedDefaultOptions.get(variantPosition).getVariantId();
                            productOption.put(String.valueOf(customOptnList.get(finalNoOfCustomOpt).getOptionId()), variantId);

                            for (int k = 0; k < checkBoxJSONOpt.size(); k++) {
                                if (variantId.equals(checkBoxJSONOpt.get(k).getVariantId())) {

                                    if (checkBoxJSONOpt.get(k).getVariantName().equalsIgnoreCase("Yes")) {
                                        chk.setChecked(true);
                                    }

                                    break;
                                }
                            }
                            break;
                        }
                    }
                }

//              /***********************************  EDITTEXT  *****************************************/
                if (customOptnList.get(noOfCustomOpt).getType().equals("I") || customOptnList.get(noOfCustomOpt).getType().equals("T")) {
                    EditText editText = new EditText(ViewProductSimple1.this);
                    if (customOptnList.get(noOfCustomOpt).getType().equals("I")) {
                        editText.setInputType(InputType.TYPE_TEXT_VARIATION_SHORT_MESSAGE);
                    }
                    allViewInstance.add(editText);
                    headerView.customOptionLL.addView(editText);
                }

//              /***********************************  File  *****************************************/
                if (customOptnList.get(noOfCustomOpt).getType().equals("F")) {
                    LinearLayout editText = new LinearLayout(ViewProductSimple1.this);

                    allViewInstance.add(editText);
                    headerView.customOptionLL.addView(editText);
                }
            }

            updateProductImages();

        } else {
            findViewById(R.id.customOptionLL).setVisibility(View.GONE);
            updateProductStock(null, true);

        }
    }

    private void updateProductImages() {
        Log.d(ApplicationConstant.TAG, "updateProductImages: ");
        Map<String, String> selectedProductOptionsMap = new HashMap<>();
        for (ProductOption productOption : products.getProductOption().getOptions()) {

            if (productOption.getInventory().equals("Y") && this.productOption.containsKey(productOption.getOptionId()) && productOption.getVariants() != null && !productOption.getVariants().isEmpty()) {

                if (products.getProductType().equalsIgnoreCase("P")) {
                    selectedProductOptionsMap.put(productOption.getOptionId(), this.productOption.get(productOption.getOptionId()));
                } else if (products.getProductType().equalsIgnoreCase("C") && productOption.isConfigured()) {
                    selectedProductOptionsMap.put(productOption.getOptionId(), this.productOption.get(productOption.getOptionId()));
                }
            }
        }






       /* if(products.getProductOption().getOptions() != null && products.getProductOption().getOptions().size()>0){
             ProductOption productOption = (ProductOption) products.getProductOption().getOptions().get(0);
        headerView.tvVariationName.setText(productOption.getOptionName());
        String[] arraySpinner = new String[productOption.getVariants().size()];

        for (int i = 0; i < productOption.getVariants().size(); i++)
        {
           arraySpinner[i] = productOption.getVariants().get(i).getVariantName();
        }
        ArrayAdapter<String> adapter = new ArrayAdapter<String>(this, android.R.layout.simple_spinner_item, arraySpinner);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        headerView.spinnerVariation.setAdapter(adapter);
        headerView.spinnerVariation.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parentView, View selectedItemView, int position, long id) {
                variant_id = productOption.getVariants().get(position).getVariantId();
            }

            @Override
            public void onNothingSelected(AdapterView<?> parentView) {
//                                updatePrice();
            }

        });
        }*/



        String selectedCombinationId = "";

       /* for (int i = 0; i < products.getProductOption().getAllCombinations().size(); i++) {
            List<CombinationOptionVariant> CombinationOptionVariantList = products.getProductOption().getAllCombinations().get(i).getOptionCombination();
            Map<String, String> map = new HashMap<>();
            for (CombinationOptionVariant combinationOptionVariant : CombinationOptionVariantList) {

                map.put(combinationOptionVariant.getOptionId(), combinationOptionVariant.getVariantId());
            }

            if (map.equals(selectedProductOptionsMap)) {
//                for (Map.Entry entry : map.entrySet()) {
//                    Log.v("keyValueSet1", entry.getKey() + " : " + entry.getValue());
//                }
//
//                for (Map.Entry entry : productOption.entrySet()) {
//                    Log.v("keyValueSet2", entry.getKey() + " : " + entry.getValue());
//                }
//
//                for (Map.Entry entry : selectedProductOptionsMap.entrySet()) {
//                    Log.v("keyValueSet3", entry.getKey() + " : " + entry.getValue());
//                }
                selectedCombinationId = products.getProductOption().getAllCombinations().get(i).getConfiguredOptionId();
                break;
            }
        }*/


        if (!selectedCombinationId.isEmpty()) {

            JsonObject combinationDataObjectList = products.getProductOption().getCombinationsData().getAsJsonObject();

            if (combinationDataObjectList != null) {

                JsonObject combinationDataObject = combinationDataObjectList.get(selectedCombinationId).getAsJsonObject();
                if (combinationDataObject != null) {
                    Gson gson = new Gson();
                    ProductCombinationData selectedProductCombinationData = gson.fromJson(String.valueOf(combinationDataObject), ProductCombinationData.class);

                    loadBannerImages(selectedProductCombinationData);

                    updateProductStock(selectedProductCombinationData, false);

                    updateProductPrice(selectedProductCombinationData);
                }
            }
        } else {
            loadBannerImages();
            updateProductStock(null, false);
        }
    }

    /**
     * Call this method to display images of default product option
     */
    private void loadBannerImages() {

        Image mainBanner = products.getImage();

        List<Image> banners = new ArrayList<>();
        banners.add(mainBanner);
        if (products.getAdditionalImages() != null) {
            banners.addAll(products.getAdditionalImages());
        }

        if (banners.size() != 0) {
            pagerAdapter = new ViewProductPagerAdapter(this, banners, products);
            headerView.bannerPager.setAdapter(pagerAdapter);
            listener = new DetailOnPageChangeListener();
            headerView.bannerPager.setOnPageChangeListener(listener);
            ViewGroup group = findViewById(R.id.dot_group);
            group.removeAllViews();
            dotList = new ImageView[banners.size()];
            headerView.tvImagePosition.setText("1/" + dotList.length);
            Log.d("DEBUG  here", "dotList" + dotList);
//            firstTime = true;
            //pageSwitcher(5, productImageArr.length());
            if (banners.size() == 1)
                group.setVisibility(View.GONE);
            else
                group.setVisibility(View.VISIBLE);
            for (int i = 0; i < banners.size(); i++) {
                ImageView dotImage = new ImageView(ViewProductSimple1.this);
                dotList[i] = dotImage;
                if (i == 0)
                    dotList[i].setBackgroundResource(R.drawable.selected_dot_icon);
                else
                    dotList[i].setBackgroundResource(R.drawable.unselected_dot_icon);
                LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(15, 15);
                params.setMargins(10, 0, 10, 0);
                group.addView(dotImage, params);
            }
        }
    }


    private void updateProductPrice(String price, int postion, View v, int optionId) {
        try {
            String variantId = String.valueOf(v.getTag());
            List<ProductOption> productOptionList = products.getProductOption().getOptions();
            for (ProductOption productOption : productOptionList) {
                if (optionId == Integer.parseInt(productOption.getOptionId())) {
                    if (productOption.getOptionType().equals("C") || productOption.getOptionType().equals("multiple")) {
                        if (v instanceof CheckBox) {
                            CheckBox optionVarientCheckbox = (CheckBox) v;
                            if (optionVarientCheckbox.isChecked()) {
                                for (Variant optionVariant : productOption.getVariants()) {
                                    if (optionVariant.getVariantName().equalsIgnoreCase("YES")) {
                                        variantId = optionVariant.getVariantId();
                                        Log.v("optionVariantPriceC", optionVariant.getModifier());
                                        this.productOption.put(String.valueOf(optionId), variantId);
                                        getOptionVariantPrice(postion, optionVariant);
                                    }
                                }
                            } else {
                                for (Variant optionVariant : productOption.getVariants()) {
                                    if (optionVariant.getVariantName().equalsIgnoreCase("NO")) {
                                        variantId = optionVariant.getVariantId();
                                        Log.v("optionVariantPriceNC", optionVariant.getModifier());
                                        this.productOption.put(String.valueOf(optionId), variantId);
                                        getOptionVariantPrice(postion, optionVariant);
                                    }
                                }
                            }
                            updateProductImages();
                        }
                    } else if (productOption.getOptionType().equals("R")) {
                        if (v instanceof RadioGroup) {
                            RadioGroup optionVarientRadioGroup = (RadioGroup) v;
                            RadioButton radioButton = findViewById(optionVarientRadioGroup.getCheckedRadioButtonId());
                            String radioGroupVariantId = (String) radioButton.getTag();
                            for (Variant optionVariant : productOption.getVariants()) {
                                if (optionVariant.getVariantId().equals(radioGroupVariantId)) {
                                    variantId = optionVariant.getVariantId();
                                    Log.v("optionVariantPriceR", optionVariant.getModifier());
                                    this.productOption.put(String.valueOf(optionId), variantId);

                                    getOptionVariantPrice(postion, optionVariant);

                                    updateProductImages();
                                }
                            }
                        }
                    } else if (productOption.getOptionType().equals("S")) {
                        if (v instanceof Spinner) {
                            Spinner optionVarientSpinner = (Spinner) v;
                            int position = optionVarientSpinner.getSelectedItemPosition();

                            Variant optionVariant = productOption.getVariants().get(position);
                            variantId = optionVariant.getVariantId();
                            Log.v("optionVariantPriceS", optionVariant.getModifier());
                            this.productOption.put(String.valueOf(optionId), variantId);

                            getOptionVariantPrice(postion, optionVariant);

//                            optionPriceList.set(postion, Double.valueOf(optionVariant.getModifier()));

                            updateProductImages();
                        }
                    }
                }

            }


            if (!products.getProductType().equalsIgnoreCase("C")) {
                double productPrice = 0;
                for (double optionPrice : optionPriceList) {
                    Log.v("productOptionPrice", optionPrice + "");
                    productPrice += optionPrice;
                }
                if (!products.getIsDiscount()) {

                    double listProductPrice = productPrice + products.getBaseListPrice();
                    productPrice += products.getBasePrice();

                    Log.v("productOptionPriceBase", productPrice + " , " + products.getBasePrice());

                    products.setPrice(productPrice);
                    products.setFormatprice(products.getCurrencySymbol() + Helper.priceFormat(productPrice));

                    if (products.getBaseListPrice() != 0) {
                        products.setListPrice(listProductPrice);
                        products.setFormatlistPrice(products.getCurrencySymbol() + Helper.priceFormat(listProductPrice));
                    }
                } else {
//                    products.setFormattedOldPrice(products.getCurrencySymbol() + (products.getOldPrice() + productPrice));
                }
            }

        } catch (NumberFormatException e) {
            e.printStackTrace();
        }


    }

    private void getOptionVariantPrice(int postion, Variant optionVariant) {

        if (optionVariant.getModifierType().equals("A"))    //add modifier as a fixed price into base price
        {
            optionPriceList.set(postion, Double.valueOf(optionVariant.getModifier()));
            Log.v("optionFinalAmount", optionPriceList.get(postion) + " , " + postion);

        } else if (optionVariant.getModifierType().equals("P"))    //add modifier as a percentage of base price into base price
        {
            double basePrice = products.getBasePrice();

            if (products.getProductType().equalsIgnoreCase("C")) {


                String selectedCombinationId = "";

                for (int i = 0; i < products.getProductOption().getAllCombinations().size(); i++) {
                    List<CombinationOptionVariant> CombinationOptionVariantList = products.getProductOption().getAllCombinations().get(i).getOptionCombination();
                    Map<String, String> map = new HashMap<>();
                    for (CombinationOptionVariant combinationOptionVariant : CombinationOptionVariantList) {

                        map.put(combinationOptionVariant.getOptionId(), combinationOptionVariant.getVariantId());
                    }


                    Map<String, String> selectedProductOptionsMap = new HashMap<>();
                    for (ProductOption productOption : products.getProductOption().getOptions()) {

                        if (productOption.getInventory().equals("Y") && this.productOption.containsKey(productOption.getOptionId()) && productOption.getVariants() != null && !productOption.getVariants().isEmpty()) {

                            if (products.getProductType().equalsIgnoreCase("P")) {
                                selectedProductOptionsMap.put(productOption.getOptionId(), this.productOption.get(productOption.getOptionId()));
                            } else if (products.getProductType().equalsIgnoreCase("C") && productOption.isConfigured()) {
                                selectedProductOptionsMap.put(productOption.getOptionId(), this.productOption.get(productOption.getOptionId()));
                            }
                        }
                    }

                    if (map.equals(selectedProductOptionsMap)) {
                        selectedCombinationId = products.getProductOption().getAllCombinations().get(i).getConfiguredOptionId();
                        break;
                    }
                }

                if (!selectedCombinationId.isEmpty()) {
                    JsonObject combinationDataObjectList = products.getProductOption().getCombinationsData().getAsJsonObject();

                    if (combinationDataObjectList != null) {

                        JsonObject combinationDataObject = combinationDataObjectList.get(selectedCombinationId).getAsJsonObject();
                        if (combinationDataObject != null) {
                            Gson gson = new Gson();
                            ProductCombinationData selectedProductCombinationData = gson.fromJson(String.valueOf(combinationDataObject), ProductCombinationData.class);

                            basePrice = Double.parseDouble(selectedProductCombinationData.getPrice());

                            Log.v("percentModifierAmount", basePrice + " , " + selectedProductCombinationData.getConfiguredId());
                        }
                    }
                }
            }

            if (Double.parseDouble(optionVariant.getModifier()) != 0) {
                double modifierAmount = (basePrice * Double.parseDouble(optionVariant.getModifier())) / 100;
                Log.v("percentModifierAmount", modifierAmount + "");
                optionPriceList.set(postion, modifierAmount);
            } else {
                optionPriceList.set(postion, (double) 0);
            }

        }
    }


    /**
     * Call this method to display images of selected product option
     */
    private void loadBannerImages(ProductCombinationData selectedProductCombinationData) {
        Image mainBanner;

        if (selectedProductCombinationData.getMainPairImage() != null && selectedProductCombinationData.getMainPairImage().getMain() != null) {
            mainBanner = selectedProductCombinationData.getMainPairImage();
        } else {
            mainBanner = products.getImage();
        }

        List<Image> banners = new ArrayList<>();
        if (mainBanner != null) {
            banners.add(mainBanner);
        }

        if (selectedProductCombinationData.getAdditionalImages() != null && selectedProductCombinationData.getAdditionalImages().size() > 0) {
            banners.addAll(selectedProductCombinationData.getAdditionalImages());
        } else {
            if (products.getAdditionalImages() != null && products.getAdditionalImages().size() > 0) {
                banners.addAll(products.getAdditionalImages());
            }
        }

        if (banners.size() != 0) {
            pagerAdapter = new ViewProductPagerAdapter(this, banners, products);
            headerView.bannerPager.setAdapter(pagerAdapter);
            listener = new DetailOnPageChangeListener();
            headerView.bannerPager.setOnPageChangeListener(listener);
            ViewGroup group = findViewById(R.id.dot_group);
            group.removeAllViews();
            dotList = new ImageView[banners.size()];
            headerView.tvImagePosition.setText("1/" + dotList.length);

            Log.d("DEBUG  here", "dotList" + dotList);
            //firstTime = true;
            //pageSwitcher(5, productImageArr.length());
            if (banners.size() == 1)
                group.setVisibility(View.GONE);
            for (int i = 0; i < banners.size(); i++) {
                ImageView dotImage = new ImageView(ViewProductSimple1.this);
                dotList[i] = dotImage;
                if (i == 0)
                    dotList[i].setBackgroundResource(R.drawable.selected_dot_icon);
                else
                    dotList[i].setBackgroundResource(R.drawable.unselected_dot_icon);
                LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(15, 15);
                params.setMargins(10, 0, 10, 0);
                group.addView(dotImage, params);
            }
        }
    }

    /**
     * Call this method to update product stock in case the product has product options
     */

    private void updateProductStock(ProductCombinationData selectedProductCombinationData, boolean isNormalProduct) {

        try {
            Log.v("selectedProductCombTest", selectedProductCombinationData.getConfiguredId());
        } catch (Exception e) {
            Log.v("selectedProductCombTest", "null");
        }

        if (products.getStockTracking() == ApplicationConstant.StockTracking.TRACK_WITH_OPTION) {
//            if (selectedProductCombinationData != null) {
//                headerView.setProductStock(Integer.parseInt(selectedProductCombinationData.getQuantityAvailable()));
//                productDescElv.addToCartLL.setVisibility(View.VISIBLE);
//            } else {
//                headerView.setProductStock(0);
//                productDescElv.addToCartLL.setVisibility(View.GONE);
//            }
        } else if (products.getStockTracking() == ApplicationConstant.StockTracking.DO_NOT_TRACK) {
            headerView.setProductStock(-1);
        } else if (products.getStockTracking() == ApplicationConstant.StockTracking.TRACK_WITHOUT_OPTION) {
            if (products.getProductType().equalsIgnoreCase("P")) {
                headerView.setProductStock(products.getAmount());
            } else if (products.getProductType().equalsIgnoreCase("C")) {
                if (selectedProductCombinationData != null) {
                    headerView.setProductStock(Integer.parseInt(selectedProductCombinationData.getQuantityAvailable()));
                } else {
                    headerView.setProductStock(0);
                }
            } else {
                headerView.setProductStock(0);

            }
        }
    }

    /**
     * Call this method to update product price in case the product_type is "C". i.e. configured product.
     */
    private void updateProductPrice(ProductCombinationData selectedProductCombinationData) {

        try {
//            if (products.getProductType().equalsIgnoreCase("C")) {
//
//                List<CombinationOptionVariant> selectedOptions = selectedProductCombinationData.getOptionsCombinationList();
//
//                for (CombinationOptionVariant combinationOptionVariant: selectedOptions) {
//                    for (ProductOption productOption: products.getProductOption().getOptions()) {
//                        if(productOption.getOptionId().equalsIgnoreCase(combinationOptionVariant.getOptionId()))
//                        {
//                            List<Variant> optionVartiants = productOption.getVariants();
//                            for (Variant variant: optionVartiants) {
//                                if(variant.getVariantId().equals(combinationOptionVariant.getVariantId()))
//                                {
//                                    if(variant.getModifierType().equals("P"))
//                                    {
//
//                                    }
//                                }
//                            }
//                        }
//                    }
//                }
//            }

            double productPrice = 0;
            double listProductPrice = 0;
            for (double optionPrice : optionPriceList) {
                productPrice += optionPrice;
            }

            if (products.getProductType().equalsIgnoreCase("C")) {
                listProductPrice = productPrice + Double.parseDouble(selectedProductCombinationData.getListPrice());
                productPrice = productPrice + Double.parseDouble(selectedProductCombinationData.getPrice());
            } else {
                listProductPrice = productPrice + products.getBaseListPrice();
                productPrice += products.getBasePrice();
            }

            Log.v("addBasePriceLog1", productPrice + " , " + listProductPrice);
            products.setPrice(productPrice);
            products.setFormatprice(products.getCurrencySymbol() + Helper.priceFormat(productPrice));


            if (products.getBaseListPrice() != 0) {
                products.setListPrice(listProductPrice);
                products.setFormatlistPrice(products.getCurrencySymbol() + Helper.priceFormat(listProductPrice));
            }

        } catch (NumberFormatException e) {
            e.printStackTrace();
        }
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();

        if (id == android.R.id.home) {
            onBackPressed();
            return true;
        }

        if (id == R.id.share) {
            String productUrl = "";
            if (products.getProductUrl().contains("?")) {
                productUrl = products.getProductUrl() + "&productId=" + products.getProductId() + "&productName=" + products.getProduct();
            } else {
                productUrl = products.getProductUrl() + "?productId=" + products.getProductId() + "&productName=" + products.getProduct();
            }
            Log.d("TAG", "onClickSharedProduct: " + productUrl);
            Intent sendIntent = new Intent();
            sendIntent.setAction(Intent.ACTION_SEND);
            sendIntent.putExtra(Intent.EXTRA_TEXT, productUrl);
            sendIntent.setType("text/plain");
            sendIntent.setFlags(Intent.FLAG_ACTIVITY_NO_HISTORY);
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP_MR1) {
                startActivityForResult(Intent.createChooser(sendIntent, "Choose an Action:", null), ViewProductSimple1.INTENTCHECK);
            } else {
                startActivityForResult(sendIntent, ViewProductSimple1.INTENTCHECK);
            }
            return true;
        }

        return super.onOptionsItemSelected(item);
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_details, menu);
        itemCart = menu.findItem(R.id.menu_item_cart);
        LayerDrawable icon2 = (LayerDrawable) itemCart.getIcon();
        // Update LayerDrawable's BadgeDrawable
        Utils.setBadgeCount(this, icon2, AppSharedPref.getCartCount(this));

        itemCart.setOnMenuItemClickListener(item -> {

            Intent menuIntent = new Intent(ViewProductSimple1.this, Cart.class);
            menuIntent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
            Fragment f = getSupportFragmentManager().findFragmentByTag("myOreder");
            Fragment f1 = getSupportFragmentManager().findFragmentByTag("myWishlist");

            if ((f != null && f instanceof MyOrders)) {
                startActivityForResult(menuIntent, 1);
            } else
                startActivity(menuIntent);
            return true;
        });
        return true;
    }

    public void onClickBuyNowBtn(View v) {
        addTocartMetthod(true);
    }

    public void onClickAddToCartBtn(View v) {
        addTocartMetthod(false);
    }

    void addTocartMetthod(Boolean isBuyNow) {
        if (products.getPrice() == 0d || !products.isAllowAddtoCart()) {
            isAllReqOptnFilled = false;
            Helper.showErrorToast(this, getString(R.string.contact_for_price_error));
        } else {
            try {
                canShowReqDialog = true;
                isAllReqOptnFilled = true;
                qtyOfproduct = Integer.parseInt(products.getQuantity());
                if (products.getProductOption() != null)
                    for (int noOfViews = 0; noOfViews < products.getProductOption().getOptions().size(); noOfViews++) {

                        if (customOptionList.getOptions().get(noOfViews).getOptionType().equals("S")) {
                            //if fist element(none 0) is selected then -1 is send.

                            Spinner spinner = (Spinner) allViewInstance.get(noOfViews);
                            ArrayList<Variant> dropDownJSONOpt = (ArrayList<Variant>) customOptionList.getOptions().get(noOfViews).getVariants();
                            String variant_id = dropDownJSONOpt.get(spinner.getSelectedItemPosition()).getVariantId();
                            if (customOptnList.get(noOfViews).getIsRequired().equalsIgnoreCase("Y")) {
                                if(spinner.getSelectedItemPosition() == 0){
                                    AlertDialog.Builder dlgAlert = new AlertDialog.Builder(ViewProductSimple1.this);
                                    dlgAlert.setMessage(getResources().getString(R.string.field_) + customOptnList.get(noOfViews).getTitle() + getResources().getString(R.string._is_not_complete_));
                                    dlgAlert.setPositiveButton(getResources().getString(android.R.string.ok), null);
                                    dlgAlert.setCancelable(true);
                                    dlgAlert.create().show();
                                    canShowReqDialog = false;
                                    isAllReqOptnFilled = false;
                                    return;
                                }
                            }
                            Log.d("variant_id", variant_id + "");
                            optionsObj.put("" + customOptnList.get(noOfViews).getOptionId(),
                                    "" + variant_id);
                            productOption.put("" + customOptnList.get(noOfViews).getOptionId(),
                                    "" + variant_id);
                        } else if (customOptnList.get(noOfViews).getType().equals("R")) {
                            RadioGroup radioGroup = (RadioGroup) allViewInstance.get(noOfViews);
                            RadioButton selectedRadioBtn = findViewById(radioGroup.getCheckedRadioButtonId());
                            int idx = radioGroup.indexOfChild(selectedRadioBtn);
                            optionsObj.put("" + customOptnList.get(noOfViews).getOptionId(),
                                    "" + (selectedRadioBtn.getTag().toString()).split("/")[0]);
                            productOption.put("" + customOptnList.get(noOfViews).getOptionId(),
                                    "" + (selectedRadioBtn.getTag().toString()).split("/")[0]);
                        } else if (customOptnList.get(noOfViews).getType().equals("C") || customOptnList.get(noOfViews).getType().equals("multiple")) {
                            CheckBox tempChkBox = (CheckBox) allViewInstance.get(noOfViews);
                            if (customOptnList.get(noOfViews).getIsRequired().equalsIgnoreCase("Y")) {
                                if (!tempChkBox.isChecked()) {
                                    AlertDialog.Builder dlgAlert = new AlertDialog.Builder(ViewProductSimple1.this);
                                    dlgAlert.setMessage(getResources().getString(R.string.field_) + customOptnList.get(noOfViews).getTitle() + getResources().getString(R.string._is_not_complete_));
                                    dlgAlert.setPositiveButton(getResources().getString(android.R.string.ok), null);
                                    dlgAlert.setCancelable(true);
                                    dlgAlert.create().show();
                                    canShowReqDialog = false;
                                    isAllReqOptnFilled = false;
                                } else {
                                    optionsObj.put("" + customOptnList.get(noOfViews).getOptionId(), tempChkBox.getTag().toString());
                                    productOption.put("" + customOptnList.get(noOfViews).getOptionId(), tempChkBox.getTag().toString());
                                }
                            } else {
                                if (tempChkBox.isChecked()) {
                                    optionsObj.put("" + customOptnList.get(noOfViews).getOptionId(), tempChkBox.getTag().toString());
                                    productOption.put("" + customOptnList.get(noOfViews).getOptionId(), tempChkBox.getTag().toString());
                                }
                            }
                        } else if (customOptnList.get(noOfViews).getType().equalsIgnoreCase("I") || customOptnList.get(noOfViews).getType().equalsIgnoreCase("T")) {
                            EditText tempEdittext = (EditText) allViewInstance.get(noOfViews);
                            if (customOptnList.get(noOfViews).getIsRequired().equalsIgnoreCase("Y")) {
                                if (tempEdittext.getText().toString().isEmpty()) {
                                    AlertDialog.Builder dlgAlert = new AlertDialog.Builder(ViewProductSimple1.this);
                                    dlgAlert.setMessage(getResources().getString(R.string.field_) + customOptnList.get(noOfViews).getTitle() + getResources().getString(R.string._is_not_complete_));
                                    dlgAlert.setPositiveButton(getResources().getString(android.R.string.ok), null);
                                    dlgAlert.setCancelable(true);
                                    dlgAlert.create().show();
                                    canShowReqDialog = false;
                                    isAllReqOptnFilled = false;
                                } else {
                                    optionsObj.put("" + customOptnList.get(noOfViews).getOptionId(), tempEdittext.getText().toString());
                                    productOption.put("" + customOptnList.get(noOfViews).getOptionId(), tempEdittext.getText().toString());
                                }
                            } else {
                                if (!tempEdittext.getText().toString().isEmpty()) {
                                    optionsObj.put("" + customOptnList.get(noOfViews).getOptionId(), tempEdittext.getText().toString());
                                    productOption.put("" + customOptnList.get(noOfViews).getOptionId(),  tempEdittext.getText().toString());
                                }
                            }
                        }

                        if (products.getProductOption().getOptions() != null && products.getProductOption().getOptions().size() > 0) {
                            productOption.put("" + products.getProductOption().getOptions().get(noOfViews).getOptionId(), variant_id);
                        }

                    }
            } catch (Exception e) {
                e.printStackTrace();
            }

            if (isAllReqOptnFilled) {
                addToCart(false, isBuyNow);
            }
        }
    }

    public void addToCart(final boolean isWishlist, final Boolean isBuyNow) {
        this.isBuyNow = isBuyNow;
        this.isWishlist = isWishlist;
        if (!NetworkUtil.isOnline(ViewProductSimple1.this) && !isWishlist && !isBuyNow) {
            SweetAlertDialog pDialog;
            pDialog = new SweetAlertDialog(this, SweetAlertDialog.NORMAL_TYPE);
            pDialog.setTitleText(getString(R.string.offline_title));
            pDialog.setContentText(getString(R.string.offline_cart_alert));
            pDialog.setConfirmClickListener(sweetAlertDialog -> {
                sweetAlertDialog.dismissWithAnimation();
                new OfflineDataBaseHandler(ViewProductSimple1.this)
                        .updateOfflineCartDB(AppSharedPref.getCustomerId(ViewProductSimple1.this), productId + "", mProductName, new JSONArray().toString(), optionsObj.toString(), qtyOfproduct);
                Helper.showSuccessToast(ViewProductSimple1.this, getString(R.string.success_msg_offline_cart));
            });
            pDialog.setCancelText(getString(R.string.cancel));
            pDialog.setCancelClickListener(sweetAlertDialog -> sweetAlertDialog.dismiss());
            pDialog.setCanceledOnTouchOutside(false);
            pDialog.setCancelable(false);
            pDialog.show();
        } else if (!NetworkUtil.isOnline(ViewProductSimple1.this)) {
            SweetAlertDialogUtil dialogUtil = new SweetAlertDialogUtil(this);
            dialogUtil.errorType(null, getString(R.string.connection_error_msg));
        } else {
            dialog = new SweetAlertDialog(this, SweetAlertDialog.PROGRESS_TYPE);
            dialog.getProgressHelper().setBarColor(Color.parseColor("#A5DC86"));
            dialog.setTitleText(getString(R.string.dialog_adding));
            dialog.setCancelable(false);
            dialog.show();
            com.gp.customer.model.requestmodel.ProductData request = new com.gp.customer.model.requestmodel.ProductData();
            request.setAmount(qtyOfproduct + "");
            request.setProductId(productId + "");
            request.setExtra(new HashMap<String, String>());
            request.setProductOptions(productOption);
            AddToCartRequest cartRequest = new AddToCartRequest();
            cartRequest.setProductData(request);

            if (!isWishlist) {
                if (!AppSharedPref.getCustomerId(this).equalsIgnoreCase(""))
                    RetrofitCalls.addToCartPut(this, addToCartResponseModelCallback, cartRequest);
                else
                    RetrofitCalls.addToCartPost(this, addToCartResponseModelCallback, cartRequest);
            } else {
                if (!AppSharedPref.getCustomerId(this).equalsIgnoreCase(""))
                    RetrofitCalls.addToWishlistPut(this, addToCartResponseModelCallback, cartRequest);
                else
                    RetrofitCalls.addToWishlistPost(this, addToCartResponseModelCallback, cartRequest);
            }
        }
    }

    public void setCartbadge() {
        try {
            if (products.getCartCount() != null && !products.getCartCount().equalsIgnoreCase("")) {
                //loadBannerImages();
                Log.d("DEBUG", products.getCartCount());
                AppSharedPref.setCartCount(this, products.getCartCount());
                if (itemCart != null) {
                    LayerDrawable icon = (LayerDrawable) itemCart.getIcon();
                    Utils.setBadgeCount(this, icon, AppSharedPref.getCartCount(this));
                }
            } else
                Log.d("DEBUG", "noValue for cartCount");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void onBackStackChanged() {
        if (getSupportFragmentManager().getBackStackEntryCount() == 0) {
            setTitle(extras.getString("nameOfProduct"));
        }
    }

    @Override
    public void onStateChange(int state) {
        if (RevealBackgroundView.STATE_FINISHED == state) {
            RetrofitCalls.getProductPage(this, this, this, productId + "");
        } else {
//            productDescElv.setProgressview(true);
        }
    }


    // Retrof Callback
    @RequiresApi(api = Build.VERSION_CODES.M)
    @Override
    public void onSuccess(String response) {
        onPostExecute((new Gson()).fromJson(response, ViewProductSimpleModel.class));
    }

    @RequiresApi(api = Build.VERSION_CODES.M)
    @Override
    public void onResponse
            (Call<ViewProductSimpleModel> call, Response<ViewProductSimpleModel> response) {
        if (response.isSuccessful()) {
            onPostExecute(response.body());
        }
    }

    @Override
    public void onFailure(Call<ViewProductSimpleModel> call, Throwable t) {
        t.printStackTrace();
    }

    @Override
    public void onitemClickListner(VarientFeatureVarient.VariantsBean variantsBean) {
        headerView.setIsProgress(true);
        productDescElv.setAllowAddToCart(true);
        productId = Integer.parseInt(variantsBean.getProduct_id());
        RetrofitCalls.getProductPage(this, this, this, productId + "");

    }

    private void loadTabsData() {
        if (products.getProductFeatures() != null && products.getProductFeatures().size() > 0 && headerView.tabLayout.getTabAt(1) != null) {
            headerView.tabLayout.getTabAt(1).select();
            ((LinearLayout) headerView.tabLayout.getTabAt(1).view).setVisibility(View.VISIBLE);
            headerView.productSpecificationsLayout.setVisibility(View.VISIBLE);
            headerView.productAttachmentsLayout.setVisibility(View.GONE);
            headerView.descriptionLayout.setVisibility(View.GONE);
        } else if (products.getFullDescription() != null && !products.getFullDescription().isEmpty() && headerView.tabLayout.getTabAt(0) != null) {
            headerView.tabLayout.getTabAt(0).select();
            ((LinearLayout) headerView.tabLayout.getTabAt(0).view).setVisibility(View.VISIBLE);
            headerView.productSpecificationsLayout.setVisibility(View.GONE);
            headerView.descriptionLayout.setVisibility(View.VISIBLE);
            headerView.productAttachmentsLayout.setVisibility(View.GONE);
        } else if (products.getAttachments() != null && products.getAttachments().size() > 0 && headerView.tabLayout.getTabAt(2) != null) {
            headerView.tabLayout.getTabAt(2).select();
            ((LinearLayout) headerView.tabLayout.getTabAt(2).view).setVisibility(View.VISIBLE);
            headerView.productSpecificationsLayout.setVisibility(View.GONE);
            headerView.descriptionLayout.setVisibility(View.GONE);
            headerView.productAttachmentsLayout.setVisibility(View.VISIBLE);
        }
        if (products.getProductFeatures() != null && products.getProductFeatures().size() > 0) {
            loadFeatueres();
        } else {
            ((LinearLayout) headerView.tabLayout.getTabAt(1).view).setVisibility(View.GONE);
        }
        if (products.getFullDescription() != null && !products.getFullDescription().isEmpty()) {
            loadDescription();
        } else {
            ((LinearLayout) headerView.tabLayout.getTabAt(0).view).setVisibility(View.GONE);
        }
        if (products.getAttachments() != null && products.getAttachments().size() > 0) {
            loadAttachments();
        } else {
            ((LinearLayout) headerView.tabLayout.getTabAt(2).view).setVisibility(View.GONE);
        }
        headerView.tabLayout.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() {
            @Override
            public void onTabSelected(TabLayout.Tab tab) {
                if (tab.getPosition() == 0) {
                    headerView.descriptionLayout.setVisibility(View.VISIBLE);
                    headerView.productSpecificationsLayout.setVisibility(View.GONE);
                    headerView.productAttachmentsLayout.setVisibility(View.GONE);
                } else if (tab.getPosition() == 1) {
                    headerView.descriptionLayout.setVisibility(View.GONE);
                    headerView.productSpecificationsLayout.setVisibility(View.VISIBLE);
                    headerView.productAttachmentsLayout.setVisibility(View.GONE);
                } else {
                    headerView.descriptionLayout.setVisibility(View.GONE);
                    headerView.productSpecificationsLayout.setVisibility(View.GONE);
                    headerView.productAttachmentsLayout.setVisibility(View.VISIBLE);
                }
            }

            @Override
            public void onTabUnselected(TabLayout.Tab tab) {
            }

            @Override
            public void onTabReselected(TabLayout.Tab tab) {

            }
        });
    }

    private void loadAttachments() {
        List<Attachments> attachments = products.getAttachments();
        if (attachments != null) {
            for (int i = 0; i < attachments.size(); i++) {
                TableRow row1 = new TableRow(this);
                row1.setLayoutParams(new TableLayout.LayoutParams(TableLayout.LayoutParams.MATCH_PARENT,
                        TableLayout.LayoutParams.WRAP_CONTENT));
                TextView tv = new TextView(this);
                tv.setLayoutParams(new TableRow.LayoutParams(TableRow.LayoutParams.MATCH_PARENT,
                        TableRow.LayoutParams.WRAP_CONTENT));
                tv.setPadding(10, 5, 5, 5);
                tv.setTextSize(14);
                tv.setText(attachments.get(i).getName());
                row1.addView(tv, new TableRow.LayoutParams(TableRow.LayoutParams.MATCH_PARENT, TableRow.LayoutParams.WRAP_CONTENT, 1f));
                LinearLayout linearLayout = new LinearLayout(this);
                linearLayout.setLayoutParams(new TableRow.LayoutParams(TableRow.LayoutParams.WRAP_CONTENT,
                        TableRow.LayoutParams.WRAP_CONTENT));
                TextView tv1 = new TextView(this);
                tv1.setLayoutParams(new TableRow.LayoutParams(LinearLayout.LayoutParams.WRAP_CONTENT,
                        LinearLayout.LayoutParams.WRAP_CONTENT));
                //tv1.setPadding(5, 5, 5, 5);
                tv1.setTextSize(14);
                tv1.setText(getResources().getString(R.string.download));
                tv1.setBackground(getResources().getDrawable(R.drawable.view_all_border));
                tv1.setTag(i);
                tv1.setOnClickListener(v -> {
                    int index = (int) v.getTag();
                    if (fileDownloadUtils.checkIfAlreadyhavePermission(getBaseContext(), Manifest.permission.WRITE_EXTERNAL_STORAGE))
                        fileDownloadUtils.downloadFile(ViewProductSimple1.this, attachments.get(index).getUrl(), attachments.get(index).getFilename());
                    else
                        fileDownloadUtils.askForPermission(ViewProductSimple1.this, new String[]{Manifest.permission.WRITE_EXTERNAL_STORAGE}, 123);
                });
                linearLayout.addView(tv1);
                linearLayout.setGravity(Gravity.END);
                row1.addView(linearLayout, new TableRow.LayoutParams(TableRow.LayoutParams.WRAP_CONTENT, TableRow.LayoutParams.WRAP_CONTENT));
                row1.setPadding(0, 5, 0, 5);
                headerView.productAttachmentsLayout.addView(row1);
            }
        }
    }

    private void loadFeatueres() {
        List<ProductFeature> feature = products.getProductFeatures();
        if (feature != null) {
            Log.d("feature", feature.size() + "");
            for (int noOfCategoriesFeature = 0; noOfCategoriesFeature < feature.size(); noOfCategoriesFeature++) {
                List<FeatureValue> featureValues = feature.get(noOfCategoriesFeature).getValues();
                List<String> multiTypeValues = feature.get(noOfCategoriesFeature).getValueMultiple();
                if (featureValues != null && feature.get(noOfCategoriesFeature).getFeatureType().equalsIgnoreCase("G")) {
                    TextView category = new TextView(this);
                    category.setText(feature.get(noOfCategoriesFeature).getDescription());
                    category.setTextSize(16f);
                    category.setTypeface(category.getTypeface(), Typeface.BOLD);

                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                        category.setTextColor(getResources().getColor(R.color.accent_color));
                    } else {
                        category.setTextColor(Color.parseColor("#26c6da"));
                    }
                    headerView.productSpecificationsLayout.addView(category);

                    for (int noOfLabelValuePair = 0; noOfLabelValuePair < featureValues.size(); noOfLabelValuePair++) {
                        TableRow row1 = new TableRow(this);
                        row1.setLayoutParams(new TableLayout.LayoutParams(TableLayout.LayoutParams.MATCH_PARENT,
                                TableLayout.LayoutParams.WRAP_CONTENT));
                        TextView tv = new TextView(this);
                        tv.setLayoutParams(new TableRow.LayoutParams(TableRow.LayoutParams.WRAP_CONTENT,
                                TableRow.LayoutParams.WRAP_CONTENT));
                        tv.setPadding(10, 5, 5, 5);
                        tv.setTextSize(14);
                        tv.setText(featureValues.get(noOfLabelValuePair).getName());
                        row1.addView(tv, new TableRow.LayoutParams(0, TableRow.LayoutParams.WRAP_CONTENT, 1f));

                        if (featureValues.get(noOfLabelValuePair).getValues() == null) {

                            if (!featureValues.get(noOfLabelValuePair).getFeatureType().equalsIgnoreCase("C")) {
                                TextView tv1 = new TextView(this);
                                tv1.setLayoutParams(new TableRow.LayoutParams(TableRow.LayoutParams.WRAP_CONTENT,
                                        TableRow.LayoutParams.WRAP_CONTENT));
                                tv1.setPadding(5, 5, 5, 5);
                                tv1.setTextSize(14);
                                tv1.setText(featureValues.get(noOfLabelValuePair).getValue());
                                row1.addView(tv1, new TableRow.LayoutParams(0, TableRow.LayoutParams.WRAP_CONTENT, 1f));
                            } else {
                                CheckBox chk = new CheckBox(this);
                                chk.setLayoutParams(new TableRow.LayoutParams(TableRow.LayoutParams.WRAP_CONTENT,
                                        TableRow.LayoutParams.WRAP_CONTENT));
                                if (featureValues.get(noOfLabelValuePair).getValue().equalsIgnoreCase("Y")) {
                                    chk.setChecked(true);
                                } else {
                                    chk.setChecked(false);
                                }
                                chk.setClickable(false);
                                row1.addView(chk, new TableRow.LayoutParams(0, TableRow.LayoutParams.WRAP_CONTENT, 1f));
                            }
                        } else {
                            LinearLayout ll = new LinearLayout(this);
                            ll.setLayoutParams(new TableRow.LayoutParams(TableRow.LayoutParams.WRAP_CONTENT,
                                    TableRow.LayoutParams.WRAP_CONTENT));
                            row1.addView(ll, new TableRow.LayoutParams(0, TableRow.LayoutParams.WRAP_CONTENT, 1f));
                            ll.setOrientation(LinearLayout.VERTICAL);
                            for (int i = 0; i < featureValues.get(noOfLabelValuePair).getValues().size(); i++) {

                                CheckBox chk = new CheckBox(this);
                                chk.setLayoutParams(new LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT,
                                        LinearLayout.LayoutParams.WRAP_CONTENT));
                                chk.setChecked(true);
                                chk.setClickable(false);
                                chk.setTextSize(14);
                                chk.setText(featureValues.get(noOfLabelValuePair).getValues().get(i));
                                ll.addView(chk);
                            }
                        }
                        headerView.productSpecificationsLayout.addView(row1);
                    }
                    LinearLayout line = new LinearLayout(this);
                    line.setMinimumHeight(1);
                    line.setBackgroundColor(Color.GRAY);
                    TableLayout.LayoutParams params1 = new TableLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.MATCH_PARENT);
                    params1.setMargins(1, 10, 1, 20);
                    line.setLayoutParams(params1);
                    headerView.productSpecificationsLayout.addView(line);
                } else if (multiTypeValues != null && feature.get(noOfCategoriesFeature).getFeatureType().equalsIgnoreCase("M")) {
                    TableRow row1 = new TableRow(this);
                    row1.setLayoutParams(new TableLayout.LayoutParams(TableLayout.LayoutParams.MATCH_PARENT,
                            TableLayout.LayoutParams.WRAP_CONTENT));
                    TextView tv = new TextView(this);

                    tv.setLayoutParams(new TableRow.LayoutParams(TableRow.LayoutParams.WRAP_CONTENT,
                            TableRow.LayoutParams.WRAP_CONTENT));
                    tv.setPadding(10, 5, 5, 5);
                    tv.setTextSize(14);
                    tv.setText(feature.get(noOfCategoriesFeature).getDescription());
                    row1.addView(tv, new TableRow.LayoutParams(0, TableRow.LayoutParams.WRAP_CONTENT, 1f));


                    LinearLayout ll = new LinearLayout(this);
                    ll.setLayoutParams(new TableRow.LayoutParams(TableRow.LayoutParams.WRAP_CONTENT,
                            TableRow.LayoutParams.WRAP_CONTENT));
                    row1.addView(ll, new TableRow.LayoutParams(0, TableRow.LayoutParams.WRAP_CONTENT, 1f));
                    ll.setOrientation(LinearLayout.VERTICAL);
                    for (int i = 0; i < multiTypeValues.size(); i++) {

                        CheckBox chk = new CheckBox(this);
                        chk.setLayoutParams(new LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT,
                                LinearLayout.LayoutParams.WRAP_CONTENT));
                        chk.setChecked(true);
                        chk.setClickable(false);
                        chk.setTextSize(14);
                        chk.setText(multiTypeValues.get(i));
                        ll.addView(chk);
                    }
                    headerView.productSpecificationsLayout.addView(row1);

                } else {
                    TableRow row1 = new TableRow(this);

                    row1.setLayoutParams(new TableLayout.LayoutParams(TableLayout.LayoutParams.MATCH_PARENT,
                            TableLayout.LayoutParams.WRAP_CONTENT));
                    TextView tv = new TextView(this);
                    tv.setLayoutParams(new TableRow.LayoutParams(TableRow.LayoutParams.WRAP_CONTENT,
                            TableRow.LayoutParams.WRAP_CONTENT));
                    tv.setPadding(10, 5, 5, 5);
                    tv.setTextSize(14);
                    tv.setText(feature.get(noOfCategoriesFeature).getDescription());
                    row1.addView(tv, new TableRow.LayoutParams(0, TableRow.LayoutParams.WRAP_CONTENT, 1f));

                    if (!feature.get(noOfCategoriesFeature).getFeatureType().equalsIgnoreCase("C")) {
                        TextView tv1 = new TextView(this);
                        tv1.setLayoutParams(new TableRow.LayoutParams(TableRow.LayoutParams.WRAP_CONTENT,
                                TableRow.LayoutParams.WRAP_CONTENT));
                        tv1.setPadding(5, 5, 5, 5);
                        tv1.setTextSize(14);
                        tv1.setText(feature.get(noOfCategoriesFeature).getValue());
                        row1.addView(tv1, new TableRow.LayoutParams(0, TableRow.LayoutParams.WRAP_CONTENT, 1f));
                    } else {
                        CheckBox chk = new CheckBox(this);
                        chk.setLayoutParams(new TableRow.LayoutParams(TableRow.LayoutParams.WRAP_CONTENT,
                                TableRow.LayoutParams.WRAP_CONTENT));
                        if (feature.get(noOfCategoriesFeature).getValue().equalsIgnoreCase("Y")) {
                            chk.setChecked(true);
                        } else {
                            chk.setChecked(false);
                        }
                        chk.setClickable(false);
                        row1.addView(chk, new TableRow.LayoutParams(0, TableRow.LayoutParams.WRAP_CONTENT, 1f));
                    }
                    headerView.productSpecificationsLayout.addView(row1);
                }
            }
        }
    }

    private void loadDescription() {
        if (products.getFullDescription() != null) {
            String description = products.getFullDescription();
            if (description == null || description.equalsIgnoreCase(""))
                description = getResources().getString(R.string.no_des_available);
            if (getResources().getBoolean(R.bool.is_right_to_left)) {
                String text;
                text = "<html><body dir=\"rtl\"; style=\"text-align:justify;\">";
                text += description;
                text += "</body></html>";
                headerView.descriptionLayout.loadData(text, "text/html; charset=UTF-8", "utf-8");
            } else {
                String text;
                text = "<html><body  style=\"text-align:justify;\">";
                text += description;
                text += "</body></html>";
                headerView.descriptionLayout.loadData(text, "text/html", "utf-8");
            }
        }
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        switch (requestCode) {
            case 123:
                if (grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                    //granted
                } else {
                    //not granted
                }
                break;
            default:
                super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        }
    }

    private void loadCommonProducts() {
        if (products.getCommonProducts() != null && products.getCommonProducts().size() > 0) {
            headerView.commonProductsRv.setLayoutManager(new LinearLayoutManager(ViewProductSimple1.this));
            headerView.commonProductsRv.setAdapter(new CommonProductsAdapter(ViewProductSimple1.this, products.getCommonProducts()));
        }
    }

    public class DetailOnPageChangeListener implements ViewPager.OnPageChangeListener {
        private int currentPage;

        @Override
        public void onPageSelected(int position) {
            currentPage = position;
            for (int i = 0; i < dotList.length; i++) {
                if (i == position)
                    dotList[i].setBackgroundResource(R.drawable.selected_dot_icon);
                else dotList[i].setBackgroundResource(R.drawable.unselected_dot_icon);
            }
            headerView.tvImagePosition.setText("" + (position + 1) + "/" + dotList.length);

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