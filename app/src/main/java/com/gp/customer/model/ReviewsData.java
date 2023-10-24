package com.gp.customer.model;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.gp.customer.model.dashboard.GDPR;


public class ReviewsData {
    @SerializedName("reviews")
    @Expose
    private Boolean reviews;
    @SerializedName("comments")
    @Expose
    private Comments comments;
    @SerializedName("gdpr")
    @Expose
    private GDPR gdpr;

    public Boolean getReviews() {
        return reviews;
    }

    public void setReviews(Boolean reviews) {
        this.reviews = reviews;
    }

    public Comments getComments() {
        return comments;
    }

    public void setComments(Comments comments) {
        this.comments = comments;
    }

    public GDPR getGdpr() {
        return gdpr;
    }

    public void setGdpr(GDPR gdpr) {
        this.gdpr = gdpr;
    }
}
