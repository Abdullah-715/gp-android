
package com.gp.customer.model.category;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

import java.io.Serializable;
import java.util.List;

public class Filter implements Serializable {

    @SerializedName("filter_id")
    @Expose
    private String filterId;
    @SerializedName("feature_id")
    @Expose
    private String featureId;
    @SerializedName("variants")
    @Expose
    private List<Variant> variants = null;
    @SerializedName("description")
    @Expose
    private String description;
    @SerializedName("range")
    @Expose
    private Range range;

    public String getFilterId() {
        return filterId;
    }

    public void setFilterId(String filterId) {
        this.filterId = filterId;
    }

    public String getFeatureId() {
        return featureId;
    }

    public void setFeatureId(String featureId) {
        this.featureId = featureId;
    }

    public List<Variant> getVariants() {
        return variants;
    }

    public void setVariants(List<Variant> variants) {
        this.variants = variants;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Range getRange() {
        return range;
    }

    public void setRange(Range range) {
        this.range = range;
    }

}
