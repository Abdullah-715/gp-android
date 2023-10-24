package com.gp.customer.model;

import androidx.databinding.BaseObservable;
import androidx.databinding.Bindable;

import com.gp.customer.BR;


public class ProductReviewDialog extends BaseObservable {
    private String customerName = "";
    private float rating = 0.0f;
    private String comment = "";
    private boolean customerNameError = false;
    private boolean commentErro = false;
    private boolean ratingError = false;
    private boolean gdprAggrement = false;

    @Bindable
    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
        notifyPropertyChanged(BR.customerName);
    }

    @Bindable
    public float getRating() {
        return rating;
    }

    public void setRating(float rating) {
        this.rating = rating;
        notifyPropertyChanged(BR.rating);
    }

    @Bindable
    public String getComment() {
        return comment;
    }

    public void setComment(String comment) {
        this.comment = comment;
        notifyPropertyChanged(BR.comment);
    }

    @Bindable
    public boolean isCustomerNameError() {
        return customerNameError;
    }

    public void setCustomerNameError(boolean customerNameError) {
        this.customerNameError = customerNameError;
        notifyPropertyChanged(BR.customerNameError);
    }

    @Bindable
    public boolean isCommentErro() {
        return commentErro;
    }

    public void setCommentErro(boolean commentErro) {
        this.commentErro = commentErro;
        notifyPropertyChanged(BR.commentErro);
    }

    @Bindable
    public boolean isRatingError() {
        return ratingError;
    }

    public void setRatingError(boolean ratingError) {
        this.ratingError = ratingError;
        notifyPropertyChanged(BR.ratingError);
    }

    public boolean isGdprAggrement() {
        return gdprAggrement;
    }

    public void setGdprAggrement(boolean gdprAggrement) {
        this.gdprAggrement = gdprAggrement;
    }
}
