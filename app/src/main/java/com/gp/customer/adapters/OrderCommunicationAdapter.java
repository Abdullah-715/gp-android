package com.gp.customer.adapters;

import android.content.Context;

import androidx.databinding.DataBindingUtil;
import androidx.recyclerview.widget.RecyclerView;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.gp.customer.R;
import com.gp.customer.databinding.OrderMsgLayoutBinding;
import com.gp.customer.model.orders.Post;

import java.util.ArrayList;


public class OrderCommunicationAdapter extends RecyclerView.Adapter<OrderCommunicationAdapter.MyViewHolder> {
    ArrayList<Post> msgList;
    Context mContext;

    public OrderCommunicationAdapter(Context context, ArrayList<Post> msgList) {
        this.msgList = msgList;
        mContext = context;
    }

    @Override
    public MyViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(mContext);
        View view = inflater.inflate(R.layout.order_msg_layout, parent, false);
        return new MyViewHolder(view);
    }

    @Override
    public void onBindViewHolder(MyViewHolder holder, int position) {
        holder.binding.setPost(msgList.get(position));
        holder.binding.executePendingBindings();
    }

    @Override
    public int getItemCount() {
        Log.d("Tag", "onBindViewHolder: " + msgList.size());
        return msgList.size();
    }

    public class MyViewHolder extends RecyclerView.ViewHolder {

        public OrderMsgLayoutBinding binding;

        public MyViewHolder(View itemView) {
            super(itemView);
            binding = DataBindingUtil.bind(itemView);
        }
    }
}
