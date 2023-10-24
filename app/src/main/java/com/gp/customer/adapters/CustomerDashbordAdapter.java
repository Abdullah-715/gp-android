package com.gp.customer.adapters;

import android.content.Context;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;

import com.gp.customer.R;
import com.gp.customer.fragments.MyAddressFrag;
import com.gp.customer.fragments.MyOrders;
import com.gp.customer.fragments.MyWishlistFragment;


public class CustomerDashbordAdapter extends FragmentPagerAdapter {
    String[] titles = new String[3];

    public CustomerDashbordAdapter(FragmentManager fm, Context context) {
        super(fm);
        titles[0] = context.getString(R.string.myaddress);
        titles[1] = context.getString(R.string.myorder_action_title);
        titles[2] = context.getString(R.string.mywishlist_action_title);
    }

    @Override
    public Fragment getItem(int position) {
        Fragment fragment;
        switch (position) {
            case 0:
                fragment = new MyAddressFrag();
                break;
            case 1:
                fragment = new MyOrders();
                break;
            default:
                fragment = new MyWishlistFragment();
                break;

        }

        return fragment;
    }

    @Override
    public int getCount() {
        return titles.length;
    }

    @Override
    public CharSequence getPageTitle(int position) {
        return titles[position];
    }
}
