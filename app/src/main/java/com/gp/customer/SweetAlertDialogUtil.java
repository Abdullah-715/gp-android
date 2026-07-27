package com.gp.customer;

import android.content.Context;
import android.graphics.Color;

import cn.pedant.SweetAlert.SweetAlertDialog;

public class SweetAlertDialogUtil {
    private final Context mContext;
    private SweetAlertDialog dialog;

    public SweetAlertDialogUtil(Context context) {
        mContext = context;
    }

    public void loading(String title) {
        if (title == null)
            title = mContext.getResources().getString(R.string.loading);
        dialog = new SweetAlertDialog(mContext, SweetAlertDialog.PROGRESS_TYPE);
        dialog.getProgressHelper().setBarColor(Color.parseColor("#A5DC86"));
        dialog.setTitleText(title);
        dialog.show();
        dialog.setCanceledOnTouchOutside(false);
    }

    public void loading(String title, String content) {
        if (title == null)
            title = mContext.getResources().getString(R.string.loading);
        dialog = new SweetAlertDialog(mContext, SweetAlertDialog.PROGRESS_TYPE);
        dialog.getProgressHelper().setBarColor(Color.parseColor("#A5DC86"));
        dialog.setTitleText(title);
        dialog.setContentText(content);
        dialog.show();
        dialog.setCanceledOnTouchOutside(false);
    }

    public void dismiss() {
        if (dialog != null) {
            dialog.dismiss();
            dialog = null;
        }
    }

    public void errorType(String title, String contant) {
        if (title == null)
            title = mContext.getString(R.string.opps);

        dialog = new SweetAlertDialog(mContext, SweetAlertDialog.ERROR_TYPE);
        dialog.setTitleText(title)
                .setContentText(contant)
                .show();
    }

    public void warningType(String title, String contant) {
        if (title == null)
            title = mContext.getString(R.string.opps);
        dialog = new SweetAlertDialog(mContext, SweetAlertDialog.WARNING_TYPE);
        dialog.setTitleText(title)
                .setContentText(contant)
                .show();
    }

    public void successType(String title, String contant) {
        if (title == null)
            title = mContext.getString(R.string.success);

        dialog = new SweetAlertDialog(mContext, SweetAlertDialog.SUCCESS_TYPE);
        dialog.setTitleText(title)
                .setContentText(contant)
                .show();
        dialog.findViewById(R.id.confirm_button).setBackgroundResource(R.drawable.mybutton);
    }
}
