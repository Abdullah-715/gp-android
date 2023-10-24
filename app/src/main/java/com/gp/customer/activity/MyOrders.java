package com.gp.customer.activity;

import android.content.Context;

import androidx.databinding.DataBindingUtil;

import android.os.Bundle;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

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

/**
 * Created by shaileshkumar on 30,June,2020
 */
public class MyOrders extends BaseActivity implements Callback<MyOrdersModel> {
    /*On create method of main activity*/
    Context mContext;
    MyOrderInfoAdapter adapter;
    private int totalItems = 0, pageNumber = 1;
    private MyOrdersModel myOrdersData;
    private ViewGroup mContainer;
    private Toast mToast;
    private boolean loading = false;
    private FragmentMyOrdersBinding fragmentView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        fragmentView = DataBindingUtil.setContentView(this, R.layout.fragment_my_orders);
//        if (Build.VERSION.SDK_INT >= B
        mContext = this;
        fragmentView.myorderContainer.setVisibility(View.GONE);
        pageNumber = 1;
        totalItems = 0;
        setTitle(getString(R.string.myorder_action_title));
        if (!AppSharedPref.isLoggedIn(mContext) && !AppSharedPref.getGuestOrderID(mContext).equalsIgnoreCase(""))
            RetrofitCalls.getGuestOrders(mContext, this, pageNumber);
        else
            RetrofitCalls.getCustomerOrders(mContext, this, pageNumber);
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

            adapter = new MyOrderInfoAdapter(this, myOrdersData.getOrders(), mContainer);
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
