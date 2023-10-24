package com.gp.customer.adapters;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import com.gp.customer.R;
import com.gp.customer.model.product.VarientFeatureVarient;

import java.util.List;

public class CustomAdapter extends ArrayAdapter<VarientFeatureVarient.VariantsBean> {

    LayoutInflater flater;

    public CustomAdapter(Activity context, int resouceId, int textviewId, List<VarientFeatureVarient.VariantsBean> list) {

        super(context, resouceId, textviewId, list);
        flater = context.getLayoutInflater();
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        return rowview(convertView, position, false);
    }

    @Override
    public View getDropDownView(int position, View convertView, ViewGroup parent) {
        return rowview(convertView, position, true);
    }

    private View rowview(View convertView, int position, boolean isDrpodown) {

        VarientFeatureVarient.VariantsBean rowItem = getItem(position);

        viewHolder holder;
        View rowview = convertView;
        if (rowview == null) {

            holder = new viewHolder();
            flater = (LayoutInflater) getContext().getSystemService(Context.LAYOUT_INFLATER_SERVICE);
            if (isDrpodown)
                rowview = flater.inflate(R.layout.feature_varient_dropodown_layout, null, false);
            else
                rowview = flater.inflate(R.layout.varient_spinner_list_item_layout, null, false);

            holder.txtTitle = rowview.findViewById(R.id.title);
            rowview.setTag(holder);
        } else {
            holder = (viewHolder) rowview.getTag();
        }
        holder.txtTitle.setText(rowItem.getVariant());

        return rowview;
    }

    private class viewHolder {
        TextView txtTitle;
    }

}