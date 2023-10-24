package com.gp.customer.model.orders;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

import java.util.List;

public class OrderDiscussionMSGModel {

    @SerializedName("message")
    @Expose
    private String message;
    @SerializedName("is_discussion_initiate")
    @Expose
    private String isDiscussionInitiate;
    @SerializedName("thread_id")
    @Expose
    private String threadId;
    @SerializedName("posts")
    @Expose
    private List<Post> posts = null;

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getIsDiscussionInitiate() {
        return isDiscussionInitiate;
    }

    public void setIsDiscussionInitiate(String isDiscussionInitiate) {
        this.isDiscussionInitiate = isDiscussionInitiate;
    }

    public String getThreadId() {
        return threadId;
    }

    public void setThreadId(String threadId) {
        this.threadId = threadId;
    }

    public List<Post> getPosts() {
        return posts;
    }

    public void setPosts(List<Post> posts) {
        this.posts = posts;
    }
}
