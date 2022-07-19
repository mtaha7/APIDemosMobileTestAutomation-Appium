package com.fawry.corp.automation.dataModels;

public class AdminDM extends MainDataModel {

    private String adminName;
    private String adminEmail;
    private String corpHostId;
    private String adminMobileNum;
    private String adminRole;
    private String adminBranch;
    private String templateName;

    public String getCorpHostId() {
        return corpHostId;
    }

    public void setCorpHostId(String corpHostId) {
        this.corpHostId = corpHostId;
    }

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

    private String fileName;

    public String getAdminName() {
        return adminName;
    }

    public void setAdminName(String adminName) {
        this.adminName = adminName;
    }

    public String getAdminEmail() {
        return adminEmail;
    }

    public void setAdminEmail(String adminEmail) {
        this.adminEmail = adminEmail;
    }

    public String getAdminMobileNum() {
        return adminMobileNum;
    }

    public void setAdminMobileNum(String adminMobileNum) {
        this.adminMobileNum = adminMobileNum;
    }

    public String getAdminRole() {
        return adminRole;
    }

    public void setAdminRole(String adminRole) {
        this.adminRole = adminRole;
    }

    public String getAdminBranch() {
        return adminBranch;
    }

    public void setAdminBranch(String adminBranch) {
        this.adminBranch = adminBranch;
    }
}
