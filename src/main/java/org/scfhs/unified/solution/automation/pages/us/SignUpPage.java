package org.scfhs.unified.solution.automation.pages.us;

import com.paulhammant.ngwebdriver.NgWebDriver;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.scfhs.unified.solution.automation.constants.GeneralConstants;
import org.scfhs.unified.solution.automation.dataModels.LoginDM;
import org.scfhs.unified.solution.automation.pages.common.MainPage;
import org.scfhs.unified.solution.automation.utils.Log;
import java.awt.*;
import java.awt.event.KeyEvent;

public class SignUpPage extends MainPage {

    @FindBy(xpath = "//select[contains(@id,'DocumentTypes')]")
    WebElement documentTypesDropDownMenu;
    @FindBy(id = "Passport")
    WebElement passportFld;
    @FindBy(id = "DateOfBirth")
    WebElement dateOfBirthFld;
    @FindBy(id = "FirstNameEn")
    WebElement firstNameFld;
    @FindBy(id = "LastNameEn")
    WebElement lastNameFld;
    @FindBy(xpath = "//select[contains(@id,'ddlCountries')]")
    WebElement countryDropDownMenu;
    @FindBy(xpath = "//select[contains(@id,'ddlNationalities')]")
    WebElement nationalityDropDownMenu;
    @FindBy(xpath = "//select[contains(@id,'ddlReligions')]")
    WebElement religionDropDownMenu;
    @FindBy(xpath = "//select[contains(@id,'ddlMaritalStatus')]")
    WebElement maritalStatusDropDownMenu;
    @FindBy(id = "Male")
    WebElement maleRadioBtn;
    @FindBy(id = "CityEnglish")
    WebElement cityFld;
    @FindBy(id = "DistrictAreaEnglish")
    WebElement districtFld;
    @FindBy(id = "StreetNameEnglish")
    WebElement streetNameFld;
    @FindBy(id = "BuildingNumber")
    WebElement buildingNumberFld;
    @FindBy(id = "UnitNumber")
    WebElement unitNumberFld;
    @FindBy(id = "ZipCode")
    WebElement zipCodeFld;
    @FindBy(id = "Email")
    WebElement emailFld;
    @FindBy(id = "ddlISDCode")
    WebElement isdCodeDropDownMenu;
    @FindBy(id = "mobileNumber")
    WebElement mobileNumberFld;
    @FindBy(id = "Password")
    WebElement passwordFLd;
    @FindBy(linkText = "Back to Login")
    WebElement backToLoginBtn;

    public SignUpPage(WebDriver driver, NgWebDriver ngWebDriver) {
        super(driver, ngWebDriver);
    }

    public String registerNewAccount(LoginDM loginDM) {
        try {
            Log.info("***** Clicking on Document types Drop Down Menu *****");
            waitUntilElementVisible(documentTypesDropDownMenu);
            Log.info("***** Selecting " + loginDM.getDocumentType() + " Option *****");
            selectFromDropDownMenu(documentTypesDropDownMenu, loginDM.getDocumentType());
            Log.info("***** Setting Passport To : " + loginDM.getDocumentNumber() + " *****");
            passportFld.sendKeys(loginDM.getDocumentNumber());
            Log.info("***** Setting Date of Birth *****");
            try {
                Robot robot = new Robot();
                dateOfBirthFld.sendKeys(Keys.ENTER);
                robot.keyPress(KeyEvent.VK_ENTER);
            } catch (Exception e) {
                Log.info("***** Couldn't Perform Action *****");
            }
            Log.info("***** Clicking on Next Button *****");
            jsClick(nextBtn);
            Log.info("***** Setting First Name To : " + loginDM.getFirstName() + " *****");
            firstNameFld.sendKeys(loginDM.getFirstName());
            Log.info("***** Setting Last Name To : " + loginDM.getLastName() + " *****");
            lastNameFld.sendKeys(loginDM.getLastName());
            Log.info("***** Clicking on Country Of Birth Drop Down Menu *****");
            scrollToElement(countryDropDownMenu);
            Log.info("***** Selecting " + loginDM.getCountry() + " Option *****");
            selectFromDropDownMenu(countryDropDownMenu, loginDM.getCountry());
            Log.info("***** Clicking on Nationality Drop Down Menu *****");
            Log.info("***** Selecting " + loginDM.getNationality() + " Option *****");
            selectFromDropDownMenu(nationalityDropDownMenu, loginDM.getNationality());
            Log.info("***** Clicking on Religion Drop Down Menu *****");
            Log.info("***** Selecting " + loginDM.getReligion() + " Option *****");
            selectFromDropDownMenu(religionDropDownMenu, loginDM.getReligion());
            Log.info("***** Clicking on Marital Status Down Menu *****");
            Log.info("***** Selecting " + loginDM.getMaritalStatus() + " Option *****");
            selectFromDropDownMenu(maritalStatusDropDownMenu, loginDM.getMaritalStatus());
            Log.info("***** Clicking on Male Radio Button *****");
            scrollToElement(maleRadioBtn);
            jsClick(maleRadioBtn);
            Log.info("***** Clicking on Next Button *****");
            jsClick(nextBtn);
            Log.info("***** Clicking on Country Of Residence Drop Down Menu *****");
            Log.info("***** Selecting " + loginDM.getCountry() + " Option *****");
            selectFromDropDownMenu(countryDropDownMenu, loginDM.getCountry());
            Log.info("***** Setting City To : " + loginDM.getCity() + " *****");
            cityFld.sendKeys(loginDM.getCity());
            Log.info("***** Setting District To : " + loginDM.getDistrict() + " *****");
            districtFld.sendKeys(loginDM.getDistrict());
            Log.info("***** Setting Street Name To : " + loginDM.getStreetName() + " *****");
            streetNameFld.sendKeys(loginDM.getStreetName());
            scrollToElement(buildingNumberFld);
            if (loginDM.getBuildingNumber().equalsIgnoreCase(GeneralConstants.RANDOM)) {
                loginDM.setBuildingNumber(randomName);
            }
            Log.info("***** Setting Building Number To : " + loginDM.getBuildingNumber() + " *****");
            buildingNumberFld.sendKeys(loginDM.getBuildingNumber());
            if (loginDM.getUnitNumber().equalsIgnoreCase(GeneralConstants.RANDOM)) {
                loginDM.setUnitNumber(randomName);
            }
            Log.info("***** Setting Unit Number To : " + loginDM.getUnitNumber() + " *****");
            unitNumberFld.sendKeys(loginDM.getUnitNumber());
            if (loginDM.getZipCode().equalsIgnoreCase(GeneralConstants.RANDOM)) {
                loginDM.setZipCode(randomName);
            }
            Log.info("***** Setting Zip Code To : " + loginDM.getZipCode() + " *****");
            zipCodeFld.sendKeys(loginDM.getZipCode());
            Log.info("***** Clicking on Next Button *****");
            jsClick(nextBtn);
            if (loginDM.getUserEmail().equalsIgnoreCase(GeneralConstants.RANDOM)) {
                loginDM.setUserEmail(GeneralConstants.EMAIL_PREFIX + randomMobile + GeneralConstants.EMAIL_DOMAIN);
            }
            Log.info("***** Setting Email To : " + loginDM.getUserEmail() + " *****");
            emailFld.sendKeys(loginDM.getUserEmail());
            Log.info("***** Clicking on ISD Codes Drop Down Menu *****");
            Log.info("***** Selecting " + loginDM.getIsdCode() + " Option *****");
            selectFromDropDownMenu(isdCodeDropDownMenu, loginDM.getIsdCode());
            if (loginDM.getMobileNumber().equalsIgnoreCase(GeneralConstants.RANDOM)) {
                loginDM.setMobileNumber(randomMobile);
            }
            Log.info("***** Setting Mobile Number To : " + loginDM.getMobileNumber() + " *****");
            mobileNumberFld.sendKeys(loginDM.getMobileNumber());
            Log.info("***** Setting Password To : " + loginDM.getPassword() + " *****");
            passwordFLd.sendKeys(loginDM.getPassword());
            Log.info("***** Clicking on Submit Button *****");
            jsClick(submitBtn);
            waitUntilElementVisible(backToLoginBtn);
            Log.info("***** Clicking on Back To Login Button *****");
            jsClick(backToLoginBtn);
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