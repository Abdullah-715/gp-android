package com.gp.customer.fragments;

import android.content.Context;
import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import com.gp.customer.R;

public class OtherNotification extends Fragment {
    private static final String ARG_PARAM1 = "title";
    private static final String ARG_PARAM2 = "content";
    private String title;
    private String content;
    private View fragmentView;

    public OtherNotification() {
        // Required empty public constructor
    }

    public static OtherNotification newInstance(String param1, String param2) {
        OtherNotification fragment = new OtherNotification();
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
            title = getArguments().getString(ARG_PARAM1);
            content = getArguments().getString(ARG_PARAM2);
        }
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        fragmentView = inflater.inflate(R.layout.fragment_other_notification, container, false);

        TextView notificationTitle = fragmentView.findViewById(R.id.notificationOthersTitle);
        TextView shortDescriptionNotify = fragmentView.findViewById(R.id.shortDescriptionNotifyOthers);
        notificationTitle.setText(title);
        shortDescriptionNotify.setText(content);

        return fragmentView;
    }

    @Override
    public void onAttach(Context activity) {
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
        getActivity().setTitle(getString(R.string.title_activity_Notification));
    }
}
