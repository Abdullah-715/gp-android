package com.gp.customer.fragments;

import android.app.Activity;
import android.content.Context;

import androidx.databinding.DataBindingUtil;

import android.net.Uri;
import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.appcompat.widget.Toolbar;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import com.gp.customer.R;
import com.gp.customer.adapters.MyOrderInfoAdapter;
import com.gp.customer.connection.RetrofitCalls;
import com.gp.customer.databinding.FragmentMyOrdersBinding;
import com.gp.customer.helper.AppSharedPref;
import com.gp.customer.model.orders.MyOrdersModel;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;


public class MyOrders extends Fragment implements Callback<MyOrdersModel> {
    private static final String ARG_PARAM1 = "param1";
    private static final String ARG_PARAM2 = "param2";
    MyOrderInfoAdapter adapter;
    private String mParam1;
    private String mParam2;
    private FragmentMyOrdersBinding fragmentView;
    private Context mContext;
    private int totalItems = 0, pageNumber = 1;
    private MyOrdersModel myOrdersData;
    private ViewGroup mContainer;
    private Toast mToast;
    private boolean loading = false;

    public MyOrders() {
    }

    public static MyOrders newInstance(String param1, String param2) {
        MyOrders fragment = new MyOrders();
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
            mParam1 = getArguments().getString(ARG_PARAM1);
            mParam2 = getArguments().getString(ARG_PARAM2);
        }
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        fragmentView = DataBindingUtil.inflate(inflater, R.layout.fragment_my_orders, container, false);
        mContext = getActivity();
        AppCompatActivity activity = (AppCompatActivity) getActivity();
        Toolbar toolbar = fragmentView.toolbar;
        activity.setSupportActionBar(toolbar);
        activity.getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        toolbar.setTitle(R.string.myorder_action_title);
        mContainer = container;
        fragmentView.myorderContainer.setVisibility(View.GONE);
        pageNumber = 1;
        totalItems = 0;
        if (!AppSharedPref.isLoggedIn(mContext) && !AppSharedPref.getGuestOrderID(mContext).equalsIgnoreCase(""))
            RetrofitCalls.getGuestOrders(mContext, this, pageNumber);
        else
            RetrofitCalls.getCustomerOrders(mContext, this, pageNumber);

        return fragmentView.getRoot();
    }

    public void onResume() {
        super.onResume();
//        getActivity().setTitle(getString(R.string.myorder_action_title));
    }

    public void onButtonPressed(Uri uri) {
    }

    @Override
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        try {
        } catch (ClassCastException e) {
            throw new ClassCastException(activity.toString()
                    + " must implement OnFragmentInteractionListener");
        }
    }

    @Override
    public void onDetach() {
        super.onDetach();
    }

    public void getOrdersResponseLazyLoad(MyOrdersModel orderData) {
        fragmentView.myOrderRequestBar.setVisibility(View.GONE);
        totalItems = totalItems + orderData.getOrders().size();
        myOrdersData.getOrders().addAll(orderData.getOrders());
        adapter.notifyDataSetChanged();
        loading = false;
    }

    @Override
    public void onResponse(Call<MyOrdersModel> call, Response<MyOrdersModel> response) {
        if (!loading)
            setupOrderData(response.body());
        else
            getOrdersResponseLazyLoad(response.body());
    }

    @Override
    public void onFailure(Call<MyOrdersModel> call, Throwable t) {
        t.printStackTrace();
    }

    public void setupOrderData(MyOrdersModel orderData) {
        this.myOrdersData = orderData;
        fragmentView.myorderprogress.setVisibility(View.GONE);
        fragmentView.myorderContainer.setVisibility(View.VISIBLE);

        if (myOrdersData.getOrders().size() != 0) {
            totalItems = totalItems + myOrdersData.getOrders().size();

            adapter = new MyOrderInfoAdapter(mContext, myOrdersData.getOrders(), mContainer);
            fragmentView.myorderRV.setLayoutManager(new LinearLayoutManager(mContext, LinearLayoutManager.VERTICAL, false));
            fragmentView.myorderRV.setAdapter(adapter);
            fragmentView.executePendingBindings();
            fragmentView.myorderRV.addOnScrollListener(new RecyclerView.OnScrollListener() {
                @Override
                public void onScrolled(RecyclerView recyclerView, int dx, int dy) {
                    super.onScrolled(recyclerView, dx, dy);
                    int lastCompletelyVisibleItemPosition = 0;

                    lastCompletelyVisibleItemPosition = ((LinearLayoutManager) recyclerView.getLayoutManager()).findLastVisibleItemPosition();
                    if (mToast != null)
                        mToast.setText((lastCompletelyVisibleItemPosition + 1) + getResources().getString(R.string.of_toast_for_no_of_item) + myOrdersData.getParams().getTotalItems());
                    else
                        mToast = Toast.makeText(mContext, lastCompletelyVisibleItemPosition + 1 + getResources().getString(R.string.of_toast_for_no_of_item) + myOrdersData.getParams().getTotalItems(), Toast.LENGTH_LONG);

                    if (dy > 5) {
                        mToast.show();
                    }

                    if (lastCompletelyVisibleItemPosition == totalItems - 1 && totalItems < Integer.parseInt(myOrdersData.getParams().getTotalItems())) {
                        if (!loading) {
                            loading = true;
                            pageNumber++;
                            fragmentView.myOrderRequestBar.setVisibility(View.VISIBLE);
                            RetrofitCalls.getCustomerOrders(mContext, MyOrders.this, pageNumber);
                        }
                    }

                }
            });
        } else {
            fragmentView.noOrders.setVisibility(View.VISIBLE);
        }
    }
}