package org.scfhs.unified.solution.automation.pages.tts;

import com.paulhammant.ngwebdriver.NgWebDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.scfhs.unified.solution.automation.constants.GeneralConstants;
import org.scfhs.unified.solution.automation.dataModels.TrainingDM;
import org.scfhs.unified.solution.automation.pages.common.MainPage;
import org.scfhs.unified.solution.automation.utils.Log;

import java.util.List;

public class AssessmentPage extends MainPage {
    @FindBy(xpath = "//h3[contains(@class,'current-page')]")
    WebElement pageTitleFld;
    @FindBy(xpath = "//a[contains(@class,'new-assessmen')]")
    WebElement newAssessmentBtn;
    @FindBy(id = "assessmentTypeId")
    WebElement assessmentTypeDropDownMenu;
    @FindBy(id = "floatingAssessmentTitle")
    WebElement assessmentTitleFld;
    @FindBy(id = "programId")
    WebElement programDropDownMenu;
    @FindBy(id = "levelId")
    WebElement levelDropDownMenu;
    @FindBy(id = "floatingAssessmentDescription")
    WebElement assessmentDescriptionFld;
    @FindBy(id = "section-1-owner")
    WebElement sectionOwnerDropDownMenu;
    @FindBy(id = "floatingSectionTitle")
    WebElement sectionTitleFld;
    @FindBy(id = "floatingSectionDescription")
    WebElement sectionDescriptionFld;
    @FindBy(xpath = "//span[contains(text(),'Add Question')]/ancestor::button")
    WebElement addQuestionBtn;
    @FindBy(xpath = "//i[contains(@class,'fas fa-plus')]/parent::span[contains(@id,'add-anthor-question')]/parent::button")
    WebElement addAnotherQuestionBtn;
    @FindBy(xpath = "//div[contains(@id,'numberOfOptions01')]//span[1]")
    WebElement addOptionsBtn;
    @FindBy(xpath = "//div[contains(@id,'numberOfOptions02')]//span[1]")
    WebElement addOtherOptionsBtn;
    @FindBy(xpath = "//i[contains(@class,'fas fa-plus')]/parent::button[contains(@data-bs-title,'Add another question row')]")
    WebElement addAnotherRowQuestionBtn;
    @FindBy(xpath = "//*[contains(@id,'floatingQuestion1NumberOfColumns') and contains(@placeholder,'Number of Columns')]")
    List<WebElement> addedQuestionsLst;
    @FindBy(id = "Question1-type")
    List<WebElement> questionTypeDropDownMenuLst;
    @FindBy(id = "selectionType")
    List<WebElement> selectionTypeDropDownMenuLst;
    @FindBy(id = "floatingColumn1Label")
    List<WebElement> columnLabelFldLst;

    String currentPageTitleFld = "//h3[contains(@class,'current-page')]";
    String questionFldLst = "//label[contains(text(),'<<<>>>')]/preceding-sibling::input[contains(@id,'floatingQuestion1Hint')]";

    public AssessmentPage(WebDriver driver, NgWebDriver ngWebDriver) {
        super(driver, ngWebDriver);
    }

    public String addNewAssessment(TrainingDM trainingDM) {
        try {
            int counter = 0;
            int index = 0;
            waitUntilElementVisible(newAssessmentBtn);
            Log.info("***** Clicking on New Assessment Button *****");
            jsClick(newAssessmentBtn);
            waitUntilElementVisible(assessmentTypeDropDownMenu);
            Log.info("***** Setting Assessment Type Code To : " + trainingDM.getAssessmentType() + " *****");
            selectFromDropDownMenu(assessmentTypeDropDownMenu, trainingDM.getAssessmentType());
            Log.info("***** Setting Assessment Title To : " + trainingDM.getAssessmentTitle() + randomPhone + " *****");
            assessmentTitleFld.sendKeys(trainingDM.getAssessmentTitle() + randomPhone);
            trainingDM.setAssessmentTitle(trainingDM.getAssessmentTitle() + randomPhone);
            Log.info("***** Setting Assessment Program To : " + trainingDM.getProgramEnglishName() + "-" + trainingDM.getProgramCode() + " *****");
            selectFromDropDownMenu(programDropDownMenu, trainingDM.getProgramEnglishName() + "-" + trainingDM.getProgramCode());
            waitUntilElementVisible(levelDropDownMenu);
            Log.info("***** Setting Level To : " + trainingDM.getLevel() + " *****");
            selectFromDropDownMenu(levelDropDownMenu, trainingDM.getLevel());
            scrollToElement(nextBtn);
            Log.info("***** Setting Assessment Description To : " + trainingDM.getAssessmentDescription() + " *****");
            assessmentDescriptionFld.sendKeys(trainingDM.getAssessmentDescription());
            Log.info("***** Clicking on Next Button *****");
            jsClick(nextBtn);
            Log.info("***** Clicking on Next Button *****");
            jsClick(nextBtn);
            waitUntilElementVisible(sectionOwnerDropDownMenu);
            Log.info("***** Setting Section Owner Code To : " + trainingDM.getSectionOwner() + " *****");
            selectFromDropDownMenu(sectionOwnerDropDownMenu, trainingDM.getSectionOwner());
            Log.info("***** Setting Section Title To : " + trainingDM.getSectionTitle() + " *****");
            sectionTitleFld.sendKeys(trainingDM.getSectionTitle());
            Log.info("***** Setting Section Description To : " + trainingDM.getSectionDescription() + " *****");
            sectionDescriptionFld.sendKeys(trainingDM.getSectionDescription());
            Log.info("***** Clicking on Add Question Button *****");
            jsClick(addQuestionBtn);
            for (String type : trainingDM.getQuestionType().split(GeneralConstants.STRING_DELIMITER)) {
                Log.info("***** Setting Question To : " + trainingDM.getQuestion().split(GeneralConstants.STRING_DELIMITER)[counter] + " *****");
                driver.findElement(By.xpath(questionFldLst.replace("<<<>>>", trainingDM.getQuestion().split(GeneralConstants.STRING_DELIMITER)[counter]))).
                        sendKeys(trainingDM.getQuestion().split(GeneralConstants.STRING_DELIMITER)[counter]);
                Log.info("***** Setting Question Type To : " + type + " *****");
                selectFromDropDownMenu(questionTypeDropDownMenuLst.get(counter), type);
                if (type.equalsIgnoreCase(GeneralConstants.SHORT_ANSWER)) {
                    Log.info("***** Setting Question Hint To : " + trainingDM.getQuestionHint().split(GeneralConstants.STRING_DELIMITER)[counter] + " *****");
                    driver.findElement(By.xpath(questionFldLst.replace("<<<>>>", trainingDM.getQuestionHint().split(GeneralConstants.STRING_DELIMITER)[counter]))).
                            sendKeys(trainingDM.getQuestionHint().split(GeneralConstants.STRING_DELIMITER)[counter]);
                } else if (type.equalsIgnoreCase(GeneralConstants.MATRIX)) {
                    Log.info("***** Clicking on Add Number of Option Button *****");
                    jsClick(addOptionsBtn);
                    jsClick(addOptionsBtn);
                    index = 1;
                    for (String label : trainingDM.getQuestionLabel().split(GeneralConstants.STRING_DELIMITER)) {
                        if (index > 2)
                            break;
                        Log.info("***** Setting Question Label To : " + label + " *****");
                        columnLabelFldLst.get(index).sendKeys(label);
                        index++;
                    }
                    Log.info("***** Clicking on Add Another Raw Question Button *****");
                    jsClick(addAnotherRowQuestionBtn);
                    jsClick(addAnotherRowQuestionBtn);
                    index = 0;
                    for (String question : trainingDM.getQuestionList().split(GeneralConstants.STRING_DELIMITER)) {
                        Log.info("***** Setting Question To : " + question + " *****");
                        addedQuestionsLst.get(index).sendKeys(question);
                        index++;
                    }
                } else if (type.equalsIgnoreCase(GeneralConstants.MULTI_OPTIONS)) {
                    Log.info("***** Setting Selection Type To : " + trainingDM.getSelectionType() + " *****");
                    selectFromDropDownMenu(selectionTypeDropDownMenuLst.get(counter), trainingDM.getSelectionType());
                    Log.info("***** Clicking on Add Number of Option Button *****");
                    jsClick(addOtherOptionsBtn);
                    jsClick(addOtherOptionsBtn);
                    index = 3;
                    for (String label : trainingDM.getQuestionLabel().split(GeneralConstants.STRING_DELIMITER)) {
                        Log.info("***** Setting Question Label To : " + label + " *****");
                        columnLabelFldLst.get(index).sendKeys(label);
                        index++;
                    }
                }
                counter++;
                if (counter > 2)
                    break;
                else {
                    Log.info("***** Clicking on Add Another Question Button *****");
                    jsClick(addAnotherQuestionBtn);
                }
            }
            scrollToElement(previewBtn);
            Log.info("***** Clicking on Preview Button *****");
            jsClick(previewBtn);
            setImplicitWait(GeneralConstants.MED_TIMEOUT);
            while (!driver.findElement(By.xpath(alternateSaveAndFinishBtn)).isDisplayed()) {
                Log.info("***** Clicking on Preview Button *****");
                jsClick(previewBtn);
            }
            setImplicitWait(GeneralConstants.GLOBAL_TIMEOUT);
//            Log.info("***** Clicking on Preview Button *****");
//            jsClick(previewBtn);
            scrollToElement(saveAndFinishBtn);
            Log.info("***** Clicking on Save And Finish Button *****");
            jsClick(saveAndFinishBtn);
        } catch (
                Exception e) {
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
