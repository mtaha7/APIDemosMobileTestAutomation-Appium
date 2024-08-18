package org.scfhs.unified.solution.automation.pages.us.registration;

import com.paulhammant.ngwebdriver.NgWebDriver;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.scfhs.unified.solution.automation.constants.GeneralConstants;
import org.scfhs.unified.solution.automation.dataModels.ClassificationDM;
import org.scfhs.unified.solution.automation.pages.us.ServicesPage;
import org.scfhs.unified.solution.automation.utils.Log;

import java.util.List;

public class RegistrationPage extends ServicesPage {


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
    public RegistrationPage(WebDriver driver, NgWebDriver ngWebDriver) {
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
            if (res.equalsIgnoreCase(GeneralConstants.FAILED))
                return GeneralConstants.FAILED;
            scrollToElement(professionDropDownMenu);
            Log.info("***** Validating Service Process *****");
            res = validateElementsTextIntoList(serviceProcessLst, classificationDM.getServiceProcess());
            if (res.equalsIgnoreCase(GeneralConstants.FAILED))
                return GeneralConstants.FAILED;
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
            if (res.equalsIgnoreCase(GeneralConstants.FAILED))
                return GeneralConstants.FAILED;
            Log.info("***** Validating Administration Fees *****");
            res = validateElementsTextIntoList(administrationFeesLst, classificationDM.getAdministrationFees());
            if (res.equalsIgnoreCase(GeneralConstants.FAILED))
                return GeneralConstants.FAILED;
            Log.info("***** Validating Service Fees *****");
            res = validateElementsTextIntoList(serviceFeesLst, classificationDM.getServiceFees());
            if (res.equalsIgnoreCase(GeneralConstants.FAILED))
                return GeneralConstants.FAILED;
            Log.info("***** Validating Total Fees *****");
            res = validateElementsTextIntoList(totalFeesLst, classificationDM.getTotalFees());
            if (res.equalsIgnoreCase(GeneralConstants.FAILED))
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
