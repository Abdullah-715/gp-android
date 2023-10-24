package com.gp.customer.helper;

import android.graphics.Rect;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import android.view.View;

/**
 * Recycler view item decorator sets spacing for the bottom of the last item
 */
public class LinearSpacesItemDecoration extends RecyclerView.ItemDecoration {

    private int spacing;
    private boolean all = false;

    public LinearSpacesItemDecoration(int spacing) {
        this.spacing = spacing;
    }

    public LinearSpacesItemDecoration(int spacing, boolean all) {
        this.spacing = spacing;
        this.all = all;
    }

    @Override
    public void getItemOffsets(@NonNull Rect outRect, @NonNull View view, @NonNull RecyclerView parent,
                               @NonNull RecyclerView.State state) {
        super.getItemOffsets(outRect, view, parent, state);

//        if (parent.getAdapter() != null && parent.getChildLayoutPosition(view) ==
//                parent.getAdapter().getItemCount() - 1) {
// Add bottom margin only for the last item
        outRect.bottom = spacing;
        outRect.right = spacing;
        outRect.top = spacing;
//        }
        if (parent.getAdapter() != null && parent.getChildLayoutPosition(view) == 0 || all) {
            outRect.left = spacing;
        }
    }
}