
package com.gp.customer.model.orders;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public class Taxes {

    @SerializedName("index")
    @Expose
    private String index;
    @SerializedName("value")
    @Expose
    private Double value;
    @SerializedName("formatvalue")
    @Expose
    private String formatvalue;

    public String getIndex() {
        return index;
    }

    public void setIndex(String index) {
        this.index = index;
    }

    public Double getValue() {
        return value;
    }

    public void setValue(Double value) {
        this.value = value;
    }

    public String getFormatvalue() {
        return formatvalue;
    }

    public void setFormatvalue(String formatvalue) {
        this.formatvalue = formatvalue;
    }

}
