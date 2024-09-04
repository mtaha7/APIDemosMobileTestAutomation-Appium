package org.scfhs.unified.solution.automation.pages.tts;

import com.paulhammant.ngwebdriver.NgWebDriver;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.scfhs.unified.solution.automation.constants.GeneralConstants;
import org.scfhs.unified.solution.automation.pages.common.MainPage;
import org.scfhs.unified.solution.automation.utils.Log;

public class TtsHomePage extends MainPage {

    @FindBy(xpath = "//a[@role='button' and contains (text(),'Programs')]")
    WebElement programsMenuItem;
    @FindBy(xpath = "//a[contains(@href,'Assessments')]")
    WebElement assessmentsMenuItem;
    @FindBy(xpath = "//a[@role='button' and contains (text(),'Center Profiles')]")
    WebElement centerProfilesMenuItem;

    public TtsHomePage(WebDriver driver, NgWebDriver ngWebDriver) {
        super(driver, ngWebDriver);
    }

    public String navigateToAddNewProgram() {
        try {
            Log.info("***** Clicking On Programs Menu Item *****");
            jsClick(programsMenuItem);
            waitUntilAllElementVisible(dropDownMenuOptionsLst);
            Log.info("***** Selecting " + GeneralConstants.NEW_PROGRAM + " from Dropdown Menu *****");
            selectOptionFromDropDownMenu(dropDownMenuOptionsLst, GeneralConstants.NEW_PROGRAM);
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
    public String navigateToAssessments() {
        try {
            Log.info("***** Clicking On Assessments Menu Item *****");
            jsClick(assessmentsMenuItem);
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

    public String navigateToCenterProfileList() {
        try {
            Log.info("***** Clicking On Center Profiles Menu Item *****");
            jsClick(centerProfilesMenuItem);
            waitUntilAllElementVisible(dropDownMenuOptionsLst);
            Log.info("***** Selecting " + GeneralConstants.CENTER_PROFILE_LIST + " from Dropdown Menu *****");
            selectOptionFromDropDownMenu(dropDownMenuOptionsLst, GeneralConstants.CENTER_PROFILE_LIST);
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
