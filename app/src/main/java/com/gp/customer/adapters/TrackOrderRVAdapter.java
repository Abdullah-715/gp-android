package com.gp.customer.adapters;

import android.content.Context;

import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.ViewGroup;

import com.gp.customer.databinding.ItemTrackingOrderBinding;
import com.gp.customer.handler.TrackHandler;
import com.gp.customer.model.orders.TrackingId;

import java.util.List;

public class TrackOrderRVAdapter extends RecyclerView.Adapter<TrackOrderRVAdapter.ViewHolder> {
    private final List<TrackingId> trackingIds;
    private final Context mContext;

    public TrackOrderRVAdapter(Context context, List<TrackingId> trackingIds) {
        mContext = context;
        this.trackingIds = trackingIds;
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(mContext);
        ItemTrackingOrderBinding binding = ItemTrackingOrderBinding.inflate(inflater, parent, false);
        return new ViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {
        holder.binding.setHandler(new TrackHandler(mContext));
        holder.binding.setTrackingData(trackingIds.get(position));
    }

    @Override
    public int getItemCount() {
        return trackingIds.size();
    }

    class ViewHolder extends RecyclerView.ViewHolder {
        ItemTrackingOrderBinding binding;

        public ViewHolder(ItemTrackingOrderBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }
    }
}
