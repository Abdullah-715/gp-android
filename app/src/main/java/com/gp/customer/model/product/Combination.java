package com.gp.customer.model.product;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

import java.util.List;


public class Combination {

    @SerializedName("configured_id")
    @Expose
    private String configuredOptionId;

    @SerializedName("options")
    @Expose
    private List<CombinationOptionVariant> optionCombination = null;

    public List<CombinationOptionVariant> getOptionCombination() {
        return optionCombination;
    }

    public void setOptionCombination(List<CombinationOptionVariant> optionCombination) {
        this.optionCombination = optionCombination;
    }

    public String getConfiguredOptionId() {
        return configuredOptionId;
    }

    public void setConfiguredOptionId(String configuredOptionId) {
        this.configuredOptionId = configuredOptionId;
    }
}
