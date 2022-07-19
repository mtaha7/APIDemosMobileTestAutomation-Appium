package com.fawry.corp.automation.pages.otherusers;

import com.fawry.corp.automation.constants.GeneralConstants;
import com.fawry.corp.automation.dataModels.LoanDisbursementDM;
import com.fawry.corp.automation.pages.MainPage;
import com.fawry.corp.automation.utils.Log;
import com.paulhammant.ngwebdriver.NgWebDriver;
import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;


public class OtherLoanDisbursementPage extends MainPage {

    @FindBy(xpath = "//mat-panel-title[contains(text(),'Search')]/ancestor::*[@role='button']")
    public WebElement searchBar;
    @FindBy(xpath = "//input[@placeholder='Sheet name' or @placeholder='Sheet Name']")
    public WebElement searchBarSheetNameFld;
    @FindBy(xpath = "//mat-select[@placeholder='Review Status']")
    public WebElement reviewStatusDropDownMenu;
    @FindBy(xpath = "//mat-select[@placeholder='Payroll Status']")
    public WebElement payrollStatusDropDownMenu;
    @FindBy(xpath = "//span[contains(text(),'Search')]/parent::button")
    public WebElement searchRequestBtn;
    @FindBy(xpath = "//span[contains(text(),'ACCEPT')]/parent::button")
    public WebElement acceptRequestBtn;
    @FindBy(xpath = "//span[contains(text(),'REJECT')]/parent::button")
    public WebElement rejectRequestBtn;
    @FindBy(xpath = "//span[contains(text(),'RETURN')]/parent::button")
    public WebElement returnForUpdateRequestBtn;
    @FindBy(xpath = "//span[contains(text(),'ok')]/parent::button")
    public WebElement requestPopUpDialogOkBtn;
    @FindBy(xpath = "//textarea[@name='reason']")
    public WebElement rejectionOrReturnForUpdateReasonFld;
    @FindBy(xpath = "//span[contains(text(),'Submit')]/parent::button")
    public WebElement submitBtn;


    //invoke parent's constructor
    public OtherLoanDisbursementPage(WebDriver driver, NgWebDriver ngWebDriver) {
        super(driver, ngWebDriver);
    }

//    list page's actions

    public String searchRequestInSearchResults(LoanDisbursementDM loanDisbursementDM) {
        try {
            waitForPageToLoad();
            WebDriverWait wait = new WebDriverWait(driver, 10);
            wait.until(ExpectedConditions.visibilityOf(searchBar));
            searchBar.click();
            selectMatOptionByDisplayedText(reviewStatusDropDownMenu, loanDisbursementDM.getRequestInitialStatus());
            searchRequestBtn.click();
        } catch (Exception e) {
            Log.error("Error occured in " + new Object() {
            }.getClass().getName() + "." + new Object() {
            }.getClass().getEnclosingMethod().getName(), e);
            return GeneralConstants.FAILED;
        }
        return GeneralConstants.SUCCESS;
    }

    public String searchRequestWithBatchNameInSearchResults(LoanDisbursementDM loanDisbursementDM) {
        try {
            waitForPageToLoad();
            WebDriverWait wait = new WebDriverWait(driver, 10);
            wait.until(ExpectedConditions.visibilityOf(searchBar));
            searchBar.click();
            wait.until(ExpectedConditions.visibilityOf(searchBarSheetNameFld));
            setTextValue(searchBarSheetNameFld, loanDisbursementDM.getBatchName());
            searchRequestBtn.click();
        } catch (Exception e) {
            Log.error("Error occured in " + new Object() {
            }.getClass().getName() + "." + new Object() {
            }.getClass().getEnclosingMethod().getName(), e);
            return GeneralConstants.FAILED;
        }
        return GeneralConstants.SUCCESS;
    }

    public String checkRequestInSearchResults(LoanDisbursementDM loanDisbursementDM) {
        try {
            WebDriverWait wait = new WebDriverWait(driver, 10);
            wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath("//*[contains(@class,'reviewStatus')]/p[contains(text(),'" + loanDisbursementDM.getRequestInitialStatus() + "')]")));
        } catch (Exception e) {
            Log.error("Error occured in " + new Object() {
            }.getClass().getName() + "." + new Object() {
            }.getClass().getEnclosingMethod().getName(), e);
            return GeneralConstants.FAILED;
        }
        return GeneralConstants.SUCCESS;
    }

    public String selectLoanDisbursementRequestBySheetNameInRequestsScreen(LoanDisbursementDM loanDisbursementDM) {
        try {
            waitForPageToLoad();
            WebDriverWait wait = new WebDriverWait(driver, 10);
            jsClick(wait.ignoring(StaleElementReferenceException.class).until(ExpectedConditions.elementToBeClickable(By.xpath("//*[contains(@class,'column-payrollsheetname') or contains(@class,'column-fileName')]/p[contains(text(),'" + loanDisbursementDM.getBatchName() + "')]"))));
        } catch (Exception e) {
            Log.error("Error occured in " + new Object() {
            }.getClass().getName() + "." + new Object() {
            }.getClass().getEnclosingMethod().getName(), e);
            return GeneralConstants.FAILED;
        }
        return GeneralConstants.SUCCESS;
    }

    public String acceptRequest(LoanDisbursementDM loanDisbursementDM) {
        try {
            WebDriverWait wait = new WebDriverWait(driver, 10);
            wait.until(ExpectedConditions.elementToBeClickable(acceptRequestBtn)).click();
            waitForPageToLoad();
            wait.until(ExpectedConditions.visibilityOf(requestPopUpDialogOkBtn)).click();
            waitForPageToLoad();
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//*[contains(@class,'reviewStatus')]/p[contains(text(),'" + loanDisbursementDM.getRequestFinalStatus() + "')])[1]")));
        } catch (Exception e) {
            Log.error("Error occured in " + new Object() {
            }.getClass().getName() + "." + new Object() {
            }.getClass().getEnclosingMethod().getName(), e);
            return GeneralConstants.FAILED;
        }
        return GeneralConstants.SUCCESS;
    }

    public String rejectOrReturnRequestForUpdate(LoanDisbursementDM loanDisbursementDM) {
        try {
            WebDriverWait wait = new WebDriverWait(driver, 10);
            if (loanDisbursementDM.getRequestFinalStatus().equalsIgnoreCase(GeneralConstants.CHECKER_REJECTED_STATUS))
                wait.until(ExpectedConditions.elementToBeClickable(rejectRequestBtn)).click();
            else if (loanDisbursementDM.getRequestFinalStatus().equalsIgnoreCase(GeneralConstants.RETURN_FOR_UPDATE_STATUS))
                wait.until(ExpectedConditions.elementToBeClickable(returnForUpdateRequestBtn)).click();
            wait.until(ExpectedConditions.visibilityOf(rejectionOrReturnForUpdateReasonFld)).sendKeys(loanDisbursementDM.getFlag());
            submitBtn.click();
            wait.until(ExpectedConditions.elementToBeClickable(requestPopUpDialogOkBtn)).click();
            waitForPageToLoad();
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//*[contains(@class,'reviewStatus')]/p[contains(text(),'" + loanDisbursementDM.getRequestFinalStatus() + "')])[1]")));
        } catch (Exception e) {
            Log.error("Error occured in " + new Object() {
            }.getClass().getName() + "." + new Object() {
            }.getClass().getEnclosingMethod().getName(), e);
            return GeneralConstants.FAILED;
        }
        return GeneralConstants.SUCCESS;
    }

    public String searchRequestInHistory(LoanDisbursementDM loanDisbursementDM) {
        try {
            waitForPageToLoad();
            WebDriverWait wait = new WebDriverWait(driver, 10);
            wait.until(ExpectedConditions.elementToBeClickable(searchBar)).click();
            selectMatOptionByDisplayedText(payrollStatusDropDownMenu, loanDisbursementDM.getPayrollStatus());
            searchRequestBtn.click();
        } catch (Exception e) {
            Log.error("Error occured in " + new Object() {
            }.getClass().getName() + "." + new Object() {
            }.getClass().getEnclosingMethod().getName(), e);
            return GeneralConstants.FAILED;
        }
        return GeneralConstants.SUCCESS;
    }

    public String checkRequestInHistory(LoanDisbursementDM loanDisbursementDM) {
        try {
            WebDriverWait wait = new WebDriverWait(driver, 10);
            wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath("//*[contains(@class,'executionStatus')]/p[contains(text(),'" + loanDisbursementDM.getPayrollStatus() + "')]")));
        } catch (Exception e) {
            Log.error("Error occured in " + new Object() {
            }.getClass().getName() + "." + new Object() {
            }.getClass().getEnclosingMethod().getName(), e);
            return GeneralConstants.FAILED;
        }
        return GeneralConstants.SUCCESS;
    }

    public String selectLoanDisbursementRequestBySheetNameInHistory(LoanDisbursementDM loanDisbursementDM) {
        try {
            waitForPageToLoad();
            WebDriverWait wait = new WebDriverWait(driver, 10);
            jsClick(wait.ignoring(StaleElementReferenceException.class).until(ExpectedConditions.elementToBeClickable(By.xpath("//*[contains(@class,'column-fileName')]/p[contains(text(),'" + loanDisbursementDM.getBatchName() + "')]"))));
        } catch (Exception e) {
            Log.error("Error occured in " + new Object() {
            }.getClass().getName() + "." + new Object() {
            }.getClass().getEnclosingMethod().getName(), e);
            return GeneralConstants.FAILED;
        }
        return GeneralConstants.SUCCESS;
    }
}
