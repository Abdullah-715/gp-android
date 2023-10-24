package com.gp.customer.fragments;

import android.content.Context;

import androidx.databinding.DataBindingUtil;

import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.appcompat.widget.Toolbar;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.View;
import android.view.ViewGroup;

import com.gp.customer.R;
import com.gp.customer.adapters.OrderCommunicationAdapter;
import com.gp.customer.connection.RetrofitCalls;
import com.gp.customer.databinding.FragmentOrderCommunicationBinding;
import com.gp.customer.handler.order.OrderCommunicationHandler;
import com.gp.customer.model.dashboard.GDPR;
import com.gp.customer.model.orders.OrderCommunicationModel;
import com.gp.customer.model.orders.Post;

import java.util.ArrayList;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;


public class OrderCommunicationFrag extends Fragment implements Callback<OrderCommunicationModel> {
    private static final String ARG_PARAM1 = "param1";
    private static final String ARG_PARAM2 = "param2";
    private static final String ARG_PARAM3 = "param3";
    private static final String ARG_GDPR = "GDPR";

    private ArrayList<Post> posts;
    private String threadId;
    private String orderId;
    private Context mContext;
    private FragmentOrderCommunicationBinding fragmentBinding;
    private GDPR gdpr;

    public OrderCommunicationFrag() {
    }

    public static OrderCommunicationFrag newInstance(ArrayList<Post> param1, String param2, String orderId, GDPR gdpr) {
        OrderCommunicationFrag fragment = new OrderCommunicationFrag();
        Bundle args = new Bundle();
        args.putParcelableArrayList(ARG_PARAM1, param1);
        args.putString(ARG_PARAM2, param2);
        args.putString(ARG_PARAM3, orderId);
        args.putParcelable(ARG_GDPR, gdpr);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            posts = getArguments().getParcelableArrayList(ARG_PARAM1);
            threadId = getArguments().getString(ARG_PARAM2);
            orderId = getArguments().getString(ARG_PARAM3);
            gdpr = getArguments().getParcelable(ARG_GDPR);
        }
        setHasOptionsMenu(true);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_order_communication, container, false);
        fragmentBinding = DataBindingUtil.bind(view);
        mContext = getActivity();
        AppCompatActivity activity = (AppCompatActivity) getActivity();
        Toolbar toolbar = fragmentBinding.toolbar;
        activity.setSupportActionBar(toolbar);
        activity.getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        toolbar.setTitle(R.string.order_communication_title);
        if (threadId == null)
            RetrofitCalls.orderDiscussion(mContext, OrderCommunicationFrag.this, orderId);
        else
            setCommunicationData();
        return view;
    }

    private void setCommunicationData() {
//        OrderCommunicationAdapter
        if (posts == null) {
            posts = new ArrayList<Post>();
        }
        if (posts.size() == 0) {
            fragmentBinding.startNewMsgText.setVisibility(View.VISIBLE);
        }
        fragmentBinding.setHandler(new OrderCommunicationHandler(mContext, posts, threadId, orderId, fragmentBinding, gdpr));
        Log.d("Tag", "setCommunicationData: " + posts.size());
        fragmentBinding.orderCommunicationRv.setLayoutManager(new LinearLayoutManager(mContext, LinearLayoutManager.VERTICAL, false));
        fragmentBinding.orderCommunicationRv.setAdapter(new OrderCommunicationAdapter(mContext, posts));
        fragmentBinding.progressBar.setVisibility(View.GONE);
    }

    @Override
    public void onCreateOptionsMenu(Menu menu, MenuInflater inflater) {
        menu.clear();
        super.onCreateOptionsMenu(menu, inflater);
    }

    @Override
    public void onAttach(Context context) {
        super.onAttach(context);
    }

    @Override
    public void onDetach() {
        super.onDetach();
    }

    @Override
    public void onResponse(Call<OrderCommunicationModel> call, Response<OrderCommunicationModel> response) {
        threadId = response.body().getThreadId();
        setCommunicationData();
    }

    @Override
    public void onFailure(Call<OrderCommunicationModel> call, Throwable t) {
        t.printStackTrace();
    }
}
