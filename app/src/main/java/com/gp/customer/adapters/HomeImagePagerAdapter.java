package com.gp.customer.adapters;

import android.content.Context;

import androidx.databinding.DataBindingUtil;

import android.os.Parcelable;

import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.gp.customer.R;
import com.gp.customer.databinding.HomeViewPagerBannerBinding;
import com.gp.customer.handler.ViewSimpleProductBannerHandler;
import com.gp.customer.model.main.Banner;

import java.util.List;


public class HomeImagePagerAdapter extends PagerAdapter {

    Context mContext;
    private List<Banner> images;

    public HomeImagePagerAdapter(Context context, List<Banner> images) {
        this.images = images;
        mContext = context;
    }

    @Override
    public void destroyItem(View container, int position, Object object) {
        ((ViewPager) container).removeView((View) object);
    }

    @Override
    public void finishUpdate(View container) {
    }

    @Override
    public int getCount() {
        return images.size();
    }

    @Override
    public Object instantiateItem(ViewGroup view, final int position) {
//            final View imageLayout = inflater.inflate(R.layout.item_view_pager_banner, null);
        LayoutInflater inflater = LayoutInflater.from(mContext);
        HomeViewPagerBannerBinding bannerBinding = DataBindingUtil.bind(inflater.inflate(R.layout.home_view_pager_banner, view, false));//HomeViewPagerBannerBinding.bind(view);
        bannerBinding.setData(images.get(position));
        bannerBinding.executePendingBindings();
//        bannerBinding.image.setLayoutParams(new FrameLayout.LayoutParams((int) (Helper.getScreenWidth(mContext)/1.2), Helper.getScreenWidth(mContext)/2));
        bannerBinding.setHandler(new ViewSimpleProductBannerHandler());
        (view).addView(bannerBinding.getRoot());
        return bannerBinding.getRoot();
    }

    @Override
    public boolean isViewFromObject(View view, Object object) {
        return view.equals(object);
    }

    @Override
    public void restoreState(Parcelable state, ClassLoader loader) {
    }

    @Override
    public Parcelable saveState() {
        return null;
    }

    @Override
    public void startUpdate(View container) {
    }

}
