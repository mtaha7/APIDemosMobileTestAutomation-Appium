package com.fawry.corp.automation.pages.otherusers;

import com.fawry.corp.automation.constants.GeneralConstants;
import com.fawry.corp.automation.dataModels.LinkCardDM;
import com.fawry.corp.automation.pages.MainPage;
import com.fawry.corp.automation.utils.Log;
import com.paulhammant.ngwebdriver.NgWebDriver;
import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.util.ArrayList;
import java.util.List;


public class OtherLinkCardPage extends MainPage {

    @FindBy(id = "employeeRequest-code")
    public WebElement codeFld;
    @FindBy(id = "employeeRequest-firstName")
    public WebElement firstNameFld;
    @FindBy(id = "employeeRequest-lastName")
    public WebElement lastNameFld;
    @FindBy(id = "employeeRequest-mobileNumber")
    public WebElement mobileNumberFld;
    @FindBy(id = "employeeRequest-email")
    public WebElement emailFld;
    @FindBy(id = "employeeRequest-nationalId")
    public WebElement nationalIdFld;
    @FindBy(xpath = "//mat-select[@formcontrolname='accountType']")
    public WebElement accountTypeDropDownMenu;
    @FindBy(id = "employeeRequest-barcode")
    public WebElement cardNumberFld;
    @FindBy(xpath = "//mat-panel-title[contains(text(),'Search')]/ancestor::*[@role='button']")
    public WebElement searchBar;
    @FindBy(xpath = "//input[@placeholder='Mobile No']")
    public WebElement searchBarMobileNumFld;
    @FindBy(xpath = "//span[contains(text(),'Search')]/parent::button")
    public WebElement searchRequestBtn;
    @FindBy(xpath = "//a[contains(text(),'View Returning Reason')]")
    public WebElement returnForUpdateReasonFld;
    @FindBy(id = "ReturningReasonDialog-ok")
    public WebElement returnForUpdateReasonOkBtn;
    @FindBy(id = "viewEditEmployee-Resubmit")
    public WebElement reSubmitBtn;
    @FindBy(id = "viewEditEmployee-returnSumbit")
    public WebElement returnForUpdateBtn;
    @FindBy(id = "viewEditEmployee-rejectSubmit")
    public WebElement rejectBtn;
    @FindBy(id = "viewEditEmployee-acceptSubmit")
    public WebElement acceptBtn;
    @FindBy(id = "ConfirmingAcceptWalletRequestDialog-ok")
    public WebElement confirmBtn;
    @FindBy(xpath = "//textarea[@name='reason']")
    public WebElement rejectionReasonFld;
    @FindBy(id = "ConfirmDialogTemplate-submit")
    public WebElement submitBtn;


    //invoke parent's constructor
    public OtherLinkCardPage(WebDriver driver, NgWebDriver ngWebDriver) {
        super(driver, ngWebDriver);
    }

//    list page's actions

    public String searchRequestInSearchResults(LinkCardDM linkCardDM) {
        try {
            waitForPageToLoad();
            WebDriverWait wait = new WebDriverWait(driver, 10);
            wait.until(ExpectedConditions.elementToBeClickable(searchBar)).click();
            wait.until(ExpectedConditions.elementToBeClickable(searchBarMobileNumFld));
            setTextValue(searchBarMobileNumFld, linkCardDM.getMobileNum());
            searchRequestBtn.click();
        } catch (Exception e) {
            Log.error("Error occured in " + new Object() {
            }.getClass().getName() + "." + new Object() {
            }.getClass().getEnclosingMethod().getName(), e);
            return GeneralConstants.FAILED;
        }
        return GeneralConstants.SUCCESS;
    }

    public String checkRequestInSearchResults(LinkCardDM linkCardDM) {
        try {
            WebDriverWait wait = new WebDriverWait(driver, 10);
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//*[contains(@class,'mobileNo')]/p[contains(text(),'" + linkCardDM.getMobileNum() + "')])[1]")));
        } catch (Exception e) {
            Log.error("Error occured in " + new Object() {
            }.getClass().getName() + "." + new Object() {
            }.getClass().getEnclosingMethod().getName(), e);
            return GeneralConstants.FAILED;
        }
        return GeneralConstants.SUCCESS;
    }

    public String selectLinkCardRequestInRequestsScreen(LinkCardDM linkCardDM) {
        try {
            waitForPageToLoad();
            WebDriverWait wait = new WebDriverWait(driver, 10);
            jsClick(wait.ignoring(StaleElementReferenceException.class).until(ExpectedConditions.elementToBeClickable(By.xpath("(//*[contains(@class,'column-status')]/p[contains(text(),'" + linkCardDM.getRequestInitialStatus() + "')])[1]"))));
        } catch (Exception e) {
            Log.error("Error occured in " + new Object() {
            }.getClass().getName() + "." + new Object() {
            }.getClass().getEnclosingMethod().getName(), e);
            return GeneralConstants.FAILED;
        }
        return GeneralConstants.SUCCESS;
    }

    public String validateReadOnlyFields(LinkCardDM linkCardDM) {
        WebDriverWait wait = new WebDriverWait(driver, 60);
        wait.until(ExpectedConditions.visibilityOf(codeFld));
        List<WebElement> webElementList = new ArrayList();
        webElementList.add(firstNameFld);
        webElementList.add(lastNameFld);
        webElementList.add(mobileNumberFld);
        webElementList.add(emailFld);
        webElementList.add(nationalIdFld);
        scrollToElement(cardNumberFld);
        webElementList.add(cardNumberFld);
        String value;
        for (WebElement element : webElementList) {
            value = element.getAttribute("readonly");
            if (value.equalsIgnoreCase("true"))
                continue;
            else
                return GeneralConstants.FAILED;
        }
        return GeneralConstants.SUCCESS;
    }

    public String checkReturnForUpdateReason(LinkCardDM linkCardDM) {
        try {
            waitForPageToLoad();
            WebDriverWait wait = new WebDriverWait(driver, 10);
            jsClick(wait.ignoring(StaleElementReferenceException.class).until(ExpectedConditions.elementToBeClickable(returnForUpdateReasonFld)));
            wait.until(ExpectedConditions.elementToBeClickable(returnForUpdateReasonOkBtn));
        } catch (Exception e) {
            Log.error("Error occured in " + new Object() {
            }.getClass().getName() + "." + new Object() {
            }.getClass().getEnclosingMethod().getName(), e);
            return GeneralConstants.FAILED;
        }
        return GeneralConstants.SUCCESS;
    }

    public String acceptThenRejectLinkCardRequest(LinkCardDM linkCardDM) {
        try {
            String errorsMessage;
            waitForPageToLoad();
            WebDriverWait wait = new WebDriverWait(driver, 60);
            scrollToElement(acceptBtn);
            jsClick(wait.ignoring(StaleElementReferenceException.class).until(ExpectedConditions.elementToBeClickable(acceptBtn)));
            confirmBtn.click();
            waitForPageToLoad();
            wait.until(ExpectedConditions.alertIsPresent());
            Alert alert = driver.switchTo().alert();
            errorsMessage = alert.getText();
            alert.accept();
            wait.until(ExpectedConditions.elementToBeClickable(rejectBtn)).click();
            wait.until(ExpectedConditions.elementToBeClickable(rejectionReasonFld)).sendKeys(errorsMessage);
            submitBtn.click();
            waitForPageToLoad();
            wait.ignoring(StaleElementReferenceException.class).until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//*[contains(@class,'column-status')]/p[contains(text(),'" + linkCardDM.getRequestFinalStatus() + "')])[1]")));

        } catch (Exception e) {
            Log.error("Error occured in " + new Object() {
            }.getClass().getName() + "." + new Object() {
            }.getClass().getEnclosingMethod().getName(), e);
            return GeneralConstants.FAILED;
        }
        return GeneralConstants.SUCCESS;
    }

    public String acceptLinkCardRequest(LinkCardDM linkCardDM) {
        try {
            String errorsMessage;
            waitForPageToLoad();
            WebDriverWait wait = new WebDriverWait(driver, 60);
            scrollToElement(acceptBtn);
            jsClick(wait.ignoring(StaleElementReferenceException.class).until(ExpectedConditions.elementToBeClickable(acceptBtn)));
            confirmBtn.click();
            waitForPageToLoad();
            wait.ignoring(StaleElementReferenceException.class).until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//*[contains(@class,'column-status')]/p[contains(text(),'" + linkCardDM.getRequestFinalStatus() + "')])[1]")));

        } catch (Exception e) {
            Log.error("Error occured in " + new Object() {
            }.getClass().getName() + "." + new Object() {
            }.getClass().getEnclosingMethod().getName(), e);
            return GeneralConstants.FAILED;
        }
        return GeneralConstants.SUCCESS;
    }
}
