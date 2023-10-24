package com.gp.customer.model.requestmodel;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;


public class SubmitReviewRequest {
    @SerializedName("review_data")
    @Expose
    private ReviewRequestData reviewData;
    @SerializedName("lang_code")
    @Expose
    private String languageCode;

    public ReviewRequestData getReviewData() {
        return reviewData;
    }

    public void setReviewData(ReviewRequestData reviewData) {
        this.reviewData = reviewData;
    }

    public String getLanguageCode() {
        return languageCode;
    }

    public void setLanguageCode(String languageCode) {
        this.languageCode = languageCode;
    }
}
