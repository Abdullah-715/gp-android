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
import com.gp.customer.databinding.ItemViewPagerBannerBinding;
import com.gp.customer.handler.ViewSimpleProductBannerHandler;
import com.gp.customer.model.Image;
import com.gp.customer.model.ViewProductSimpleModel;

import java.util.List;

public class ViewProductPagerAdapter extends PagerAdapter {
    private LayoutInflater inflater;
    private List<Image> images;
    private Context mContext;
    private ViewProductSimpleModel product;

    public ViewProductPagerAdapter(Context context, List<Image> images, ViewProductSimpleModel product) {
        this.images = images;
        inflater = LayoutInflater.from(context);
        mContext = context;
        this.product = product;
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

        ItemViewPagerBannerBinding itemViewPagerBannerBinding = DataBindingUtil.bind(inflater.inflate(R.layout.item_view_pager_banner, view, false));
        itemViewPagerBannerBinding.setData(images.get(position));

        itemViewPagerBannerBinding.setProducts(product);
        itemViewPagerBannerBinding.setPosition(position);
        itemViewPagerBannerBinding.setHandler(new ViewSimpleProductBannerHandler());
        itemViewPagerBannerBinding.setBannerImages(images);
        itemViewPagerBannerBinding.executePendingBindings();
        view.addView(itemViewPagerBannerBinding.getRoot());
        return itemViewPagerBannerBinding.getRoot();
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
