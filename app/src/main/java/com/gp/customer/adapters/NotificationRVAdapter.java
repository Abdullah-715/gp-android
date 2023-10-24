package com.gp.customer.adapters;

import android.content.Context;

import androidx.databinding.DataBindingUtil;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;

import com.gp.customer.R;
import com.gp.customer.databinding.ItemNotificationBinding;
import com.gp.customer.handler.notification.NotificationHandler;
import com.gp.customer.helper.Helper;
import com.gp.customer.model.notification.NotificationResponse;

import java.util.List;


public class NotificationRVAdapter extends RecyclerView.Adapter<NotificationRVAdapter.MyViewHolder> {

    List<NotificationResponse> notificationList;
    List<String> activeList;
    private Context mContext;

    public NotificationRVAdapter(Context context, List<NotificationResponse> notificationList, List<String> activeList) {
        mContext = context;
        this.notificationList = notificationList;
        this.activeList = activeList;
    }

    @Override
    public MyViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(mContext);
        View notificationView = inflater.inflate(R.layout.item_notification, parent, false);
        return new MyViewHolder(notificationView);
    }

    @Override
    public void onBindViewHolder(MyViewHolder holder, int position) {
        NotificationResponse response = notificationList.get(position);
        holder.binding.setNotificationData(response);
        if (activeList.contains(response.getId()))
            holder.binding.setActive(true);
        else
            holder.binding.setActive(false);
        holder.binding.setHandler(new NotificationHandler(mContext, activeList));
        LinearLayout.LayoutParams params = (LinearLayout.LayoutParams) holder.binding.notification.getLayoutParams();
        params.height = Helper.getScreenWidth(mContext) / 2;
        holder.binding.notification.setLayoutParams(params);
    }

    @Override
    public int getItemCount() {
        return notificationList.size();
    }

    public class MyViewHolder extends RecyclerView.ViewHolder {
        ItemNotificationBinding binding;

        public MyViewHolder(View itemView) {
            super(itemView);
            this.binding = DataBindingUtil.bind(itemView);
        }
    }
}
