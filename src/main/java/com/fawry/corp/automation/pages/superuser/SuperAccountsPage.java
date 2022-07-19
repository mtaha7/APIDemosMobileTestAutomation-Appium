package com.fawry.corp.automation.pages.superuser;

import com.fawry.corp.automation.constants.GeneralConstants;
import com.fawry.corp.automation.dataModels.CorporateDM;
import com.fawry.corp.automation.pages.MainPage;
import com.fawry.corp.automation.utils.Log;
import com.paulhammant.ngwebdriver.NgWebDriver;
import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;


public class SuperAccountsPage extends MainPage {

    @FindBy(id = "linkNewAccount")
    public WebElement newAccountBtn;
    @FindBy(id = "accountDetails-accountType")
    public WebElement accountTypeDropDownMenu;
    @FindBy(id = "accountDetails-accountNumber")
    public WebElement accountNumberFld;
    @FindBy(id = "accountDetails-accountCorpayCode")
    public WebElement accountCorpayCodeFld;
    @FindBy(id = "accountDetails-accountBankCode")
    public WebElement accountBankCodeFld;
    @FindBy(id = "accountDetails-accountBranchCode")
    public WebElement accountBranchCodeDropDownMenu;
    @FindBy(id = "accountDetails-downloadCertificate")
    public WebElement downloadCertificateBtn;
    @FindBy(id = "accountDetails-lastCertificateGenerationDate")
    public WebElement lastCertificateGenerationDateFld;
    @FindBy(id = "accountDetails-saveSubmit")
    public WebElement saveBtn;
    @FindBy(id = "accountDetails-saveAndContinueSubmit")
    public WebElement saveAndContinueBtn;


    //invoke parent's constructor
    public SuperAccountsPage(WebDriver driver, NgWebDriver ngWebDriver) {
        super(driver, ngWebDriver);
    }

//    list page's actions

    public String selectSpecificAccountInList(CorporateDM corporateDM) {
        try {
            waitForPageToLoad();
            WebDriverWait wait = new WebDriverWait(driver, 10);
            wait.until(ExpectedConditions.visibilityOf(newAccountBtn));
            wait.ignoring(StaleElementReferenceException.class).until(ExpectedConditions
                    .elementToBeClickable(By.xpath("//*[contains(@class,'column-accountNumber ')]/p[contains(text(),'" + corporateDM.getAccountNum() + "')]"))).click();
            wait.until(ExpectedConditions.visibilityOfAllElements(downloadCertificateBtn,lastCertificateGenerationDateFld));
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

    public String addNewAccount(CorporateDM corporateDM) {
        try {
            waitForPageToLoad();
            WebDriverWait wait = new WebDriverWait(driver, 10);
            //wait.until(ExpectedConditions.elementToBeClickable(newAccountBtn)).click();
            wait.until(ExpectedConditions.visibilityOf(accountNumberFld));
            if (!corporateDM.getAccountType().isEmpty()) {
                selectMatOptionByDisplayedText(accountTypeDropDownMenu, corporateDM.getAccountType());
                accountTypeDropDownMenu.sendKeys(Keys.RETURN);
            }
            if (corporateDM.getAccountNum().equalsIgnoreCase(GeneralConstants.RANDOM)) {
                setTextValue(accountNumberFld, timestamp);
                corporateDM.setAccountNum(timestamp);
            } else {
                setTextValue(accountNumberFld, corporateDM.getAccountNum());
            }
            if (corporateDM.getCorPayCode().equalsIgnoreCase(GeneralConstants.RANDOM)) {
                setTextValue(accountCorpayCodeFld, corporateDM.getCorPayCode() + timestamp);
                corporateDM.setCorPayCode(corporateDM.getCorPayCode() + timestamp);
            } else {
                setTextValue(accountCorpayCodeFld, corporateDM.getCorPayCode());
            }
            if (corporateDM.getBankCode().equalsIgnoreCase(GeneralConstants.RANDOM)) {
                setTextValue(accountBankCodeFld, corporateDM.getBankCode() + timestamp);
                corporateDM.setBankCode(corporateDM.getBankCode() + timestamp);
            } else {
                setTextValue(accountBankCodeFld, corporateDM.getBankCode());
            }
            /*if (!corporateDM.getBankCode().isEmpty()) {
                selectMatOptionByDisplayedText(accountBankCodeFld, corporateDM.getBankCode());
                accountBankCodeFld.sendKeys(Keys.RETURN);
            }*/
            jsClick(wait.until(ExpectedConditions.elementToBeClickable(saveBtn)));
            jsClick(wait.until(ExpectedConditions.elementToBeClickable(saveAndContinueBtn)));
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