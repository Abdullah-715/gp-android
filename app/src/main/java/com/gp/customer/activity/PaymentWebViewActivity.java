package com.gp.customer.activity;

import android.app.Activity;
import android.app.ProgressDialog;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import android.view.KeyEvent;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;

import com.gp.customer.R;

public class PaymentWebViewActivity extends AppCompatActivity {

    // to avid WindowLeaked by ProgressDialog
    boolean isFirstCall = true;
    private Intent intent;
    private WebView webView;
    private ProgressDialog progress;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_payment_web_view);

        webView = findViewById(R.id.webView);
        intent = getIntent();
        WebSettings settings = webView.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        webView.setWebViewClient(new MyBrowser());
        webView.loadUrl(intent.getStringExtra("long_url"));
    }

    @Override
    public boolean onKeyDown(int keyCode, KeyEvent event) {
        // Check if the key event was the Back button and if there's history
//        if ((keyCode == KeyEvent.KEYCODE_BACK) && webView.canGoBack()) {
//            webView.goBack();
//            return true;
//        }
        // If it wasn't the Back key or there's no web page history, bubble up to the default
        // system behavior (probably exit the activity)
        return super.onKeyDown(keyCode, event);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        progress.dismiss();
    }

    @Override
    protected void onPause() {
        super.onPause();
        progress.dismiss();
    }

    private class MyBrowser extends WebViewClient {
        private String str;

        @Override
        public boolean shouldOverrideUrlLoading(WebView view, String url) {
            if (!url.contains(intent.getStringExtra("redirect_url"))) {
                str = url;
                view.loadUrl(url);
                return true;
            }

            Intent intent = new Intent();
            intent.putExtra("redirect_url", url);
            PaymentWebViewActivity.this.setResult(Activity.RESULT_OK, intent);
            PaymentWebViewActivity.this.finish();
            return true;
        }


        @Override
        public void onPageStarted(WebView view, String url, Bitmap facIcon) {
            //SHOW LOADING IF IT ISNT ALREADY VISIBLE
            if (isFirstCall) {
                progress = ProgressDialog.show(PaymentWebViewActivity.this, null, getResources().getString(R.string.loading), true);
                progress.setCanceledOnTouchOutside(false);
            }
        }

        @Override
        public void onPageFinished(WebView view, String url) {
            if (progress != null)
                progress.dismiss();
            isFirstCall = false;
        }
    }
}
