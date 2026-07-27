package com.gp.customer.activity;

import android.annotation.SuppressLint;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.InputType;
import android.text.TextUtils;
import android.util.Log;
import android.webkit.JavascriptInterface;
import android.webkit.JsPromptResult;
import android.webkit.JsResult;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.databinding.DataBindingUtil;

import com.gp.customer.R;
import com.gp.customer.connection.RetrofitCalls;
import com.gp.customer.databinding.ActivityWebViewBinding;
import com.gp.customer.helper.AppSharedPref;
import com.gp.customer.model.orders.OrderDetailsModel;

import java.util.HashMap;
import java.util.Map;

import cn.pedant.SweetAlert.SweetAlertDialog;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class WebViewActivity extends BaseActivity implements Callback<OrderDetailsModel> {

    private static final String TAG = "WebView";
    private ActivityWebViewBinding binding;
    private String link, orderId;
    private String webViewContent;
    private SweetAlertDialog sweetAlertDialog;
    private boolean isCreditCard;

    @SuppressLint({"SetJavaScriptEnabled"})
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = DataBindingUtil.setContentView(this, R.layout.activity_web_view);
        if (getIntent() != null && getIntent().getStringExtra("redirect_url") != null) {
            link = getIntent().getStringExtra("redirect_url");
            orderId = getIntent().getStringExtra("order_id");
        } else if (getIntent() != null && getIntent().getStringExtra("webview_content") != null) {
            webViewContent = getIntent().getStringExtra("webview_content");
        } else {
            onBackPressed();
        }
        isCreditCard = getIntent().getBooleanExtra("isCreditCard", false);
        sweetAlertDialog = new SweetAlertDialog(this, SweetAlertDialog.PROGRESS_TYPE).setTitleText(getString(R.string.please_wait));
        sweetAlertDialog.show();
        WebSettings settings = binding.webView.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true); // 👈 Enables localStorage/sessionStorage
        settings.setDatabaseEnabled(true);   // Optional but helps some webapps
        settings.setLoadWithOverviewMode(true);
        settings.setUseWideViewPort(true);
        settings.setAllowFileAccess(true);
        settings.setAllowContentAccess(true);
        settings.setJavaScriptCanOpenWindowsAutomatically(true);

// If the page loads assets over http inside https
        settings.setMixedContentMode(WebSettings.MIXED_CONTENT_ALWAYS_ALLOW);
        binding.webView.setWebChromeClient(new WebChromeClient() {
            //Other methods for your WebChromeClient here, if needed..

            @Override
            public boolean onJsAlert(WebView view, String url, String message, JsResult result) {
                new AlertDialog.Builder(view.getContext())
                        .setTitle("General Product")
                        .setMessage(message)
                        .setPositiveButton("OK", (DialogInterface dialog, int which) -> result.confirm())
                        .setNegativeButton("Cancel", (DialogInterface dialog, int which) -> result.cancel())
                        .setOnDismissListener((DialogInterface dialog) -> result.cancel())
                        .create()
                        .show();
                return true;
            }

            @Override
            public boolean onJsPrompt(WebView view, String url, String message, String defaultValue, JsPromptResult result) {
                final EditText input = new EditText(view.getContext());
                input.setInputType(InputType.TYPE_CLASS_TEXT);
                input.setText(defaultValue);
                new AlertDialog.Builder(view.getContext())
                        .setTitle("General Product")
                        .setMessage(message)
                        .setView(input)
                        .setPositiveButton("OK", (DialogInterface dialog, int which) -> result.confirm(input.getText().toString()))
                        .setNegativeButton("Cancel", (DialogInterface dialog, int which) -> result.cancel())
                        .setOnDismissListener((DialogInterface dialog) -> result.cancel())
                        .create()
                        .show();
                return true;
            }

            @Override
            public boolean onJsConfirm(WebView view, String url, String message, JsResult result) {
                new AlertDialog.Builder(view.getContext())
                        .setTitle("General Product")
                        .setMessage(message)
                        .setPositiveButton("OK", (DialogInterface dialog, int which) -> result.confirm())
                        .setNegativeButton("Cancel", (DialogInterface dialog, int which) -> result.cancel())
                        .setOnDismissListener((DialogInterface dialog) -> result.cancel())
                        .create()
                        .show();
                return true;
            }
        });

        binding.webView.setScrollBarStyle(WebView.SCROLLBARS_OUTSIDE_OVERLAY);

        binding.webView.setWebViewClient(new WebViewClient() {
            public void onPageFinished(WebView view, String url) {
                Log.i(TAG, "Finished loading URL: " + url);
                if (sweetAlertDialog.isShowing()) {
                    sweetAlertDialog.dismiss();
                }

//                if(isCreditCard) { // we have different urls for fail and success in case of credit card
                    if (url.contains("pay_later_api.success") || url.contains("success")) {
                        Log.i(TAG, "Payment Success URL matched: " + url);                        setResult(RESULT_OK);
                        finish();
                    } else if (url.equalsIgnoreCase(getIntent().getStringExtra("success_url"))) {
                        getStatusOfPaymemt(orderId);
                        view.stopLoading();


                    } else if (url.contains("fail")) {
                        finish();
                    }
//                } else { // we need to fetch data from api in case of debit card qpay
//                    if (url.equalsIgnoreCase(getIntent().getStringExtra("success_url"))) {
//                        getStatusOfPaymemt(orderId);
//                        view.stopLoading();
//                    }
//                }
//                view.evaluateJavascript(/
//                        "(function() { return window.location.pathname; })();",
//                        path -> {
//                            Log.i(TAG, "JS path: " + path);
//                            if (path != null && path.contains("success")) {
//                                    setResult(RESULT_OK);
//                            finish();
//                        }
//            }
//    );
            }

            public void onReceivedError(WebView view, int errorCode, String description, String failingUrl) {
                Log.e(TAG, "Error: " + description);
                Toast.makeText(WebViewActivity.this, "Oh no! " + description, Toast.LENGTH_SHORT).show();
                if (sweetAlertDialog.isShowing()) {
                    sweetAlertDialog.dismiss();
                }
            }
        });

        if (!TextUtils.isEmpty(webViewContent)) {
            binding.webView.loadData(webViewContent, "text/html; charset=utf-8", "UTF-8");

            binding.webView.loadDataWithBaseURL(null, webViewContent, "text/html", "utf-8", null);
        } else {
            binding.webView.loadUrl(link);
        }
    }

    private void getStatusOfPaymemt(String orderId) {
        sweetAlertDialog = new SweetAlertDialog(this, SweetAlertDialog.PROGRESS_TYPE).setTitleText(getString(R.string.please_wait));
        sweetAlertDialog.show();
        RetrofitCalls.getOrderDetails(WebViewActivity.this, this, orderId);
    }

    @Override
    public void onResponse(Call<OrderDetailsModel> call, Response<OrderDetailsModel> response) {
        if (sweetAlertDialog.isShowing()) {
            sweetAlertDialog.dismiss();
        }
        if(response.isSuccessful()) {
            if (response.body() != null && response.body().getStatus() != null) {
                String customStatus = "Failed";
                if (AppSharedPref.getLanguageCode(this).equalsIgnoreCase("ar")) {
                    customStatus = "فشل الطلب";
                }
                if (response.body().getStatus().equalsIgnoreCase(customStatus)) {
                    finish();
                } else {
                    setResult(RESULT_OK);
                    finish();
                }
            }
        }
        else {
            finish();
        }
    }

    @Override
    public void onFailure(Call<OrderDetailsModel> call, Throwable t) {
        finish();
    }
}
