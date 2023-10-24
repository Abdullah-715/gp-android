package com.gp.customer.adapters;

import android.content.Context;

import androidx.databinding.DataBindingUtil;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.gp.customer.R;
import com.gp.customer.databinding.ItemSearchSuggestionTagsBinding;
import com.gp.customer.handler.viewproduct.SearchSuggestionTagHandler;
import com.gp.customer.model.SearchData;

import java.util.ArrayList;
import java.util.List;


public class SearchSuggestionTagAdapter extends RecyclerView.Adapter<SearchSuggestionTagAdapter.ViewHolder> {


    private final Context mContext;
    public int maxLoadedProduct = 25;
    private List<SearchData> searchDatas = new ArrayList<SearchData>();

    public SearchSuggestionTagAdapter(Context context, List<SearchData> searchDatas) {
        mContext = context;
        this.searchDatas = searchDatas;
    }

    public List<SearchData> getAllSearchData() {
        return searchDatas;
    }

    public void updateData(List<SearchData> tags) {
        if (searchDatas != null)
            searchDatas.clear();
        this.searchDatas.addAll(tags);
        notifyDataSetChanged();
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(mContext);
        View contactView = inflater.inflate(R.layout.item_search_suggestion_tags, parent, false);
        return new ViewHolder(contactView);
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {
        holder.mBinding.setData(searchDatas.get(position));
        holder.mBinding.setHandler(new SearchSuggestionTagHandler(mContext, searchDatas.get(position)));
    }

    @Override
    public int getItemCount() {
        if (searchDatas != null) {
            if (searchDatas.size() < maxLoadedProduct) {
                return searchDatas.size();
            } else
                return maxLoadedProduct;
        } else {
            return 0;
        }
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        private final ItemSearchSuggestionTagsBinding mBinding;

        private ViewHolder(View itemView) {
            super(itemView);
            mBinding = DataBindingUtil.bind(itemView);
        }
    }
}
