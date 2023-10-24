package com.gp.customer.model;


import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

import java.util.List;

public class ProductFeature {

    @SerializedName("feature_type")
    @Expose
    private String featureType;
    @SerializedName("values")
    @Expose
    private List<FeatureValue> values;
    @SerializedName("name")
    @Expose
    private String description;

    @SerializedName("value")
    @Expose
    private String value;
    @SerializedName("values_mutiple")
    @Expose
    private List<String> valueMultiple;


    public String getFeatureType() {
        return featureType;
    }

    public void setFeatureType(String featureType) {
        this.featureType = featureType;
    }

    public List<FeatureValue> getValues() {
        return values;
    }

    public void setValues(List<FeatureValue> values) {
        this.values = values;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getValue() {
        return value;
    }

    public void setValue(String value) {
        this.value = value;
    }

    public List<String> getValueMultiple() {
        return valueMultiple;
    }

    public void setValueMultiple(List<String> valueMultiple) {
        this.valueMultiple = valueMultiple;
    }

}
