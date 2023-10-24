package com.gp.customer.binder;

/**
 * Created by ashwini.gupta on 31/1/17.
 */

/**
 * This binder is needed to prevent a NullPointerException cases when
 * Android's Data Binding Library Binder class tries to bind the value
 * for rating when the model isn't setted yet.
 */
class RatingBinder {
//    @BindingAdapter({"rating"})
//    public static void setRating(RatingBar ratingBar, Float rating) {
//        if (rating != null) {
//            ratingBar.setRating(rating);
//        }
//    }
}