package com.fawry.corp.automation.pages.superuser;

import com.fawry.corp.automation.constants.GeneralConstants;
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


public class SuperBranchesPage extends MainPage {
    @FindBy(xpath = "//span[contains(text(),'NEW BRANCH')]/parent::button")
    public WebElement newBranchBtn;
    @FindBy(xpath = "//mat-panel-title[contains(text(),'Search')]/parent::span")
    public WebElement searchBar;
    @FindBy(xpath = "//input[@placeholder='Name']")
    public WebElement searchBarNameFld;
    @FindBy(xpath = "//input[@placeholder='Address']")
    public WebElement searchBarAddressFld;
    @FindBy(xpath = "//input[@placeholder='Code']")
    public WebElement searchBarCodeFld;
    @FindBy(xpath = "//span[contains(text(),'Search')]/parent::button")
    public WebElement searchBranchBtn;
    @FindBy(id = "viewEditBranch-name")
    public WebElement branchNameFld;
    @FindBy(id = "viewEditBranch-address")
    public WebElement branchAddressFld;
    @FindBy(id = "viewEditBranch-code")
    public WebElement branchCodeFld;
    @FindBy(id = "viewEditAdminUser-submit")
    public WebElement createOrUpdateBtn;
    @FindBy(id = "ConfirmDialogTemplate-ok")
    public WebElement okBtn;
    @FindBy(id = "ConfirmDialogTemplate-cancel")
    public WebElement cancelBtn;
    @FindBy(id = "viewEditBranch-name-required")
    public WebElement branchNameIsRequiredErrorMsg;
    @FindBy(id = "viewEditBranch-code-required")
    public WebElement branchCodeIsRequiredErrorMsg;

    //invoke parent's constructor
    public SuperBranchesPage(WebDriver driver, NgWebDriver ngWebDriver) {
        super(driver, ngWebDriver);
    }

//    list page's actions

    public String validateBranchesCreationRole() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, 10);
            wait.until(ExpectedConditions.visibilityOf(newBranchBtn));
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

    public String selectSpecificBranchInSearchResults(BranchDM branchDM) {
        try {
            WebDriverWait wait = new WebDriverWait(driver, 10);
            wait.until(ExpectedConditions
                    .visibilityOfElementLocated(By.xpath("//*[contains(@class,'column-code')]/p[contains(text(),'" + branchDM.getBranchCode() + "')]"))).click();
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

    public String updateBranchDetails(BranchDM branchDM) {
        try {
            WebDriverWait wait = new WebDriverWait(driver, 10);
            wait.until(ExpectedConditions.visibilityOf(branchAddressFld)).clear();
            if (branchDM.getBranchAddress().equalsIgnoreCase(GeneralConstants.RANDOM)) {
                setTextValue(branchAddressFld, branchDM.getBranchAddress() + randomName);
                branchDM.setBranchAddress(branchDM.getBranchAddress() + randomName);
            } else {
                setTextValue(branchAddressFld, branchDM.getBranchAddress());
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

    public String checkUpdatedBranchInSearchResults(BranchDM branchDM) {
        try {
            WebDriverWait wait = new WebDriverWait(driver, 10);
            wait.until(ExpectedConditions
                    .visibilityOfElementLocated(By.xpath("//*[contains(@class,'column-address')]/p[contains(text(),'" + branchDM.getBranchAddress() + "')]")));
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

    public String checkBranchInSearchResults(BranchDM branchDM) {
        try {
            WebDriverWait wait = new WebDriverWait(driver, 10);
            wait.until(ExpectedConditions
                    .visibilityOfElementLocated(By.xpath("//*[contains(@class,'column-code')]/p[contains(text(),'" + branchDM.getBranchCode() + "')]")));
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

    public String validateMandatoryFields(BranchDM branchDM) {
        WebDriverWait wait = new WebDriverWait(driver, 10);
        wait.until(ExpectedConditions.visibilityOf(newBranchBtn)).click();
        List<WebElement> webElementList = new ArrayList();
        webElementList.add(branchNameFld);
        webElementList.add(branchCodeFld);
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

    public String addNewBranchDetails(BranchDM branchDM) {
        try {
            WebDriverWait wait = new WebDriverWait(driver, 60);
            wait.until(ExpectedConditions.visibilityOf(newBranchBtn)).click();
            wait.until(ExpectedConditions.visibilityOf(branchNameFld));
            Log.info("Insert Branch branchDM");
            if (branchDM.getBranchName().equalsIgnoreCase(GeneralConstants.RANDOM)) {
                setTextValue(branchNameFld, branchDM.getBranchName() + randomPhone);
                branchDM.setBranchName(branchDM.getBranchName() + randomPhone);
            } else if (branchDM.getBranchName().isEmpty()) {
                branchNameFld.sendKeys(Keys.RETURN);
                return wait.until(ExpectedConditions.visibilityOf(branchNameIsRequiredErrorMsg)).getText().trim();
            } else {
                setTextValue(branchNameFld, branchDM.getBranchName());
            }
            if (branchDM.getBranchCode().equalsIgnoreCase(GeneralConstants.RANDOM)) {
                setTextValue(branchCodeFld, branchDM.getBranchCode() + randomPhone);
                branchDM.setBranchCode(branchDM.getBranchCode() + randomPhone);
            } else if (branchDM.getBranchCode().isEmpty()) {
                branchCodeFld.sendKeys(Keys.RETURN);
                return wait.until(ExpectedConditions.visibilityOf(branchCodeIsRequiredErrorMsg)).getText().trim();
            } else {
                setTextValue(branchCodeFld, branchDM.getBranchCode());
            }
            if (branchDM.getBranchAddress().equalsIgnoreCase(GeneralConstants.RANDOM)) {
                setTextValue(branchAddressFld, branchDM.getBranchAddress() + randomName);
                branchDM.setBranchAddress(branchDM.getBranchAddress() + randomName);
            } else {
                setTextValue(branchAddressFld, branchDM.getBranchAddress());
            }
            createOrUpdateBtn.click();
            wait.until(ExpectedConditions.visibilityOf(okBtn)).click();
            wait.until(ExpectedConditions.elementToBeClickable(newBranchBtn));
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

    public String validateBranchCodeUniqueness(BranchDM branchDM) {
        String errorsMessage;
        try {
            WebDriverWait wait = new WebDriverWait(driver, 10);
            wait.until(ExpectedConditions.alertIsPresent());
            Alert alert = driver.switchTo().alert();
            errorsMessage = alert.getText();
            alert.accept();
        } catch (Exception e) {
            return GeneralConstants.FAILED;
        }
        return errorsMessage;
    }

    public String searchBranchInSearchResults(BranchDM branchDM) {
        try {
            WebDriverWait wait = new WebDriverWait(driver, 10);
            wait.until(ExpectedConditions
                    .visibilityOf(searchBar)).click();
            wait.until(ExpectedConditions
                    .visibilityOfAllElements(searchBarNameFld, searchBarCodeFld, searchBarAddressFld));
            setTextValue(searchBarCodeFld, branchDM.getBranchCode());
            searchBranchBtn.click();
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
