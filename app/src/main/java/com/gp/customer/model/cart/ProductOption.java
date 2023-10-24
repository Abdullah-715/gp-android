
package com.gp.customer.model.cart;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

import java.io.Serializable;

public class ProductOption implements Serializable {

    @SerializedName("option_id")
    @Expose
    private Integer optionId;
    @SerializedName("option_value")
    @Expose
    private String optionValue;
    @SerializedName("variant_id")
    @Expose
    private String variantId;
    @SerializedName("variant_value")
    @Expose
    private String variantValue;

    public Integer getOptionId() {
        return optionId;
    }

    public void setOptionId(Integer optionId) {
        this.optionId = optionId;
    }

    public String getOptionValue() {
        return optionValue;
    }

    public void setOptionValue(String optionValue) {
        this.optionValue = optionValue;
    }

    public String getVariantId() {
        return variantId;
    }

    public void setVariantId(String variantId) {
        this.variantId = variantId;
    }

    public String getVariantValue() {
        return variantValue;
    }

    public void setVariantValue(String variantValue) {
        this.variantValue = variantValue;
    }

}
