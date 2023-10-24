package com.gp.customer.model.product;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public class CombinationOptionVariant {

    @SerializedName("option_id")
    @Expose
    private String optionId;

    @SerializedName("variant_id")
    @Expose
    private String variantId;


    public String getVariantId() {
        return variantId;
    }

    public void setVariantId(String variantId) {
        this.variantId = variantId;
    }

    public String getOptionId() {
        return optionId;
    }

    public void setOptionId(String optionId) {
        this.optionId = optionId;
    }
}
