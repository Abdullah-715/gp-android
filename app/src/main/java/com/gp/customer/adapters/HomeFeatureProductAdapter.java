package com.gp.customer.adapters;

import androidx.databinding.DataBindingUtil;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;

import com.gp.customer.R;
import com.gp.customer.activity.MainActivity;
import com.gp.customer.databinding.GridhomeBinding;
import com.gp.customer.handler.main.HomeProductImageClickHandler;
import com.gp.customer.model.main.ProductList;
import com.gp.customer.utility.Utils;

import java.util.ArrayList;


public class HomeFeatureProductAdapter extends RecyclerView.Adapter<HomeFeatureProductAdapter.MyViewHolder> {
    private final ArrayList<ProductList> productArray;
    private final int tagIndex;
    private final MainActivity context;
    private int totalProduct = 0;
    private String pageTitle;
    private String pageID;

    public HomeFeatureProductAdapter(MainActivity context, ArrayList<ProductList> jsonArray, int index, String pageTitle, String pageID) {
        this.context = context;
        productArray = jsonArray;
        tagIndex = index;
        this.pageID = pageID;
        this.pageTitle = pageTitle;
    }


    @Override
    public MyViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(context);
        View view = inflater.inflate(R.layout.gridhome, parent, false);
        GridhomeBinding gridhomeBinding = DataBindingUtil.bind(view);
        gridhomeBinding.gridHomeLl.setLayoutParams(new LinearLayoutCompat.LayoutParams((int) (Utils.getScreenWidth() / 2.2), ViewGroup.LayoutParams.WRAP_CONTENT));
        return new MyViewHolder(gridhomeBinding);
    }

    @Override
    public void onBindViewHolder(final MyViewHolder holder, int position) {
        holder.myBinder.setEachProduct(productArray.get(position));
        holder.myBinder.setHandler(new HomeProductImageClickHandler(context, holder.myBinder));
        holder.myBinder.setAcivityObj(context);
        holder.myBinder.executePendingBindings();
        RelativeLayout.LayoutParams params = (RelativeLayout.LayoutParams) holder.myBinder.productImage.getLayoutParams();
        params.height = (int) (Utils.getScreenWidth() / 2.0);
        params.width = Utils.getScreenWidth() / 2;
        holder.myBinder.productImage.setLayoutParams(params);
//        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
        if (productArray.get(position).isProductInWishlist()) {
            holder.myBinder.wishlist.setImageDrawable(context.getResources().getDrawable(R.drawable.ic_wishlist));
        } else {
            holder.myBinder.wishlist.setImageDrawable(context.getResources().getDrawable(R.drawable.ic_wishlist_unselect));
        }
//        }
    }

    @Override
    public int getItemCount() {

        totalProduct = productArray.size();
        return productArray.size();
    }

    public class MyViewHolder extends RecyclerView.ViewHolder {
        GridhomeBinding myBinder;

        public MyViewHolder(GridhomeBinding binder) {
            super(binder.getRoot());
            myBinder = binder;
        }

        public void bind(ProductList eachProduct) {
        }
    }
}
