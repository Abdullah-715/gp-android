package com.gp.customer.model;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

import java.util.ArrayList;
import java.util.List;

public class ProductOption {

    @SerializedName("option_id")
    @Expose
    private String optionId;
    @SerializedName("product_id")
    @Expose
    private String productId;
    @SerializedName("company_id")
    @Expose
    private String companyId;
    @SerializedName("option_type")
    @Expose
    private String optionType;
    @SerializedName("inventory")
    @Expose
    private String inventory;
    @SerializedName("regexp")
    @Expose
    private String regexp;
    @SerializedName("required")
    @Expose
    private String required;
    @SerializedName("multiupload")
    @Expose
    private String multiupload;
    @SerializedName("allowed_extensions")
    @Expose
    private String allowedExtensions;
    @SerializedName("max_file_size")
    @Expose
    private String maxFileSize;
    @SerializedName("missing_variants_handling")
    @Expose
    private String missingVariantsHandling;
    @SerializedName("status")
    @Expose
    private String status;
    @SerializedName("position")
    @Expose
    private String position;
    @SerializedName("value")
    @Expose
    private String value;
    @SerializedName("option_name")
    @Expose
    private String optionName;
    @SerializedName("option_text")
    @Expose
    private String optionText;
    @SerializedName("description")
    @Expose
    private String description;
    @SerializedName("inner_hint")
    @Expose
    private String innerHint;
    @SerializedName("incorrect_message")
    @Expose
    private String incorrectMessage;
    @SerializedName("comment")
    @Expose
    private String comment;
    @SerializedName("variants")
    @Expose
    private List<Variant> variants = null;

    @SerializedName("configured")
    @Expose
    private boolean isConfigured;

    public String getOptionId() {
        if (optionId != null && optionId.contains(".")) {
            String[] parts = optionId.split("\\.");
            if (parts.length > 0) {
                return parts[0];
            }
        }
        return optionId;
    }

    public void setOptionId(String optionId) {
        this.optionId = optionId;
    }

    public String getProductId() {
        return productId;
    }

    public void setProductId(String productId) {
        this.productId = productId;
    }

    public String getCompanyId() {
        return companyId;
    }

    public void setCompanyId(String companyId) {
        this.companyId = companyId;
    }

    public String getOptionType() {
        return optionType;
    }

    public void setOptionType(String optionType) {
        this.optionType = optionType;
    }

    public String getInventory() {
        return inventory;
    }

    public void setInventory(String inventory) {
        this.inventory = inventory;
    }

    public String getRegexp() {
        return regexp;
    }

    public void setRegexp(String regexp) {
        this.regexp = regexp;
    }

    public String getRequired() {
        return required;
    }

    public void setRequired(String required) {
        this.required = required;
    }

    public String getMultiupload() {
        return multiupload;
    }

    public void setMultiupload(String multiupload) {
        this.multiupload = multiupload;
    }

    public String getAllowedExtensions() {
        return allowedExtensions;
    }

    public void setAllowedExtensions(String allowedExtensions) {
        this.allowedExtensions = allowedExtensions;
    }

    public String getMaxFileSize() {
        return maxFileSize;
    }

    public void setMaxFileSize(String maxFileSize) {
        this.maxFileSize = maxFileSize;
    }

    public String getMissingVariantsHandling() {
        return missingVariantsHandling;
    }

    public void setMissingVariantsHandling(String missingVariantsHandling) {
        this.missingVariantsHandling = missingVariantsHandling;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    public String getValue() {
        return value;
    }

    public void setValue(String value) {
        this.value = value;
    }

    public String getOptionName() {
        return optionName;
    }

    public void setOptionName(String optionName) {
        this.optionName = optionName;
    }

    public String getOptionText() {
        return optionText;
    }

    public void setOptionText(String optionText) {
        this.optionText = optionText;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getInnerHint() {
        return innerHint;
    }

    public void setInnerHint(String innerHint) {
        this.innerHint = innerHint;
    }

    public String getIncorrectMessage() {
        return incorrectMessage;
    }

    public void setIncorrectMessage(String incorrectMessage) {
        this.incorrectMessage = incorrectMessage;
    }

    public String getComment() {
        return comment;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }

    public List<Variant> getVariants() {
        if (variants == null)
            return new ArrayList<Variant>();
        return variants;
    }

    public void setVariants(List<Variant> variants) {
        this.variants = variants;
    }

    public boolean isConfigured() {
        return isConfigured;
    }

    public void setConfigured(boolean configured) {
        isConfigured = configured;
    }
}