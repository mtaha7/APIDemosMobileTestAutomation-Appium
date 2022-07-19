package com.fawry.corp.automation.pages.superuser;

import com.fawry.corp.automation.constants.GeneralConstants;
import com.fawry.corp.automation.dataModels.CorporateDM;
import com.fawry.corp.automation.pages.MainPage;
import com.fawry.corp.automation.utils.Log;
import com.paulhammant.ngwebdriver.NgWebDriver;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;


public class SuperCorporateProgramsPage extends MainPage {

    @FindBy(xpath = "//mat-select[@formcontrolname='allowedPayouts']")
    public WebElement allowedPayoutsDropDownMenu;
    @FindBy(id = "corporateProgram-voucherDurationInDays")
    public WebElement voucherDurationInDaysFld;
    @FindBy(id = "corporateProgram-poolAccountNumber")
    public WebElement voucherPoolAccountNumberFld;
    @FindBy(id = "corporateProgram-voucherDurationInDays-required")
    public WebElement voucherDurationInDaysIsRequiredMsg;
    @FindBy(id = "corporateProgram-saveAndContinueSubmit")
    WebElement saveAndContinueBtn;
    @FindBy(id = "corporateProgram-saveSubmit")
    public WebElement saveBtn;


    //invoke parent's constructor
    public SuperCorporateProgramsPage(WebDriver driver, NgWebDriver ngWebDriver) {
        super(driver, ngWebDriver);
    }

//    list page's actions

    public String addCorporatePrograms(CorporateDM corporateDM) {
        try {
            waitForPageToLoad();
            WebDriverWait wait = new WebDriverWait(driver, 60);
            scrollToElement(allowedPayoutsDropDownMenu);
            if (!corporateDM.getAllowedPayouts().isEmpty()) {
                selectMatOptionByDisplayedText(allowedPayoutsDropDownMenu, corporateDM.getAllowedPayouts());
            }
            if (corporateDM.getFlag().equalsIgnoreCase(GeneralConstants.ORANGE_APP)) {
                voucherDurationInDaysFld.clear();
                voucherPoolAccountNumberFld.clear();
                wait.until(ExpectedConditions.visibilityOf(voucherDurationInDaysIsRequiredMsg));
                if (corporateDM.getVoucherDuration().equalsIgnoreCase(GeneralConstants.RANDOM)) {
                    setTextValue(voucherDurationInDaysFld, randomName);
                    corporateDM.setVoucherDuration(randomName);
                } else {
                    voucherDurationInDaysFld.sendKeys(corporateDM.getVoucherDuration());
                }
                if (corporateDM.getVoucherPoolAccNum().equalsIgnoreCase(GeneralConstants.RANDOM)) {
                    setTextValue(voucherPoolAccountNumberFld, GeneralConstants.MOBILE_KEY + randomMobile);
                    corporateDM.setVoucherPoolAccNum(GeneralConstants.MOBILE_KEY + randomMobile);
                } else {
                    voucherPoolAccountNumberFld.sendKeys(corporateDM.getVoucherPoolAccNum());
                }
            }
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
}
