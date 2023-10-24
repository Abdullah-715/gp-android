package com.gp.customer.fragments;

import android.app.Activity;
import android.content.Intent;

import androidx.databinding.DataBindingUtil;

import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.appcompat.widget.Toolbar;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.gp.customer.R;
import com.gp.customer.activity.MainActivity;
import com.gp.customer.adapters.WishlistRVAdapter;
import com.gp.customer.connection.RetrofitCalls;
import com.gp.customer.databinding.FragmentWishlistBinding;
import com.gp.customer.model.wishlist.WishlistModel;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MyWishlistFragment extends Fragment implements Callback<WishlistModel> {
    private static final String ARG_PARAM1 = "param1";
    private static final String ARG_PARAM2 = "param2";

    //    private OnFragmentInteractionListener mListener;
    private Activity mContext;
    private FragmentWishlistBinding mainBinding;
    private WishlistModel mainWishlistModel;


    public MyWishlistFragment() {
    }

    public static MyWishlistFragment newInstance(String param1, String param2) {
        MyWishlistFragment fragment = new MyWishlistFragment();
        Bundle args = new Bundle();
        args.putString(ARG_PARAM1, param1);
        args.putString(ARG_PARAM2, param2);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
        }
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        mainBinding = DataBindingUtil.inflate(inflater, R.layout.fragment_wishlist, container, false);
        mContext = getActivity();
        AppCompatActivity activity = (AppCompatActivity) getActivity();
        Toolbar toolbar = mainBinding.toolbar;
        activity.setSupportActionBar(toolbar);
        activity.getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        toolbar.setTitle(R.string.title_activity_my_wishlist);
//        if (getActivity() instanceof MainActivity){
//            RelativeLayout.LayoutParams params = (RelativeLayout.LayoutParams) mainBinding.emptyImage.getLayoutParams();
//            params.width = (int) (Helper.getScreenWidth(mContext) / 2.5);
//            params.height = (int) ( Helper.getScreenWidth(mContext) / 2.5);
//            params.setMargins(0, 50, 0, 0);
//            params.addRule(RelativeLayout.ALIGN_PARENT_TOP);
//            mainBinding.emptyImage.setLayoutParams(params);
//        }
        RetrofitCalls.getWishListProducts(mContext, this);

        mainBinding.startShopping.setOnClickListener(v -> {
            Intent intent = new Intent(mContext, MainActivity.class);
            //        intent.putExtra("homePageResponse", response);
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TASK | Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(intent);
            getActivity().finish();

        });
        return mainBinding.getRoot();
    }

    public void onResume() {
        super.onResume();
//            getActivity().setTitle(getString(R.string.title_activity_my_wishlist));
    }
//    public void onButtonPressed(Uri uri) {
//        if (mListener != null) {
//            mListener.onFragmentInteraction(uri);
//        }
//    }

//    @Override
//    public void onAttach(Activity activity) {
//        super.onAttach(activity);
//        try {
//            mListener = (OnFragmentInteractionListener) activity;
//        } catch (ClassCastException e) {
//            throw new ClassCastException(activity.toString()
//                    + " must implement OnFragmentInteractionListener");
//        }
//    }

    @Override
    public void onDetach() {
        super.onDetach();
//        mListener = null;
    }

    @Override
    public void onResponse(Call<WishlistModel> call, Response<WishlistModel> response) {
        mainWishlistModel = response.body();
        mainBinding.setWishlistModel(mainWishlistModel);
        if (mainWishlistModel.getWishlistData() != null) {
            mainWishlistModel.setWishListSize(mainWishlistModel.getWishlistData().size());
            mainBinding.wishListRV.setLayoutManager(new LinearLayoutManager(mContext, LinearLayoutManager.VERTICAL, false));
            mainBinding.wishListRV.setAdapter(new WishlistRVAdapter(mContext, mainWishlistModel));
        } else {
            mainWishlistModel.setWishListSize(0);
        }
    }

    @Override
    public void onFailure(Call<WishlistModel> call, Throwable t) {
        mainBinding.setWishlistModel(new WishlistModel());
        t.printStackTrace();
    }

//    public interface OnFragmentInteractionListener {
//        void onFragmentInteraction(Uri uri);
//    }
}
