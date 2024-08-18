package org.scfhs.unified.solution.automation.pages.us;

import com.paulhammant.ngwebdriver.NgWebDriver;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.scfhs.unified.solution.automation.constants.GeneralConstants;
import org.scfhs.unified.solution.automation.utils.Log;


public class ServicesPage extends HomePage {

    @FindBy(xpath = "//h5[contains(text(),'Registration')]/following-sibling::a")
    WebElement registrationFld;
    @FindBy(xpath = "//h5[contains(text(),'National Exam Eligibility')]/following-sibling::a")
    WebElement nationalExamEligibilityFld;
    @FindBy(xpath = "//h5[contains(text(),'Update Classification')]/following-sibling::a")
    WebElement updateClassificationFld;
    @FindBy(xpath = "//h5[contains(text(),'Appeal Request')]/following-sibling::a")
    WebElement appealRequestFld;
    public ServicesPage(WebDriver driver, NgWebDriver ngWebDriver) {
        super(driver, ngWebDriver);
    }

    public String navigateToRegistrationService() {
        try {
            Log.info("***** Clicking On Registration Service *****");
            jsClick(registrationFld);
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

    public String navigateToNationalExamEligibilityService() {
        try {
            Log.info("***** Clicking On National Exam Eligibility Service *****");
            waitUntilElementVisible(nationalExamEligibilityFld);
            scrollToElement(nationalExamEligibilityFld);
            jsClick(nationalExamEligibilityFld);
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

    public String navigateToUpdateClassificationService() {
        try {
            Log.info("***** Clicking On Update Classification Service *****");
            jsClick(updateClassificationFld);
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

    public String navigateToAppealRequestService() {
        try {
            Log.info("***** Clicking On Appeal Request Service *****");
            waitUntilElementVisible(appealRequestFld);
            jsClick(appealRequestFld);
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
