package com.fawry.corp.automation.dataModels;

public class LinkCardDM extends MainDataModel {


    private String code;
    private String firstName;
    private String lastName;
    private String mobileNum;
    private String email;
    private String nationalId;
    private String accountType;
    private String cardNum;
    private String requestInitialStatus;
    private String requestFinalStatus;
    private String templateName;
    private String fileName;

    public String getTemplateName() {
        return templateName;
    }

    public void setTemplateName(String templateName) {
        this.templateName = templateName;
    }

    public String getFileName() {
        return fileName;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    public String getRequestInitialStatus() {
        return requestInitialStatus;
    }

    public void setRequestInitialStatus(String requestInitialStatus) {
        this.requestInitialStatus = requestInitialStatus;
    }

    public String getRequestFinalStatus() {
        return requestFinalStatus;
    }

    public void setRequestFinalStatus(String requestFinalStatus) {
        this.requestFinalStatus = requestFinalStatus;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getMobileNum() {
        return mobileNum;
    }

    public void setMobileNum(String mobileNum) {
        this.mobileNum = mobileNum;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getNationalId() {
        return nationalId;
    }

    public void setNationalId(String nationalId) {
        this.nationalId = nationalId;
    }

    public String getAccountType() {
        return accountType;
    }

    public void setAccountType(String accountType) {
        this.accountType = accountType;
    }

    public String getCardNum() {
        return cardNum;
    }

    public void setCardNum(String cardNum) {
        this.cardNum = cardNum;
    }
}
