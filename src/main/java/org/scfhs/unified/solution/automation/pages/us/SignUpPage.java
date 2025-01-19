package org.scfhs.unified.solution.automation.pages.us;

import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.scfhs.unified.solution.automation.constants.GeneralConstants;
import org.scfhs.unified.solution.automation.dataModels.LoginDM;
import org.scfhs.unified.solution.automation.pages.MainPage;
import org.scfhs.unified.solution.automation.utils.Log;
import java.awt.*;
import java.awt.event.KeyEvent;

public class SignUpPage extends MainPage {

    AppiumDriver driver;
    public SignUpPage(AppiumDriver driver) {
        super(driver);
        this.driver = driver;
    }

    private By
            documentTypesDropDownMenu = By.xpath("//select[contains(@id,'DocumentTypes')]");
    private By passportFld = By.id("Passport");
    private By dateOfBirthFld = By.id("DateOfBirth");
    private By firstNameFld = By.id("FirstNameEn");
    private By lastNameFld = By.id("LastNameEn");
    private By maleRadioBtn = By.id("Male");
    private By cityFld = By.id("CityEnglish");
    private By districtFld = By.id("DistrictAreaEnglish");
    private By streetNameFld = By.id("StreetNameEnglish");
    private By buildingNumberFld = By.id("BuildingNumber");
    private By unitNumberFld = By.id("UnitNumber");
    private By zipCodeFld = By.id("ZipCode");
    private By emailFld = By.id("Email");
    private By isdCodeDropDownMenu = By.id("ddlISDCode");
    private By mobileNumberFld = By.id("mobileNumber");
    private By passwordFLd = By.id("Password");
    private By countryDropDownMenu = By.xpath("//select[contains(@id,'ddlCountries')]");
    private By nationalityDropDownMenu = By.xpath("//select[contains(@id,'ddlNationalities')]");
    private By religionDropDownMenu = By.xpath("//select[contains(@id,'ddlReligions')]");
    private By maritalStatusDropDownMenu = By.xpath("//select[contains(@id,'ddlMaritalStatus')]");
    private By backToLoginBtn = By.linkText("Back to Login");

    public String registerNewAccount(LoginDM loginDM) {
        try {
            switchToContext(GeneralConstants.WEB_VIEW);
            Log.info("***** Clicking on Document types Drop Down Menu *****");
            waitUntilElementVisible(documentTypesDropDownMenu);
            Log.info("***** Selecting " + loginDM.getDocumentType() + " Option *****");
            selectFromDropDownMenu(documentTypesDropDownMenu, loginDM.getDocumentType());
            if (loginDM.getDocumentNumber().equalsIgnoreCase(GeneralConstants.RANDOM)) {
                loginDM.setDocumentNumber(randomMobile);
            }
            Log.info("***** Setting Passport To : " + loginDM.getDocumentNumber() + " *****");
            driver.findElement(passportFld).sendKeys(loginDM.getDocumentNumber());
            Log.info("***** Setting Date of Birth *****");
            try {
                Robot robot = new Robot();
                driver.findElement(dateOfBirthFld).sendKeys(Keys.ENTER);
                robot.keyPress(KeyEvent.VK_ENTER);
            } catch (Exception e) {
                Log.info("***** Couldn't Perform Action *****");
            }
            Log.info("***** Selecting " + loginDM.getNationality() + " Option *****");
            selectFromDropDownMenu(nationalityDropDownMenu, loginDM.getNationality());
            Log.info("***** Clicking on Next Button *****");
            jsClick(driver.findElement(nextBtn));
            Log.info("***** Setting First Name To : " + loginDM.getFirstName() + " *****");
            driver.findElement(firstNameFld).sendKeys(loginDM.getFirstName());
            Log.info("***** Setting Last Name To : " + loginDM.getLastName() + " *****");
            driver.findElement(lastNameFld).sendKeys(loginDM.getLastName());
            Log.info("***** Clicking on Country Of Birth Drop Down Menu *****");
            Log.info("***** Selecting " + loginDM.getCountry() + " Option *****");
            selectFromDropDownMenu(countryDropDownMenu, loginDM.getCountry());
            Log.info("***** Clicking on Nationality Drop Down Menu *****");
//            Log.info("***** Selecting " + loginDM.getNationality() + " Option *****");
//            selectFromDropDownMenu(nationalityDropDownMenu, loginDM.getNationality());
            Log.info("***** Clicking on Religion Drop Down Menu *****");
            Log.info("***** Selecting " + loginDM.getReligion() + " Option *****");
            selectFromDropDownMenu(religionDropDownMenu, loginDM.getReligion());
            Log.info("***** Clicking on Marital Status Down Menu *****");
            Log.info("***** Selecting " + loginDM.getMaritalStatus() + " Option *****");
            selectFromDropDownMenu(maritalStatusDropDownMenu, loginDM.getMaritalStatus());
            Log.info("***** Clicking on Male Radio Button *****");
            jsClick(driver.findElement(maleRadioBtn));
            Log.info("***** Clicking on Next Button *****");
            jsClick(driver.findElement(nextBtn));
            Log.info("***** Clicking on Country Of Residence Drop Down Menu *****");
            Log.info("***** Selecting " + loginDM.getCountry() + " Option *****");
            selectFromDropDownMenu(countryDropDownMenu, loginDM.getCountry());
            Log.info("***** Setting City To : " + loginDM.getCity() + " *****");
            driver.findElement(cityFld).sendKeys(loginDM.getCity());
            Log.info("***** Setting District To : " + loginDM.getDistrict() + " *****");
            driver.findElement(districtFld).sendKeys(loginDM.getDistrict());
            Log.info("***** Setting Street Name To : " + loginDM.getStreetName() + " *****");
            driver.findElement(streetNameFld).sendKeys(loginDM.getStreetName());
            if (loginDM.getBuildingNumber().equalsIgnoreCase(GeneralConstants.RANDOM)) {
                loginDM.setBuildingNumber(randomName);
            }
            Log.info("***** Setting Building Number To : " + loginDM.getBuildingNumber() + " *****");
            driver.findElement(buildingNumberFld).sendKeys(loginDM.getBuildingNumber());
            if (loginDM.getUnitNumber().equalsIgnoreCase(GeneralConstants.RANDOM)) {
                loginDM.setUnitNumber(randomName);
            }
            Log.info("***** Setting Unit Number To : " + loginDM.getUnitNumber() + " *****");
            driver.findElement(unitNumberFld).sendKeys(loginDM.getUnitNumber());
            if (loginDM.getZipCode().equalsIgnoreCase(GeneralConstants.RANDOM)) {
                loginDM.setZipCode(randomName);
            }
            Log.info("***** Setting Zip Code To : " + loginDM.getZipCode() + " *****");
            driver.findElement(zipCodeFld).sendKeys(loginDM.getZipCode());
            Log.info("***** Clicking on Next Button *****");
            jsClick(driver.findElement(nextBtn));
            if (loginDM.getUserEmail().equalsIgnoreCase(GeneralConstants.RANDOM)) {
                loginDM.setUserEmail(GeneralConstants.EMAIL_PREFIX + randomMobile + GeneralConstants.EMAIL_DOMAIN);
            }
            Log.info("***** Setting Email To : " + loginDM.getUserEmail() + " *****");
            driver.findElement(emailFld).sendKeys(loginDM.getUserEmail());
            Log.info("***** Clicking on ISD Codes Drop Down Menu *****");
            Log.info("***** Selecting " + loginDM.getIsdCode() + " Option *****");
            selectFromDropDownMenu(isdCodeDropDownMenu, loginDM.getIsdCode());
            if (loginDM.getMobileNumber().equalsIgnoreCase(GeneralConstants.RANDOM)) {
                loginDM.setMobileNumber(randomMobile);
            }
            Log.info("***** Setting Mobile Number To : " + loginDM.getMobileNumber() + " *****");
            driver.findElement(mobileNumberFld).sendKeys(loginDM.getMobileNumber());
            Log.info("***** Setting Password To : " + loginDM.getPassword() + " *****");
            driver.findElement(passwordFLd).sendKeys(loginDM.getPassword());
            Log.info("***** Clicking on Submit Button *****");
            jsClick(driver.findElement(submitBtn));
            waitUntilElementVisible(backToLoginBtn);
            Log.info("***** Clicking on Back To Login Button *****");
            jsClick(driver.findElement(backToLoginBtn));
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