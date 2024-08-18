package org.scfhs.unified.solution.automation.pages.us.registration;

import com.paulhammant.ngwebdriver.NgWebDriver;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.scfhs.unified.solution.automation.constants.GeneralConstants;
import org.scfhs.unified.solution.automation.pages.us.ServicesPage;
import org.scfhs.unified.solution.automation.utils.Log;

public class ServiceSummaryPage extends ServicesPage {


    @FindBy(xpath = "//h3[contains(text(),'Service Summary')]")
    WebElement serviceSummaryPageTitleFld;
    public ServiceSummaryPage(WebDriver driver, NgWebDriver ngWebDriver) {
        super(driver, ngWebDriver);
    }
    public String approveSummary() {
        try {
            Log.info("***** Approving Summary *****");
            waitUntilElementVisible(serviceSummaryPageTitleFld);
            scrollToElement(applyBtn);
            Log.info("***** Clicking on Apply Button *****");
            jsClick(applyBtn);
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
