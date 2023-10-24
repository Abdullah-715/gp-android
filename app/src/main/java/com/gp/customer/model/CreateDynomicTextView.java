package com.gp.customer.model;

import android.content.Context;
import android.widget.TextView;


public class CreateDynomicTextView {
    private Context mContext;
    private TextView textView;

    public CreateDynomicTextView() {
    }

    public CreateDynomicTextView(Context context) {
        mContext = context;
    }

    public void setTextView() {
        textView = new TextView(mContext);
    }

    public TextView getTextView() {

        textView = new TextView(mContext);
        textView.setText("hii added");
        return textView;
    }

}
