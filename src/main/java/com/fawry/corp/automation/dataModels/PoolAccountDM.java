package com.fawry.corp.automation.dataModels;

public class PoolAccountDM extends MainDataModel {


    private String accountNum;
    private String categoryCode;
    private String branchAddress;
    private String thresholdAmount;
    private String ceilingAmount;
    private String notificationSMS;
    private String notificationEmail;
    private String dailyCredit;
    private String dailyDebit;
    private String monthlyCredit;
    private String monthlyDebit;
    private String balance;
    private String bankAccount;
    private String fromAccount;
    private String toAccount;
    private String intermediateAccount;
    private String amount;
    private String generatedCode;
    private String requestInitialStatus;
    private String requestFinalStatus;

    public String getRequestFinalStatus() {
        return requestFinalStatus;
    }

    public void setRequestFinalStatus(String requestFinalStatus) {
        this.requestFinalStatus = requestFinalStatus;
    }

    public String getRequestInitialStatus() {
        return requestInitialStatus;
    }

    public void setRequestInitialStatus(String requestInitialStatus) {
        this.requestInitialStatus = requestInitialStatus;
    }

    public String getGeneratedCode() {
        return generatedCode;
    }

    public void setGeneratedCode(String generatedCode) {
        this.generatedCode = generatedCode;
    }

    public String getAccountNum() {
        return accountNum;
    }

    public void setAccountNum(String accountNum) {
        this.accountNum = accountNum;
    }

    public String getCategoryCode() {
        return categoryCode;
    }

    public void setCategoryCode(String categoryCode) {
        this.categoryCode = categoryCode;
    }

    public String getBranchAddress() {
        return branchAddress;
    }

    public void setBranchAddress(String branchAddress) {
        this.branchAddress = branchAddress;
    }

    public String getThresholdAmount() {
        return thresholdAmount;
    }

    public void setThresholdAmount(String thresholdAmount) {
        this.thresholdAmount = thresholdAmount;
    }

    public String getCeilingAmount() {
        return ceilingAmount;
    }

    public void setCeilingAmount(String ceilingAmount) {
        this.ceilingAmount = ceilingAmount;
    }

    public String getNotificationSMS() {
        return notificationSMS;
    }

    public void setNotificationSMS(String notificationSMS) {
        this.notificationSMS = notificationSMS;
    }

    public String getNotificationEmail() {
        return notificationEmail;
    }

    public void setNotificationEmail(String notificationEmail) {
        this.notificationEmail = notificationEmail;
    }

    public String getDailyCredit() {
        return dailyCredit;
    }

    public void setDailyCredit(String dailyCredit) {
        this.dailyCredit = dailyCredit;
    }

    public String getDailyDebit() {
        return dailyDebit;
    }

    public void setDailyDebit(String dailyDebit) {
        this.dailyDebit = dailyDebit;
    }

    public String getMonthlyCredit() {
        return monthlyCredit;
    }

    public void setMonthlyCredit(String monthlyCredit) {
        this.monthlyCredit = monthlyCredit;
    }

    public String getMonthlyDebit() {
        return monthlyDebit;
    }

    public void setMonthlyDebit(String monthlyDebit) {
        this.monthlyDebit = monthlyDebit;
    }

    public String getBalance() {
        return balance;
    }

    public void setBalance(String balance) {
        this.balance = balance;
    }

    public String getBankAccount() {
        return bankAccount;
    }

    public void setBankAccount(String bankAccount) {
        this.bankAccount = bankAccount;
    }

    public String getFromAccount() {
        return fromAccount;
    }

    public void setFromAccount(String fromAccount) {
        this.fromAccount = fromAccount;
    }

    public String getToAccount() {
        return toAccount;
    }

    public void setToAccount(String toAccount) {
        this.toAccount = toAccount;
    }

    public String getIntermediateAccount() {
        return intermediateAccount;
    }

    public void setIntermediateAccount(String intermediateAccount) {
        this.intermediateAccount = intermediateAccount;
    }

    public String getAmount() {
        return amount;
    }

    public void setAmount(String amount) {
        this.amount = amount;
    }
}
