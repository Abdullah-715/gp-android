package com.gp.customer.adapters;

import android.content.Context;

import androidx.databinding.DataBindingUtil;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.ViewGroup;

import com.gp.customer.R;
import com.gp.customer.databinding.ItemAllReviewBinding;
import com.gp.customer.model.Post;

import java.util.ArrayList;


public class AllReviewRVAdapter extends RecyclerView.Adapter<AllReviewRVAdapter.MyViewHolder> {

    private final ArrayList<Post> reviews;
    private final Context mContext;
    private final String type;

    public AllReviewRVAdapter(Context context, ArrayList<Post> reviews, String type) {
        mContext = context;
        this.reviews = reviews;
        this.type = type;
    }

    @Override
    public MyViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(mContext);
        ItemAllReviewBinding reviewBinding = DataBindingUtil.bind(inflater.inflate(R.layout.item_all_review, parent, false));
        return new MyViewHolder(reviewBinding);
    }

    @Override
    public void onBindViewHolder(MyViewHolder holder, int position) {
        holder.binding.setData(reviews.get(position));
        holder.binding.setType(type);
    }

    @Override
    public int getItemCount() {
        if (reviews == null)
            return 0;
        return reviews.size();
    }

    public class MyViewHolder extends RecyclerView.ViewHolder {
        ItemAllReviewBinding binding;

        public MyViewHolder(ItemAllReviewBinding itemViewBinding) {
            super(itemViewBinding.getRoot());
            binding = itemViewBinding;
        }
    }
}
