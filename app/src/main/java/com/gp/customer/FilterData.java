package com.gp.customer;

import com.gp.customer.activity.CategoryActivity;
import com.gp.customer.model.category.Filter;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class FilterData {

    public static List<MyFilterData> ITEMS = new ArrayList<MyFilterData>();

    public static Map<String, Integer> ITEM_MAP = new HashMap<String, Integer>();

    private int count = 0;

    public FilterData() {
        for (int i = 0; i < CategoryActivity.layernavigation.size(); i++) {
            Filter mainFilters = CategoryActivity.layernavigation.get(i);

            if (mainFilters.getRange() == null && (mainFilters.getVariants() == null || mainFilters.getVariants().size() == 0)) {
                count++;
                continue;
            }
            if (mainFilters.getDescription() != null)
                addItem(new MyFilterData(mainFilters.getDescription(), mainFilters.getFilterId()));
            else
                addItem(new MyFilterData(mainFilters.getFilterId(), mainFilters.getFilterId()));
        }
    }

    private void addItem(MyFilterData item) {
        ITEMS.add(item);
        ITEM_MAP.put(item.id, count++);
    }

    public static class MyFilterData {
        public String id;
        String name;

        MyFilterData(String name, String id) {
            this.name = name;
            this.id = id;
        }

        @Override
        public String toString() {
            return name;
        }
    }

}
