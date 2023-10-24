package com.gp.customer.handler;

import android.content.Intent;
import android.util.Log;
import android.view.View;

import com.gp.customer.activity.CategoryActivity;
import com.gp.customer.activity.MainActivity;
import com.gp.customer.activity.ViewPagerExampleActivity;
import com.gp.customer.activity.ViewProductSimple1;
import com.gp.customer.model.Image;
import com.gp.customer.model.main.Banner;

import java.util.ArrayList;
import java.util.List;

import static com.gp.customer.handler.main.HomeProductImageClickHandler.ARG_REVEAL_START_LOCATION;

public class ViewSimpleProductBannerHandler {

    public void onClickBanner(View view, String productName, Object img, String url, int position) {

        List<Image> images = (List<Image>) img;

        Intent intent = new Intent(view.getContext(), ViewPagerExampleActivity.class);
        ArrayList<String> urls = new ArrayList<>();
        ArrayList<String> smallUrl = new ArrayList<>();
        for (Image image : images) {
            urls.add(image.getMain());
            smallUrl.add(image.getThumb());
        }
        Log.d("productname == ", productName + "  context" + view.getContext().getPackageName());
        try {
            intent.putExtra("imageUrl", url);
            intent.putExtra("productName", productName);
            intent.putExtra("productImageArr", images.toString());
            intent.putStringArrayListExtra("productImageArr", urls);
            intent.putStringArrayListExtra("smallProductImageList", smallUrl);
            intent.putExtra("imageSelection", position);

        } catch (Exception e) {
            e.printStackTrace();
        }
        view.getContext().startActivity(intent);
    }

    public void onClickHomeBanner(View view, Banner banner) {
        Intent intent = null;
        if (banner.getType().equalsIgnoreCase("P")) {
            intent = new Intent(view.getContext(), ViewProductSimple1.class);
            intent.putExtra("idOfProduct", banner.getId());
            intent.putExtra("nameOfProduct", banner.getName());
            int[] startingLocation = new int[2];
            view.getLocationOnScreen(startingLocation);
            startingLocation[0] += view.getWidth() / 2;
            intent.putExtra(ARG_REVEAL_START_LOCATION, startingLocation);
            ((MainActivity) view.getContext()).overridePendingTransition(0, 0);
        }

        if (banner.getType().equalsIgnoreCase("C")) {
            intent = new Intent(view.getContext(), CategoryActivity.class);
            intent.putExtra("ID", banner.getId());
            intent.putExtra("CATEGORYNAME", banner.getName());
        }
        if (!banner.getId().equals("0"))
            view.getContext().startActivity(intent);
    }


}
