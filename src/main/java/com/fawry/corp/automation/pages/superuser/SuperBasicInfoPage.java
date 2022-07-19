package com.fawry.corp.automation.pages.superuser;

import com.fawry.corp.automation.constants.GeneralConstants;
import com.fawry.corp.automation.dataModels.CorporateDM;
import com.fawry.corp.automation.pages.MainPage;
import com.fawry.corp.automation.utils.Log;
import com.paulhammant.ngwebdriver.NgWebDriver;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.util.ArrayList;
import java.util.List;

public class SuperBasicInfoPage extends MainPage {

    @FindBy(id = "corporateInformation-name")
    WebElement corpNameFld;
    @FindBy(id = "corporateInformation-logo")
    WebElement corpLogoFld;
    @FindBy(id = "corporateInformation-country")
    WebElement corpCountryFld;
    @FindBy(id = "corporateInformation-code")
    WebElement corpCodeFld;
    @FindBy(id = "corporateInformation-address")
    WebElement corpAddressFld;
    @FindBy(id = "corporateInformation-description")
    WebElement corpDescriptionFld;
    @FindBy(id = "corporateInformation-localizedName")
    WebElement corpLocalizedNameFld;
    @FindBy(id = "corporateInformation-hostId")
    WebElement corpHostIdFld;
    @FindBy(id = "corporateInformation-serialNumber")
    WebElement corpSerialNumFld;
    @FindBy(id = "corporateInformation-officialIdType")
    WebElement corpOfficialIdTypeDropDownMenu;
    @FindBy(id = "corporateInformation-officialIdValue")
    WebElement corpOfficialIdFld;
    @FindBy(id = "corporateInformation-natOfficialIdSubType")
    WebElement corpNatOfficialIdSubTypeDropDownMenu;
    @FindBy(id = "corporateInformation-natOfficialIdSubTypeValue")
    WebElement corpNatOfficialIdSubTypeFld;
    @FindBy(id = "KYCLevelForRegister")
    WebElement corpKycLevelFld;
    @FindBy(id = "linkCardAllowed")
    WebElement corpIsLinkCardAllowedFld;
    @FindBy(id = "corporateInformation-gatewayConfig")
    WebElement corpGwConfigDropDownMenu;
    @FindBy(id = "corporateInformation-personName")
    WebElement personNameFld;
    @FindBy(id = "corporateInformation-personPhoneNumber")
    WebElement personMobileFld;
    @FindBy(id = "corporateInformation-personEmail")
    WebElement personEmailFld;
    @FindBy(id = "corporateInformation-saveSubmit")
    WebElement saveAndExitBtn;
    @FindBy(id = "corporateInformation-saveAndContinueSubmit")
    WebElement saveAndContinueBtn;
    @FindBy(xpath = "//a[@class='go-back']")
    WebElement backBtn;

    public SuperBasicInfoPage(WebDriver driver, NgWebDriver ngDriver) {
        super(driver, ngDriver);
    }

    public String addNewCorpDetails(CorporateDM corporateDM) {
        try {
            WebDriverWait wait = new WebDriverWait(driver, 60);
            wait.until(ExpectedConditions.visibilityOf(corpNameFld));
            Log.info("Insert Corporate corporateDM");
            if (corporateDM.getCorpName().equalsIgnoreCase(GeneralConstants.RANDOM)) {
                setTextValue(corpNameFld, corporateDM.getCorpName() + timestamp);
                corporateDM.setCorpName(corporateDM.getCorpName() + timestamp);
            } else {
                setTextValue(corpNameFld, corporateDM.getCorpName());
            }
            if (corporateDM.getCorpCode().equalsIgnoreCase(GeneralConstants.RANDOM)) {
                setTextValue(corpCodeFld, randomPhone);
                corporateDM.setCorpCode(randomPhone);
            } else {
                setTextValue(corpCodeFld, corporateDM.getCorpCode());
            }
            if (corporateDM.getCorpAddress().equalsIgnoreCase(GeneralConstants.RANDOM)) {
                setTextValue(corpAddressFld, corporateDM.getCorpAddress() + randomName);
                corporateDM.setCorpAddress(corporateDM.getCorpAddress() + randomName);
            } else {
                setTextValue(corpAddressFld, corporateDM.getCorpAddress());
            }
            if (corporateDM.getCorpDescription().equalsIgnoreCase(GeneralConstants.RANDOM)) {
                setTextValue(corpDescriptionFld, corporateDM.getCorpDescription() + randomName);
                corporateDM.setCorpDescription(corporateDM.getCorpDescription() + randomName);
            } else {
                setTextValue(corpDescriptionFld, corporateDM.getCorpDescription());
            }
            scrollToElement(corpOfficialIdTypeDropDownMenu);
            if (!corporateDM.getCorpOfficialIdType().isEmpty()) {
                selectMatOptionByDisplayedText(corpOfficialIdTypeDropDownMenu, corporateDM.getCorpOfficialIdType());
            }
            if (corporateDM.getCorpOfficialIdValue().equalsIgnoreCase(GeneralConstants.RANDOM)) {
                setTextValue(corpOfficialIdFld, randomName);
                corporateDM.setCorpOfficialIdValue(randomName);
            } else {
                setTextValue(corpOfficialIdFld, corporateDM.getCorpOfficialIdValue());
            }
            scrollToElement(corpGwConfigDropDownMenu);
            if (!corporateDM.getCorpGwConfig().isEmpty()) {
                selectMatOptionByDisplayedText(corpGwConfigDropDownMenu, corporateDM.getCorpGwConfig());
            }
            scrollToElement(personNameFld);
            if (corporateDM.getPersonName().equalsIgnoreCase(GeneralConstants.RANDOM)) {
                setTextValue(personNameFld, corporateDM.getPersonName() + randomName);
                corporateDM.setPersonName(corporateDM.getPersonName() + randomName);
            } else {
                setTextValue(personNameFld, corporateDM.getPersonName());
            }
            if (corporateDM.getPersonMobile().equalsIgnoreCase(GeneralConstants.RANDOM)) {
                setTextValue(personMobileFld, GeneralConstants.MOBILE_KEY + randomMobile);
                corporateDM.setPersonMobile(GeneralConstants.MOBILE_KEY + randomMobile);
            } else {
                setTextValue(personMobileFld, corporateDM.getPersonMobile());
            }
            if (corporateDM.getPersonEmail().equalsIgnoreCase(GeneralConstants.RANDOM)) {
                setTextValue(personEmailFld, corporateDM.getPersonEmail() + randomName);
                corporateDM.setPersonEmail(corporateDM.getPersonEmail() + randomName);
            } else {
                setTextValue(personEmailFld, corporateDM.getPersonEmail());
            }
            scrollToElement(saveAndContinueBtn);
            saveAndContinueBtn.click();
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

    public String validateMandatoryFields(CorporateDM corporateDM) {
        List<WebElement> webElementList = new ArrayList();
        webElementList.add(corpNameFld);
        webElementList.add(corpCodeFld);
        webElementList.add(corpAddressFld);
        scrollToElement(corpOfficialIdTypeDropDownMenu);
        webElementList.add(corpOfficialIdFld);
        String value;
        for (WebElement element : webElementList) {
            value = element.getAttribute("aria-required");
            if (value.equalsIgnoreCase("true"))
                continue;
            else
                return GeneralConstants.FAILED;
        }
        selectMatOptionByDisplayedText(corpOfficialIdTypeDropDownMenu, corporateDM.getCorpOfficialIdType());
        value = corpNatOfficialIdSubTypeFld.getAttribute("aria-required");
        if (!value.equalsIgnoreCase("true"))
            return GeneralConstants.FAILED;
        return GeneralConstants.SUCCESS;
    }

    public String validateOptionalFields() {
        List<WebElement> webElementList = new ArrayList();
        webElementList.add(corpDescriptionFld);
        webElementList.add(corpLocalizedNameFld);
        webElementList.add(corpHostIdFld);
        webElementList.add(corpSerialNumFld);
        scrollToElement(personNameFld);
        webElementList.add(personNameFld);
        webElementList.add(personMobileFld);
        webElementList.add(personEmailFld);
        String value;
        for (WebElement element : webElementList) {
            value = element.getAttribute("aria-required");
            if (value.equalsIgnoreCase("false"))
                continue;
            else
                return GeneralConstants.FAILED;
        }
        return GeneralConstants.SUCCESS;
    }

    public String validateReadOnlyFields(CorporateDM corporateDM) {
        List<WebElement> webElementList = new ArrayList();
        List<String> values = new ArrayList();
        scrollToElement(corpKycLevelFld);
        webElementList.add(corpCountryFld);
        webElementList.add(corpKycLevelFld);
        webElementList.add(corpIsLinkCardAllowedFld);
        values.add(corporateDM.getCorpCountry());
        values.add(corporateDM.getCorpKycLevel());
        values.add(corporateDM.getCorpIsLinkCardAllowed());
        String value;
        for (int i = 0; i < webElementList.size(); i++) {
            value = webElementList.get(i).getText().trim();
            if (value.equalsIgnoreCase(values.get(i)))
                continue;
            else
                return GeneralConstants.FAILED;
        }
        return GeneralConstants.SUCCESS;
    }

    public void clickBackBtn() {
        jsClick(backBtn);
    }
}