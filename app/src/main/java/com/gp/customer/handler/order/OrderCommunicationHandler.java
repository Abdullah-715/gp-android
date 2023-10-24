package com.gp.customer.handler.order;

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
import android.webkit.WebView;
import android.widget.LinearLayout;

import com.gp.customer.R;
import com.gp.customer.SweetAlertDialogUtil;
import com.gp.customer.connection.RetrofitCalls;
import com.gp.customer.databinding.FragmentOrderCommunicationBinding;
import com.gp.customer.databinding.OrderCommunicationDialogBinding;
import com.gp.customer.helper.AppSharedPref;
import com.gp.customer.helper.Helper;
import com.gp.customer.model.dashboard.GDPR;
import com.gp.customer.model.orders.OrderDiscussionMSGModel;
import com.gp.customer.model.orders.Post;
import com.gp.customer.model.requestmodel.OrderCommunicationMSGRequest;

import java.util.ArrayList;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/**
 * Created by ashwini.gupta on 6/9/17.
 */

public class OrderCommunicationHandler implements Callback<OrderDiscussionMSGModel> {
    private final Context mContext;
    private final ArrayList<Post> msgList;
    private final String threadId;
    private final GDPR gdpr;
    FragmentOrderCommunicationBinding fragmentBinding;
    SweetAlertDialogUtil dialogUtil;
    private OrderCommunicationMSGRequest msgRequest;
    private OrderCommunicationDialogBinding dialogBinding;
    private String orderId;
    private Dialog dialog;

    public OrderCommunicationHandler(Context context, ArrayList<Post> posts,
                                     String threadId, String orderId, FragmentOrderCommunicationBinding fragmentBinding, GDPR gdpr) {
        mContext = context;
        msgList = posts;
        this.threadId = threadId;
        this.orderId = orderId;
        this.gdpr = gdpr;
        this.fragmentBinding = fragmentBinding;
        msgRequest = new OrderCommunicationMSGRequest();
        dialogUtil = new SweetAlertDialogUtil(mContext);
    }

    public void onClickNewPost(View v) {
        showContactAdminDialog();
    }

    private void showContactAdminDialog() {
        dialog = new Dialog(mContext);
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        dialogBinding = DataBindingUtil.inflate(LayoutInflater.from(mContext),
                R.layout.order_communication_dialog, null, false);
        dialog.setContentView(dialogBinding.getRoot());
        msgRequest.setName(AppSharedPref.getCustomerName(mContext));
        msgRequest.setOrderId(orderId);
        msgRequest.setThreadId(threadId);
        msgRequest.setMessage("");
        dialogBinding.setRequestModel(msgRequest);
        dialogBinding.setHandler(this);
        setGDPRData(gdpr);
        Window window = dialog.getWindow();
        window.setLayout(LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT);
        dialog.show();
    }

    private void setGDPRData(final GDPR gdpr) {
        if (gdpr != null && gdpr.getShortAgreement() != null) {
            String test = gdpr.getShortAgreement().substring(gdpr.getShortAgreement().indexOf(">") + 1, gdpr.getShortAgreement().lastIndexOf("<"));
            SpannableString ss = new SpannableString(Html.fromHtml(gdpr.getShortAgreement()));
            ClickableSpan clickableSpan = new ClickableSpan() {
                @Override
                public void onClick(View textView) {
                    showDialog(gdpr.getFullAgreement());
                }

                @Override
                public void updateDrawState(TextPaint ds) {
                    super.updateDrawState(ds);
                    ds.setUnderlineText(true);
                }
            };
            Log.d("TAG", "setGDPRData: " + test + "-->");
            ss.setSpan(clickableSpan, ss.toString().indexOf(test), ss.length(), Spanned.SPAN_INCLUSIVE_INCLUSIVE);

            dialogBinding.checkbox.setText(ss);
            dialogBinding.checkbox.setMovementMethod(LinkMovementMethod.getInstance());
            dialogBinding.checkbox.setHighlightColor(Color.TRANSPARENT);
        } else {
            dialogBinding.registerGDPRLayout.setVisibility(View.GONE);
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

    public void sendDialogMSG(View v) {
        if (verifyDialogField()) {
            dialog.dismiss();
            dialogUtil.loading(mContext.getString(R.string.please_wait));
            msgRequest.setUserId(AppSharedPref.getCustomerId(mContext));
            RetrofitCalls.sendOrderDiscussionMsg(mContext, this, msgRequest);
        }
    }

    private boolean verifyDialogField() {
        boolean flag = true;
        if (msgRequest.getName() == null || msgRequest.getName().isEmpty()) {
            flag = false;
            dialogBinding.name.setText(R.string.name_required_field);
            dialogBinding.name.setTextColor(mContext.getResources().getColor(R.color.colorError));
        }
        if (msgRequest.getMessage() == null || msgRequest.getMessage().isEmpty()) {
            flag = false;
            dialogBinding.msg.setText(R.string.msg_required_error);
            dialogBinding.msg.setTextColor(mContext.getResources().getColor(R.color.colorError));
        }
        if (gdpr != null && !msgRequest.isGdprAggrement() && dialogBinding.registerGDPRLayout.getVisibility() == View.VISIBLE) {
            Helper.showErrorToast(mContext, mContext.getString(R.string.specify_aggrement_error));
            flag = false;
        } else {
            msgRequest.setSelectGdprAgreement("Y");
        }
        return flag;
    }

    @Override
    public void onResponse(Call<OrderDiscussionMSGModel> call, Response<OrderDiscussionMSGModel> response) {
        dialogUtil.dismiss();
        dialog.dismiss();
        msgList.clear();
        fragmentBinding.startNewMsgText.setVisibility(View.GONE);
        msgList.addAll(response.body().getPosts());
        fragmentBinding.orderCommunicationRv.getAdapter().notifyDataSetChanged();
    }

    @Override
    public void onFailure(Call<OrderDiscussionMSGModel> call, Throwable t) {
        t.printStackTrace();
    }
}
