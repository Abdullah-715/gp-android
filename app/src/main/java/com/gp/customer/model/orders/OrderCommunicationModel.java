package com.gp.customer.model.orders;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;


public class OrderCommunicationModel {
    @SerializedName("thread_id")
    @Expose
    private String threadId;

    public String getThreadId() {
        return threadId;
    }

    public void setThreadId(String threadId) {
        this.threadId = threadId;
    }
}
