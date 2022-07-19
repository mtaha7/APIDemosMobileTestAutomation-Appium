package com.fawry.corp.automation.pages.otherusers;

import com.fawry.corp.automation.constants.GeneralConstants;
import com.fawry.corp.automation.dataModels.CorporateDM;
import com.fawry.corp.automation.pages.MainPage;
import com.paulhammant.ngwebdriver.NgWebDriver;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.util.ArrayList;
import java.util.List;

public class OthersBasicInfoPage extends MainPage {

    @FindBy(id = "corporateBasicInformation-name")
    WebElement corpNameFld;
    @FindBy(id = "corporateBasicInformation-logo")
    WebElement corpLogoFld;
    @FindBy(id = "corporateBasicInformation-country")
    WebElement corpCountryFld;
    @FindBy(id = "corporateBasicInformation-code")
    WebElement corpCodeFld;
    @FindBy(id = "corporateBasicInformation-address")
    WebElement corpAddressFld;
    @FindBy(id = "corporateBasicInformation-descreption")
    WebElement corpDescriptionFld;
    @FindBy(id = "corporateBasicInformation-LocalizedName")
    WebElement corpLocalizedNameFld;
    @FindBy(id = "corporateBasicInformation-HostId")
    WebElement corpHostIdFld;
    @FindBy(id = "corporateBasicInformation-serialNumber")
    WebElement corpSerialNumFld;
    @FindBy(id = "corporateBasicInformation-officialIdType")
    WebElement corpOfficialIdTypeDropDownMenu;
    @FindBy(id = "corporateBasicInformation-officialIdValue")
    WebElement corpOfficialIdFld;
    @FindBy(id = "corporateBasicInformation-natOfficialIdSubType")
    WebElement corpNatOfficialIdSubTypeDropDownMenu;
    @FindBy(id = "corporateBasicInformation-natOfficialIdSubTypeValue")
    WebElement corpNatOfficialIdSubTypeFld;
    @FindBy(id = "KYCLevelForRegister")
    WebElement corpKycLevelFld;
    @FindBy(id = "linkCardAllowed")
    WebElement corpIsLinkCardAllowedFld;
    @FindBy(id = "corporateBasicInformation-gatewayConfig")
    WebElement corpGwConfigDropDownMenu;
    @FindBy(id = "corporateBasicInformation-personName")
    WebElement personNameFld;
    @FindBy(id = "corporateBasicInformation-personPhoneNumber")
    WebElement personMobileFld;
    @FindBy(id = "corporateBasicInformation-personEmail")
    WebElement personEmailFld;
    @FindBy(id = "corporateBasicInformation-saveSubmit")
    WebElement saveAndExitBtn;
    @FindBy(id = "corporateBasicInformation-saveAndContinueSubmit")
    WebElement saveAndContinueBtn;

    public OthersBasicInfoPage(WebDriver driver, NgWebDriver ngDriver) {
        super(driver, ngDriver);
    }

    public String validateReadOnlyFieldsByOtherUsers(CorporateDM corporateDM) {
        WebDriverWait wait = new WebDriverWait(driver, 60);
        wait.until(ExpectedConditions.visibilityOf(corpNameFld));
        List<WebElement> webElementList = new ArrayList();
        webElementList.add(corpNameFld);
        webElementList.add(corpDescriptionFld);
        webElementList.add(corpCountryFld);
        webElementList.add(corpCodeFld);
        webElementList.add(corpAddressFld);
        webElementList.add(corpHostIdFld);
        webElementList.add(corpSerialNumFld);
        String value;
        for (WebElement element : webElementList) {
            value = element.getAttribute("readonly");
            if (value.equalsIgnoreCase("true"))
                continue;
            else
                return GeneralConstants.FAILED;
        }
        if (corporateDM.getUserName().equalsIgnoreCase(generalCofigsProps.getProperty(GeneralConstants.SUPER_ADMIN_USER))) {
            scrollToElement(saveAndExitBtn);
            if (!saveAndExitBtn.isEnabled())
                return GeneralConstants.SUCCESS;
            else
                return GeneralConstants.FAILED;
        }
        return GeneralConstants.SUCCESS;
    }
}