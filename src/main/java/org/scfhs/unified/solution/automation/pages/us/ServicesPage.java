package org.scfhs.unified.solution.automation.pages.us;

import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;
import org.scfhs.unified.solution.automation.constants.GeneralConstants;
import org.scfhs.unified.solution.automation.utils.Log;


public class ServicesPage extends HomePage {
    AppiumDriver driver;
    public ServicesPage(AppiumDriver driver) {
        super(driver);
        this.driver = driver;
    }

    private By appealRequestFld = By.xpath("//android.view.View[contains(@content-desc,'Appeal Request')]");
    private By registrationFld = By.xpath("//android.view.View[starts-with(@content-desc,'Registration')]");
    private By updateClassificationFld = By.xpath("//android.view.View[starts-with(@content-desc,'Update Classification')]");

    public String navigateToRegistrationService() {
        try {
            Log.info("***** Clicking On Registration Service *****");
            driver.findElement(registrationFld).click();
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
            driver.findElement(updateClassificationFld).click();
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
            Log.info("***** Validating Clicking On Appeal Request Service *****");
            waitUntilElementVisible(appealRequestFld);
            String actual = verifyTextContains(appealRequestFld, GeneralConstants.APPEAL_REQUEST);
            if (actual.equalsIgnoreCase(GeneralConstants.FAILED))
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
}
