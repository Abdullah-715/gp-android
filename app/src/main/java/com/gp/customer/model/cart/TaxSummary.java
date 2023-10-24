
package com.gp.customer.model.cart;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public class TaxSummary {

    @SerializedName("included")
    @Expose
    private double included;
    @SerializedName("added")
    @Expose
    private int added;
    @SerializedName("total")
    @Expose
    private double total;

    public double getIncluded() {
        return included;
    }

    public void setIncluded(double included) {
        this.included = included;
    }

    public int getAdded() {
        return added;
    }

    public void setAdded(int added) {
        this.added = added;
    }

    public double getTotal() {
        return total;
    }

    public void setTotal(double total) {
        this.total = total;
    }

}
