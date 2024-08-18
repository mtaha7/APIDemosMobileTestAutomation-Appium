package org.scfhs.unified.solution.automation.pages.us.registration;

import com.paulhammant.ngwebdriver.NgWebDriver;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.scfhs.unified.solution.automation.constants.GeneralConstants;
import org.scfhs.unified.solution.automation.dataModels.ClassificationDM;
import org.scfhs.unified.solution.automation.pages.us.ServicesPage;
import org.scfhs.unified.solution.automation.utils.Log;

public class ApplicationReviewPage extends ServicesPage {


    @FindBy(xpath = "//h3[contains(text(),'Application Review')]")
    WebElement applicationReviewPageTitleFld;
    @FindBy(xpath = "//div[contains(@class,'application_status')]//h5")
    WebElement applicationStatusFld;
    @FindBy(xpath = "//div[contains(@id,'PersonalInfoAccordion')]//button[contains(@class,'accordion-button')]")
    WebElement qualificationDetailsExpandBtn;

    public ApplicationReviewPage(WebDriver driver, NgWebDriver ngWebDriver) {
        super(driver, ngWebDriver);
    }

    public String checkRequestStatusInPortal(String status) {
        try {
            Log.info("***** Application Review *****");
//            waitUntilElementVisible(applicationReviewPageTitleFld);
            Log.info("***** Current Application Status is : " + applicationStatusFld.getText() + " *****");
            if (!verifyTextContains(applicationStatusFld, status))
                return GeneralConstants.FAILED;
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

    public String resubmitMissingDocs(ClassificationDM classificationDM, String status) {
        try {
            waitUntilElementVisible(applicationReviewPageTitleFld);
            if (!verifyTextContains(applicationStatusFld, GeneralConstants.MISSING_CARD_DOCUMENT))
                return GeneralConstants.FAILED;
            scrollToElement(reSubmitBtn);
            Log.info("***** Clicking on Qualification Details Expand Button *****");
            jsClick(qualificationDetailsExpandBtn);
            scrollToElement(editBtn);
            Log.info("***** Clicking on Edit Button *****");
            jsClick(editBtn);
            EducationDetailsPage educationDetailsPage = new EducationDetailsPage(driver, ngDriver);
            String val = educationDetailsPage.reSubmitEducationDetails(classificationDM);
            if (!val.equalsIgnoreCase(GeneralConstants.SUCCESS))
                return GeneralConstants.FAILED;
            waitUntilElementVisible(applicationStatusFld);
            Log.info("***** Clicking on Re-Submit Button *****");
            jsClick(reSubmitBtn);
            Log.info("***** Current Application Status is : " + applicationStatusFld.getText() + " *****");
            while (true) {
                if (verifyTextContains(applicationStatusFld, status))
                    break;
                else {
                    Log.info("***** Re-Clicking on Re-Submit Button *****");
                    jsClick(reSubmitBtn);
                    delay(GeneralConstants.MED_TIMEOUT);
                }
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
}
