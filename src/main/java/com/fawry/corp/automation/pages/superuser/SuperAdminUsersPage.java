package com.fawry.corp.automation.pages.superuser;

import com.fawry.corp.automation.constants.GeneralConstants;
import com.fawry.corp.automation.dataModels.AdminDM;
import com.fawry.corp.automation.dataModels.BranchDM;
import com.fawry.corp.automation.pages.MainPage;
import com.fawry.corp.automation.utils.Log;
import com.paulhammant.ngwebdriver.NgWebDriver;
import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.util.ArrayList;
import java.util.List;


public class SuperAdminUsersPage extends MainPage {
    @FindBy(xpath = "//span[text()=' CREATE ADMIN ']/parent::button")
    public WebElement createAdminBtn;
    @FindBy(xpath = "//span[contains(text(),'CREATE ADMIN BULK')]/parent::button")
    public WebElement createAdminBulkBtn;
    @FindBy(xpath = "//mat-panel-title[contains(text(),'Search')]/parent::span")
    public WebElement searchBar;
    @FindBy(xpath = "//input[@placeholder='Email']")
    public WebElement searchBarEmailFld;
    @FindBy(xpath = "//mat-select[@placeholder='Portal Access']")
    public WebElement searchBarPortalAccessDropDownMenu;
    @FindBy(xpath = "//mat-select[@placeholder='Account Status']")
    public WebElement searchBarAccountStatusDropDownMenu;
    @FindBy(xpath = "//input[@placeholder='Name']")
    public WebElement searchBarNameFld;
    @FindBy(xpath = "//input[@placeholder='Mobile No']")
    public WebElement searchBarMobileNumFld;
    @FindBy(xpath = "//input[@placeholder='Branch Name']")
    public WebElement searchBarBranchNameFld;
    @FindBy(xpath = "//span[contains(text(),'Search')]/parent::button")
    public WebElement searchAdminBtn;
    @FindBy(id = "viewEditAdminUser-userName")
    public WebElement adminNameFld;
    @FindBy(id = "viewEditAdminUser-userEmail")
    public WebElement adminEmailFld;
    @FindBy(id = "viewEditAdminUser-userPhone")
    public WebElement adminMobileNumFld;
    @FindBy(id = "viewEditAdminUser-")
    public WebElement adminRoleDropDownMenu;
    @FindBy(id = "viewEditAdminUser-userBranch")
    public WebElement adminBranchDropDownMenu;
    @FindBy(id = "viewEditAdminUser-submit")
    public WebElement createOrUpdateBtn;
    @FindBy(id = "viewEditAdminUser-userName-required")
    public WebElement adminNameIsRequiredErrorMsg;
    @FindBy(id = "viewEditAdminUser-requiredEmailOrMobile")
    public WebElement emailOrMobileIsRequiredErrorMsg;
    @FindBy(id = "viewEditAdminUser-userRole-requitred")
    public WebElement roleIsRequiredErrorMsg;
    @FindBy(id = "viewEditAdminUser-userBranch-required")
    public WebElement branchIsRequiredErrorMsg;
    @FindBy(id = "ConfirmDialogTemplate-ok")
    public WebElement okBtn;
    @FindBy(id = "ConfirmDialogTemplate-cancel")
    public WebElement cancelBtn;

    //invoke parent's constructor
    public SuperAdminUsersPage(WebDriver driver, NgWebDriver ngWebDriver) {
        super(driver, ngWebDriver);
    }

//    list page's actions

    public String validateAdminsCreationRole() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, 10);
            wait.until(ExpectedConditions.visibilityOf(createAdminBtn));
        } catch (Exception e) {
            Log.error("Error occured in " + new Object() {
            }
                    .getClass().getName() + "." + new Object() {
            }
                    .getClass()
                    .getEnclosingMethod()
                    .getName(), e);
            return GeneralConstants.FAILED;
        }
        return GeneralConstants.SUCCESS;
    }

    public String selectSpecificAdminInSearchResults(AdminDM adminDM) {
        try {
            WebDriverWait wait = new WebDriverWait(driver, 10);
            wait.until(ExpectedConditions
                    .visibilityOfElementLocated(By.xpath("//*[contains(@class,'column-name')]/p[contains(text(),'" + adminDM.getAdminName() + "')]"))).click();
        } catch (Exception e) {
            Log.error("Error occured in " + new Object() {
            }
                    .getClass().getName() + "." + new Object() {
            }
                    .getClass()
                    .getEnclosingMethod()
                    .getName(), e);
            return GeneralConstants.FAILED;
        }
        return GeneralConstants.SUCCESS;
    }

    public String updateAdminDetails(AdminDM adminDM) {
        try {
            WebDriverWait wait = new WebDriverWait(driver, 10);
            wait.until(ExpectedConditions.visibilityOf(adminMobileNumFld)).clear();
            if (adminDM.getAdminMobileNum().equalsIgnoreCase(GeneralConstants.RANDOM)) {
                setTextValue(adminMobileNumFld, GeneralConstants.MOBILE_KEY + randomMobile);
                adminDM.setAdminMobileNum(GeneralConstants.MOBILE_KEY + randomMobile);
            } else {
                setTextValue(adminMobileNumFld, adminDM.getAdminMobileNum());
            }
            createOrUpdateBtn.click();
            wait.until(ExpectedConditions.visibilityOf(okBtn)).click();
        } catch (Exception e) {
            Log.error("Error occured in " + new Object() {
            }
                    .getClass().getName() + "." + new Object() {
            }
                    .getClass()
                    .getEnclosingMethod()
                    .getName(), e);
            return GeneralConstants.FAILED;
        }
        return GeneralConstants.SUCCESS;
    }

    public String checkAdminInSearchResults(AdminDM adminDM) {
        try {
            WebDriverWait wait = new WebDriverWait(driver, 10);
            wait.until(ExpectedConditions
                    .visibilityOfElementLocated(By.xpath("//*[contains(@class,'column-name')]/p[contains(text(),'" + adminDM.getAdminName() + "')]")));
        } catch (Exception e) {
            Log.error("Error occured in " + new Object() {
            }
                    .getClass().getName() + "." + new Object() {
            }
                    .getClass()
                    .getEnclosingMethod()
                    .getName(), e);
            return GeneralConstants.FAILED;
        }
        return GeneralConstants.SUCCESS;
    }

    public String checkUpdatedAdminInSearchResults(AdminDM adminDM) {
        try {
            WebDriverWait wait = new WebDriverWait(driver, 10);
            wait.until(ExpectedConditions
                    .visibilityOfElementLocated(By.xpath("//*[contains(@class,'column-mobileNo')]/p[contains(text(),'" + adminDM.getAdminMobileNum() + "')]")));
        } catch (Exception e) {
            Log.error("Error occured in " + new Object() {
            }
                    .getClass().getName() + "." + new Object() {
            }
                    .getClass()
                    .getEnclosingMethod()
                    .getName(), e);
            return GeneralConstants.FAILED;
        }
        return GeneralConstants.SUCCESS;
    }

    public String validateMandatoryFields(AdminDM adminDM) {
        WebDriverWait wait = new WebDriverWait(driver, 10);
        wait.until(ExpectedConditions.visibilityOf(createAdminBtn)).click();
        List<WebElement> webElementList = new ArrayList();
        webElementList.add(adminNameFld);
        webElementList.add(adminRoleDropDownMenu);
        webElementList.add(adminBranchDropDownMenu);
        String value;
        for (WebElement element : webElementList) {
            value = element.getAttribute("aria-required");
            if (value.equalsIgnoreCase("true"))
                continue;
            else
                return GeneralConstants.FAILED;
        }
        return GeneralConstants.SUCCESS;
    }

    public String addNewAdminDetails(AdminDM adminDM) {
        try {
            WebDriverWait wait = new WebDriverWait(driver, 60);
            wait.until(ExpectedConditions.visibilityOf(adminNameFld));
            Log.info("Insert Admin adminDM");
            if (adminDM.getAdminName().equalsIgnoreCase(GeneralConstants.RANDOM)) {
                setTextValue(adminNameFld, adminDM.getAdminName() + randomName);
                adminDM.setAdminName(adminDM.getAdminName() + randomName);
            } else if (adminDM.getAdminName().isEmpty()) {
                adminNameFld.sendKeys(Keys.RETURN);
                return wait.until(ExpectedConditions.visibilityOf(adminNameIsRequiredErrorMsg)).getText().trim();
            } else {
                setTextValue(adminNameFld, adminDM.getAdminName());
            }
            if (adminDM.getAdminEmail().equalsIgnoreCase(GeneralConstants.RANDOM)) {
                setTextValue(adminEmailFld, adminDM.getAdminEmail() + timestamp + GeneralConstants.EMAIL_DOMAIN);
                adminDM.setAdminEmail(adminDM.getAdminEmail() + timestamp + GeneralConstants.EMAIL_DOMAIN);
            } else if (adminDM.getAdminEmail().isEmpty() && adminDM.getAdminMobileNum().isEmpty()) {
                adminEmailFld.sendKeys(Keys.RETURN);
                return wait.until(ExpectedConditions.visibilityOf(emailOrMobileIsRequiredErrorMsg)).getText().trim();
            } else {
                setTextValue(adminEmailFld, adminDM.getAdminEmail());
            }
            if (adminDM.getAdminMobileNum().equalsIgnoreCase(GeneralConstants.RANDOM)) {
                setTextValue(adminMobileNumFld, GeneralConstants.MOBILE_KEY + randomMobile);
                adminDM.setAdminMobileNum(GeneralConstants.MOBILE_KEY + randomMobile);
            } else if (adminDM.getAdminMobileNum().isEmpty() && adminDM.getAdminEmail().isEmpty()) {
                adminMobileNumFld.sendKeys(Keys.RETURN);
                return wait.until(ExpectedConditions.visibilityOf(emailOrMobileIsRequiredErrorMsg)).getText().trim();
            } else {
                setTextValue(adminMobileNumFld, adminDM.getAdminMobileNum());
            }
            if (!adminDM.getAdminRole().isEmpty()) {
                selectMatOptionByDisplayedText(adminRoleDropDownMenu, adminDM.getAdminRole());
            } else if (adminDM.getAdminRole().isEmpty() && !adminDM.getAdminBranch().isEmpty()) {
                createOrUpdateBtn.click();
                return wait.until(ExpectedConditions.visibilityOf(roleIsRequiredErrorMsg)).getText().trim();
            }
            if (!adminDM.getAdminBranch().isEmpty()) {
                selectMatOptionByDisplayedText(adminBranchDropDownMenu, adminDM.getAdminBranch());
            } else if (adminDM.getAdminBranch().isEmpty() && !adminDM.getAdminRole().isEmpty()) {
                createOrUpdateBtn.click();
                return wait.until(ExpectedConditions.visibilityOf(branchIsRequiredErrorMsg)).getText().trim();
            }
            createOrUpdateBtn.click();
            wait.until(ExpectedConditions.visibilityOf(okBtn)).click();
        } catch (Exception e) {
            Log.error("Error occurred in " + new Object() {
            }
                    .getClass().getName() + "." + new Object() {
            }
                    .getClass()
                    .getEnclosingMethod()
                    .getName(), e);
            return GeneralConstants.FAILED;
        }
        return GeneralConstants.SUCCESS;
    }

    public String searchAdminInSearchResults(AdminDM adminDM) {
        try {
            WebDriverWait wait = new WebDriverWait(driver, 10);
            wait.until(ExpectedConditions
                    .visibilityOf(searchBar)).click();
            wait.until(ExpectedConditions
                    .visibilityOfAllElements(searchBarNameFld, searchBarEmailFld, searchBarMobileNumFld, searchBarPortalAccessDropDownMenu, searchBarAccountStatusDropDownMenu, searchBarBranchNameFld));
            setTextValue(searchBarNameFld, adminDM.getAdminName());
            searchAdminBtn.click();
        } catch (Exception e) {
            Log.error("Error occured in " + new Object() {
            }
                    .getClass().getName() + "." + new Object() {
            }
                    .getClass()
                    .getEnclosingMethod()
                    .getName(), e);
            return GeneralConstants.FAILED;
        }
        return GeneralConstants.SUCCESS;
    }

    public String navigateToAddAdminByBatchPage() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, 10);
            wait.until(ExpectedConditions.elementToBeClickable(createAdminBulkBtn)).click();
        } catch (Exception e) {
            Log.error("Error occured in " + new Object() {
            }
                    .getClass().getName() + "." + new Object() {
            }
                    .getClass()
                    .getEnclosingMethod()
                    .getName(), e);
            return GeneralConstants.FAILED;
        }
        return GeneralConstants.SUCCESS;
    }
}
