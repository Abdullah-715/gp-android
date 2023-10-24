
package com.gp.customer.model.wishlist;

import androidx.databinding.BaseObservable;
import androidx.databinding.Bindable;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.gp.customer.BR;

import java.util.List;

public class WishlistModel extends BaseObservable {

    @SerializedName("wishlist_data")
    @Expose
    private List<WishlistData> wishlistData = null;
    @SerializedName("error")
    @Expose
    private boolean error;

    @SerializedName("msg")
    @Expose
    private String msg;

    private int wishListSize;

    @Bindable
    public List<WishlistData> getWishlistData() {
        return wishlistData;
    }

    public void setWishlistData(List<WishlistData> wishlistData) {
        this.wishlistData = wishlistData;
        notifyPropertyChanged(BR.wishlistData);
    }

    public boolean isError() {
        return error;
    }

    public void setError(boolean error) {
        this.error = error;
    }

    public String getMsg() {
        return msg;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

    @Bindable
    public int getWishListSize() {
        return wishListSize;
    }

    public void setWishListSize(int wishListSize) {
        this.wishListSize = wishListSize;
        notifyPropertyChanged(BR.wishListSize);
    }
}
