package com.gp.customer.model;


import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public class Variant {

    @SerializedName("variant_id")
    @Expose
    private String variantId;
    @SerializedName("option_id")
    @Expose
    private String optionId;
    @SerializedName("position")
    @Expose
    private String position;
    @SerializedName("modifier")
    @Expose
    private String modifier;
    @SerializedName("modifier_type")
    @Expose
    private String modifierType;
    @SerializedName("weight_modifier")
    @Expose
    private String weightModifier;
    @SerializedName("weight_modifier_type")
    @Expose
    private String weightModifierType;
    @SerializedName("point_modifier")
    @Expose
    private String pointModifier;
    @SerializedName("point_modifier_type")
    @Expose
    private String pointModifierType;
    @SerializedName("variant_name")
    @Expose
    private String variantName;
    //    @SerializedName("image_pair")
//    @Expose
//    private List<Object> imagePair = null;
    @SerializedName("format_modifier")
    @Expose
    private String formatmodifier;

    public String getVariantId() {
        return variantId;
    }

    public void setVariantId(String variantId) {
        this.variantId = variantId;
    }

    public String getOptionId() {
        return optionId;
    }

    public void setOptionId(String optionId) {
        this.optionId = optionId;
    }

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    public String getModifier() {
        return modifier;
    }

    public void setModifier(String modifier) {
        this.modifier = modifier;
    }

    public String getModifierType() {
        return modifierType;
    }

    public void setModifierType(String modifierType) {
        this.modifierType = modifierType;
    }

    public String getWeightModifier() {
        return weightModifier;
    }

    public void setWeightModifier(String weightModifier) {
        this.weightModifier = weightModifier;
    }

    public String getWeightModifierType() {
        return weightModifierType;
    }

    public void setWeightModifierType(String weightModifierType) {
        this.weightModifierType = weightModifierType;
    }

    public String getPointModifier() {
        return pointModifier;
    }

    public void setPointModifier(String pointModifier) {
        this.pointModifier = pointModifier;
    }

    public String getPointModifierType() {
        return pointModifierType;
    }

    public void setPointModifierType(String pointModifierType) {
        this.pointModifierType = pointModifierType;
    }

    public String getVariantName() {
        if (variantName == null)
            return "";
        return variantName;
    }

    public void setVariantName(String variantName) {
        this.variantName = variantName;
    }

//    public List<Object> getImagePair() {
//        return imagePair;
//    }

//    public void setImagePair(List<Object> imagePair) {
//        this.imagePair = imagePair;
//    }

    public String getFormatmodifier() {
        return formatmodifier;
    }

    public void setFormatmodifier(String formatmodifier) {
        this.formatmodifier = formatmodifier;
    }

}