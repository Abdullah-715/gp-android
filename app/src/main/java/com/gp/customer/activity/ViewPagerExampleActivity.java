package com.gp.customer.activity;

import android.app.ActionBar.LayoutParams;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;

import androidx.viewpager.widget.PagerAdapter;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.widget.Toolbar;

import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;

import com.gp.customer.ExtendedViewPager;
import com.gp.customer.R;
import com.gp.customer.view.TouchImageView;
import com.squareup.picasso.Picasso;

import java.util.ArrayList;

public class ViewPagerExampleActivity extends BaseActivity {

    private static ArrayList<String> imageUrls;
    private static ArrayList<String> smallImageUrls;
    private String imageUrl;
    private String productName;
    private String productImageArrString;
    private int imageSelection;
    private ExtendedViewPager mViewPager;
    private Toolbar toolbar;
    private ActionBar actionBar;

    /**
     * Step 1: Download and set up v4 support library: http://developer.android.com/tools/support-library/setup.html
     * Step 2: Create ExtendedViewPager wrapper which calls TouchImageView.canScrollHorizontallyFroyo
     * Step 3: ExtendedViewPager is a custom view and must be referred to by its full package name in XML
     * Step 4: Write TouchImageAdapter, located below
     * Step 5. The ViewPager in the XML should be ExtendedViewPager
     */

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        try {
            setContentView(R.layout.activity_view_pager_example);
            toolbar = findViewById(R.id.toolbar);
            setSupportActionBar(toolbar);
            actionBar = getSupportActionBar();
            actionBar.setDisplayHomeAsUpEnabled(true);
        } catch (Exception e) {
            e.printStackTrace();
            trackException(e, this);
        }
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            imageUrl = extras.getString("imageUrl");
            productName = extras.getString("productName");
//            productImageArrString = extras.getString("productImageArr");
            imageUrls = extras.getStringArrayList("productImageArr");
            smallImageUrls = extras.getStringArrayList("smallProductImageList");
            imageSelection = extras.getInt("imageSelection");
        }

        setTitle(productName);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        LinearLayout smallImageBtnlayout = findViewById(R.id.smallImageBtnlayout);

        for (int noOfImages = 0; noOfImages < imageUrls.size(); noOfImages++) {
            View child = getLayoutInflater().inflate(R.layout.layout_view_product_small_image_view, null);
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.JELLY_BEAN_MR1) {
                child.setId(View.generateViewId());
            }
            child.setTag(noOfImages);
            smallImageBtnlayout.addView(child);
            String smallImageURL = "";
            ImageView smallimageButton = child.findViewById(R.id.smallimageButton);


            smallImageURL = smallImageUrls.get(noOfImages);

            smallimageButton.setTag(noOfImages);
            Picasso.with(ViewPagerExampleActivity.this).load(smallImageURL).into(smallimageButton);
            child.setTag(noOfImages);

            if (noOfImages < imageUrls.size() - 1) {
                View view = new View(ViewPagerExampleActivity.this);
                view.setLayoutParams(new LayoutParams(1, LayoutParams.MATCH_PARENT));
                view.setBackgroundColor(Color.TRANSPARENT);
                smallImageBtnlayout.addView(view);
            }
        }

        mViewPager = findViewById(R.id.view_pager);
        mViewPager.setAdapter(new TouchImageAdapter());
        mViewPager.setCurrentItem(imageSelection);
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {

        int id = item.getItemId();
        if (id == android.R.id.home) {
            onBackPressed();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    public void changeProductsLargeImage(View v) {
        int imageSelection = (Integer) v.getTag();
        mViewPager.setCurrentItem(imageSelection);
    }

    public class TouchImageAdapter extends PagerAdapter {
        @Override
        public int getCount() {
            return imageUrls.size();
        }

        @Override
        public View instantiateItem(ViewGroup container, int position) {
            TouchImageView img = new TouchImageView(container.getContext(), findViewById(R.id.smallImageBtnHSV));
            Picasso.with(ViewPagerExampleActivity.this).load(imageUrls.get(position)).placeholder(R.drawable.placeholder).into(img);
//            img.setImageResource(imageUrls[position]);
            container.addView(img, LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.MATCH_PARENT);
            return img;
        }

        @Override
        public void destroyItem(ViewGroup container, int position, Object object) {
            container.removeView((View) object);
        }

        @Override
        public boolean isViewFromObject(View view, Object object) {
            return view == object;
        }
    }

}



