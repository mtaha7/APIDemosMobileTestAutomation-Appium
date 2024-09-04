package org.scfhs.unified.solution.automation.pages.tts;

import com.paulhammant.ngwebdriver.NgWebDriver;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.scfhs.unified.solution.automation.constants.GeneralConstants;
import org.scfhs.unified.solution.automation.dataModels.TrainingDM;
import org.scfhs.unified.solution.automation.pages.common.MainPage;
import org.scfhs.unified.solution.automation.utils.Log;

import java.util.List;

public class ProgramPage extends MainPage {
    @FindBy(xpath = "//h3[contains(@class,'current-page')]")
    WebElement pageTitleFld;
    @FindBy(id = "Code")
    WebElement programCodeFld;
    @FindBy(id = "NameEn")
    WebElement programEngNameFld;
    @FindBy(id = "NameAr")
    WebElement programArNameFld;
    @FindBy(id = "CertificateTypeId")
    WebElement certificateTypeDropDownMenu;
    @FindBy(id = "ProfessionalFieldId")
    WebElement professionalFieldDropDownMenu;
    @FindBy(id = "ProgramStartDateId")
    WebElement programStartDateDropDownMenu;
    @FindBy(id = "Duration")
    WebElement programDurationFld;
    @FindBy(id = "SaudiFees")
    WebElement saudiFeesFld;
    @FindBy(id = "NonSaudiFees")
    WebElement nonSaudiFeesFld;
    @FindBy(id = "BlockUnitPerWeek")
    WebElement weeksPerBlockFld;
    @FindBy(id = "rbRotations")
    WebElement rotationDropDownMenu;
    @FindBy(id = "txtNumberOfBlocks")
    WebElement numberOfBlocksFld;
    @FindBy(xpath = "//*[contains(@id,'rbPromotionCriterias')]")
    List<WebElement> promotionCriteriaDropDownMenuLst;
    @FindBy(xpath = "//*[contains(@id,'txtCount')]")
    List<WebElement> countFldLst;
    @FindBy(id = "btnAddRotation")
    WebElement addRotationBtn;
    @FindBy(xpath = "//*[contains(@id,'btnAddPromotionCriteria')]")
    List<WebElement> addBtnLst;

    String currentPageTitleFld = "//h3[contains(@class,'current-page')]";
    public ProgramPage(WebDriver driver, NgWebDriver ngWebDriver) {
        super(driver, ngWebDriver);
    }

    public String addNewProgram(TrainingDM trainingDM) {
        try {
            int counter = 0;
            waitUntilElementVisible(programCodeFld);
            Log.info("***** Setting Program Code To : " + trainingDM.getProgramCode() + randomPhone + " *****");
            programCodeFld.sendKeys(trainingDM.getProgramCode() + randomPhone);
            trainingDM.setProgramCode(trainingDM.getProgramCode() + randomPhone);
            Log.info("***** Setting Program English Name To : " + trainingDM.getProgramEnglishName() + " *****");
            programEngNameFld.sendKeys(trainingDM.getProgramEnglishName());
            Log.info("***** Setting Program Arabic Name To : " + trainingDM.getProgramArabicName() + " *****");
            programArNameFld.sendKeys(trainingDM.getProgramArabicName());
            Log.info("***** Setting Certificate Type To : " + trainingDM.getCertificateType() + " *****");
            selectFromDropDownMenu(certificateTypeDropDownMenu, trainingDM.getCertificateType());
            Log.info("***** Setting Professional Field To : " + trainingDM.getProfessionalField() + " *****");
            selectFromDropDownMenu(professionalFieldDropDownMenu, trainingDM.getProfessionalField());
            scrollToElement(continueBtn);
            Log.info("***** Setting Program Start Date To : " + trainingDM.getProgramStartDate() + " *****");
            selectFromDropDownMenu(programStartDateDropDownMenu, trainingDM.getProgramStartDate());
            Log.info("***** Setting Program Duration To : " + trainingDM.getProgramDuration() + " *****");
            programDurationFld.sendKeys(trainingDM.getProgramDuration());
            Log.info("***** Setting Saudi Fees To : " + trainingDM.getSaudiFees() + " *****");
            saudiFeesFld.sendKeys(trainingDM.getSaudiFees());
            Log.info("***** Setting Non Saudi Fees To : " + trainingDM.getNonSaudiFees() + " *****");
            nonSaudiFeesFld.sendKeys(trainingDM.getNonSaudiFees());
            Log.info("***** Setting Number of Weeks Per Block To : " + trainingDM.getWeeksPerBlock() + " *****");
            weeksPerBlockFld.sendKeys(trainingDM.getWeeksPerBlock());
            Log.info("***** Clicking on Continue Button *****");
            jsClick(continueBtn);
            waitUntilElementVisible(numberOfBlocksFld);
            Log.info("***** Setting " + trainingDM.getRotation() + " as Rotation *****");
            selectFromDropDownMenu(rotationDropDownMenu, trainingDM.getRotation());
            Log.info("***** Setting Number of Block To : " + trainingDM.getNumberOfBlocks() + " *****");
            numberOfBlocksFld.sendKeys(trainingDM.getNumberOfBlocks());
            Log.info("***** Clicking on Add Rotation Button *****");
            jsClick(addRotationBtn);
            scrollToElement(continueBtn);
            for (WebElement element : promotionCriteriaDropDownMenuLst) {
                Log.info("***** Selecting " + trainingDM.getPromotionCriteria().split(GeneralConstants.STRING_DELIMITER)[counter] + " as Promotion Criteria *****");
                selectFromDropDownMenu(element, trainingDM.getPromotionCriteria().split(GeneralConstants.STRING_DELIMITER)[counter]);
                Log.info("***** Setting Count To : " + trainingDM.getCount().split(GeneralConstants.STRING_DELIMITER)[counter] + " *****");
                countFldLst.get(counter).sendKeys(trainingDM.getCount().split(GeneralConstants.STRING_DELIMITER)[counter]);
                Log.info("***** Clicking on Add Promotion Criteria Button *****");
                jsClick(addBtnLst.get(counter));
                counter ++;
            }
            Log.info("***** Clicking on Continue Button *****");
            jsClick(continueBtn);
            waitUntilElementVisible(pageTitleFld);
            scrollToElement(submitBtn);
            Log.info("***** Clicking on Submit Button *****");
            jsClick(submitBtn);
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
