package org.scfhs.unified.solution.automation.pages.us;

import com.paulhammant.ngwebdriver.NgWebDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.scfhs.unified.solution.automation.constants.GeneralConstants;
import org.scfhs.unified.solution.automation.dataModels.TrainingDM;
import org.scfhs.unified.solution.automation.pages.common.MainPage;
import org.scfhs.unified.solution.automation.utils.Log;

public class ProgramDirectorPage extends MainPage {
    @FindBy(id = "trainersTab")
    WebElement trainersTab;
    @FindBy(id = "traineesTab")
    WebElement traineesTab;
    @FindBy(xpath = "//button[contains(text(),'Add Trainer')] | //p[contains(text(),'Add New Trainer')]")
    WebElement addTrainerBtn;
    @FindBy(xpath = "//button[contains(text(),'Add Trainee')] | //p[contains(text(),'Add New Trainee')]")
    WebElement addTraineeBtn;
    @FindBy(id = "nationalId")
    WebElement scfhsIdFld;
    @FindBy(xpath = "//label[contains(text(),'Rotation Details')]/preceding-sibling::p-multiselect/div")
    WebElement rotationsDropDownMenu;
    @FindBy(xpath = "//button[contains(text(),'Confirm details')]")
    WebElement confirmDetailsBtn;
    @FindBy(xpath = "//a[contains(text(),'View all')]")
    WebElement viewAllBtn;
    @FindBy(xpath = "//a[contains(text(),'Dashboard')]")
    WebElement dashboardBtn;
    @FindBy(xpath = "//img[@alt = 'user-manage-icon']/parent::button")
    WebElement userManageIcon;
    @FindBy(xpath = "//span[contains(text(),'Add / Edit Rotation')]")
    WebElement addOrEditRotationsBtn;
    @FindBy(xpath = "//*[contains(@class,'close')]/ancestor::button")
    WebElement closePopupBtn;

    String unAssignRotationBtn = "//p[contains(text(),'<<<>>>')]/../../following-sibling::a/span[contains(text(),'Unassign Rotation')]";
    By assignNewRotationBtn = By.xpath("//span[contains(text(),'Assign New Rotation')]");
    String trainerClassificationId = generalConfigsProps.getProperty(GeneralConstants.TTS_TRAINER_USER_CLASSIFICATION_ID);
    String traineeClassificationId = generalConfigsProps.getProperty(GeneralConstants.TTS_TRAINEE_USER_CLASSIFICATION_ID);


    public ProgramDirectorPage(WebDriver driver, NgWebDriver ngWebDriver) {
        super(driver, ngWebDriver);
    }

    public String addTrainer(TrainingDM trainingDM) {
        try {
            waitUntilElementVisible(trainersTab);
            Log.info("***** Clicking On My Trainer Tab *****");
            jsClick(trainersTab);
            Log.info("***** Clicking On Add Trainer Button *****");
            addTrainerBtn.click();
            Log.info("***** Setting Trainer Classification ID To : " + trainerClassificationId + " *****");
            scfhsIdFld.sendKeys(trainerClassificationId);
            Log.info("***** Clicking on Next Button *****");
            jsClick(nextBtn);
            waitUntilElementVisible(rotationsDropDownMenu);
            Log.info("***** Clicking on Rotations Details Dropdown Menu *****");
            jsClick(rotationsDropDownMenu);
            waitUntilAllElementVisible(dropDownMenuOptionsLst);
            for (String rotation : trainingDM.getAssignedRotations().split(GeneralConstants.STRING_DELIMITER)) {
                Log.info("***** Selecting " + rotation + " from Dropdown Menu *****");
                selectOptionFromDropDownMenu(dropDownMenuOptionsLst, rotation);
            }
            Log.info("***** Clicking on Confirm Details Button *****");
            jsClick(confirmDetailsBtn);
            waitUntilElementVisible(viewAllBtn);
            Log.info("***** Clicking on View All Button *****");
            jsClick(viewAllBtn);
            Log.info("***** Clicking on User Manage Icon *****");
            jsClick(userManageIcon);
            Log.info("***** Clicking On My Trainees Tab *****");
            jsClick(traineesTab);
            Log.info("***** Clicking On Add Trainee Button *****");
            addTraineeBtn.click();
            Log.info("***** Setting Trainee Classification ID To : " + traineeClassificationId + " *****");
            scfhsIdFld.sendKeys(traineeClassificationId);
            Log.info("***** Clicking on Next Button *****");
            jsClick(nextBtn);
            Log.info("***** Clicking on Confirm Details Button *****");
            jsClick(confirmDetailsBtn);
            
            Log.info("***** Clicking on Add or Edit Rotation Button *****");
            jsClick(addOrEditRotationsBtn);
            for (String rotation : trainingDM.getAssignedRotations().split(GeneralConstants.STRING_DELIMITER)) {
                waitUntilElementPresent(assignNewRotationBtn);
                Log.info("***** Selecting " + rotation + " To UnAssign *****");
                jsClick(driver.findElement(By.xpath(unAssignRotationBtn.replace("<<<>>>", rotation))));
                Log.info("***** Clicking on Confirm Button *****");
                jsClick(confirmBtn);
            }
            Log.info("***** Clicking on Close Popup Button *****");
            jsClick(closePopupBtn);
            Log.info("***** Clicking on Dashboard Button *****");
            jsClick(dashboardBtn);
            delay(10);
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
