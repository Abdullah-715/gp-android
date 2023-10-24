package com.gp.customer.fragments;

import android.content.Context;

import androidx.databinding.DataBindingUtil;

import android.net.Uri;
import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.appcompat.widget.Toolbar;

import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.View;
import android.view.ViewGroup;

import com.gp.customer.R;
import com.gp.customer.adapters.TrackOrderRVAdapter;
import com.gp.customer.databinding.FragmentViewTrackOrderDeatilsBinding;
import com.gp.customer.model.orders.TrackingId;

import java.io.Serializable;
import java.util.List;


public class ViewTrackOrderDeatils extends Fragment {
    // TODO: Rename parameter arguments, choose names that match
    // the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
    private static final String ARG_PARAM1 = "param1";
    private static final String ARG_PARAM2 = "param2";

    // TODO: Rename and change types of parameters
    List<TrackingId> trackingIds;
    private FragmentViewTrackOrderDeatilsBinding fragmentBinding;
    private Context mContext;

    public ViewTrackOrderDeatils() {
    }

    public static ViewTrackOrderDeatils newInstance(Serializable trackingIdList) {
        ViewTrackOrderDeatils fragment = new ViewTrackOrderDeatils();
        Bundle args = new Bundle();
        args.putSerializable(ARG_PARAM1, trackingIdList);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            trackingIds = (List<TrackingId>) getArguments().getSerializable(ARG_PARAM1);
        }
        setHasOptionsMenu(true);
    }

    @Override
    public void onCreateOptionsMenu(Menu menu, MenuInflater inflater) {
        menu.clear();
        super.onCreateOptionsMenu(menu, inflater);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.fragment_view_track_order_deatils, container, false);
        fragmentBinding = DataBindingUtil.bind(view);
        mContext = getActivity();
        AppCompatActivity activity = (AppCompatActivity) getActivity();
        Toolbar toolbar = fragmentBinding.toolbar;
        activity.setSupportActionBar(toolbar);
        activity.getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        toolbar.setTitle(R.string.track_order);
        setTrackOrderProduct();
        return view;
    }

    private void setTrackOrderProduct() {
        fragmentBinding.progressBar.setVisibility(View.GONE);
        fragmentBinding.orderCommunicationRv.setLayoutManager(new LinearLayoutManager(mContext));
        fragmentBinding.orderCommunicationRv.setAdapter(new TrackOrderRVAdapter(mContext, trackingIds));
    }

    // TODO: Rename method, update argument and hook method into UI event
    public void onButtonPressed(Uri uri) {

    }

    @Override
    public void onAttach(Context context) {
        super.onAttach(context);
    }

    @Override
    public void onDetach() {
        super.onDetach();
    }
}
