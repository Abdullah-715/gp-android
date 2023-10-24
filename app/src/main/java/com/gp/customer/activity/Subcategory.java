package com.gp.customer.activity;

import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.os.Bundle;

import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.google.android.material.tabs.TabLayout;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.widget.Toolbar;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import com.bumptech.glide.Glide;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.gp.customer.R;
import com.gp.customer.fragments.MyOrders;
import com.gp.customer.fragments.SubcateryFragment;
import com.gp.customer.helper.AppSharedPref;
import com.gp.customer.model.main.Category;
import com.gp.customer.utility.Utils;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class Subcategory extends BaseActivity {

    private static final String TAG = "Subcategory";
    public ActionBar actionBar;
    int menuId;
    private List<Category> categoryDataList;
    private boolean isInternetAvailable;
    private Adapter adapter;
    private int selectedTab;
    private ViewPager viewPager;
    private Toolbar toolbar;
    private CollapsingToolbarLayout collapsingToolbarLayout;
    private ViewPager bannerPager;

    ViewPager.OnPageChangeListener subcategoryViewPagerOnPageChangeListener = new ViewPager.OnPageChangeListener() {
        @Override
        public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
        }

        @Override
        public void onPageSelected(int position) {
            bannerPager.setCurrentItem(position);
        }

        @Override
        public void onPageScrollStateChanged(int state) {

        }
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_subcategory);
        categoryDataList = new ArrayList<Category>(0);

        try {
            Bundle extras = getIntent().getExtras();
            if (extras != null) {
                menuId = extras.getInt("menuId");
                if (extras.containsKey("categoryList")) {
                    Type listType = new TypeToken<List<Category>>() {
                    }.getType();
                    categoryDataList = new Gson().fromJson(extras.getString("categoryList"), listType);
                } else {
//                        categoryDataList = MainActivity.categoriesList;
                }
                for (int i = 0; i < categoryDataList.size(); i++) {
                    Log.d(TAG, "onCreate: " + categoryDataList.get(i).getCategory());
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            trackException(e, this);
        }

//        collapsingToolbarLayout = (CollapsingToolbarLayout) findViewById(R.id.collapsing_toolbar);
//        collapsingToolbarLayout.setCollapsedTitleTextColor(ContextCompat.getColor(Subcategory.this, R.color.toolbar_title_color));
//        this.setTitle("");
        bannerPager = findViewById(R.id.banner_pager);
        bannerPager.setAdapter(new bannerImagePagerAdapter(this));
        bannerPager.setOffscreenPageLimit(1);
        bannerPager.addOnPageChangeListener(new ViewPager.OnPageChangeListener() {
            @Override
            public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {

            }

            @Override
            public void onPageSelected(int position) {
                viewPager.setCurrentItem(position);
            }

            @Override
            public void onPageScrollStateChanged(int state) {

            }
        });
        adapter = new Adapter(getSupportFragmentManager());
//        toolbar.setBackgroundColor(ContextCompat.getColor(this, android.R.color.transparent));
        initViewPager();
        TabLayout tabLayout = findViewById(R.id.tabs);
        tabLayout.setupWithViewPager(viewPager);
        toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        actionBar = getSupportActionBar();
        assert actionBar != null;
        setToolBarTitle(actionBar, categoryDataList.get(menuId).getCategory());
        actionBar.setDisplayHomeAsUpEnabled(true);
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        super.onCreateOptionsMenu(menu);
        menu.findItem(R.id.action_cart).setVisible(true);
        menu.findItem(R.id.action_bell).setVisible(false);
        menu.findItem(R.id.search).setVisible(false);
        menu.findItem(R.id.action_settings).setVisible(false);
        itemCart = menu.findItem(R.id.action_cart);
        LayerDrawable icon2 = (LayerDrawable) itemCart.getIcon();
        // Update LayerDrawable's BadgeDrawable
        Utils.setBadgeCount(this, icon2, AppSharedPref.getCartCount(this));

        itemCart.setOnMenuItemClickListener(new MenuItem.OnMenuItemClickListener() {

            @Override
            public boolean onMenuItemClick(MenuItem item) {

                Intent menuIntent = new Intent(Subcategory.this, Cart.class);
                menuIntent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
                Fragment f = getSupportFragmentManager().findFragmentByTag("myOreder");
                Fragment f1 = getSupportFragmentManager().findFragmentByTag("myWishlist");

                if ((f != null && f instanceof MyOrders)) {
                    startActivityForResult(menuIntent, 1);
                } else
                    startActivity(menuIntent);
                return true;
            }
        });
        return true;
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

    private void initViewPager() {
        viewPager = findViewById(R.id.viewpager);
        if (viewPager != null) {
         /*   for (int i = 0; i < categoryDataList.size(); i++) {
                if (categoryDataList.get(i).getStatus().equals("A")) {
                    setupViewPager(i);
                }
            }*/
            setupViewPager(menuId);
        }
      /*  for (int i = 0; i < categoryDataList.size(); i++) {
            if (categoryDataList.get(i).getStatus().equals("A")) {
                if (menuId == i) {
                    break;
                } else {
                    selectedTab++;
                }
            }
        }*/
        viewPager.setAdapter(adapter);
        viewPager.addOnPageChangeListener(subcategoryViewPagerOnPageChangeListener);// close
        viewPager.setCurrentItem(selectedTab);
        viewPager.setOffscreenPageLimit(1);
    }

    private void setupViewPager(int index) {
//        adapter.addFragment(SubcateryFragment.newInstance(index, new Gson().toJson(categoryDataList)), categoryDataList.get(index).getCategory());
        adapter.addFragment(SubcateryFragment.newInstance(categoryDataList.get(index)), categoryDataList.get(index).getCategory());
    }

    public class bannerImagePagerAdapter extends PagerAdapter {

        private Context mContext;

        public bannerImagePagerAdapter(Context context) {
            mContext = context;
        }

        @Override
        public Object instantiateItem(ViewGroup collection, int position) {
            LayoutInflater inflater = LayoutInflater.from(mContext);
            ImageView bannerImage;
            bannerImage = (ImageView) inflater.inflate(R.layout.item_subcategory_banner_pager_image, collection, false);
            try {
                if (categoryDataList.get(position).getImages() != null && !categoryDataList.get(position).getImages().isEmpty()) {
                    if (categoryDataList.get(0).getIdPath() == null) {
//                        Picasso.with(Subcategory.this).load(categoryDataList.get(position + 1).getImages()).memoryPolicy(MemoryPolicy.NO_CACHE, MemoryPolicy.NO_STORE).networkPolicy(NetworkPolicy.NO_CACHE, NetworkPolicy.NO_STORE)
//                                .into(bannerImage);
                        Glide.with(mContext)
                                .load(categoryDataList.get(position + 1).getImages()).placeholder(R.drawable.placeholder)
                                .diskCacheStrategy(DiskCacheStrategy.NONE)
                                .skipMemoryCache(true)
                                .dontAnimate()
                                .into(bannerImage);
                    } else {
//                        Picasso.with(Subcategory.this).load(categoryDataList.get(position).getImages()).memoryPolicy(MemoryPolicy.NO_CACHE, MemoryPolicy.NO_STORE).networkPolicy(NetworkPolicy.NO_CACHE, NetworkPolicy.NO_STORE)
//                                .into(bannerImage);
                        Glide.with(mContext)
                                .load(categoryDataList.get(position).getImages()).placeholder(R.drawable.placeholder)
                                .diskCacheStrategy(DiskCacheStrategy.NONE)
                                .skipMemoryCache(true)
                                .dontAnimate()
                                .into(bannerImage);
                    }
                } else {

//                    Glide.with(mContext)
//                            .load(R.drawable.placeholder)
//                            .diskCacheStrategy(DiskCacheStrategy.NONE)
//                            .skipMemoryCache(true)
//                            .dontAnimate()
//                            .into(bannerImage);
                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                        bannerImage.setBackgroundColor(getColor(R.color.primary_color));
                    }
                }
                bannerImage.setScaleType(ImageView.ScaleType.CENTER_CROP);
            } catch (Exception e) {
                e.printStackTrace();
            }
            collection.addView(bannerImage);
            return bannerImage;
        }

        @Override
        public void destroyItem(ViewGroup collection, int position, Object view) {
            collection.removeView((View) view);
        }

        @Override
        public int getCount() {
            if (categoryDataList != null)
                return categoryDataList.size();
            return 0;
        }

        @Override
        public boolean isViewFromObject(View view, Object object) {
            return view == object;
        }
    }

    class Adapter extends FragmentPagerAdapter {
        private final List<Fragment> mFragments = new ArrayList<>();
        private final List<String> mFragmentTitles = new ArrayList<>();

        public Adapter(FragmentManager fm) {
            super(fm);
        }

        public void addFragment(Fragment fragment, String title) {
            mFragments.add(fragment);
            mFragmentTitles.add(title);
        }

        @Override
        public Fragment getItem(int position) {
            return mFragments.get(position);
        }

        @Override
        public int getCount() {
            return mFragments.size();
        }

        @Override
        public CharSequence getPageTitle(int position) {
            return mFragmentTitles.get(position);
        }
    }
}