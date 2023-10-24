package com.gp.customer.handler.viewproduct;

import android.app.Dialog;
import android.content.Context;

import androidx.databinding.DataBindingUtil;

import android.graphics.Color;
import android.text.Html;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.webkit.WebView;

import com.gp.customer.R;
import com.gp.customer.SweetAlertDialogUtil;
import com.gp.customer.connection.RetrofitCalls;
import com.gp.customer.databinding.CustomReviewDialogBinding;
import com.gp.customer.helper.AppSharedPref;
import com.gp.customer.helper.Helper;
import com.gp.customer.model.ProductReviewDialog;
import com.gp.customer.model.ReviewResponse;
import com.gp.customer.model.dashboard.GDPR;
import com.gp.customer.model.requestmodel.ReviewRequestData;
import com.gp.customer.model.requestmodel.SubmitReviewRequest;

import java.util.Objects;

import cn.pedant.SweetAlert.SweetAlertDialog;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class AllReviewHandler implements Callback<ReviewResponse> {

    private final Context mContext;
    private final int productId;
    private final GDPR mGDPR;
    private Dialog dialog;
    private CustomReviewDialogBinding reviewBinding;
    private ProductReviewDialog productReview;// model
    private SweetAlertDialogUtil progressDialog;

    public AllReviewHandler(Context context, int productId, GDPR gdpr) {
        mContext = context;
        this.productId = productId;
        mGDPR = gdpr;
    }

    public void onClickAddReview(View view, String type) {
        dialog = new Dialog(mContext);
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        Objects.requireNonNull(dialog.getWindow()).setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_ADJUST_RESIZE);
        reviewBinding = DataBindingUtil.inflate(LayoutInflater.from(mContext), R.layout.custom_review_dialog, null, false);
        dialog.setContentView(reviewBinding.getRoot());
        productReview = new ProductReviewDialog();
        reviewBinding.setType(type);
        setGDPRData();
        reviewBinding.setHandler(this);
        reviewBinding.setProductReview(productReview);
        dialog.setCanceledOnTouchOutside(false);
        dialog.show();
    }

    private void setGDPRData() {
        if (mGDPR != null && mGDPR.getShortAgreement() != null && !mGDPR.getShortAgreement().isEmpty()) {
            String test = mGDPR.getShortAgreement().substring(mGDPR.getShortAgreement().indexOf(">") + 1, mGDPR.getShortAgreement().lastIndexOf("<"));
            SpannableString ss = new SpannableString(Html.fromHtml(mGDPR.getShortAgreement()));
            ClickableSpan clickableSpan = new ClickableSpan() {
                @Override
                public void onClick(View textView) {
                    showDialog(mGDPR.getFullAgreement());
                }

                @Override
                public void updateDrawState(TextPaint ds) {
                    super.updateDrawState(ds);
                    ds.setUnderlineText(true);
                }
            };
            Log.d("TAG", "setGDPRData: " + test + "-->");
            ss.setSpan(clickableSpan, ss.toString().indexOf(test), ss.length(), Spanned.SPAN_INCLUSIVE_INCLUSIVE);
            reviewBinding.checkbox.setText(ss);
            reviewBinding.checkbox.setMovementMethod(LinkMovementMethod.getInstance());
            reviewBinding.checkbox.setHighlightColor(Color.TRANSPARENT);
        } else {
            reviewBinding.registerGDPRLayout.setVisibility(View.GONE);
        }
    }

    private void showDialog(String fullAgreement) {
        Dialog dialog = new Dialog(mContext);
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        dialog.setContentView(R.layout.aggrement_dialog);
        Window window = dialog.getWindow();
        assert window != null;
        window.setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT);
        WebView webView = dialog.findViewById(R.id.webView);
        webView.loadData(fullAgreement, "text/html", "UTF-8");
        dialog.show();
    }


    public void onClickCancle(View v) {
        dialog.dismiss();
    }

    public void onClickSubmit(View v, String type) {
        boolean isFormValidate = true;

        if (productReview.getCustomerName() == null || productReview.getCustomerName().isEmpty()) {
            productReview.setCustomerNameError(true);
            isFormValidate = false;
        }
        if (type != null) {
            if (!type.equalsIgnoreCase("R") && (productReview.getComment() == null || productReview.getComment().isEmpty())) {
                productReview.setCommentErro(true);
                isFormValidate = false;
            }
            if (!type.equalsIgnoreCase("C") && productReview.getRating() == 0f) {
                productReview.setRatingError(true);
                isFormValidate = false;
            }
        }
        if (mGDPR != null && mGDPR.getShortAgreement() != null && !mGDPR.getShortAgreement().isEmpty() && !productReview.isGdprAggrement()) {
            Helper.showErrorToast(mContext, mContext.getString(R.string.specify_aggrement_error));
            isFormValidate = false;
        }
        if (isFormValidate) {
            progressDialog = new SweetAlertDialogUtil(mContext);
            progressDialog.loading(mContext.getString(R.string.please_wait));
            submitYourReview();
        }

    }

    private void submitYourReview() {
        SubmitReviewRequest reviewRequest = new SubmitReviewRequest();
        ReviewRequestData requestData = new ReviewRequestData();
        requestData.setName(productReview.getCustomerName());
        requestData.setMessage(productReview.getComment());
        requestData.setRatingValue(productReview.getRating());
        if (productReview.isGdprAggrement())
            requestData.setSelectGdprAgreement("Y");
        else {
            requestData.setSelectGdprAgreement("N");
        }
        if (AppSharedPref.isLoggedIn(mContext)) {
            requestData.setCustomerId(AppSharedPref.getCustomerId(mContext));
        }
        reviewRequest.setReviewData(requestData);
        reviewRequest.setLanguageCode(AppSharedPref.getLanguageCode(mContext));
        RetrofitCalls.submitProductReview(mContext, this, reviewRequest, productId + "");
    }


    @Override
    public void onResponse(Call<ReviewResponse> call, Response<ReviewResponse> response) {
        progressDialog.dismiss();
        dialog.dismiss();
        if (response.body() != null) {
            new SweetAlertDialog(mContext, SweetAlertDialog.SUCCESS_TYPE)
                    .setTitleText(mContext.getString(R.string.success))
                    .setContentText(response.body().getMessage())
                    .show();
        } else {
            failureMsg();
        }
    }

    @Override
    public void onFailure(Call<ReviewResponse> call, Throwable t) {
        t.printStackTrace();
        failureMsg();
    }

    private void failureMsg() {
        new SweetAlertDialog(mContext, SweetAlertDialog.ERROR_TYPE)
                .setTitleText(mContext.getString(R.string.opps))
                .setContentText(mContext.getString(R.string.connection_error_msg))
                .setCancelText(mContext.getString(R.string.cancel))
                .setConfirmText(mContext.getString(R.string.retry))
                .setCancelClickListener(new SweetAlertDialog.OnSweetClickListener() {
                    @Override
                    public void onClick(SweetAlertDialog sweetAlertDialog) {
                        sweetAlertDialog.dismissWithAnimation();
                    }
                })
                .setConfirmClickListener(new SweetAlertDialog.OnSweetClickListener() {
                    @Override
                    public void onClick(SweetAlertDialog sweetAlertDialog) {
                        sweetAlertDialog.dismiss();
                        submitYourReview();
                    }
                })
                .show();
    }
}
