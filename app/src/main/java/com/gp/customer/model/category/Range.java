
package com.gp.customer.model.category;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

import java.io.Serializable;

public class Range implements Serializable {

    @SerializedName("min")
    @Expose
    private double min;
    @SerializedName("max")
    @Expose
    private double max;
    @SerializedName("field_type")
    @Expose
    private String fieldType;
    @SerializedName("prefix")
    @Expose
    private String prefix;

    public double getMin() {
        return Math.floor(min);
    }

    public void setMin(double min) {
        this.min = min;
    }

    public double getMax() {
        return Math.ceil(max);
    }

    public void setMax(double max) {
        this.max = max;
    }

    public String getFieldType() {
        return fieldType;
    }

    public void setFieldType(String fieldType) {
        this.fieldType = fieldType;
    }

    public String getPrefix() {
        return prefix;
    }

    public void setPrefix(String prefix) {
        this.prefix = prefix;
    }

}
