package com.gp.customer.handler.dashboard;

import android.content.Context;
import android.view.View;

import com.gp.customer.model.dashboard.EditAddressModel;

/**
 * Created by ashwini.gupta on 28/6/17.
 */

public class DashbordHandler {
    Context mContext;

    public DashbordHandler(Context context) {
        mContext = context;
    }

    public void onClickBillingAddressEdit(View v, EditAddressModel editAddressModel) {
//        FragmentTransaction fragmentTransaction;
//        fragmentTransaction = ((AppCompatActivity) mContext).getSupportFragmentManager().beginTransaction();
//        Log.d("TAG", "onClickViewOrderDetail: " + fragmentTransaction.toString());
//        fragmentTransaction.setCustomAnimations(android.R.anim.slide_in_left, android.R.anim.slide_out_right,android.R.anim.slide_in_left, android.R.anim.slide_out_right);
//        MyProfile myProfile = MyProfile.newInstance("editBillingAddress", editAddressModel);
//        fragmentTransaction.replace(android.R.id.content, myProfile, MyProfile.class.getSimpleName());
//        fragmentTransaction.addToBackStack(MyProfile.class.getSimpleName() + "BackStack");
//        fragmentTransaction.commit();
    }

    public void onClickShippingAddressEdit(View v, EditAddressModel editAddressModel) {
//        FragmentTransaction fragmentTransaction;
//        fragmentTransaction = ((AppCompatActivity) mContext).getSupportFragmentManager().beginTransaction();
//        Log.d("TAG", "onClickViewOrderDetail: " + fragmentTransaction.toString());
//        fragmentTransaction.setCustomAnimations(android.R.anim.slide_in_left, android.R.anim.slide_out_right,android.R.anim.slide_in_left, android.R.anim.slide_out_right);
//        MyProfile myProfile = MyProfile.newInstance("editShippingAddress", editAddressModel);
//        fragmentTransaction.replace(android.R.id.content, myProfile, MyProfile.class.getSimpleName());
//        fragmentTransaction.addToBackStack(MyProfile.class.getSimpleName() + "BackStack");
//        fragmentTransaction.commit();
    }
}
