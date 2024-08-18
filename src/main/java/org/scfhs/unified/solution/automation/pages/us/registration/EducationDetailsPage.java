package org.scfhs.unified.solution.automation.pages.us.registration;

import com.paulhammant.ngwebdriver.NgWebDriver;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.scfhs.unified.solution.automation.constants.GeneralConstants;
import org.scfhs.unified.solution.automation.dataModels.ClassificationDM;
import org.scfhs.unified.solution.automation.pages.us.ServicesPage;
import org.scfhs.unified.solution.automation.utils.Log;

public class EducationDetailsPage extends ServicesPage {


    @FindBy(xpath = "//h3[contains(text(),'Education Details')]")
    WebElement educationDetailsPageTitleFld;
    @FindBy(xpath = "//h3[contains(text(),'Work Details')]")
    WebElement workDetailsPageTitleFld;
    @FindBy(xpath = "//label[contains(text(),'Country')]/preceding-sibling::p-dropdown/div")
    WebElement qualificationCountryDownMenu;
    @FindBy(xpath = "//label[contains(text(),'Awarding Authority')]/preceding-sibling::p-dropdown/div")
    WebElement qualificationAwardingAuthorityDownMenu;
    @FindBy(xpath = "//label[contains(text(),'Degree')]/preceding-sibling::p-dropdown/div")
    WebElement qualificationDegreeDownMenu;
    @FindBy(xpath = "//label[contains(text(),'Title')]/preceding-sibling::p-dropdown/div")
    WebElement qualificationTitleDownMenu;
    @FindBy(xpath = "//input[@ngbdatepicker]")
    WebElement graduationDateFld;
    @FindBy(xpath = "//label[contains(text(),'Period of Study')]/preceding-sibling::p-dropdown/div")
    WebElement periodOfStudyDownMenu;
    @FindBy(xpath = "//h4[contains(text(),'Qualification Certificate')]/following-sibling::div/input")
    WebElement qualificationCertificateFld;
    @FindBy(xpath = "//h4[contains(text(),'Academic Transcript')]/following-sibling::div/input")
    WebElement academicTranscriptFld;
    @FindBy(xpath = "//h4[contains(text(),'Verification Report')]/following-sibling::div/input")
    WebElement verificationReportFld;
    @FindBy(xpath = "//label[contains(text(),'Verification Reference Number')]/preceding-sibling::input")
    WebElement verificationReferenceNumberFld;
    @FindBy(xpath = "//h4[contains(text(),'Ministry of Education Equivalency Copy')]/following-sibling::div/input")
    WebElement ministryOfEducationEquivalencyFld;
    @FindBy(xpath = "//label[contains(text(),'Add Another Document')]/preceding-sibling::p-dropdown/div")
    WebElement addAnotherDocumentDownMenu;
    @FindBy(xpath = "//textarea[contains(@placeholder,'Description')]")
    WebElement descriptionFld;
    @FindBy(xpath = "//h4/following-sibling::div/input")
    WebElement addAnotherDocumentFld;
    @FindBy(xpath = "//span[contains(text(),'Qualification Details')]")
    WebElement qualificationDetailsFld;

    public EducationDetailsPage(WebDriver driver, NgWebDriver ngWebDriver) {
        super(driver, ngWebDriver);
    }

    public String addEducationDetails(ClassificationDM classificationDM) {
        try {
            Log.info("***** Educational Details *****");
            waitUntilElementVisible(educationDetailsPageTitleFld);
            Log.info("***** Clicking on Qualification Country Dropdown Menu *****");
            jsClick(qualificationCountryDownMenu);
            waitUntilAllElementVisible(dropDownMenuOptionsLst);
            Log.info("***** Selecting " + classificationDM.getQualificationCountry() + " from Dropdown Menu *****");
            selectOptionFromDropDownMenu(dropDownMenuOptionsLst, classificationDM.getQualificationCountry());
            Log.info("***** Clicking on Qualification Awarding Authority Dropdown Menu *****");
            jsClick(qualificationAwardingAuthorityDownMenu);
            delay(GeneralConstants.MIN_TIMEOUT);
            waitUntilAllElementVisible(dropDownMenuOptionsLst);
            Log.info("***** Selecting " + classificationDM.getQualificationAwardingAuthority() + " from Dropdown Menu *****");
            selectOptionFromDropDownMenu(dropDownMenuOptionsLst, classificationDM.getQualificationAwardingAuthority());
            Log.info("***** Clicking on Qualification Degree Dropdown Menu *****");
            jsClick(qualificationDegreeDownMenu);
            delay(GeneralConstants.MIN_TIMEOUT);
            waitUntilAllElementVisible(dropDownMenuOptionsLst);
            Log.info("***** Selecting " + classificationDM.getQualificationDegree() + " from Dropdown Menu *****");
            selectOptionFromDropDownMenu(dropDownMenuOptionsLst, classificationDM.getQualificationDegree());
            Log.info("***** Clicking on Qualification Title Dropdown Menu *****");
            jsClick(qualificationTitleDownMenu);
            delay(GeneralConstants.MIN_TIMEOUT);
            waitUntilAllElementVisible(dropDownMenuOptionsLst);
            Log.info("***** Selecting " + classificationDM.getQualificationTitle() + " from Dropdown Menu *****");
            selectOptionFromDropDownMenu(dropDownMenuOptionsLst, classificationDM.getQualificationTitle());
            Log.info("***** Setting Graduation Date *****");
            graduationDateFld.click();
            delay(GeneralConstants.MIN_TIMEOUT);
            firstDayFld.click();
            Log.info("***** Clicking on Period Of Study Dropdown Menu *****");
            jsClick(periodOfStudyDownMenu);
            delay(GeneralConstants.MIN_TIMEOUT);
            waitUntilAllElementVisible(dropDownMenuOptionsLst);
            Log.info("***** Selecting " + classificationDM.getPeriodOfStudy() + " from Dropdown Menu *****");
            selectOptionFromDropDownMenu(dropDownMenuOptionsLst, classificationDM.getPeriodOfStudy());
            scrollToElement(addBtn);
            Log.info("***** Uploading Attachments *****");
            uploadFile(qualificationCertificateFld, classificationDM.getFilename());
            delay(GeneralConstants.MIN_TIMEOUT);
            uploadFile(academicTranscriptFld, classificationDM.getFilename());
            delay(GeneralConstants.MIN_TIMEOUT);
            if (classificationDM.getUserType().equalsIgnoreCase(GeneralConstants.NEW))
                uploadFile(verificationReportFld, classificationDM.getFilename());
            else
                uploadFile(ministryOfEducationEquivalencyFld, classificationDM.getFilename());
            if (classificationDM.getVerificationReferenceNumber().equalsIgnoreCase(GeneralConstants.RANDOM)) {
                classificationDM.setVerificationReferenceNumber(randomName + randomMobile);
            }
            Log.info("***** Setting Verification Reference Number to : " + classificationDM.getVerificationReferenceNumber() + " *****");
            verificationReferenceNumberFld.sendKeys(classificationDM.getVerificationReferenceNumber());
            Log.info("***** Clicking on Add Button *****");
            addBtn.click();
            setImplicitWait(GeneralConstants.MIN_TIMEOUT);
            while (true) {
                try {
                    scrollToElement(nextBtn);
                    jsClick(nextBtn);
                    Log.info("***** Clicked on Next Button *****");
                    workDetailsPageTitleFld.isDisplayed();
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

    public String reSubmitEducationDetails(ClassificationDM classificationDM) {
        try {
            Log.info("***** Re-Submit Educational Details *****");
            if (classificationDM.getUserType().equalsIgnoreCase(GeneralConstants.NEW)) {
                waitUntilElementVisible(qualificationCountryDownMenu);
                scrollToElement(updateBtn);
                Log.info("***** Uploading Attachments *****");
                uploadFile(qualificationCertificateFld, classificationDM.getFilename());
                delay(GeneralConstants.MIN_TIMEOUT);
                uploadFile(academicTranscriptFld, classificationDM.getFilename());
                delay(GeneralConstants.MIN_TIMEOUT);
                if (classificationDM.getUserType().equalsIgnoreCase(GeneralConstants.NEW))
                    uploadFile(verificationReportFld, classificationDM.getFilename());
                else
                    uploadFile(ministryOfEducationEquivalencyFld, classificationDM.getFilename());
                if (classificationDM.getVerificationReferenceNumber().equalsIgnoreCase(GeneralConstants.RANDOM)) {
                    classificationDM.setVerificationReferenceNumber(randomName + randomMobile);
                }
                Log.info("***** Setting Verification Reference Number to : " + classificationDM.getVerificationReferenceNumber() + " *****");
                verificationReferenceNumberFld.sendKeys(classificationDM.getVerificationReferenceNumber());
            }
            else if (classificationDM.getUserType().equalsIgnoreCase(GeneralConstants.APPROVED)) {
                Log.info("***** Uploading Attachments *****");
                uploadFile(addAnotherDocumentFld, classificationDM.getFilename());
            }
            Log.info("***** Clicking on Update Button *****");
            jsClick(updateBtn);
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

    public String confirmEducationDetails(ClassificationDM classificationDM) {
        try {
            Log.info("***** Confirming Educational Details *****");
            waitUntilElementVisible(educationDetailsPageTitleFld);
            Log.info("***** Clicking on Add Another Document Dropdown Menu *****");
            jsClick(addAnotherDocumentDownMenu);
            delay(GeneralConstants.MIN_TIMEOUT);
            waitUntilAllElementVisible(dropDownMenuOptionsLst);
            Log.info("***** Selecting " + classificationDM.getOtherDocuments() + " from Dropdown Menu *****");
            selectOptionFromDropDownMenu(dropDownMenuOptionsLst, classificationDM.getOtherDocuments());
            Log.info("***** Setting Description to : " + classificationDM.getDescription() + " *****");
            descriptionFld.sendKeys(classificationDM.getDescription());
            Log.info("***** Uploading Attachments *****");
            uploadFile(addAnotherDocumentFld, classificationDM.getFilename());
            Log.info("***** Clicking on Add Button *****");
            jsClick(addBtn);
            waitUntilElementVisible(nextBtn);
            setImplicitWait(GeneralConstants.MIN_TIMEOUT);
            while (true) {
                try {
                    scrollToElement(nextBtn);
                    jsClick(nextBtn);
                    Log.info("***** Clicked on Next Button *****");
                    workDetailsPageTitleFld.isDisplayed();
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
