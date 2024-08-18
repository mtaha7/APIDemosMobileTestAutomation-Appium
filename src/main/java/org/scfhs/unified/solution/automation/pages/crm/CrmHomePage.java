package org.scfhs.unified.solution.automation.pages.crm;

import com.paulhammant.ngwebdriver.NgWebDriver;
import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.scfhs.unified.solution.automation.constants.GeneralConstants;
import org.scfhs.unified.solution.automation.dataModels.ClassificationDM;
import org.scfhs.unified.solution.automation.pages.common.MainPage;
import org.scfhs.unified.solution.automation.utils.Log;


public class CrmHomePage extends MainPage {

    @FindBy(id = "TabCS")
    WebElement servicesDropDownMenu;
    @FindBy(xpath = "//span[contains(text(),'Cases')]")
    WebElement casesOptionFld;
    @FindBy(xpath = "//span[contains(@title,'Start search')]")
    WebElement searchIcon;
    @FindBy(id = "findCriteriaButton")
    WebElement searchBtn;
    @FindBy(id = "search")
    WebElement searchFld;
    @FindBy(id = "searchCriteria")
    WebElement searchCriteriaFld;
    @FindBy(id = "attribone")
    WebElement currentRequestFld;
    @FindBy(xpath = "//iframe[contains(@id,'contentIFrame')]")
    WebElement mainIFrame;
    @FindBy(xpath = "//iframe[contains(@id,'contentIFrame1')]")
    WebElement searchIFrame;
    @FindBy(xpath = "//span[text() = ' Save ']")
    WebElement saveFormBtn;
    @FindBy(xpath = "//label[contains(@id,'Email_label')]/a")
    WebElement userEmailFld;
    public CrmHomePage(WebDriver driver, NgWebDriver ngWebDriver) {
        super(driver, ngWebDriver);
    }

    public String clickingOnCases() {
        try {
            Log.info("***** Clicking on Services Drop Down Menu *****");
            waitUntilElementVisible(servicesDropDownMenu);
            servicesDropDownMenu.click();
            Log.info("***** Clicking on Cases Option *****");
            casesOptionFld.click();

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

    public String openRequest(ClassificationDM classificationDM) {
        try {
            waitUntilElementVisible(searchIcon);
            Log.info("***** Clicking on search Icon *****");
            searchIcon.click();
            Log.info("***** Searching for Request ID : " + classificationDM.getRequestNumber() + " *****");
            searchFld.sendKeys(classificationDM.getRequestNumber());
            delay(GeneralConstants.MIN_TIMEOUT);
            Log.info("***** Clicking on search Button *****");
            searchBtn.click();
            waitUntilElementVisible(mainIFrame);
            switchToIFrame(mainIFrame);
            Log.info("***** Clicking on Request *****");
            currentRequestFld.click();
            Log.info("***** Setting User Email To : " + userEmailFld.getText().trim() + " *****");
            classificationDM.setUserEmail(userEmailFld.getText().trim());
            Log.info("***** Setting User Password To : " + GeneralConstants.PASSWORD + " *****");
            classificationDM.setPassword(GeneralConstants.PASSWORD);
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

    public String navigateToCurrentOpenedRequest() {
        try {
            waitUntilElementVisible(mainIFrame);
            switchToIFrame(mainIFrame);
            Log.info("***** Clicking on Request *****");
            setImplicitWait(GeneralConstants.MIN_TIMEOUT);
            currentRequestFld.click();
        } catch (Exception e) {
       Log.info("***** Already on Request Details Page *****");
        }
        setImplicitWait(GeneralConstants.GLOBAL_TIMEOUT);
        return GeneralConstants.SUCCESS;
    }
}
