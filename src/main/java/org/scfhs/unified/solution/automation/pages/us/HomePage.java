package org.scfhs.unified.solution.automation.pages.us;

import com.paulhammant.ngwebdriver.NgWebDriver;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.scfhs.unified.solution.automation.constants.GeneralConstants;
import org.scfhs.unified.solution.automation.pages.common.MainPage;
import org.scfhs.unified.solution.automation.utils.Log;

public class HomePage extends MainPage {

    @FindBy(xpath = "//a[@routerlink='e-services']/span")
    WebElement servicesMenuItem;
    @FindBy(xpath = "//a[@routerlink='myrequests']/span")
    WebElement requestsMenuItem;
    @FindBy(xpath = "//a[@routerlink='exams']/span")
    WebElement examsMenuItem;
    @FindBy(id = "saved_drafts")
    WebElement savedRequestsTab;
    @FindBy(xpath = "//div[@class='req-head']//p")
    WebElement requestNumberFld;
    @FindBy(id = "programDirectorRoleTab")
    WebElement programDirectorTab;

    public HomePage(WebDriver driver, NgWebDriver ngWebDriver) {
        super(driver, ngWebDriver);
    }

    public String navigateToServicesPage() {
        try {
            Log.info("***** Clicking On Services Menu Item *****");
            jsClick(servicesMenuItem);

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

    public String navigateToRequestsPage() {
        try {
            Log.info("***** Clicking On Requests Menu Item *****");
            jsClick(requestsMenuItem);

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

    public String navigateToExamPage() {
        try {
            Log.info("***** Clicking On Exam Menu Item *****");
            jsClick(examsMenuItem);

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

    public String continueSavedRequest() {
        try {
            Log.info("***** Clicking On Saved Requests Tab *****");
            scrollToElement(savedRequestsTab);
            jsClick(savedRequestsTab);
            waitUntilElementVisible(requestNumberFld);
            Log.info("***** Request Number is : " + requestNumberFld.getText().trim() + " *****");
            continueBtn.click();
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

    public String navigateToProgramDirectorPage() {
        try {
            Log.info("***** Clicking On Program Director *****");
            jsClick(programDirectorTab);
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
