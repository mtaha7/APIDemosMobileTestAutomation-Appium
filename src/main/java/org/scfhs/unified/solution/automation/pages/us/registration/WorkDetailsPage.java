package org.scfhs.unified.solution.automation.pages.us.registration;

import com.paulhammant.ngwebdriver.NgWebDriver;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.scfhs.unified.solution.automation.constants.GeneralConstants;
import org.scfhs.unified.solution.automation.dataModels.ClassificationDM;
import org.scfhs.unified.solution.automation.pages.us.ServicesPage;
import org.scfhs.unified.solution.automation.utils.Log;

public class WorkDetailsPage extends ServicesPage {


    @FindBy(xpath = "//h3[contains(text(),'Work Details')]")
    WebElement workDetailsPageTitleFld;
    @FindBy(xpath = "//h3[contains(text(),'Service Details')]")
    WebElement serviceDetailsPageTitleFld;
    @FindBy(xpath = "//label[contains(text(),'Country of Employment')]/preceding-sibling::p-dropdown/div")
    WebElement countryOfEmploymentDownMenu;
    @FindBy(xpath = "//label[contains(text(),'City of Employment')]/preceding-sibling::p-dropdown/div")
    WebElement cityOfEmploymentDownMenu;
    @FindBy(xpath = "//label[contains(text(),'Sector Type')]/preceding-sibling::p-dropdown/div")
    WebElement sectorTypeDownMenu;
    @FindBy(xpath = "//label[contains(text(),'Instituation')]/preceding-sibling::input")
    WebElement instituationFld;
    @FindBy(xpath = "//label[contains(text(),'Speciality') or contains(text(),'Specialty')]/preceding-sibling::input")
    WebElement specialityFld;
    @FindBy(xpath = "//label[contains(text(),'Job Title')]/preceding-sibling::input")
    WebElement jobTitleFld;
    @FindBy(xpath = "//label[contains(text(),'Description ')]/preceding-sibling::textarea")
    WebElement descriptionFld;
    @FindBy(xpath = "//label[contains(text(),'Start Date')]/preceding-sibling::*//input[@ngbdatepicker]")
    WebElement startDateFld;
    @FindBy(xpath = "//label[contains(text(),'End Date')]/preceding-sibling::*//input[@ngbdatepicker]")
    WebElement endDateFld;
    @FindBy(xpath = "//h4[contains(text(),'Work experience certificate')]/following-sibling::div/input")
    WebElement workExperienceCertificateFld;
    @FindBy(xpath = "//p[contains(text(),'official orgnization issuing')]//input[@type='checkbox']")
    WebElement officialOrganizationCheckBox;
    @FindBy(xpath = "//label[contains(text(),'Country')]/preceding-sibling::p-dropdown/div")
    WebElement countryDownMenu;
    @FindBy(xpath = "//label[contains(text(),'Authority')]/preceding-sibling::input")
    WebElement authorityFld;
    @FindBy(xpath = "(//span[contains(text(),'Professional License')]/../following-sibling::app-drap-to-upload//div/input)[1]")
    WebElement letterFromMinistryOfHealthFld;
    @FindBy(xpath = "//label[contains(text(),'Verification Reference Number')]/preceding-sibling::input")
    WebElement verificationReferenceNumberFld;
    @FindBy(xpath = "//label[contains(text(),'Verification Report of Registration Certificate')]/following-sibling::*//div/input")
    WebElement verificationReportOfRegistrationCertificateFld;
    public WorkDetailsPage(WebDriver driver, NgWebDriver ngWebDriver) {
        super(driver, ngWebDriver);
    }
    public String addWorkDetails(ClassificationDM classificationDM) {
        try {
            if (classificationDM.getUserType().equalsIgnoreCase(GeneralConstants.NEW)) {
                Log.info("***** Work Details *****");
                waitUntilElementVisible(workDetailsPageTitleFld);
                Log.info("***** Clicking on Country Of Employment Dropdown Menu *****");
                jsClick(countryOfEmploymentDownMenu);
                waitUntilAllElementVisible(dropDownMenuOptionsLst);
                Log.info("***** Selecting " + classificationDM.getCountryOfEmployment() + " from Dropdown Menu *****");
                selectOptionFromDropDownMenu(dropDownMenuOptionsLst, classificationDM.getCountryOfEmployment());
                Log.info("***** Clicking on City Of Employment Dropdown Menu *****");
                jsClick(cityOfEmploymentDownMenu);
                delay(GeneralConstants.MIN_TIMEOUT);
                waitUntilAllElementVisible(dropDownMenuOptionsLst);
                Log.info("***** Selecting " + classificationDM.getCityOfEmployment() + " from Dropdown Menu *****");
                selectOptionFromDropDownMenu(dropDownMenuOptionsLst, classificationDM.getCityOfEmployment());
                Log.info("***** Clicking on Sector Type Dropdown Menu *****");
                jsClick(sectorTypeDownMenu);
                delay(GeneralConstants.MIN_TIMEOUT);
                waitUntilAllElementVisible(dropDownMenuOptionsLst);
                Log.info("***** Selecting " + classificationDM.getSectorType() + " from Dropdown Menu *****");
                selectOptionFromDropDownMenu(dropDownMenuOptionsLst, classificationDM.getSectorType());
                Log.info("***** Setting Institution to : " + classificationDM.getInstituation() + " *****");
                instituationFld.sendKeys(classificationDM.getInstituation());
                Log.info("***** Setting Speciality to : " + classificationDM.getSpeciality() + " *****");
                specialityFld.sendKeys(classificationDM.getSpeciality());
                scrollToElement(descriptionFld);
                Log.info("***** Setting Job Title to : " + classificationDM.getJobTitle() + " *****");
                jobTitleFld.sendKeys(classificationDM.getJobTitle());
                Log.info("***** Setting Description to : " + classificationDM.getDescription() + " *****");
                descriptionFld.sendKeys(classificationDM.getDescription());
                Log.info("***** Setting Start Date *****");
                jsClick(startDateFld);
                delay(GeneralConstants.MIN_TIMEOUT);
                jsClick(firstDayFld);
                scrollToElement(addBtn);
                Log.info("***** Setting End Date *****");
                jsClick(endDateFld);
                delay(GeneralConstants.MIN_TIMEOUT);
                jsClick(lastDayFld);
                Log.info("***** Uploading Attachments *****");
                uploadFile(workExperienceCertificateFld, classificationDM.getFilename());
                Log.info("***** Clicking on Add Button *****");
                jsClick(addBtn);
                scrollToElement(officialOrganizationCheckBox);
                Log.info("***** Clicking on Country Dropdown Menu *****");
                jsClick(countryDownMenu);
                waitUntilAllElementVisible(dropDownMenuOptionsLst);
                Log.info("***** Selecting " + classificationDM.getCountry() + " from Dropdown Menu *****");
                selectOptionFromDropDownMenu(dropDownMenuOptionsLst, classificationDM.getCountry());
                Log.info("***** Setting Authority to : " + classificationDM.getAuthority() + " *****");
                authorityFld.sendKeys(classificationDM.getAuthority());
                Log.info("***** Setting Speciality to : " + classificationDM.getSpeciality() + " *****");
                specialityFld.sendKeys(classificationDM.getSpeciality());
                Log.info("***** Setting End Date *****");
                jsClick(endDateFld);
                delay(GeneralConstants.MIN_TIMEOUT);
                lastDayFld.click();
                Log.info("***** Uploading Attachments *****");
                uploadFile(letterFromMinistryOfHealthFld, classificationDM.getFilename());
                if (classificationDM.getVerificationReferenceNumber().equalsIgnoreCase(GeneralConstants.RANDOM)) {
                    classificationDM.setVerificationReferenceNumber(randomName);
                }
                Log.info("***** Setting Verification Reference Number to : " + classificationDM.getVerificationReferenceNumber() + " *****");
                verificationReferenceNumberFld.sendKeys(classificationDM.getVerificationReferenceNumber());
                uploadFile(verificationReportOfRegistrationCertificateFld, classificationDM.getFilename());
                Log.info("***** Clicking on Add Button *****");
                jsClick(addBtn);
                setImplicitWait(GeneralConstants.MIN_TIMEOUT);
                Log.info("***** Clicking on Next Button *****");
                while (true) {
                    try {
                        scrollToElement(nextBtn);
                        jsClick(nextBtn);
                        Log.info("***** Clicked on Next Button *****");
                        serviceDetailsPageTitleFld.isDisplayed();
                        break;
                    } catch (Exception e) {
                        Log.info("***** Re-Clicking on Next Button *****");
                    }
                }
                setImplicitWait(GeneralConstants.GLOBAL_TIMEOUT);
            }
            else {
                waitUntilElementVisible(skipBtn);
                scrollToElement(skipBtn);
                Log.info("***** Clicking on Skip Button *****");
                jsClick(skipBtn);
            }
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

    public String confirmWorkDetails(ClassificationDM classificationDM) {
        try {
            Log.info("***** Confirming Work Details *****");
            waitUntilElementVisible(workDetailsPageTitleFld);
            setImplicitWait(GeneralConstants.MIN_TIMEOUT);
            while (true) {
                try {
                    scrollToElement(nextBtn);
                    jsClick(nextBtn);
                    Log.info("***** Clicked on Next Button *****");
                    serviceDetailsPageTitleFld.isDisplayed();
                    break;
                } catch (Exception e) {
                    Log.info("***** Re-Clicking on Next Button *****");
                }
            }
            setImplicitWait(GeneralConstants.GLOBAL_TIMEOUT);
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
