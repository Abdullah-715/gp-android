package com.gp.customer.utility;

import android.app.Activity;
import android.content.Context;

import androidx.databinding.BindingAdapter;
import androidx.databinding.BindingConversion;

import android.graphics.drawable.Drawable;
import android.os.Build;

import com.google.android.material.textfield.TextInputLayout;

import android.text.Html;
import android.view.View;
import android.view.animation.ScaleAnimation;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RatingBar;
import android.widget.TextView;

import com.bumptech.glide.Glide;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.gp.customer.R;
import com.squareup.picasso.Callback;


public class BindingAdapterUtils {
    @BindingAdapter(value = {"imageUrl", "placeholder", "sizeDevider", "context"}, requireAll = false)
    public static void setImageUrl(final ImageView view, String imageUrl, Drawable placeHolder, double sizeDevider, Context context) {

//      todo:::: @anchit  view.getContext().getResources().getDrawable(R.drawable.ic_vector_placeholder_500dp)
        if (sizeDevider == 0) {
            sizeDevider = 1;
        }

        if (imageUrl != null && imageUrl.isEmpty()) {
            imageUrl = null;
        }
        if (context != null && context instanceof Activity && !isActivityDestroyed((Activity) context)) {

        } else {
            context = view.getContext().getApplicationContext();
        }
        /*LOAD WITHOUT PLACE HOLDER*/
        if (imageUrl != null && !imageUrl.equalsIgnoreCase("")) {
            Glide.with(context)
                    .load(imageUrl).placeholder(R.drawable.placeholder)
                    .diskCacheStrategy(DiskCacheStrategy.NONE)
                    .skipMemoryCache(false)
                    .dontAnimate()
                    .into(view);
        } else {
            Glide.with(context)
                    .load(R.drawable.placeholder).placeholder(R.drawable.placeholder)
                    .diskCacheStrategy(DiskCacheStrategy.NONE)
                    .skipMemoryCache(true)
                    .dontAnimate()
                    .into(view);
        }
    }

    private static boolean isActivityDestroyed(Activity activity) {
        return Build.VERSION.SDK_INT >= Build.VERSION_CODES.JELLY_BEAN_MR1
                && activity != null && activity.isDestroyed();
    }

  /*  @BindingAdapter("textDrawable")
    public static void setTextDrawable(ImageView view, String language) {
        TextDrawable textDrawable = TextDrawable.builder()
                .beginConfig()
                .textColor(Color.BLACK)
                .bold()
                .toUpperCase()
                .withBorder(2) *//* thickness in px *//*
                .endConfig()
                .buildRoundRect(String.valueOf(language.charAt(0)).toUpperCase(Locale.getDefault()), Color.WHITE, DEFAULT_RECTANGLE_RADIUS);
        view.setImageDrawable(textDrawable);
    }*/

    @BindingAdapter("error")
    public static void setError(TextInputLayout view, String errorMessage) {
//        view.requestFocus();
        view.setError(errorMessage);
    }

    @BindingConversion
    public static int convertBooleanToVisibility(boolean visible) {
        return visible ? View.VISIBLE : View.GONE;
    }

    @BindingAdapter({"rating"})
    public static void setRating(RatingBar ratingBar, String rating) {
        try {
            if (rating != null) {
                if (rating.equalsIgnoreCase("false")) {
                    ratingBar.setRating(0.0f);
                    ratingBar.setVisibility(View.INVISIBLE);
                } else {
                    ratingBar.setRating(Float.valueOf(rating));
                    if (Float.valueOf(rating) == 0) {
                        ratingBar.setVisibility(View.INVISIBLE);
                    } else {
                        ratingBar.setVisibility(View.VISIBLE);
                    }
                }
            }
        } catch (Exception e) {
            ratingBar.setRating(0f);
            ratingBar.setVisibility(View.INVISIBLE);
            e.printStackTrace();
        }
    }

    @BindingAdapter({"ratingContainer"})
    public static void setRating(View v, String rating) {
        try {
            if (rating != null) {
                if (rating.equalsIgnoreCase("false")) {
                    v.setVisibility(View.INVISIBLE);
                } else {
                    if (Float.valueOf(rating) == 0) {
                        v.setVisibility(View.INVISIBLE);
                    } else {
                        v.setVisibility(View.VISIBLE);
                    }
                }
            }
        } catch (Exception e) {
            v.setVisibility(View.INVISIBLE);
            e.printStackTrace();
        }
    }

    @BindingAdapter({"addDynomicView"})
    public static void addDynomicView(LinearLayout ll, View v) {
        ll.addView(v);
    }

    @BindingAdapter("loadHtmlText")
    public static void setLoadHtmlText(TextView textView, String htmlText) {
        if (htmlText == null) {
            return;
        }
        if (Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.N) {
            textView.setText(Html.fromHtml(htmlText, Html.FROM_HTML_MODE_LEGACY));
        } else {
            //noinspection deprecation
            textView.setText(Html.fromHtml(htmlText));
        }
    }

    public Callback getCallBack(final ImageView imageView) {
        return new Callback() {
            @Override
            public void onSuccess() {
                ScaleAnimation scale = new ScaleAnimation(0, 1, 0, 1, ScaleAnimation.RELATIVE_TO_SELF, .75f, ScaleAnimation.RELATIVE_TO_SELF, .75f);
                scale.setDuration(400);
                imageView.startAnimation(scale);
            }

            @Override
            public void onError() {
                // TODO Auto-generated method stub

            }
        };
    }

}