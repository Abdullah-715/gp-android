package com.gp.customer.activity;

import android.app.Activity;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.os.Build;
import android.os.Bundle;
import android.text.Html;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.LinearLayout;
import android.widget.RelativeLayout.LayoutParams;
import android.widget.TextView;

import com.gp.customer.R;
import com.gp.customer.model.category.Sorting;

import java.util.ArrayList;

public class Sorter extends BaseActivity {
    static int directionId = -1;
    String[] sortCode;
    int screen_width;
    private ArrayList<Sorting> sortArray;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sorter);
        if (Build.VERSION.SDK_INT == 26) {
            setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_UNSPECIFIED);
        } else {
            setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_PORTRAIT);
        }
        this.setTitle(R.string.sort_by);
        this.setTitleColor(getResources().getColor(R.color.image_border_center));
//        Display display = getWindowManager().getDefaultDisplay();
//        Point size = new Point();
//        display.getSize(size);
//        screen_width = size.x;
//
////        int divierId = getResources()
////                .getIdentifier("android:id/titleDivider", null, null);
////        View divider = this.findViewById(divierId);
////        divider.setBackgroundColor(getResources().getColor(R.color.gray));
//
//
//        getWindow().setLayout((int) (screen_width * .7), ViewGroup.LayoutParams.WRAP_CONTENT);

        LinearLayout layout = findViewById(R.id.layout);
        try {
            sortArray = (ArrayList<Sorting>) getIntent().getSerializableExtra("sortingLabels");
            TextView[] sortText = new TextView[sortArray.size()];
            if (directionId == -1) {
                directionId = 0;
            }

            for (int i = 0; i < sortArray.size(); i++) {
                final Sorting sortLabel = sortArray.get(i);
                LinearLayout itemLayout = new LinearLayout(this);
                itemLayout.setOrientation(LinearLayout.HORIZONTAL);
                sortText[i] = new TextView(this);
                itemLayout.addView(sortText[i]);
                itemLayout.setTag(i);
                sortText[i].setSingleLine(false);
                sortText[i].setText(Html.fromHtml(" " + sortLabel.getName()));
                View v1 = new View(this);
                v1.setLayoutParams(new LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.MATCH_PARENT, 0.25f));
                sortText[i].setPadding(15, 20, 15, 20);
                sortCode = new String[2];
                View v = new View(this);
                v.setLayoutParams(new LinearLayout.LayoutParams(LayoutParams.MATCH_PARENT, 2));
                v.setBackgroundColor(getResources().getColor(R.color.line_color));
                layout.addView(itemLayout);
                layout.addView(v);
                itemLayout.setOnClickListener(new OnClickListener() {

                    @Override
                    public void onClick(View v) {

                        int index = (Integer) v.getTag();
                        sortCode[0] = sortArray.get(index).getSortBy();
                        sortCode[1] = sortArray.get(index).getSortOrder();

                        createSortArray();

                    }
                });
            }
        } catch (Exception e) {
            e.printStackTrace();
            BaseActivity.trackerObject.trackException(e, Sorter.this);
        }
    }

    void createSortArray() {
        Intent returnIntent = new Intent();
        returnIntent.putExtra("sortData", sortCode);
        setResult(Activity.RESULT_OK, returnIntent);
        finish();

    }
}