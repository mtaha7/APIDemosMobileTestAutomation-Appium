package org.scfhs.unified.solution.automation.pages.us.registration;

import com.paulhammant.ngwebdriver.NgWebDriver;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.scfhs.unified.solution.automation.constants.GeneralConstants;
import org.scfhs.unified.solution.automation.pages.us.ServicesPage;
import org.scfhs.unified.solution.automation.utils.Log;

public class CompletedPage extends ServicesPage {


    @FindBy(xpath = "//h3[contains(text(),'Completed')]")
    WebElement completedPageTitleFld;
    @FindBy(xpath = "//div[contains(@class,'application_status')]//h5")
    WebElement applicationStatusFld;
    public CompletedPage(WebDriver driver, NgWebDriver ngWebDriver) {
        super(driver, ngWebDriver);
    }
    public String checkRequestStatusInPortal(String status) {
        try {
            Log.info("***** Complete Review *****");
            waitUntilElementVisible(completedPageTitleFld);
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
}
