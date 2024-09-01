package com.gp.customer.fragments;

import android.app.Activity;

import androidx.databinding.DataBindingUtil;

import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.Bundle;

import com.google.android.material.snackbar.Snackbar;

import androidx.fragment.app.Fragment;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.appcompat.widget.Toolbar;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import com.gp.customer.R;
import com.gp.customer.activity.MainActivity;
import com.gp.customer.adapters.ViewOrderDetailProductRV;
import com.gp.customer.connection.RetrofitCalls;
import com.gp.customer.databinding.FragmentViewOrderDetailsBinding;
import com.gp.customer.databinding.TableRowBinding;
import com.gp.customer.handler.order.OrderDetailHandler;
import com.gp.customer.model.orders.GiftCertificate;
import com.gp.customer.model.orders.OrderDetailsModel;
import com.gp.customer.model.orders.Taxes;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;


public class ViewOrderDetails extends Fragment implements Callback<OrderDetailsModel> {
    private static final String ARG_PARAM1 = "orderId";
    private static final String ARG_PARAM2 = "param2";
    FragmentViewOrderDetailsBinding fragmentView;
    private String orderId;
    private String mParam2;

    private Activity myFragmentContext;
    private OrderDetailsModel orderDetailModel;

    public ViewOrderDetails() {
    }

    public static ViewOrderDetails newInstance(String param1, String param2) {
        ViewOrderDetails fragment = new ViewOrderDetails();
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
            orderId = getArguments().getString(ARG_PARAM1);
            mParam2 = getArguments().getString(ARG_PARAM2);
        }
        setHasOptionsMenu(true);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        if (getArguments() != null) {
            orderId = getArguments().getString("orderId");
        }
        fragmentView = DataBindingUtil.inflate(inflater, R.layout.fragment_view_order_details, container, false);
        myFragmentContext = getActivity();
        AppCompatActivity activity = (AppCompatActivity) getActivity();
        Toolbar toolbar = fragmentView.toolbar;
        activity.setSupportActionBar(toolbar);
        activity.getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        toolbar.setTitle(R.string.order_detail_title);
        RetrofitCalls.getOrderDetails(myFragmentContext, this, orderId);
        return fragmentView.getRoot();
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
        if (getActivity() instanceof MainActivity) {
            MainActivity obj = (MainActivity) getActivity();
            ((MainActivity) getActivity()).setSupportActionBar(obj.toolbar);
        }
        super.onDetach();
    }

    @Override
    public void onCreateOptionsMenu(Menu menu, MenuInflater inflater) {
        menu.clear();
        super.onCreateOptionsMenu(menu, inflater);
    }

    @Override
    public void onResponse(Call<OrderDetailsModel> call, Response<OrderDetailsModel> response) {
        orderDetailModel = response.body();

        if (orderDetailModel.isError()) {
            Snackbar.make(fragmentView.getRoot(), orderDetailModel.getMsg() + "", Snackbar.LENGTH_LONG)
                    .setAction("Action", null).show();
        } else {
            fragmentView.setModelData(orderDetailModel);
            fragmentView.setHandler(new OrderDetailHandler(myFragmentContext, orderId));
            fragmentView.productRv.setNestedScrollingEnabled(false);
            fragmentView.productRv.setLayoutManager(new LinearLayoutManager(myFragmentContext, LinearLayoutManager.VERTICAL, false));
            if (orderDetailModel.getProducts() != null)
                fragmentView.productRv.setAdapter(new ViewOrderDetailProductRV(myFragmentContext, orderDetailModel.getProducts()));
            if (orderDetailModel.getShippingAddress() != null) {
                if (!TextUtils.isEmpty(orderDetailModel.getShippingAddress().getAddress_2()))
                    fragmentView.tvBuilding.setText(String.format(getString(R.string.building_s), orderDetailModel.getShippingAddress().getAddress_2()));
                else
                    fragmentView.tvBuilding.setVisibility(View.GONE);


                if (!TextUtils.isEmpty(orderDetailModel.getShippingAddress().getCity())) {
                    fragmentView.tvZone.setText(String.format(getString(R.string.zone_s), orderDetailModel.getShippingAddress().getCity()));
                } else {
                    fragmentView.tvZone.setVisibility(View.GONE);
                }

                if (!TextUtils.isEmpty(orderDetailModel.getShippingAddress().getAddress()))
                    fragmentView.tvState.setText(String.format(getString(R.string.street_s), orderDetailModel.getShippingAddress().getAddress()));
                else
                    fragmentView.tvState.setVisibility(View.GONE);
            }
            Taxes taxData;
            for (int i = 0; i < orderDetailModel.getSummary().getTaxes().size(); i++) {
                taxData = orderDetailModel.getSummary().getTaxes().get(i);
                TableRowBinding taxBinding = DataBindingUtil.inflate(myFragmentContext.getLayoutInflater(), R.layout.table_row, fragmentView.taxesLayout, false);
                taxBinding.setHeading(taxData.getIndex());
                taxBinding.setValue(taxData.getFormatvalue());
                fragmentView.taxesLayout.addView(taxBinding.getRoot());
            }
            GiftCertificate giftCertificate;
            if (orderDetailModel.getGiftCertficates() != null)
                for (int i = 0; i < orderDetailModel.getGiftCertficates().size(); i++) {
                    giftCertificate = orderDetailModel.getGiftCertficates().get(i);
                    TableRowBinding giftCodeBinding = DataBindingUtil.inflate(myFragmentContext.getLayoutInflater(), R.layout.table_row, fragmentView.couponLayout, false);
                    giftCodeBinding.setHeading(giftCertificate.getCode());
                    giftCodeBinding.setValue(giftCertificate.getPrice());
                    fragmentView.couponLayout.addView(giftCodeBinding.getRoot());
                }
            if (orderDetailModel.getPromotions() != null)
                for (int i = 0; i < orderDetailModel.getPromotions().size(); i++) {
                    TextView promoTextView = new TextView(myFragmentContext);
                    promoTextView.setPadding(6, 5, 6, 5);
                    promoTextView.setTextSize(12);
                    promoTextView.setText(orderDetailModel.getPromotions().get(i));
                    fragmentView.promoLayout.addView(promoTextView);
                }

            if (orderDetailModel.getAppliedCoupons() != null)
                for (int i = 0; i < orderDetailModel.getAppliedCoupons().size(); i++) {
                    TextView promoTextView = new TextView(myFragmentContext);
                    promoTextView.setPadding(6, 5, 6, 5);
                    promoTextView.setTextSize(12);
                    promoTextView.setText(orderDetailModel.getAppliedCoupons().get(i));
                    fragmentView.appliedCouponsLayout.addView(promoTextView);
                }
            fragmentView.myproreviewprogress.setVisibility(View.GONE);
            int color = Color.parseColor(orderDetailModel.getStatusColor());
            fragmentView.stateTextView.setBackground(new ColorDrawable(color));
        }
    }

    @Override
    public void onFailure(Call<OrderDetailsModel> call, Throwable t) {
        t.printStackTrace();
    }
}
