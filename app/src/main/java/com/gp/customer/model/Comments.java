
package com.gp.customer.model;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Comments implements Serializable {

    @SerializedName("total")
    @Expose
    private Integer total;
    @SerializedName("type")
    @Expose
    private String type;
    @SerializedName("avg_rating")
    @Expose
    private String avgRating;
    @SerializedName("posts")
    @Expose
    private List<Post> posts = null;

    @SerializedName("search")
    @Expose
    private Search search;


    public String getTotal() {
        String sTotal = "";
        if (total != null) {
            sTotal = String.valueOf(total);
        }
        return sTotal;
    }

    public void setTotal(Integer total) {
        this.total = total;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getAvgRating() {
        return avgRating;
    }

    public void setAvgRating(String avgRating) {
        this.avgRating = avgRating;
    }

    public ArrayList<Post> getPosts() {
        return (ArrayList<Post>) posts;
    }

    public void setPosts(List<Post> posts) {
        this.posts = posts;
    }

    public Search getSearch() {
        return search;
    }

    public void setSearch(Search search) {
        this.search = search;
    }
}
