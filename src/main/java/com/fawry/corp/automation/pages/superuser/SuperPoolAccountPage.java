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

import java.util.ArrayList;
import java.util.List;


public class SuperPoolAccountPage extends MainPage {

    @FindBy(id = "poolAccount-accountNumber")
    public WebElement accountNumberFld;
    @FindBy(id = "poolAccount-accountNumber-invalid")
    public WebElement accountNumberInvalidMsg;
    @FindBy(id = "poolAccount-categoryCode")
    public WebElement categoryDropDownMenu;
    @FindBy(id = "poolAccount-thresholdAmount")
    public WebElement thresholdAmountFld;
    @FindBy(id = "poolAccount-ceilingAmount")
    public WebElement ceilingAmountFld;
    @FindBy(id = "poolAccount-notificationSMSMobileNumber")
    public WebElement notificationSmsMobileNumFld;
    @FindBy(id = "poolAccount-notificationEmail")
    public WebElement notificationEmailFld;
    @FindBy(id = "poolAccount-dailyCreditLimit")
    public WebElement dailyCreditLimitFld;
    @FindBy(id = "poolAccount-dailyDebitLimit")
    public WebElement dailyDebitLimitFld;
    @FindBy(id = "poolAccount-monthlyCreditLimit")
    public WebElement monthlyCreditLimitFld;
    @FindBy(id = "poolAccount-monthlyDebitLimit")
    public WebElement monthlyDebitLimitFld;
    @FindBy(id = "poolAccount-balance")
    public WebElement balanceFld;
    @FindBy(id = "poolAccount-bankAccExtraParameter")
    public WebElement bankAccountFld;
    @FindBy(id = "poolAccountInfo-paymentTransactions")
    public WebElement paymentTransactionsBtn;
    @FindBy(xpath = "//*[@id='poolAccount-saveSubmit'] | //*[@id='poolAccountInfo-saveSubmit']")
    public WebElement saveBtn;
    @FindBy(xpath = "//*[@id='poolAccount-saveAndContinueSubmit'] | //*[@id='poolAccountInfo-saveAndContinueSubmit']")
    WebElement saveAndContinueBtn;

    //invoke parent's constructor
    public SuperPoolAccountPage(WebDriver driver, NgWebDriver ngWebDriver) {
        super(driver, ngWebDriver);
    }

//    list page's actions

    public String addPoolAccount(CorporateDM corporateDM) {
        try {
            waitForPageToLoad();
            WebDriverWait wait = new WebDriverWait(driver, 60);
            wait.until(ExpectedConditions.visibilityOf(accountNumberFld));
            scrollToElement(accountNumberFld);
            String value = accountNumberFld.getAttribute("aria-required");
            if (!value.equalsIgnoreCase("true"))
                return GeneralConstants.FAILED;
            if (corporateDM.getPoolAccNum().equalsIgnoreCase(GeneralConstants.RANDOM)) {
                accountNumberFld.sendKeys(randomName);
                accountNumberFld.sendKeys(Keys.RETURN);
                wait.until(ExpectedConditions.visibilityOf(accountNumberInvalidMsg));
                corporateDM.setPoolAccNum(GeneralConstants.MOBILE_KEY + randomMobile);
                accountNumberFld.clear();
                accountNumberFld.sendKeys(corporateDM.getPoolAccNum());
            } else {
                accountNumberFld.sendKeys(corporateDM.getPoolAccNum());
            }
            if (!corporateDM.getPoolCategory().isEmpty()) {
                selectMatOptionByDisplayedText(categoryDropDownMenu, corporateDM.getPoolCategory());
            }
            List<WebElement> webElementList = new ArrayList();
            webElementList.add(notificationSmsMobileNumFld);
            webElementList.add(notificationEmailFld);
            for (WebElement element : webElementList) {
                value = element.getAttribute("aria-required");
                if (value.equalsIgnoreCase("false"))
                    continue;
                else
                    return GeneralConstants.FAILED;
            }
            if (corporateDM.getFlag().equalsIgnoreCase(GeneralConstants.ORANGE_APP))
                jsClick(wait.until(ExpectedConditions.elementToBeClickable(saveBtn)));
            else if (corporateDM.getFlag().equalsIgnoreCase(GeneralConstants.MFI_APP))
                jsClick(wait.until(ExpectedConditions.elementToBeClickable(saveAndContinueBtn)));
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

    public String validateAdditionalPoolAccountFields(CorporateDM corporateDM) {
        try {
            waitForPageToLoad();
            WebDriverWait wait = new WebDriverWait(driver, 60);
            wait.until(ExpectedConditions.visibilityOf(accountNumberFld));
            scrollToElement(paymentTransactionsBtn);
            wait.until(ExpectedConditions.visibilityOfAllElements(thresholdAmountFld, ceilingAmountFld, dailyCreditLimitFld,
                    dailyDebitLimitFld, monthlyCreditLimitFld, monthlyDebitLimitFld, balanceFld, paymentTransactionsBtn));
            jsClick(wait.until(ExpectedConditions.elementToBeClickable(paymentTransactionsBtn)));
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
}