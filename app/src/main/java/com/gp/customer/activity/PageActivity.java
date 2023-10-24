package com.gp.customer.activity;

import androidx.databinding.DataBindingUtil;

import android.os.Bundle;

import androidx.appcompat.app.ActionBar;
import androidx.appcompat.widget.Toolbar;

import android.view.View;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;

import com.gp.customer.R;
import com.gp.customer.connection.RetrofitCalls;
import com.gp.customer.databinding.ActivityPageBinding;
import com.gp.customer.model.main.PageDataModel;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class PageActivity extends BaseActivity implements Callback<PageDataModel> {

    private ActivityPageBinding mainBinding;
    private Toolbar toolbar;
    private ActionBar actionBar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        mainBinding = DataBindingUtil.setContentView(this, R.layout.activity_page);
        toolbar = mainBinding.toolbar;
        setSupportActionBar(toolbar);
        actionBar = getSupportActionBar();
        assert actionBar != null;
        actionBar.setDisplayHomeAsUpEnabled(true);
        Bundle bundle = getIntent().getExtras();
        if (bundle != null) {
            setToolBarTitle(actionBar, bundle.getString("pageName"));
            RetrofitCalls.getMorePageData(this, this, bundle.getString("pageId"));
        }
    }

    @Override
    public void onResponse(Call<PageDataModel> call, Response<PageDataModel> response) {
        if (response.body() != null) {
            PageDataModel pageDataModel = response.body();
            WebView webView = mainBinding.webView;
            mainBinding.progressBar.setVisibility(View.GONE);
            webView.setWebViewClient(new WebViewClient() {
                @Override
                public boolean shouldOverrideUrlLoading(WebView view, String url) {
                    return false;
                }
            });
            WebSettings webSettings = webView.getSettings();
            webSettings.setJavaScriptEnabled(true);
            webView.getSettings().setLoadWithOverviewMode(true);

            if (getResources().getBoolean(R.bool.is_right_to_left)) {
                String text;
                text = "<html><body dir=\"rtl\"; style=\"text-align:justify;\">";
                text += pageDataModel.getDescription();
                text += "</body></html>";
                webView.loadData(text, "text/html; charset=UTF-8", "utf-8");
            } else {
                String text;
                text = "<html><body  style=\"text-align:justify;\">";
                text += pageDataModel.getDescription();
                text += "</body></html>";
                webView.loadData(text, "text/html", "utf-8");
            }
        }
    }

    @Override
    public void onFailure(Call<PageDataModel> call, Throwable t) {

    }
}
