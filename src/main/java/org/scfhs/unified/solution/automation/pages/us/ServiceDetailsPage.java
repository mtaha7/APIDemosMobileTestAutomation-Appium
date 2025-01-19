package org.scfhs.unified.solution.automation.pages.us;

import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;
import org.scfhs.unified.solution.automation.constants.GeneralConstants;
import org.scfhs.unified.solution.automation.dataModels.ClassificationDM;
import org.scfhs.unified.solution.automation.utils.Log;

public class ServiceDetailsPage extends ServicesPage {

    AppiumDriver driver;

    public ServiceDetailsPage(AppiumDriver driver) {
        super(driver);
        this.driver = driver;
    }

    private By serviceDescriptionFld = By.xpath("//android.view.View[@content-desc='Service Description']/following-sibling::android.view.View[1]");
    private By serviceRequirementsLst = By.xpath("//android.view.View[@content-desc='Service Requirements']/following-sibling::android.widget.Button");
    private By serviceProcessLst = By.xpath("//android.view.View[@content-desc='Service Procces']/following-sibling::android.view.View[not(contains(@content-desc,'Service Fees') or contains(@content-desc,'Profession') or contains(@content-desc,'Rank') or @content-desc='Apply')]");
    private By professionDropDownMenu = By.xpath("//android.view.View[starts-with(@content-desc,'Profession')]/android.widget.Button");
    private By rankDropDownMenu = By.xpath("//android.view.View[starts-with(@content-desc,'Rank')]/android.widget.Button");
    private By tracksLst = By.xpath("");
    private By administrationFeeFld = By.xpath("//android.view.View[@content-desc='Adminstration fee']/following-sibling::android.view.View[1]");
    private By serviceFeeFld = By.xpath("//android.view.View[@content-desc='Service fee']/following-sibling::android.view.View[1]");
    private By totalFeeFld = By.xpath("//android.view.View[@content-desc='Total']/following-sibling::android.view.View[1]");
    private By professionalPracticeDownMenu = By.xpath("");
    private By qualificationsDownMenu = By.xpath("");
    private By updateClassificationDownMenu = By.xpath("");
    private By updateQualificationsDownMenu = By.xpath("");
    private By professionalFieldDownMenu = By.xpath("");
    private By specialityMedicalFieldDownMenu = By.xpath("");
    private By specialityDropDownMenu = By.xpath("");
    private By qualificationDropDownMenu = By.xpath("");
    private By passportNumberFld = By.xpath("");
    private By passportCountryFld = By.xpath("");
    private By passportIssueDateFld = By.xpath("");
    private By passportExpiryDateFld = By.xpath("");
    private By passportCopyFld = By.xpath("");
    private By serviceFeesFld = By.xpath("");
    private By applicantTypeDropDownMenu = By.xpath("");
    private By internshipStartDateFld = By.xpath("");
    private By internshipEndDateFld = By.xpath("");
    private By professionalFieldDropDownMenu = By.xpath("");
    private By examCodeDropDownMenu = By.xpath("");
    private By internshipCountryDownMenu = By.xpath("");
    private By internshipCityDownMenu = By.xpath("");
    private By internshipUniversityDownMenu = By.xpath("");
    private By qualificationCountryDownMenu = By.xpath("");
    private By qualificationCityDownMenu = By.xpath("");
    private By qualificationUniversityDownMenu = By.xpath("");
    private By deanApprovalFormFld = By.xpath("");
    private By ongoingRequestFld = By.xpath("//android.view.View[@content-desc='Ongoing Applications Found' or @content-desc='Ongoing Request Exists']");
    private By reClassificationReasonDropDownMenu = By.xpath("");
    private By detailedReasonDropDownMenu = By.xpath("");
    private By serviceSummaryPageTitleFld = By.xpath("");

    public String validateRegistrationServiceContent(ClassificationDM classificationDM) {
        try {
            String actual = "";
            waitUntilElementVisible(serviceDescriptionFld);
            Log.info("***** Validating Service Description *****");
            actual = verifyTextContains(serviceDescriptionFld, classificationDM.getServiceDescription());
            if (actual.equalsIgnoreCase(GeneralConstants.FAILED))
                return GeneralConstants.FAILED;
            Log.info("***** Validating Service Requirements *****");
            String res = validateElementsTextIntoList(serviceRequirementsLst, classificationDM.getServiceRequirements());
            if (res.equalsIgnoreCase(GeneralConstants.FAILED))
                return GeneralConstants.FAILED;
            scrollUp();
            Log.info("***** Validating Service Process *****");
            res = validateElementsTextIntoList(serviceProcessLst, classificationDM.getServiceProcess());
            if (res.equalsIgnoreCase(GeneralConstants.FAILED))
                return GeneralConstants.FAILED;
            Log.info("***** Validating Service Fees *****");
            Log.info("***** Clicking on Profession Dropdown Menu *****");
            driver.findElement(professionDropDownMenu).click();
            Log.info("***** Selecting " + classificationDM.getProfession() + " from Dropdown Menu *****");
            driver.findElement(By.xpath(option.replace(GeneralConstants.REPLACEABLE_STRING, classificationDM.getProfession()))).click();
            Log.info("***** Clicking on Rank Dropdown Menu *****");
            driver.findElement(rankDropDownMenu).click();
            Log.info("***** Selecting " + classificationDM.getRank() + " from Dropdown Menu *****");
            driver.findElement(By.xpath(option.replace(GeneralConstants.REPLACEABLE_STRING, classificationDM.getRank()))).click();
            waitUntilElementVisible(administrationFeeFld);
            Log.info("***** Validating Administration Fees *****");
            scrollUp();
            actual = verifyTextContains(administrationFeeFld, classificationDM.getAdministrationFees());
            if (actual.equalsIgnoreCase(GeneralConstants.FAILED))
                return GeneralConstants.FAILED;
            actual = verifyTextContains(serviceFeeFld, classificationDM.getServiceFees());
            if (actual.equalsIgnoreCase(GeneralConstants.FAILED))
                return GeneralConstants.FAILED;
            actual = verifyTextContains(totalFeeFld, classificationDM.getTotalFees());
            if (actual.equalsIgnoreCase(GeneralConstants.FAILED))
                return GeneralConstants.FAILED;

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
            Log.info("***** Clicking on Profession Dropdown Menu *****");
            driver.findElement(professionDropDownMenu).click();
            Log.info("***** Selecting " + classificationDM.getProfession() + " from Dropdown Menu *****");
            driver.findElement(By.xpath(option.replace(GeneralConstants.REPLACEABLE_STRING, classificationDM.getProfession()))).click();
            Log.info("***** Clicking on Rank Dropdown Menu *****");
            driver.findElement(rankDropDownMenu).click();
            Log.info("***** Selecting " + classificationDM.getRank() + " from Dropdown Menu *****");
            driver.findElement(By.xpath(option.replace(GeneralConstants.REPLACEABLE_STRING, classificationDM.getRank()))).click();
            Log.info("***** Clicking on Apply Button *****");
            driver.findElement(applyBtn).click();
            if (classificationDM.getTestType().equalsIgnoreCase(GeneralConstants.TEST_CASE_METHOD_EXIST) ||
                    classificationDM.getTestType().equalsIgnoreCase(GeneralConstants.TEST_CASE_METHOD_ONGOING))
                return validateOngoingRequestsMsg(classificationDM);
        } catch (Exception e) {
            Log.error("Error occurred in " + new Object() {
            }.getClass().getName() + "." + new Object() {
            }.getClass().getEnclosingMethod().getName(), e);
            return GeneralConstants.FAILED;
        }
        return GeneralConstants.SUCCESS;
    }

    private String validateOngoingRequestsMsg(ClassificationDM classificationDM) {
        try {
            waitUntilElementVisible(ongoingRequestFld);
            switch (classificationDM.getTestType()) {
                case (GeneralConstants.TEST_CASE_METHOD_CHECK): {
                    if (verifyTextContains(ongoingRequestFld, GeneralConstants.ONGOING_NATIONAL_EXAM).equalsIgnoreCase(GeneralConstants.FAILED))
                        return GeneralConstants.FAILED;
                    break;
                }
                case (GeneralConstants.TEST_CASE_METHOD_ONGOING): {
                    if (verifyTextContains(ongoingRequestFld, GeneralConstants.ONGOING_CLASSIFICATION_REQUEST).equalsIgnoreCase(GeneralConstants.SUCCESS) ||
                            verifyTextContains(ongoingRequestFld, GeneralConstants.ONGOING_REQUEST_EXISTS).equalsIgnoreCase(GeneralConstants.SUCCESS))
                        break;
                    else
                        return GeneralConstants.FAILED;
                }
            }
            Log.info("***** Closing Popup *****");
            takePopupOutOfDisplay();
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
            String actual = "";
            waitUntilElementVisible(serviceDescriptionFld);
            Log.info("***** Validating Service Description *****");
            actual = verifyTextContains(serviceDescriptionFld, classificationDM.getServiceDescription());
            if (actual.equalsIgnoreCase(GeneralConstants.FAILED))
                return GeneralConstants.FAILED;
            Log.info("***** Validating Service Requirements *****");
            String res = validateElementsTextIntoList(serviceRequirementsLst, classificationDM.getServiceRequirements());
            if (res.equalsIgnoreCase(GeneralConstants.FAILED))
                return GeneralConstants.FAILED;
            scrollUp();
            Log.info("***** Validating Service Process *****");
            res = validateElementsTextIntoList(serviceProcessLst, classificationDM.getServiceProcess());
            if (res.equalsIgnoreCase(GeneralConstants.FAILED))
                return GeneralConstants.FAILED;
            Log.info("***** Validating Service Fees *****");
            Log.info("***** Clicking on Profession Dropdown Menu *****");
            driver.findElement(professionDropDownMenu).click();
            Log.info("***** Selecting " + classificationDM.getProfession() + " from Dropdown Menu *****");
            driver.findElement(By.xpath(option.replace(GeneralConstants.REPLACEABLE_STRING, classificationDM.getProfession()))).click();
            Log.info("***** Clicking on Rank Dropdown Menu *****");
            driver.findElement(rankDropDownMenu).click();
            Log.info("***** Selecting " + classificationDM.getRank() + " from Dropdown Menu *****");
            driver.findElement(By.xpath(option.replace(GeneralConstants.REPLACEABLE_STRING, classificationDM.getRank()))).click();
            waitUntilElementVisible(administrationFeeFld);
            Log.info("***** Validating Administration Fees *****");
            scrollUp();
            actual = verifyTextContains(administrationFeeFld, classificationDM.getAdministrationFees());
            if (actual.equalsIgnoreCase(GeneralConstants.FAILED))
                return GeneralConstants.FAILED;
            actual = verifyTextContains(serviceFeeFld, classificationDM.getServiceFees());
            if (actual.equalsIgnoreCase(GeneralConstants.FAILED))
                return GeneralConstants.FAILED;
            actual = verifyTextContains(totalFeeFld, classificationDM.getTotalFees());
            if (actual.equalsIgnoreCase(GeneralConstants.FAILED))
                return GeneralConstants.FAILED;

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
            Log.info("***** Clicking on Profession Dropdown Menu *****");
            driver.findElement(professionDropDownMenu).click();
            Log.info("***** Selecting " + classificationDM.getProfession() + " from Dropdown Menu *****");
            driver.findElement(By.xpath(option.replace(GeneralConstants.REPLACEABLE_STRING, classificationDM.getProfession()))).click();
            Log.info("***** Clicking on Rank Dropdown Menu *****");
            driver.findElement(rankDropDownMenu).click();
            Log.info("***** Selecting " + classificationDM.getRank() + " from Dropdown Menu *****");
            driver.findElement(By.xpath(option.replace(GeneralConstants.REPLACEABLE_STRING, classificationDM.getRank()))).click();
            Log.info("***** Clicking on Apply Button *****");
            driver.findElement(applyBtn).click();
            if (classificationDM.getTestType().equalsIgnoreCase(GeneralConstants.TEST_CASE_METHOD_EXIST) ||
                    classificationDM.getTestType().equalsIgnoreCase(GeneralConstants.TEST_CASE_METHOD_ONGOING))
                return validateOngoingRequestsMsg(classificationDM);
        } catch (Exception e) {
            Log.error("Error occurred in " + new Object() {
            }.getClass().getName() + "." + new Object() {
            }.getClass().getEnclosingMethod().getName(), e);
            return GeneralConstants.FAILED;
        }
        return GeneralConstants.SUCCESS;
    }
}
