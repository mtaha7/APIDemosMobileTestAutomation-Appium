package org.scfhs.unified.solution.automation.pages.us.registration;

import com.paulhammant.ngwebdriver.NgWebDriver;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.scfhs.unified.solution.automation.constants.GeneralConstants;
import org.scfhs.unified.solution.automation.dataModels.ClassificationDM;
import org.scfhs.unified.solution.automation.dataModels.ExamDM;
import org.scfhs.unified.solution.automation.pages.us.ServicesPage;
import org.scfhs.unified.solution.automation.utils.Log;

import java.util.List;

public class ServiceDetailsPage extends ServicesPage {


    @FindBy(xpath = "//h3[contains(text(),'Service Details')]")
    WebElement serviceDetailsPageTitleFld;
    @FindBy(xpath = "//h4[contains(text(),'Service Description')]/following-sibling::p")
    WebElement serviceDescriptionFld;
    @FindBy(xpath = "//h4[contains(text(),'Service Requirements')]/following-sibling::ul/li/a")
    List<WebElement> serviceRequirementsLst;
    @FindBy(xpath = "//h4[contains(text(),'Service Process')]/following-sibling::ul/li/span")
    List<WebElement> serviceProcessLst;
    @FindBy(xpath = "//label[contains(text(),'Profession')]/preceding-sibling::p-dropdown/div")
    WebElement professionDropDownMenu;
    @FindBy(xpath = "//label[contains(text(),'Rank')]/preceding-sibling::p-dropdown/div")
    WebElement rankDropDownMenu;
    @FindBy(xpath = "//tbody//td[1]")
    List<WebElement> tracksLst;
    @FindBy(xpath = "//tbody//td[2]")
    List<WebElement> administrationFeesLst;
    @FindBy(xpath = "//tbody//td[3]")
    List<WebElement> serviceFeesLst;
    @FindBy(xpath = "//tbody//td[4]")
    List<WebElement> totalFeesLst;
    @FindBy(xpath = "//label[contains(text(),'professional practice')]/following-sibling::app-select[1]/div/p-dropdown/div")
    WebElement professionalPracticeDownMenu;
    @FindBy(xpath = "//label[contains(text(),'professional practice')]/following-sibling::app-select[2]/div/p-dropdown/div")
    WebElement qualificationsDownMenu;
    @FindBy(xpath = "//label[contains(text(),'Re-Classification Service')]/following-sibling::app-select[1]/div/p-dropdown/div")
    WebElement updateClassificationDownMenu;
    @FindBy(xpath = "//label[contains(text(),'Re-Classification Service')]/following-sibling::app-select[2]/div/p-dropdown/div")
    WebElement updateQualificationsDownMenu;
    @FindBy(xpath = "//label[contains(text(),'Professional Field')]/preceding-sibling::p-dropdown/div")
    WebElement professionalFieldDownMenu;
    @FindBy(xpath = "//label[contains(text(),'Speciality Medical Feild')]/preceding-sibling::p-dropdown/div")
    WebElement specialityMedicalFieldDownMenu;
    @FindBy(xpath = "//label[text()='Speciality']/preceding-sibling::p-dropdown/div")
    WebElement specialityDropDownMenu;
    @FindBy(xpath = "//label[contains(text(),'Qualification')]/preceding-sibling::p-dropdown/div")
    WebElement qualificationDropDownMenu;
    @FindBy(id = "passportNumber")
    WebElement passportNumberFld;
    @FindBy(id = "passportCountry")
    WebElement passportCountryFld;
    @FindBy(xpath = "//label[contains(text(),'Passport Issue Date')]/preceding-sibling::*//input[@ngbdatepicker]")
    WebElement passportIssueDateFld;
    @FindBy(xpath = "//label[contains(text(),'Passport Expiry Date')]/preceding-sibling::*//input[@ngbdatepicker]")
    WebElement passportExpiryDateFld;
    @FindBy(xpath = "//h4[contains(text(),'Passport Copy')]/following-sibling::div/input")
    WebElement passportCopyFld;
    @FindBy(xpath = "//h4[contains(text(),'Service Fees')]/following-sibling::p")
    WebElement serviceFeesFld;
    @FindBy(xpath = "//label[contains(text(),'Applicant Type')]/preceding-sibling::p-dropdown/div")
    WebElement applicantTypeDropDownMenu;
    @FindBy(xpath = "//label[contains(text(),'Internship Start Date')]/preceding-sibling::*//input[@ngbdatepicker]")
    WebElement internshipStartDateFld;
    @FindBy(xpath = "//label[contains(text(),'Internship End Date')]/preceding-sibling::*//input[@ngbdatepicker]")
    WebElement internshipEndDateFld;
    @FindBy(xpath = "//label[contains(text(),'Professional Field')]/preceding-sibling::p-dropdown/div")
    WebElement professionalFieldDropDownMenu;
    @FindBy(xpath = "//label[contains(text(),'Exam Code')]/preceding-sibling::p-dropdown/div")
    WebElement examCodeDropDownMenu;
    @FindBy(xpath = "//app-select[@ng-reflect-name='InternshipCountry']/div/p-dropdown/div")
    WebElement internshipCountryDownMenu;
    @FindBy(xpath = "//app-select[@ng-reflect-name='InternshipCity']/div/p-dropdown/div")
    WebElement internshipCityDownMenu;
    @FindBy(xpath = "//app-select[@ng-reflect-name='InternshipUniversity']/div/p-dropdown/div")
    WebElement internshipUniversityDownMenu;
    @FindBy(xpath = "//app-select[@ng-reflect-name='CountryofQualification']/div/p-dropdown/div")
    WebElement qualificationCountryDownMenu;
    @FindBy(xpath = "//app-select[@ng-reflect-name='City']/div/p-dropdown/div")
    WebElement qualificationCityDownMenu;
    @FindBy(xpath = "//app-select[@ng-reflect-name='University']/div/p-dropdown/div")
    WebElement qualificationUniversityDownMenu;
    @FindBy(id = "fileDropRef")
    WebElement deanApprovalFormFld;
    @FindBy(xpath = "//i[contains(@class,'pi-exclamation-triangle')]/../preceding-sibling::div/span")
    WebElement ongoingRequestFld;
    @FindBy(xpath = "//label[contains(text(),'Re-Classification Reason')]/preceding-sibling::p-dropdown/div")
    WebElement reClassificationReasonDropDownMenu;
    @FindBy(xpath = "//label[contains(text(),'Detailed Reason')]/preceding-sibling::p-dropdown/div")
    WebElement detailedReasonDropDownMenu;
    @FindBy(xpath = "//h3[contains(text(),'Service Summary')]")
    WebElement serviceSummaryPageTitleFld;

    public ServiceDetailsPage(WebDriver driver, NgWebDriver ngWebDriver) {
        super(driver, ngWebDriver);
    }

    public String validateRegistrationServiceContent(ClassificationDM classificationDM) {
        try {
            waitUntilElementVisible(serviceDetailsPageTitleFld);
            Log.info("***** Validating Service Description *****");
            if (!verifyTextContains(serviceDescriptionFld, classificationDM.getServiceDescription()))
                return GeneralConstants.FAILED;
            Log.info("***** Validating Service Requirements *****");
            String res = validateElementsTextIntoList(serviceRequirementsLst, classificationDM.getServiceRequirements());
            if (res.equalsIgnoreCase(GeneralConstants.FAILED)) return GeneralConstants.FAILED;
            scrollToElement(professionDropDownMenu);
            Log.info("***** Validating Service Process *****");
            res = validateElementsTextIntoList(serviceProcessLst, classificationDM.getServiceProcess());
            if (res.equalsIgnoreCase(GeneralConstants.FAILED)) return GeneralConstants.FAILED;
            Log.info("***** Validating Service Fees *****");
            Log.info("***** Clicking on Profession Dropdown Menu *****");
            jsClick(professionDropDownMenu);
            waitUntilAllElementVisible(dropDownMenuOptionsLst);
            Log.info("***** Selecting " + classificationDM.getProfession() + " from Dropdown Menu *****");
            selectOptionFromDropDownMenu(dropDownMenuOptionsLst, classificationDM.getProfession());
            Log.info("***** Clicking on Rank Dropdown Menu *****");
            jsClick(rankDropDownMenu);
            delay(GeneralConstants.MIN_TIMEOUT);
            waitUntilAllElementVisible(dropDownMenuOptionsLst);
            Log.info("***** Selecting " + classificationDM.getRank() + " from Dropdown Menu *****");
            selectOptionFromDropDownMenu(dropDownMenuOptionsLst, classificationDM.getRank());
            scrollToElement(applyBtn);
            Log.info("***** Validating Available Tracks *****");
            res = validateElementsTextIntoList(tracksLst, classificationDM.getTracks());
            if (res.equalsIgnoreCase(GeneralConstants.FAILED)) return GeneralConstants.FAILED;
            Log.info("***** Validating Administration Fees *****");
            res = validateElementsTextIntoList(administrationFeesLst, classificationDM.getAdministrationFees());
            if (res.equalsIgnoreCase(GeneralConstants.FAILED)) return GeneralConstants.FAILED;
            Log.info("***** Validating Service Fees *****");
            res = validateElementsTextIntoList(serviceFeesLst, classificationDM.getServiceFees());
            if (res.equalsIgnoreCase(GeneralConstants.FAILED)) return GeneralConstants.FAILED;
            Log.info("***** Validating Total Fees *****");
            res = validateElementsTextIntoList(totalFeesLst, classificationDM.getTotalFees());
            if (res.equalsIgnoreCase(GeneralConstants.FAILED)) return GeneralConstants.FAILED;

        } catch (Exception e) {
            Log.error("Error occurred in " + new Object() {
            }.getClass().getName() + "." + new Object() {
            }.getClass().getEnclosingMethod().getName(), e);
            return GeneralConstants.FAILED;
        }
        return GeneralConstants.SUCCESS;
    }

    public String applyForRegistrationService(ClassificationDM classificationDM) {
        try {
            waitUntilElementVisible(serviceDetailsPageTitleFld);
            scrollToElement(professionDropDownMenu);
            Log.info("***** Clicking on Profession Dropdown Menu *****");
            jsClick(professionDropDownMenu);
            waitUntilAllElementVisible(dropDownMenuOptionsLst);
            Log.info("***** Selecting " + classificationDM.getProfession() + " from Dropdown Menu *****");
            selectOptionFromDropDownMenu(dropDownMenuOptionsLst, classificationDM.getProfession());
            Log.info("***** Clicking on Rank Dropdown Menu *****");
            jsClick(rankDropDownMenu);
            delay(GeneralConstants.MIN_TIMEOUT);
            waitUntilAllElementVisible(dropDownMenuOptionsLst);
            Log.info("***** Selecting " + classificationDM.getRank() + " from Dropdown Menu *****");
            selectOptionFromDropDownMenu(dropDownMenuOptionsLst, classificationDM.getRank());
            scrollToElement(applyBtn);
            jsClick(applyBtn);
            if (classificationDM.getTestType().equalsIgnoreCase(GeneralConstants.TEST_CASE_METHOD_EXIST) ||
                    classificationDM.getTestType().equalsIgnoreCase(GeneralConstants.TEST_CASE_METHOD_ONGOING))
                return validateOngoingRequestsMsg(classificationDM);
            else {
                waitUntilElementVisible(professionalPracticeDownMenu);
                Log.info("***** Clicking on Profession Practice Dropdown Menu *****");
                jsClick(professionalPracticeDownMenu);
                waitUntilAllElementVisible(dropDownMenuOptionsLst);
                Log.info("***** Selecting " + classificationDM.getProfessionPractice() + " from Dropdown Menu *****");
                selectOptionFromDropDownMenu(dropDownMenuOptionsLst, classificationDM.getProfessionPractice());
                Log.info("***** Clicking on Qualifications Dropdown Menu *****");
                jsClick(qualificationsDownMenu);
                delay(GeneralConstants.MIN_TIMEOUT);
                waitUntilAllElementVisible(dropDownMenuOptionsLst);
                Log.info("***** Selecting " + classificationDM.getQualifications() + " from Dropdown Menu *****");
                selectOptionFromDropDownMenu(dropDownMenuOptionsLst, classificationDM.getQualifications());
                Log.info("***** Clicking on Continue Button *****");
                continueBtn.click();
                waitUntilAllElementVisible(radioButtonsLst);
                Log.info("***** Selecting Values for Radio Buttons *****");
                selectValueForRadioButtonList(radioButtonsLst);
                delay(GeneralConstants.MIN_TIMEOUT);
                Log.info("***** Clicking on Continue Button *****");
                continueBtn.click();
            }
        } catch (Exception e) {
            Log.error("Error occurred in " + new Object() {
            }.getClass().getName() + "." + new Object() {
            }.getClass().getEnclosingMethod().getName(), e);
            return GeneralConstants.FAILED;
        }
        return GeneralConstants.SUCCESS;
    }

    public String addServiceDetails(ClassificationDM classificationDM) {
        try {
            Log.info("***** Service Details *****");
            waitUntilElementVisible(serviceDetailsPageTitleFld);
            Log.info("***** Clicking on Professional Field Dropdown Menu *****");
            jsClick(professionalFieldDownMenu);
            waitUntilAllElementVisible(dropDownMenuOptionsLst);
            Log.info("***** Selecting " + classificationDM.getProfessionalField() + " from Dropdown Menu *****");
            selectOptionFromDropDownMenu(dropDownMenuOptionsLst, classificationDM.getProfessionalField());
            Log.info("***** Clicking on Speciality Medical Field Dropdown Menu *****");
            jsClick(specialityMedicalFieldDownMenu);
            delay(GeneralConstants.MIN_TIMEOUT);
            waitUntilAllElementVisible(dropDownMenuOptionsLst);
            Log.info("***** Selecting " + classificationDM.getSpecialityMedicalField() + " from Dropdown Menu *****");
            selectOptionFromDropDownMenu(dropDownMenuOptionsLst, classificationDM.getSpecialityMedicalField());
            Log.info("***** Clicking on Speciality Dropdown Menu *****");
            jsClick(specialityDropDownMenu);
            delay(GeneralConstants.MIN_TIMEOUT);
            waitUntilAllElementVisible(dropDownMenuOptionsLst);
            Log.info("***** Selecting " + classificationDM.getSpeciality() + " from Dropdown Menu *****");
            selectOptionFromDropDownMenu(dropDownMenuOptionsLst, classificationDM.getSpeciality());
            Log.info("***** Clicking on Qualification Dropdown Menu *****");
            jsClick(qualificationDropDownMenu);
            delay(GeneralConstants.MIN_TIMEOUT);
            waitUntilAllElementVisible(dropDownMenuOptionsLst);
            Log.info("***** Selecting " + classificationDM.getQualification() + " from Dropdown Menu *****");
            selectOptionFromDropDownMenu(dropDownMenuOptionsLst, classificationDM.getQualification());
            if (classificationDM.getUserType().equalsIgnoreCase(GeneralConstants.NEW)) {
                scrollToElement(passportExpiryDateFld);
                if (classificationDM.getPassportNumber().equalsIgnoreCase(GeneralConstants.RANDOM)) {
                    classificationDM.setPassportNumber(randomName);
                }
                Log.info("***** Setting Passport Number to : " + classificationDM.getPassportNumber() + " *****");
                passportNumberFld.sendKeys(classificationDM.getPassportNumber());
                Log.info("***** Setting Passport Country to : " + classificationDM.getPassportCountry() + " *****");
                passportCountryFld.sendKeys(classificationDM.getPassportCountry());
                Log.info("***** Setting Passport Issue Date *****");
                jsClick(passportIssueDateFld);
                delay(GeneralConstants.MIN_TIMEOUT);
                firstDayFld.click();
                Log.info("***** Setting Passport Expiry Date *****");
                jsClick(passportExpiryDateFld);
                delay(GeneralConstants.MIN_TIMEOUT);
                jsClick(lastDayFld);
                scrollToElement(continueBtn);
                Log.info("***** Uploading Attachments *****");
                uploadFile(passportCopyFld, classificationDM.getFilename());
//                waitUntilElementVisible(progressBarFld);
                Log.info("***** Uploading Completed *****");
                Log.info("***** Selecting Values for Radio Buttons *****");
                selectValueForRadioButtonList(radioButtonsLst);
                delay(GeneralConstants.MIN_TIMEOUT);
                scrollToEndOfPage();
                delay(GeneralConstants.MIN_TIMEOUT);
            } else {
                Log.info("***** Selecting Values for Radio Buttons *****");
                selectValueForRadioButtonList(radioButtonsLst);
            }
            Log.info("***** Clicking on Continue Button *****");
            jsClick(continueBtn);
        } catch (Exception e) {
            Log.error("Error occurred in " + new Object() {
            }.getClass().getName() + "." + new Object() {
            }.getClass().getEnclosingMethod().getName(), e);
            return GeneralConstants.FAILED;
        }
        return GeneralConstants.SUCCESS;
    }

    public String validateNationalExamServiceContent(ExamDM examDM) {
        try {
            waitUntilElementVisible(serviceDetailsPageTitleFld);
            Log.info("***** Validating Service Description *****");
            if (!verifyTextContains(serviceDescriptionFld, examDM.getServiceDescription()))
                return GeneralConstants.FAILED;
            Log.info("***** Validating Service Requirements *****");
            String res = validateElementsTextIntoList(serviceRequirementsLst, examDM.getServiceRequirements());
            if (res.equalsIgnoreCase(GeneralConstants.FAILED)) return GeneralConstants.FAILED;
            scrollToElement(serviceFeesFld);
            Log.info("***** Validating Service Process *****");
            res = validateElementsTextIntoList(serviceProcessLst, examDM.getServiceProcess());
            if (res.equalsIgnoreCase(GeneralConstants.FAILED)) return GeneralConstants.FAILED;
            Log.info("***** Validating Service Fees *****");
            if (!verifyTextContains(serviceFeesFld, examDM.getServiceFees())) return GeneralConstants.FAILED;
        } catch (Exception e) {
            Log.error("Error occurred in " + new Object() {
            }.getClass().getName() + "." + new Object() {
            }.getClass().getEnclosingMethod().getName(), e);
            return GeneralConstants.FAILED;
        }
        return GeneralConstants.SUCCESS;
    }

    public String applyForNationalExamService(ExamDM examDM) {
        try {
            waitUntilElementVisible(applyBtn);
            scrollToElement(applyBtn);
            Log.info("***** Clicking on Apply Button *****");
            jsClick(applyBtn);
            waitUntilElementVisible(continueBtn);
            Log.info("***** Clicking on Continue Button *****");
            jsClick(continueBtn);
            waitUntilElementVisible(applicantTypeDropDownMenu);
            Log.info("***** Clicking on Applicant Type Dropdown Menu *****");
            jsClick(applicantTypeDropDownMenu);
            waitUntilAllElementVisible(dropDownMenuOptionsLst);
            Log.info("***** Selecting " + examDM.getApplicantType() + " from Dropdown Menu *****");
            selectOptionFromDropDownMenu(dropDownMenuOptionsLst, examDM.getApplicantType());
            Log.info("***** Setting Internship Start Date *****");
            jsClick(internshipStartDateFld);
            delay(GeneralConstants.MIN_TIMEOUT);
            jsClick(firstDayFld);
            Log.info("***** Setting Internship  End Date *****");
            jsClick(internshipEndDateFld);
            delay(GeneralConstants.MIN_TIMEOUT);
            jsClick(lastDayFld);
            Log.info("***** Clicking on Professional Field Dropdown Menu *****");
            jsClick(professionalFieldDropDownMenu);
            delay(GeneralConstants.MIN_TIMEOUT);
            waitUntilAllElementVisible(dropDownMenuOptionsLst);
            Log.info("***** Selecting " + examDM.getProfessionalField() + " from Dropdown Menu *****");
            selectOptionFromDropDownMenu(dropDownMenuOptionsLst, examDM.getProfessionalField());
            Log.info("***** Clicking on Exam Code Dropdown Menu *****");
            jsClick(examCodeDropDownMenu);
            delay(GeneralConstants.MIN_TIMEOUT);
            waitUntilAllElementVisible(dropDownMenuOptionsLst);
            Log.info("***** Selecting " + examDM.getExamCode() + " from Dropdown Menu *****");
            selectOptionFromDropDownMenu(dropDownMenuOptionsLst, examDM.getExamCode());
            scrollToElement(internshipUniversityDownMenu);
            Log.info("***** Clicking on Internship Country Dropdown Menu *****");
            jsClick(internshipCountryDownMenu);
            delay(GeneralConstants.MIN_TIMEOUT);
            waitUntilAllElementVisible(dropDownMenuOptionsLst);
            Log.info("***** Selecting " + examDM.getInternshipCountry() + " from Dropdown Menu *****");
            selectOptionFromDropDownMenu(dropDownMenuOptionsLst, examDM.getInternshipCountry());
            Log.info("***** Clicking on Internship City Dropdown Menu *****");
            jsClick(internshipCityDownMenu);
            delay(GeneralConstants.MIN_TIMEOUT);
            waitUntilAllElementVisible(dropDownMenuOptionsLst);
            Log.info("***** Selecting " + examDM.getInternshipCity() + " from Dropdown Menu *****");
            selectOptionFromDropDownMenu(dropDownMenuOptionsLst, examDM.getInternshipCity());
            Log.info("***** Clicking on Internship University Dropdown Menu *****");
            jsClick(internshipUniversityDownMenu);
            delay(GeneralConstants.MIN_TIMEOUT);
            waitUntilAllElementVisible(dropDownMenuOptionsLst);
            Log.info("***** Selecting " + examDM.getInternshipUniversity() + " from Dropdown Menu *****");
            selectOptionFromDropDownMenu(dropDownMenuOptionsLst, examDM.getInternshipUniversity());
            Log.info("***** Clicking on Qualification Country Dropdown Menu *****");
            scrollToElement(qualificationUniversityDownMenu);
            jsClick(qualificationCountryDownMenu);
            delay(GeneralConstants.MIN_TIMEOUT);
            waitUntilAllElementVisible(dropDownMenuOptionsLst);
            Log.info("***** Selecting " + examDM.getQualificationCountry() + " from Dropdown Menu *****");
            selectOptionFromDropDownMenu(dropDownMenuOptionsLst, examDM.getQualificationCountry());
            scrollToElement(qualificationCityDownMenu);
            Log.info("***** Clicking on Qualification City Dropdown Menu *****");
            jsClick(qualificationCityDownMenu);
            delay(GeneralConstants.MIN_TIMEOUT);
            waitUntilAllElementVisible(dropDownMenuOptionsLst);
            Log.info("***** Selecting " + examDM.getQualificationCity() + " from Dropdown Menu *****");
            selectOptionFromDropDownMenu(dropDownMenuOptionsLst, examDM.getQualificationCity());
            Log.info("***** Clicking on Qualification University Dropdown Menu *****");
            jsClick(qualificationUniversityDownMenu);
            delay(GeneralConstants.MIN_TIMEOUT);
            waitUntilAllElementVisible(dropDownMenuOptionsLst);
            Log.info("***** Selecting " + examDM.getQualificationUniversity() + " from Dropdown Menu *****");
            selectOptionFromDropDownMenu(dropDownMenuOptionsLst, examDM.getQualificationUniversity());
            scrollToElement(continueBtn);
            Log.info("***** Uploading Attachments *****");
            uploadFile(deanApprovalFormFld, examDM.getFilename());
//            waitUntilElementVisible(progressBarFld);
            delay(GeneralConstants.MIN_TIMEOUT);
            Log.info("***** Clicking on Continue Button *****");
            jsClick(continueBtn);
        } catch (Exception e) {
            Log.error("Error occurred in " + new Object() {
            }.getClass().getName() + "." + new Object() {
            }.getClass().getEnclosingMethod().getName(), e);
            return GeneralConstants.FAILED;
        }
        return GeneralConstants.SUCCESS;
    }

    public String validateAppealRequestServiceContent(ClassificationDM classificationDM) {
        try {
            waitUntilElementVisible(serviceDetailsPageTitleFld);
            Log.info("***** Validating Service Description *****");
            if (!verifyTextContains(serviceDescriptionFld, classificationDM.getServiceDescription()))
                return GeneralConstants.FAILED;
            Log.info("***** Validating Service Requirements *****");
            String res = validateElementsTextIntoList(serviceRequirementsLst, classificationDM.getServiceRequirements());
            if (res.equalsIgnoreCase(GeneralConstants.FAILED))
                return GeneralConstants.FAILED;
            scrollToElement(applyBtn);
            Log.info("***** Validating Service Process *****");
            res = validateElementsTextIntoList(serviceProcessLst, classificationDM.getServiceProcess());
            if (res.equalsIgnoreCase(GeneralConstants.FAILED))
                return GeneralConstants.FAILED;
            Log.info("***** Validating Service Fees *****");
            if (!verifyTextContains(serviceFeesFld, classificationDM.getServiceFees()))
                return GeneralConstants.FAILED;

        } catch (Exception e) {
            Log.error("Error occurred in " + new Object() {
            }.getClass().getName() + "." + new Object() {
            }.getClass().getEnclosingMethod().getName(), e);
            return GeneralConstants.FAILED;
        }
        return GeneralConstants.SUCCESS;
    }

    public String validateOngoingRequestsMsg(ClassificationDM classificationDM) {
        try {
            waitUntilElementVisible(ongoingRequestFld);
            switch (classificationDM.getTestType()) {
                case (GeneralConstants.TEST_CASE_METHOD_CHECK): {
                    if (!verifyTextContains(ongoingRequestFld, GeneralConstants.ONGOING_NATIONAL_EXAM))
                        return GeneralConstants.FAILED;
                    break;
                }
                case (GeneralConstants.TEST_CASE_METHOD_ONGOING): {
                    if (!(verifyTextContains(ongoingRequestFld, GeneralConstants.ONGOING_CLASSIFICATION_REQUEST) ||
                            verifyTextContains(ongoingRequestFld, GeneralConstants.ONGOING_REQUEST_EXISTS)))
                        return GeneralConstants.FAILED;
                    break;
                }
            }
            Log.info("***** Clicking on Close Button *****");
            closeBtn.click();
        } catch (Exception e) {
            Log.error("Error occurred in " + new Object() {
            }.getClass().getName() + "." + new Object() {
            }.getClass().getEnclosingMethod().getName(), e);
            return GeneralConstants.FAILED;
        }
        return GeneralConstants.SUCCESS;
    }

    public String validateUpdateClassificationServiceContent(ClassificationDM classificationDM) {
        try {
            waitUntilElementVisible(serviceDetailsPageTitleFld);
            Log.info("***** Validating Service Description *****");
            if (!verifyTextContains(serviceDescriptionFld, classificationDM.getServiceDescription()))
                return GeneralConstants.FAILED;
            Log.info("***** Validating Service Requirements *****");
            String res = validateElementsTextIntoList(serviceRequirementsLst, classificationDM.getServiceRequirements());
            if (res.equalsIgnoreCase(GeneralConstants.FAILED)) return GeneralConstants.FAILED;
            scrollToElement(professionDropDownMenu);
            Log.info("***** Validating Service Process *****");
            res = validateElementsTextIntoList(serviceProcessLst, classificationDM.getServiceProcess());
            if (res.equalsIgnoreCase(GeneralConstants.FAILED)) return GeneralConstants.FAILED;
            Log.info("***** Validating Service Fees *****");
            Log.info("***** Clicking on Profession Dropdown Menu *****");
            jsClick(professionDropDownMenu);
            waitUntilAllElementVisible(dropDownMenuOptionsLst);
            Log.info("***** Selecting " + classificationDM.getProfession() + " from Dropdown Menu *****");
            selectOptionFromDropDownMenu(dropDownMenuOptionsLst, classificationDM.getProfession());
            Log.info("***** Clicking on Rank Dropdown Menu *****");
            jsClick(rankDropDownMenu);
            delay(GeneralConstants.MIN_TIMEOUT);
            waitUntilAllElementVisible(dropDownMenuOptionsLst);
            Log.info("***** Selecting " + classificationDM.getRank() + " from Dropdown Menu *****");
            selectOptionFromDropDownMenu(dropDownMenuOptionsLst, classificationDM.getRank());
            scrollToElement(applyBtn);
            Log.info("***** Validating Available Tracks *****");
            res = validateElementsTextIntoList(tracksLst, classificationDM.getTracks());
            if (res.equalsIgnoreCase(GeneralConstants.FAILED)) return GeneralConstants.FAILED;
            Log.info("***** Validating Administration Fees *****");
            res = validateElementsTextIntoList(administrationFeesLst, classificationDM.getAdministrationFees());
            if (res.equalsIgnoreCase(GeneralConstants.FAILED)) return GeneralConstants.FAILED;
            Log.info("***** Validating Service Fees *****");
            res = validateElementsTextIntoList(serviceFeesLst, classificationDM.getServiceFees());
            if (res.equalsIgnoreCase(GeneralConstants.FAILED)) return GeneralConstants.FAILED;
            Log.info("***** Validating Total Fees *****");
            res = validateElementsTextIntoList(totalFeesLst, classificationDM.getTotalFees());
            if (res.equalsIgnoreCase(GeneralConstants.FAILED)) return GeneralConstants.FAILED;

        } catch (Exception e) {
            Log.error("Error occurred in " + new Object() {
            }.getClass().getName() + "." + new Object() {
            }.getClass().getEnclosingMethod().getName(), e);
            return GeneralConstants.FAILED;
        }
        return GeneralConstants.SUCCESS;
    }

    public String applyForUpdateClassificationService(ClassificationDM classificationDM) {
        try {
            waitUntilElementVisible(serviceDetailsPageTitleFld);
            scrollToElement(professionDropDownMenu);
            Log.info("***** Clicking on Profession Dropdown Menu *****");
            jsClick(professionDropDownMenu);
            waitUntilAllElementVisible(dropDownMenuOptionsLst);
            Log.info("***** Selecting " + classificationDM.getProfession() + " from Dropdown Menu *****");
            selectOptionFromDropDownMenu(dropDownMenuOptionsLst, classificationDM.getProfession());
            Log.info("***** Clicking on Rank Dropdown Menu *****");
            jsClick(rankDropDownMenu);
            delay(GeneralConstants.MIN_TIMEOUT);
            waitUntilAllElementVisible(dropDownMenuOptionsLst);
            Log.info("***** Selecting " + classificationDM.getRank() + " from Dropdown Menu *****");
            selectOptionFromDropDownMenu(dropDownMenuOptionsLst, classificationDM.getRank());
            scrollToElement(applyBtn);
            jsClick(applyBtn);
            if (classificationDM.getTestType().equalsIgnoreCase(GeneralConstants.TEST_CASE_METHOD_EXIST) ||
                    classificationDM.getTestType().equalsIgnoreCase(GeneralConstants.TEST_CASE_METHOD_ONGOING))
                return validateOngoingRequestsMsg(classificationDM);
            else {
                waitUntilElementVisible(updateClassificationDownMenu);
                Log.info("***** Clicking on Update Classification Reason Dropdown Menu *****");
                jsClick(updateClassificationDownMenu);
                waitUntilAllElementVisible(dropDownMenuOptionsLst);
                Log.info("***** Selecting " + classificationDM.getProfessionPractice() + " from Dropdown Menu *****");
                selectOptionFromDropDownMenu(dropDownMenuOptionsLst, classificationDM.getProfessionPractice());
                Log.info("***** Clicking on Update Qualifications Dropdown Menu *****");
                jsClick(updateQualificationsDownMenu);
                delay(GeneralConstants.MIN_TIMEOUT);
                waitUntilAllElementVisible(dropDownMenuOptionsLst);
                Log.info("***** Selecting " + classificationDM.getQualifications() + " from Dropdown Menu *****");
                selectOptionFromDropDownMenu(dropDownMenuOptionsLst, classificationDM.getQualifications());
                Log.info("***** Clicking on Continue Button *****");
                continueBtn.click();
                waitUntilAllElementVisible(radioButtonsLst);
                Log.info("***** Selecting Values for Radio Buttons *****");
                selectValueForRadioButtonList(radioButtonsLst);
                delay(GeneralConstants.MIN_TIMEOUT);
                Log.info("***** Clicking on Continue Button *****");
                continueBtn.click();
            }
        } catch (Exception e) {
            Log.error("Error occurred in " + new Object() {
            }.getClass().getName() + "." + new Object() {
            }.getClass().getEnclosingMethod().getName(), e);
            return GeneralConstants.FAILED;
        }
        return GeneralConstants.SUCCESS;
    }

    public String selectReasonForUpdateClassificationService(ClassificationDM classificationDM) {
        try {
            waitUntilElementVisible(serviceDetailsPageTitleFld);
            Log.info("***** Clicking on Re-Classification Reason Dropdown Menu *****");
            jsClick(reClassificationReasonDropDownMenu);
            waitUntilAllElementVisible(dropDownMenuOptionsLst);
            Log.info("***** Selecting " + classificationDM.getUpdateClassificationReason() + " from Dropdown Menu *****");
            selectOptionFromDropDownMenu(dropDownMenuOptionsLst, classificationDM.getUpdateClassificationReason());
            Log.info("***** Clicking on Detailed Reason Dropdown Menu *****");
            jsClick(detailedReasonDropDownMenu);
            delay(GeneralConstants.MIN_TIMEOUT);
            waitUntilAllElementVisible(dropDownMenuOptionsLst);
            Log.info("***** Selecting " + classificationDM.getDetailedReason() + " from Dropdown Menu *****");
            selectOptionFromDropDownMenu(dropDownMenuOptionsLst, classificationDM.getDetailedReason());
            setImplicitWait(GeneralConstants.MIN_TIMEOUT);
            while (true) {
                try {
                    scrollToElement(continueBtn);
                    jsClick(continueBtn);
                    Log.info("***** Clicked on Continue Button *****");
                    serviceSummaryPageTitleFld.isDisplayed();
                    break;
                } catch (Exception e) {
                    Log.info("***** Re-Clicking on Continue Button *****");
                }
            }
            setImplicitWait(GeneralConstants.GLOBAL_TIMEOUT);
        } catch (Exception e) {
            Log.error("Error occurred in " + new Object() {
            }.getClass().getName() + "." + new Object() {
            }.getClass().getEnclosingMethod().getName(), e);
            return GeneralConstants.FAILED;
        }
        return GeneralConstants.SUCCESS;
    }
}
