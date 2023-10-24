package com.gp.customer.model.product;

import com.google.gson.JsonElement;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.gp.customer.model.ProductOption;

import java.util.List;


public class ProductOptions {

    @SerializedName("options")
    @Expose
    private List<ProductOption> options = null;

    @SerializedName("selected_options")
    @Expose
    private List<CombinationOptionVariant> selectedOptions = null;

    @SerializedName("combinations")
    @Expose
    private List<Combination> allCombinations = null;

    @SerializedName("combination_data")
    @Expose
    private JsonElement combinationsData;

    public List<ProductOption> getOptions() {
        return options;
    }

    public void setOptions(List<ProductOption> options) {
        this.options = options;
    }

    public List<CombinationOptionVariant> getSelectedOptions() {
        return selectedOptions;
    }

    public void setSelectedOptions(List<CombinationOptionVariant> selectedOptions) {
        this.selectedOptions = selectedOptions;
    }

    public List<Combination> getAllCombinations() {
        return allCombinations;
    }

    public void setAllCombinations(List<Combination> allCombinations) {
        this.allCombinations = allCombinations;
    }

    public JsonElement getCombinationsData() {
        return combinationsData;
    }

    public void setCombinationsData(JsonElement combinationsData) {
        this.combinationsData = combinationsData;
    }
}
