
package com.gp.customer.model.orders;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public class ShippingAddress {

    @SerializedName("name")
    @Expose
    private String name;
    @SerializedName("address")
    @Expose
    private String address;
    @SerializedName("city")
    @Expose
    private String city;
    @SerializedName("state")
    @Expose
    private String state;
    @SerializedName("address_2")
    @Expose
    private String address_2;
    @SerializedName("country")
    @Expose
    private String country;
    @SerializedName("zipcode")
    @Expose
    private String zipcode;
    @SerializedName("phone")
    @Expose
    private String phone;

    public String getAddress_2() {
        return address_2;
    }

    public void setAddress_2(String address_2) {
        this.address_2 = address_2;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public String getZipcode() {
        return zipcode;
    }

    public void setZipcode(String zipcode) {
        this.zipcode = zipcode;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    @Override
    public String toString() {
        String text = "";
        if (name != null && !name.isEmpty() && name.length() > 1)
            text += name + "\n";
        if (phone != null && !phone.isEmpty())
            text += "Phone No. - " + phone + "\n";
        if (address != null && !address.isEmpty())
            text += "Address - " + address + "\n";
        if (city != null && !city.isEmpty())
            text += city;
        if (state != null && !state.isEmpty())
            text += (city.isEmpty() ? state : "," + state);
        if (country != null && !country.isEmpty())
            text += (city.isEmpty() && state.isEmpty() ? country : "," + country);
        if (zipcode != null && !zipcode.isEmpty())
            text += "(" + zipcode + ")";
        return text;
    }

}
