package com.gp.customer.activity;

import android.annotation.SuppressLint;

import androidx.databinding.DataBindingUtil;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.appcompat.widget.Toolbar;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.Toast;

import com.gp.customer.R;
import com.gp.customer.adapters.AllReviewRVAdapter;
import com.gp.customer.connection.RetrofitCalls;
import com.gp.customer.databinding.ActivityAllReviewsBinding;
import com.gp.customer.handler.viewproduct.AllReviewHandler;
import com.gp.customer.helper.Helper;
import com.gp.customer.model.Post;
import com.gp.customer.model.ReviewsData;
import com.gp.customer.model.dashboard.GDPR;

import java.util.ArrayList;
import java.util.Objects;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class AllReviews extends BaseActivity implements Callback<ReviewsData> {

    protected LinearLayout reviewLayout;
    int pageNumber = 1;
    private ArrayList<Post> reviewList;
    private String type;
    private ActivityAllReviewsBinding allReviewLayout;
    private int productId;
    private boolean loading = false;
    private int totalReviews;
    private int allReviews;
    private AllReviewRVAdapter reviewRVAdaptor;
    private Toast mToast;
    RecyclerView.OnScrollListener scrollListener = new RecyclerView.OnScrollListener() {
        @Override
        public void onScrollStateChanged(@NonNull RecyclerView recyclerView, int newState) {
            super.onScrollStateChanged(recyclerView, newState);

        }

        @Override
        public void onScrolled(RecyclerView recyclerView, int dx, int dy) {
            int lastCompletelyVisibleItemPosition;
            lastCompletelyVisibleItemPosition = ((LinearLayoutManager) Objects.requireNonNull(recyclerView.getLayoutManager())).findLastVisibleItemPosition();
            if (mToast != null)
                mToast.setText((lastCompletelyVisibleItemPosition + 1) + getResources().getString(com.gp.customer.R.string.of_toast_for_no_of_item) + allReviews);
            else
                mToast = Toast.makeText(AllReviews.this, lastCompletelyVisibleItemPosition + 1 + getResources().getString(com.gp.customer.R.string.of_toast_for_no_of_item) + allReviews, Toast.LENGTH_LONG);

            if (dy > 5) {
                mToast.show();
            }
            if (lastCompletelyVisibleItemPosition == totalReviews - 1 && totalReviews < allReviews) {
                if (!loading) {
                    loading = true;
                    pageNumber++;
                    allReviewLayout.listVendorRequestBar.setVisibility(View.VISIBLE);
                    RetrofitCalls.getReviewData(AllReviews.this, AllReviews.this, productId, pageNumber);
                }
            }
        }
    };

    @SuppressLint("RestrictedApi")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        allReviewLayout = DataBindingUtil.setContentView(this, R.layout.activity_all_reviews);
        overridePendingTransition(R.anim.enter_from_left, R.anim.exit_to_right);
        Toolbar toolbar = allReviewLayout.toolbar;
        setSupportActionBar(toolbar);
        ActionBar actionBar = getSupportActionBar();
        if (actionBar != null) {
            actionBar.setDisplayHomeAsUpEnabled(true);
        }
        Bundle extras = getIntent().getExtras();
        if (extras != null && extras.containsKey("productId") && extras.containsKey("allowReview")) {
            if (extras.getBoolean("allowReview")) {
                allReviewLayout.addReview.setVisibility(View.VISIBLE);
            } else {
                allReviewLayout.addReview.setVisibility(View.GONE);

            }
        }
        if (extras != null && extras.containsKey("review_list")) {
            allReviewLayout.setShowOnlyList(true);
            if (extras.getSerializable("review_list") != null) {
                ArrayList<Post> list = (ArrayList<Post>) extras.getSerializable("review_list");
                allReviews = list.size();
                allReviewLayout.reviewRecycler.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false));
                reviewRVAdaptor = new AllReviewRVAdapter(this, list, "");
                allReviewLayout.reviewRecycler.setAdapter(reviewRVAdaptor);
                allReviewLayout.setEmptyReview(false);
                allReviewLayout.setType(type);
                allReviewLayout.reviewRecycler.addOnScrollListener(scrollListener);
                allReviewLayout.progressBar.setVisibility(View.GONE);

            }
        } else {
            allReviewLayout.setShowOnlyList(false);
            if (extras != null) {
                if (extras.containsKey("type")) {
                    type = extras.getString("type");
                }
                if (extras.containsKey("productId"))
                    productId = extras.getInt("productId");
            }

            RetrofitCalls.getReviewData(this, this, productId, pageNumber);
        }
    }

    @Override
    public void onBackPressed() {
        super.onBackPressed();
        overridePendingTransition(R.anim.enter_from_right, R.anim.exit_to_left);
    }

    @Override
    public void onResponse(Call<ReviewsData> call, Response<ReviewsData> response) {
        if (response.body() != null) {
            ReviewsData data = response.body();
            allReviewLayout.progressBar.setVisibility(View.GONE);
            if (loading) {
                lazyLoad(data);
            } else {
                if (data.getComments() != null && data.getComments().getPosts() != null) {
                    reviewList = data.getComments().getPosts();
                    totalReviews = reviewList.size();
                    allReviews = data.getComments().getSearch().getTotalItems();
                    if (reviewList != null && !reviewList.isEmpty()) {
                        allReviewLayout.reviewRecycler.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false));
                        reviewRVAdaptor = new AllReviewRVAdapter(this, reviewList, type);
                        allReviewLayout.reviewRecycler.setAdapter(reviewRVAdaptor);
                        allReviewLayout.setHandler(new AllReviewHandler(this, productId, data.getGdpr()));
                        allReviewLayout.setEmptyReview(false);
                        allReviewLayout.setType(type);
                        allReviewLayout.reviewRecycler.addOnScrollListener(scrollListener);
                    } else {
                        setReviewEmptyLayout(data.getGdpr());
                    }
                } else {
                    setReviewEmptyLayout(data.getGdpr());
                }
            }
        } else {
            Helper.showErrorToast(this, getString(R.string.sorry_server_error));
        }
    }

    private void setReviewEmptyLayout(GDPR gdpr) {
        allReviewLayout.setEmptyReview(true);
        allReviewLayout.setHandler(new AllReviewHandler(this, productId, gdpr));
        allReviewLayout.setType(type);
    }

    @Override
    public void onFailure(Call<ReviewsData> call, Throwable t) {

    }

    private void lazyLoad(ReviewsData data) {
        allReviewLayout.listVendorRequestBar.setVisibility(View.GONE);
        loading = false;
        totalReviews += data.getComments().getPosts().size();
        reviewList.addAll(data.getComments().getPosts());
        reviewRVAdaptor.notifyDataSetChanged();
    }
}