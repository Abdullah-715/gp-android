package com.gp.customer.model.product;

import java.util.List;

public class VarientFeatureVarient {


    /**
     * feature_id : 549
     * feature_style : dropdown
     * position : 10
     * purpose : group_variation_catalog_item
     * display_on_catalog : Y
     * description : Colour
     * prefix :
     * suffix :
     * purpose_position : 1
     * variant : Silver
     * variant_id : 1226
     * variant_position : 0
     * variants : [{"feature_id":"549","purpose":"group_variation_catalog_item","variant":"Charcoal","variant_id":"1282","product_id":"11748"},{"feature_id":"549","purpose":"group_variation_catalog_item","variant":"Silver","variant_id":"1226","product_id":"11747"},{"feature_id":"549","purpose":"group_variation_catalog_item","variant":"Teal","variant_id":"1225","product_id":"11749"}]
     */

    private String feature_id;
    private String feature_style;
    private String position;
    private String purpose;
    private String display_on_catalog;
    private String description;
    private String prefix;
    private String suffix;
    private String purpose_position;
    private String variant;
    private String variant_id;
    private String variant_position;
    private boolean isSelected;
    private List<VariantsBean> variants;

    public boolean isSelected() {
        return isSelected;
    }

    public void setSelected(boolean selected) {
        isSelected = selected;
    }

    public String getFeature_id() {
        return feature_id;
    }

    public void setFeature_id(String feature_id) {
        this.feature_id = feature_id;
    }

    public String getFeature_style() {
        return feature_style;
    }

    public void setFeature_style(String feature_style) {
        this.feature_style = feature_style;
    }

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    public String getPurpose() {
        return purpose;
    }

    public void setPurpose(String purpose) {
        this.purpose = purpose;
    }

    public String getDisplay_on_catalog() {
        return display_on_catalog;
    }

    public void setDisplay_on_catalog(String display_on_catalog) {
        this.display_on_catalog = display_on_catalog;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getPrefix() {
        return prefix;
    }

    public void setPrefix(String prefix) {
        this.prefix = prefix;
    }

    public String getSuffix() {
        return suffix;
    }

    public void setSuffix(String suffix) {
        this.suffix = suffix;
    }

    public String getPurpose_position() {
        return purpose_position;
    }

    public void setPurpose_position(String purpose_position) {
        this.purpose_position = purpose_position;
    }

    public String getVariant() {
        return variant;
    }

    public void setVariant(String variant) {
        this.variant = variant;
    }

    public String getVariant_id() {
        return variant_id;
    }

    public void setVariant_id(String variant_id) {
        this.variant_id = variant_id;
    }

    public String getVariant_position() {
        return variant_position;
    }

    public void setVariant_position(String variant_position) {
        this.variant_position = variant_position;
    }

    public List<VariantsBean> getVariants() {
        return variants;
    }

    public void setVariants(List<VariantsBean> variants) {
        this.variants = variants;
    }

    public static class VariantsBean {
        /**
         * feature_id : 549
         * purpose : group_variation_catalog_item
         * variant : Charcoal
         * variant_id : 1282
         * product_id : 11748
         */

        private String feature_id;
        private String purpose;
        private String variant;
        private String variant_id;
        private String product_id;

        public String getFeature_id() {
            return feature_id;
        }

        public void setFeature_id(String feature_id) {
            this.feature_id = feature_id;
        }

        public String getPurpose() {
            return purpose;
        }

        public void setPurpose(String purpose) {
            this.purpose = purpose;
        }

        public String getVariant() {
            return variant;
        }

        public void setVariant(String variant) {
            this.variant = variant;
        }

        public String getVariant_id() {
            return variant_id;
        }

        public void setVariant_id(String variant_id) {
            this.variant_id = variant_id;
        }

        public String getProduct_id() {
            return product_id;
        }

        public void setProduct_id(String product_id) {
            this.product_id = product_id;
        }
    }
}