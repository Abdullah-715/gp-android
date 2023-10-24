package com.gp.customer.model;

import java.util.ArrayList;

public class CustomoptionData {
    int id; // id of custom option view mot the multioption that it contains
    int associatedId; // in case of date_time
    // in case of

    ArrayList<MultiOptionData> multiOptionList;
    String title;
    String type;
    String isRequired;
    double unformatedDefaultPrice;
    String formatedDefaultPrice;
    String priceType;
    int optionId;
    Boolean isAffectingPrice;// if it is adding some price to actual price
    int productId;
    Boolean isChanged;
    Boolean isValueAddedToPrice = false;// In case price of option is added to productprice
    Double defaultPrice;

    public CustomoptionData(String title, String type, String isRequired,
                            Double unformatedDefaultPrice, String formatedDefaultPrice,
                            String priceType, int optionId, int productId, Double defaultPrice) {
        super();
        this.title = title;
        this.type = type;
        this.isRequired = isRequired;
        this.unformatedDefaultPrice = unformatedDefaultPrice;
        this.formatedDefaultPrice = formatedDefaultPrice;
        this.priceType = priceType;
        this.optionId = optionId;
        this.productId = productId;
        this.defaultPrice = defaultPrice;
    }

    public int getAssociatedId() {
        return associatedId;
    }

    public void setAssociatedId(int associatedId) {
        this.associatedId = associatedId;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public ArrayList<MultiOptionData> getMultiOptionListList() {
        return multiOptionList;
    }

    public void setMultiOptionListList(
            ArrayList<MultiOptionData> multiOptionList) {
        this.multiOptionList = multiOptionList;
    }

    public Boolean getIsValueAddedToPrice() {
        return isValueAddedToPrice;
    }

    public void setIsValueAddedToPrice(Boolean isValueAddedToPrice) {
        this.isValueAddedToPrice = isValueAddedToPrice;
    }

    public Boolean getIsChanged() {
        return isChanged;
    }

    public void setIsChanged(Boolean isChanged) {
        this.isChanged = isChanged;
    }

    public Boolean getIsAffectingPrice() {
        return isAffectingPrice;
    }

    public void setIsAffectingPrice(Boolean isAffectingPrice) {
        this.isAffectingPrice = isAffectingPrice;
    }

    public Double getDefaultPrice() {
        return defaultPrice;
    }

    public void setDefaultPrice(Double defaultPrice) {
        this.defaultPrice = defaultPrice;
    }

    public int getOptionId() {
        return optionId;
    }

    public void setOptionId(int optionId) {
        this.optionId = optionId;
    }

    public int getProductId() {
        return productId;
    }

    public void setProductId(int productId) {
        this.productId = productId;
    }

    public String getPriceType() {
        return priceType;
    }

    public void setPriceType(String priceType) {
        this.priceType = priceType;
    }

    public String getFormatedDefaultPrice() {
        return formatedDefaultPrice;
    }

    public void setFormatedDefaultPrice(String formatedDefaultPrice) {
        this.formatedDefaultPrice = formatedDefaultPrice;
    }

    public double getUnformatedDefaultPrice() {
        return unformatedDefaultPrice;
    }

    public void setUnformatedDefaultPrice(Double unformatedDefaultPrice) {
        this.unformatedDefaultPrice = unformatedDefaultPrice;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getIsRequired() {
        return isRequired;
    }

    public void setIsRequired(String isRequired) {
        this.isRequired = isRequired;
    }

}

class MultiOptionData {
    int id;// in case of checkbox since they donot have any relation to each
    // other
    int option_id; // to categorize view distinguish checkboxes
    int optionTypeId;
    Double defaultPrice;
    String priceType;

    public MultiOptionData(int id, int option_id, int optionTypeId,
                           Double defaultPrice, String priceType) {
        super();
        this.id = id;
        this.option_id = option_id;
        this.optionTypeId = optionTypeId;
        this.defaultPrice = defaultPrice;
        this.priceType = priceType;
    }

    public MultiOptionData(int optionTypeId, Double defaultPrice,
                           String priceType) {
        super();
        this.optionTypeId = optionTypeId;
        this.defaultPrice = defaultPrice;
        this.priceType = priceType;
    }

    public MultiOptionData(int id, int optionTypeId, Double defaultPrice,
                           String priceType) { // in
        // case
        // of
        // checkbox
        super();
        this.id = id;
        this.optionTypeId = optionTypeId;
        this.defaultPrice = defaultPrice;
        this.priceType = priceType;
    }

    public int getOption_id() {
        return option_id;
    }

    public void setOption_id(int option_id) {
        this.option_id = option_id;
    }

    public String getPriceType() {
        return priceType;
    }

    public void setPriceType(String priceType) {
        this.priceType = priceType;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getOptionTypeId() {
        return optionTypeId;
    }

    public void setOptionTypeId(int optionTypeId) {
        this.optionTypeId = optionTypeId;
    }

    public Double getDefaultPrice() {
        return defaultPrice;
    }

    public void setDefaultPrice(Double defaultPrice) {
        this.defaultPrice = defaultPrice;
    }

    public int getOptionId() {
        return optionTypeId;
    }

    public void setOptionId(int optionTypeId) {
        this.optionTypeId = optionTypeId;
    }

}
