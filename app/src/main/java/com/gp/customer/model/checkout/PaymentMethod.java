
package com.gp.customer.model.checkout;

import android.os.Parcel;
import android.os.Parcelable;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

import java.util.List;

public class PaymentMethod implements Parcelable {

    public static final Creator<PaymentMethod> CREATOR = new Creator<PaymentMethod>() {
        @Override
        public PaymentMethod createFromParcel(Parcel in) {
            return new PaymentMethod(in);
        }

        @Override
        public PaymentMethod[] newArray(int size) {
            return new PaymentMethod[size];
        }
    };
    @SerializedName("payment_id")
    @Expose
    private String paymentId;
    @SerializedName("company_id")
    @Expose
    private String companyId;
    @SerializedName("usergroup_ids")
    @Expose
    private String usergroupIds;
    @SerializedName("position")
    @Expose
    private String position;
    @SerializedName("status")
    @Expose
    private String status;
    @SerializedName("template")
    @Expose
    private String template;
    @SerializedName("processor_id")
    @Expose
    private String processorId;
    @SerializedName("processor_params")
    @Expose
    private String processorParams;
    @SerializedName("a_surcharge")
    @Expose
    private String aSurcharge;
    @SerializedName("p_surcharge")
    @Expose
    private String pSurcharge;
    @SerializedName("tax_ids")
    @Expose
    private String taxIds;
    @SerializedName("localization")
    @Expose
    private String localization;
    @SerializedName("payment_category")
    @Expose
    private String paymentCategory;
    @SerializedName("payment")  //  use 1 title
    @Expose
    private String payment;
    @SerializedName("description") //  use 2 description
    @Expose
    private String description;
    @SerializedName("payment_instruction") // use 3 if check true
    @Expose
    private String instructions;
    @SerializedName("surcharge_title")
    @Expose
    private String surchargeTitle;
    @SerializedName("lang_code")
    @Expose
    private String langCode;
    @SerializedName("processor_status")
    @Expose
    private String processorStatus;
    @SerializedName("processor_type")
    @Expose
    private Object processorType;
    @SerializedName("payment_surcharge")
    @Expose
    private double paymentSurcharge;
    @SerializedName("payment_data")
    @Expose
    private PaymentDataResponse paymentData;
    @SerializedName("payment_icon")
    @Expose
    private String paymentIcon;
    /**
     * card_number_label : Credit Card
     * card_number_placeholder : 1234
     * card_name_label : Name On Card
     * card_name_placeholder : Enter Name Here
     * card_expiry_label : Expiry Date(MM/YY)
     * card_month_placeholder : MM
     * card_year_placeholder : YY
     * card_cvv_label : CVV
     * card_cvv_placeholder : 123
     */
    @SerializedName("credit_card_fields")
    @Expose
    private CreditCardFieldsBean credit_card_fields;
    @SerializedName("formated_payment_surcharge")
    @Expose
    private String formatedPaymentSurcharge;
    @SerializedName("image")
    @Expose
    private List<Object> image = null;
    @SerializedName("inline_credit_card")
    @Expose
    private Boolean inline_credit_card;
    private boolean isSelected;
    @SerializedName("payment_processor")
    @Expose
    private String paymentProcessor;


    protected PaymentMethod(Parcel in) {
    }

    public PaymentDataResponse getPaymentData() {
        return paymentData;
    }

    public void setPaymentData(PaymentDataResponse paymentData) {
        this.paymentData = paymentData;
    }

    public boolean isSelected() {
        return isSelected;
    }

    public void setSelected(boolean selected) {
        isSelected = selected;
    }

    public String getPaymentId() {
        return paymentId;
    }

    public void setPaymentId(String paymentId) {
        this.paymentId = paymentId;
    }

    public String getCompanyId() {
        return companyId;
    }

    public void setCompanyId(String companyId) {
        this.companyId = companyId;
    }

    public String getUsergroupIds() {
        return usergroupIds;
    }

    public void setUsergroupIds(String usergroupIds) {
        this.usergroupIds = usergroupIds;
    }

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getTemplate() {
        return template;
    }

    public void setTemplate(String template) {
        this.template = template;
    }

    public String getProcessorId() {
        return processorId;
    }

    public void setProcessorId(String processorId) {
        this.processorId = processorId;
    }

    public String getProcessorParams() {
        return processorParams;
    }

    public void setProcessorParams(String processorParams) {
        this.processorParams = processorParams;
    }

    public String getASurcharge() {
        return aSurcharge;
    }

    public void setASurcharge(String aSurcharge) {
        this.aSurcharge = aSurcharge;
    }

    public String getPSurcharge() {
        return pSurcharge;
    }

    public void setPSurcharge(String pSurcharge) {
        this.pSurcharge = pSurcharge;
    }

    public String getTaxIds() {
        return taxIds;
    }

    public void setTaxIds(String taxIds) {
        this.taxIds = taxIds;
    }

    public String getLocalization() {
        return localization;
    }

    public void setLocalization(String localization) {
        this.localization = localization;
    }

    public String getPaymentCategory() {
        return paymentCategory;
    }

    public void setPaymentCategory(String paymentCategory) {
        this.paymentCategory = paymentCategory;
    }

    public String getPayment() {
        return payment;
    }

    public void setPayment(String payment) {
        this.payment = payment;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getInstructions() {
        return instructions;
    }

    public void setInstructions(String instructions) {
        this.instructions = instructions;
    }

    public String getSurchargeTitle() {
        return surchargeTitle;
    }

    public void setSurchargeTitle(String surchargeTitle) {
        this.surchargeTitle = surchargeTitle;
    }

    public String getLangCode() {
        return langCode;
    }

    public void setLangCode(String langCode) {
        this.langCode = langCode;
    }

    public String getProcessorStatus() {
        return processorStatus;
    }

    public void setProcessorStatus(String processorStatus) {
        this.processorStatus = processorStatus;
    }

    public Object getProcessorType() {
        return processorType;
    }

    public void setProcessorType(Object processorType) {
        this.processorType = processorType;
    }


    public List<Object> getImage() {
        return image;
    }

    public void setImage(List<Object> image) {
        this.image = image;
    }

    public double getPaymentSurcharge() {
        return paymentSurcharge;
    }

    public void setPaymentSurcharge(double paymentSurcharge) {
        this.paymentSurcharge = paymentSurcharge;
    }

    public String getFormatedPaymentSurcharge() {
        return formatedPaymentSurcharge;
    }

    public void setFormatedPaymentSurcharge(String formatedPaymentSurcharge) {
        this.formatedPaymentSurcharge = formatedPaymentSurcharge;
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel parcel, int i) {
    }

    public CreditCardFieldsBean getCredit_card_fields() {
        return credit_card_fields;
    }

    public void setCredit_card_fields(CreditCardFieldsBean credit_card_fields) {
        this.credit_card_fields = credit_card_fields;
    }

    public Boolean getInline_credit_card() {
        return inline_credit_card;
    }

    public void setInline_credit_card(Boolean inline_credit_card) {
        this.inline_credit_card = inline_credit_card;
    }

    public String getPaymentProcessor() {return  paymentProcessor;}

    public String getPaymentIcon(){return paymentIcon;}
}
