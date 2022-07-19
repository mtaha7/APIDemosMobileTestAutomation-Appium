package com.fawry.corp.automation.pages.otherusers;

import com.fawry.corp.automation.constants.GeneralConstants;
import com.fawry.corp.automation.dataModels.PoolAccountDM;
import com.fawry.corp.automation.pages.MainPage;
import com.fawry.corp.automation.utils.Log;
import com.paulhammant.ngwebdriver.NgWebDriver;
import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;


public class OtherLoadCorporateAccountPage extends MainPage {

    @FindBy(id = "refillDetails-fromAccount")
    public WebElement fromAccountDropDownMenu;
    @FindBy(id = "refillDetails-toAccount")
    public WebElement toAccountFld;
    @FindBy(id = "refillDetails-intermediateAccount")
    public WebElement intermediateAccountDropDownMenu;
    @FindBy(id = "refillDetails-amount")
    public WebElement amountFld;
    @FindBy(id = "refillDetails-status")
    public WebElement statusFld;
    @FindBy(id = "refillDetails-statusReason")
    public WebElement statusReasonFld;
    @FindBy(id = "refillDetails-code")
    public WebElement generatedCodeFld;
    @FindBy(id = "achTransactionDetails-status")
    public WebElement bankStatusFld;
    @FindBy(id = "achTransactionDetails-statusReason")
    public WebElement bankStatusReasonFld;
    @FindBy(id = "achTransactionDetails-fcrn")
    public WebElement fCRNFld;
    @FindBy(id = "refillDetails-fromAccount-required")
    public WebElement fromAccountIsRequiredErrorMsg;
    @FindBy(id = "refillDetails-intermediateAccount-required")
    public WebElement intermediateAccountIsRequiredErrorMsg;
    @FindBy(id = "refillDetails-amount-required")
    public WebElement amountIsRequiredErrorMsg;
    @FindBy(id = "refillDetails-submit")
    public WebElement saveBtn;
    @FindBy(id = "refillDetails-resubmit")
    public WebElement reSubmitBtn;
    @FindBy(xpath = "//mat-panel-title[contains(text(),'Search')]/ancestor::*[@role='button']")
    public WebElement searchBar;
    @FindBy(xpath = "//input[@placeholder='Code']")
    public WebElement searchBarCodeFld;
    @FindBy(xpath = "//input[@placeholder='From Account']")
    public WebElement searchBarFromAccountFld;
    @FindBy(xpath = "//span[contains(text(),'Search')]/parent::button")
    public WebElement searchRequestBtn;
    @FindBy(xpath = "//span[contains(text(),'Reject')]/parent::button")
    public WebElement rejectRequestBtn;
    @FindBy(xpath = "//span[contains(text(),'Return For Update')]/parent::button")
    public WebElement returnForUpdateRequestBtn;
    @FindBy(xpath = "//span[contains(text(),'Accept')]/parent::button")
    public WebElement acceptRequestBtn;
    @FindBy(xpath = "//span[contains(text(),'Confirm')]/parent::button")
    public WebElement confirmRequestBtn;
    @FindBy(xpath = "//span[contains(text(),'Cancel')]/parent::button")
    public WebElement cancelRequestBtn;
    @FindBy(xpath = "//span[contains(text(),'Request accepted successfully')]")
    public WebElement requestAcceptedMsg;
    @FindBy(xpath = "//span[contains(text(),'OK')]/parent::button")
    public WebElement requestAcceptedMsgBtn;
    @FindBy(xpath = "//button[@aria-label='Next page']")
    public WebElement nextPageBtn;
    @FindBy(xpath = "//mat-label[contains(text(),'Enter reason')]/ancestor::div/input")
    public WebElement rejectionReasonFld;

    //invoke parent's constructor
    public OtherLoadCorporateAccountPage(WebDriver driver, NgWebDriver ngWebDriver) {
        super(driver, ngWebDriver);
    }

//    list page's actions

    public String validatePageLayout(PoolAccountDM poolAccountDM) {
        try {
            WebDriverWait wait = new WebDriverWait(driver, 60);
            wait.until(ExpectedConditions.visibilityOf(saveBtn)).click();
            wait.until(ExpectedConditions.visibilityOfAllElements(fromAccountIsRequiredErrorMsg, intermediateAccountIsRequiredErrorMsg, amountIsRequiredErrorMsg));
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[contains(text(),'" + poolAccountDM.getCorpCode() + "')]")));
        } catch (Exception e) {
            Log.error("Error occured in " + new Object() {
            }.getClass().getName() + "." + new Object() {
            }.getClass().getEnclosingMethod().getName(), e);
            return GeneralConstants.FAILED;
        }
        if (toAccountFld.getText().trim().equalsIgnoreCase(poolAccountDM.getToAccount()))
            return GeneralConstants.SUCCESS;
        return GeneralConstants.FAILED;
    }

    public String addNewLoadRequest(PoolAccountDM poolAccountDM) {
        try {
            waitForPageToLoad();
            WebDriverWait wait = new WebDriverWait(driver, 60);
            wait.until(ExpectedConditions.elementToBeClickable(fromAccountDropDownMenu));
            selectMatOptionByDisplayedText(fromAccountDropDownMenu, poolAccountDM.getFromAccount());
            setTextValue(amountFld, poolAccountDM.getAmount());
            wait.until(ExpectedConditions.elementToBeClickable(intermediateAccountDropDownMenu));
            selectMatOptionByDisplayedText(intermediateAccountDropDownMenu, poolAccountDM.getIntermediateAccount());
            wait.until(ExpectedConditions.elementToBeClickable(saveBtn));
            jsClick(saveBtn);
            poolAccountDM.setGeneratedCode(wait.until(ExpectedConditions.visibilityOf(generatedCodeFld)).getText().trim());
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[contains(text(),'" + poolAccountDM.getRequestFinalStatus() + "')]")));
        } catch (Exception e) {
            Log.error("Error occured in " + new Object() {
            }.getClass().getName() + "." + new Object() {
            }.getClass().getEnclosingMethod().getName(), e);
            return GeneralConstants.FAILED;
        }
        return GeneralConstants.SUCCESS;
    }

    public String validateAddedLoadRequest(PoolAccountDM poolAccountDM) {
        try {
            WebDriverWait wait = new WebDriverWait(driver, 60);
            wait.until(ExpectedConditions.visibilityOf(generatedCodeFld)).getText().trim().equalsIgnoreCase(poolAccountDM.getGeneratedCode());
            wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//p[contains(text(),'" + poolAccountDM.getGeneratedCode() + "')]"))).click();
            wait.until(ExpectedConditions.visibilityOf(fromAccountDropDownMenu)).getText().trim().equalsIgnoreCase(poolAccountDM.getFromAccount());
            wait.until(ExpectedConditions.visibilityOf(toAccountFld)).getText().trim().equalsIgnoreCase(poolAccountDM.getToAccount());
            wait.until(ExpectedConditions.visibilityOf(intermediateAccountDropDownMenu)).getText().trim().equalsIgnoreCase(poolAccountDM.getIntermediateAccount());
            wait.until(ExpectedConditions.visibilityOf(amountFld)).getText().trim().equalsIgnoreCase(poolAccountDM.getAmount());
            wait.until(ExpectedConditions.visibilityOf(generatedCodeFld)).getText().trim().equalsIgnoreCase(poolAccountDM.getGeneratedCode());
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[contains(text(),'" + poolAccountDM.getRequestFinalStatus() + "')]")));
        } catch (Exception e) {
            Log.error("Error occured in " + new Object() {
            }.getClass().getName() + "." + new Object() {
            }.getClass().getEnclosingMethod().getName(), e);
            return GeneralConstants.FAILED;
        }
        return GeneralConstants.SUCCESS;
    }

    public String searchRequestInSearchResults(PoolAccountDM poolAccountDM) {
        try {
            WebDriverWait wait = new WebDriverWait(driver, 10);
            wait.until(ExpectedConditions.elementToBeClickable(searchBar)).click();
            wait.until(ExpectedConditions.elementToBeClickable(searchBarCodeFld));
            setTextValue(searchBarCodeFld, poolAccountDM.getGeneratedCode());
            searchRequestBtn.click();
        } catch (Exception e) {
            Log.error("Error occured in " + new Object() {
            }.getClass().getName() + "." + new Object() {
            }.getClass().getEnclosingMethod().getName(), e);
            return GeneralConstants.FAILED;
        }
        return GeneralConstants.SUCCESS;
    }

    public String checkRequestInSearchResults(PoolAccountDM poolAccountDM) {
        try {
            WebDriverWait wait = new WebDriverWait(driver, 10);
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[contains(@class,'column-code')]/p[contains(text(),'" + poolAccountDM.getGeneratedCode() + "')]")));
        } catch (Exception e) {
            Log.error("Error occured in " + new Object() {
            }.getClass().getName() + "." + new Object() {
            }.getClass().getEnclosingMethod().getName(), e);
            return GeneralConstants.FAILED;
        }
        return GeneralConstants.SUCCESS;
    }

    public String selectLoadRequestInLoadRequestsScreen(PoolAccountDM poolAccountDM) {
        try {
            String code;
            WebDriverWait wait = new WebDriverWait(driver, 10);
            code = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//*[contains(@class,'column-code')]/p[contains(text(),'" + poolAccountDM.getGeneratedCode() + "')])[1]")))
                    .getText().trim();
            code = code.split("-")[0] + "-" + code.split("-")[3];
            poolAccountDM.setGeneratedCode(code);
            wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//*[contains(@class,'column-status')]/p[contains(text(),'" + poolAccountDM.getRequestInitialStatus() + "')])[1]"))).click();
        } catch (Exception e) {
            Log.error("Error occured in " + new Object() {
            }.getClass().getName() + "." + new Object() {
            }.getClass().getEnclosingMethod().getName(), e);
            return GeneralConstants.FAILED;
        }
        return GeneralConstants.SUCCESS;
    }

    public String selectLoadRequestInLoadHistoryScreen(PoolAccountDM poolAccountDM) {
        try {
            WebDriverWait wait = new WebDriverWait(driver, 10);
            wait.until(ExpectedConditions.elementToBeClickable(searchBar));
            while (nextPageBtn.isEnabled()) {
                jsClick(nextPageBtn);
                waitForPageToLoad();
            }
            wait.ignoring(StaleElementReferenceException.class).until(ExpectedConditions.elementToBeClickable(By.xpath("(//*[contains(@class,'column-status')]/p[contains(text(),'" + poolAccountDM.getFlag() + "')])[5]"))).click();

        } catch (Exception e) {
            Log.error("Error occured in " + new Object() {
            }.getClass().getName() + "." + new Object() {
            }.getClass().getEnclosingMethod().getName(), e);
            return GeneralConstants.FAILED;
        }
        return GeneralConstants.SUCCESS;
    }

    public String acceptLoadRequestInRequestDetails(PoolAccountDM poolAccountDM) {
        try {
            WebDriverWait wait = new WebDriverWait(driver, 10);
            wait.until(ExpectedConditions.visibilityOf(generatedCodeFld));
            acceptRequestBtn.click();
            wait.until(ExpectedConditions.visibilityOf(confirmRequestBtn)).click();
            waitForPageToLoad();
            wait.until(ExpectedConditions.visibilityOf(requestAcceptedMsg));
            requestAcceptedMsgBtn.click();
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[contains(text(),'" + poolAccountDM.getRequestFinalStatus() + "')]")));
        } catch (Exception e) {
            Log.error("Error occured in " + new Object() {
            }.getClass().getName() + "." + new Object() {
            }.getClass().getEnclosingMethod().getName(), e);
            return GeneralConstants.FAILED;
        }
        return GeneralConstants.SUCCESS;
    }

    public String rejectOrReturnLoadRequestForUpdateInRequestDetails(PoolAccountDM poolAccountDM) {
        try {
            WebDriverWait wait = new WebDriverWait(driver, 10);
            wait.until(ExpectedConditions.visibilityOf(generatedCodeFld));
            if (poolAccountDM.getFlag().equalsIgnoreCase(GeneralConstants.TEST_CASE_FLAG_REJECT))
                rejectRequestBtn.click();
            else if (poolAccountDM.getFlag().equalsIgnoreCase(GeneralConstants.TEST_CASE_FLAG_UPDATE))
                returnForUpdateRequestBtn.click();
            wait.until(ExpectedConditions.visibilityOf(rejectionReasonFld)).sendKeys(poolAccountDM.getFlag());
            wait.until(ExpectedConditions.visibilityOf(confirmRequestBtn)).click();
            wait.until(ExpectedConditions.visibilityOf(statusReasonFld)).getText().equalsIgnoreCase(poolAccountDM.getFlag());
            if (poolAccountDM.getFlag().equalsIgnoreCase(GeneralConstants.TEST_CASE_FLAG_REJECT))
                wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[contains(text(),'" + poolAccountDM.getRequestFinalStatus() + "')]")));
            else if (poolAccountDM.getFlag().equalsIgnoreCase(GeneralConstants.TEST_CASE_FLAG_UPDATE))
                wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[contains(text(),'" + poolAccountDM.getRequestFinalStatus() + "')]")));
        } catch (Exception e) {
            Log.error("Error occured in " + new Object() {
            }.getClass().getName() + "." + new Object() {
            }.getClass().getEnclosingMethod().getName(), e);
            return GeneralConstants.FAILED;
        }
        return GeneralConstants.SUCCESS;
    }

    public String reSubmitLoadRequestForReviewInRequestDetails(PoolAccountDM poolAccountDM) {
        try {
            WebDriverWait wait = new WebDriverWait(driver, 10);
            wait.until(ExpectedConditions.visibilityOf(generatedCodeFld));
            wait.until(ExpectedConditions.elementToBeClickable(reSubmitBtn));
                wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[contains(text(),'" + poolAccountDM.getRequestInitialStatus() + "')]")));
        } catch (Exception e) {
            Log.error("Error occured in " + new Object() {
            }.getClass().getName() + "." + new Object() {
            }.getClass().getEnclosingMethod().getName(), e);
            return GeneralConstants.FAILED;
        }
        return GeneralConstants.SUCCESS;
    }

    public String validateInvalidLoadRequestInRequestDetails(PoolAccountDM poolAccountDM) {
        String errorsMessage;
        try {
            WebDriverWait wait = new WebDriverWait(driver, 10);
            wait.until(ExpectedConditions.visibilityOf(generatedCodeFld));
            acceptRequestBtn.click();
            wait.until(ExpectedConditions.visibilityOf(confirmRequestBtn)).click();
            waitForPageToLoad();
            wait.until(ExpectedConditions.alertIsPresent());
            Alert alert = driver.switchTo().alert();
            errorsMessage = alert.getText();
            alert.accept();
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[contains(text(),'" + poolAccountDM.getRequestFinalStatus() + "')]")));
        } catch (Exception e) {
            Log.error("Error occured in " + new Object() {
            }.getClass().getName() + "." + new Object() {
            }.getClass().getEnclosingMethod().getName(), e);
            return GeneralConstants.FAILED;
        }
        return errorsMessage;
    }

    public String validateLoadRequestDetailsInLoadHistory(PoolAccountDM poolAccountDM) {
        try {
            WebDriverWait wait = new WebDriverWait(driver, 10);
            wait.until(ExpectedConditions.visibilityOf(statusFld)).getText().trim().equalsIgnoreCase(poolAccountDM.getFlag());
            scrollToElement(fCRNFld);
            wait.until(ExpectedConditions.visibilityOf(fCRNFld));
        } catch (Exception e) {
            Log.error("Error occured in " + new Object() {
            }.getClass().getName() + "." + new Object() {
            }.getClass().getEnclosingMethod().getName(), e);
            return GeneralConstants.FAILED;
        }
        return GeneralConstants.SUCCESS;
    }
}
