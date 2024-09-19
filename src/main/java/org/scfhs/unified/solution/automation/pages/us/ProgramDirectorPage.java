package org.scfhs.unified.solution.automation.pages.us;

import com.paulhammant.ngwebdriver.NgWebDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.scfhs.unified.solution.automation.constants.GeneralConstants;
import org.scfhs.unified.solution.automation.dataModels.TrainingDM;
import org.scfhs.unified.solution.automation.pages.common.MainPage;
import org.scfhs.unified.solution.automation.utils.Log;

public class ProgramDirectorPage extends MainPage {
    private By trainersTab = By.id("trainersTab");
    private By traineesTab = By.id("traineesTab");
    private By addTrainerBtn = By.xpath("//button[contains(text(),'Add Trainer')] | //p[contains(text(),'Add New Trainer')]");
    private By addTraineeBtn = By.xpath("//button[contains(text(),'Add Trainee')] | //p[contains(text(),'Add New Trainee')]");
    private By scfhsIdFld = By.id("nationalId");
    private By rotationsDropDownMenu = By.xpath("//label[contains(text(),'Rotation Details')]/preceding-sibling::p-multiselect/div | //label[contains(text(),'Select Rotation')]/preceding-sibling::p-dropdown/div//span[contains(text(),'empty')]");
    private By trainersDropDownMenu = By.xpath("//label[contains(text(),'Select Senior Trainer')]/preceding-sibling::p-multiselect//div[contains(@class,'empty')]/..");
    private By confirmDetailsBtn = By.xpath("//button[contains(text(),'Confirm details')]");
    private By viewAllBtn = By.xpath("//a[contains(text(),'View all')]");
    private By dashboardBtn = By.xpath("//a[contains(text(),'Dashboard')]");
    private By scheduleTab = By.xpath("//button[contains(text(),'Schedule')]");
    private By manageScheduleBtn = By.xpath("//button[contains(text(),'Manage Schedule')]");
    private By scheduleBlockBtn = By.xpath("//p[contains(text(),'Schedule Block')]");
    private By userManageIcon = By.xpath("//img[@alt = 'user-manage-icon']/parent::button");
    private By addOrEditRotationsBtn = By.xpath("//span[contains(text(),'Add / Edit Rotation')]");
    private By closePopupBtn = By.xpath("//*[contains(@class,'close')]/ancestor::button");
    private By assignNewRotationBtn = By.xpath("//span[contains(text(),'Assign New Rotation')]");
    private By calendarFld = By.xpath("//button[contains(@class,'datepicker-trigger')]");
    private By todayFld = By.xpath("//td[contains(@class,'datepicker-today')]");
    private By finishBtn = By.xpath("//button[contains(text(),'Finish')]");
    String unAssignRotationBtn = "//p[contains(text(),'<<<>>>')]/../../following-sibling::a/span[contains(text(),'Unassign Rotation')]";
    String trainerNameFld = "//p-multiselectitem/li[contains(@aria-label,'<<<>>>')]";
    String trainerClassificationId = generalConfigsProps.getProperty(GeneralConstants.TTS_TRAINER_USER_CLASSIFICATION_ID);
    String traineeClassificationId = generalConfigsProps.getProperty(GeneralConstants.TTS_TRAINEE_USER_CLASSIFICATION_ID);


    public ProgramDirectorPage(WebDriver driver, NgWebDriver ngWebDriver) {
        super(driver, ngWebDriver);
    }

    public String addTrainer(TrainingDM trainingDM) {
        try {
            waitUntilElementVisible(driver.findElement(trainersTab));
            Log.info("***** Clicking On My Trainer Tab *****");
            jsClick(driver.findElement(trainersTab));
            Log.info("***** Clicking On Add Trainer Button *****");
            jsClick(driver.findElement(addTrainerBtn));
            Log.info("***** Setting Trainer Classification ID To : " + trainerClassificationId + " *****");
            driver.findElement(scfhsIdFld).sendKeys(trainerClassificationId);
            Log.info("***** Clicking on Next Button *****");
            jsClick(nextBtn);
            waitUntilElementVisible(driver.findElement(rotationsDropDownMenu));
            Log.info("***** Clicking on Rotations Details Dropdown Menu *****");
            jsClick(driver.findElement(rotationsDropDownMenu));
            waitUntilAllElementVisible(dropDownMenuOptionsLst);
            for (String rotation : trainingDM.getAssignedRotations().split(GeneralConstants.STRING_DELIMITER)) {
                Log.info("***** Selecting " + rotation + " from Dropdown Menu *****");
                selectOptionFromDropDownMenu(dropDownMenuOptionsLst, rotation);
            }
            Log.info("***** Clicking on Confirm Details Button *****");
            jsClick(driver.findElement(confirmDetailsBtn));
            waitUntilElementVisible(driver.findElement(viewAllBtn));
            Log.info("***** Clicking on View All Button *****");
            jsClick(driver.findElement(viewAllBtn));
            Log.info("***** Clicking on User Manage Icon *****");
            jsClick(driver.findElement(userManageIcon));
            Log.info("***** Clicking On My Trainees Tab *****");
            jsClick(driver.findElement(traineesTab));
//            Log.info("***** Clicking On Add Trainee Button *****");
//            jsClick(driver.findElement(addTraineeBtn));
//            Log.info("***** Setting Trainee Classification ID To : " + traineeClassificationId + " *****");
//            waitUntilElementPresent(scfhsIdFld);
//            driver.findElement(scfhsIdFld).sendKeys(traineeClassificationId);
//            Log.info("***** Clicking on Next Button *****");
//            jsClick(nextBtn);
//            Log.info("***** Clicking on Confirm Details Button *****");
//            jsClick(driver.findElement(confirmDetailsBtn));
//
//            Log.info("***** Clicking on Add or Edit Rotation Button *****");
//            jsClick(driver.findElement(addOrEditRotationsBtn));
//            for (String rotation : trainingDM.getAssignedRotations().split(GeneralConstants.STRING_DELIMITER)) {
//                waitUntilElementPresent(assignNewRotationBtn);
//                Log.info("***** Selecting " + rotation + " To UnAssign *****");
//                jsClick(driver.findElement(By.xpath(unAssignRotationBtn.replace("<<<>>>", rotation))));
//                Log.info("***** Clicking on Confirm Button *****");
//                jsClick(confirmBtn);
//            }
//            Log.info("***** Clicking on Close Popup Button *****");
//            jsClick(driver.findElement(closePopupBtn));
//            Log.info("***** Clicking on Dashboard Button *****");
//            jsClick(driver.findElement(dashboardBtn));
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

    public String addSchedule(TrainingDM trainingDM) {
        try {
            Log.info("***** Clicking on View All Button *****");
            jsClick(driver.findElement(viewAllBtn));
            waitUntilElementVisible(driver.findElement(scheduleTab));
            Log.info("***** Clicking On Schedule Tab *****");
            jsClick(driver.findElement(scheduleTab));
            Log.info("***** Clicking On Manage Schedule Button *****");
            jsClick(driver.findElement(manageScheduleBtn));
            Log.info("***** Clicking On Schedule Block Button *****");
            jsClick(driver.findElement(scheduleBlockBtn));
            Log.info("***** Clicking On Calendar Field *****");
            jsClick(driver.findElement(calendarFld));
            Log.info("***** Clicking On Today Field *****");
            jsClick(driver.findElement(todayFld));
            Log.info("***** Clicking on Next Button *****");
            jsClick(nextBtn);
            setImplicitWait(GeneralConstants.MED_TIMEOUT);
            for (String rotation : trainingDM.getAssignedRotations().split(GeneralConstants.STRING_DELIMITER)) {
                try {
                    Log.info("***** Clicking on Select Rotations Dropdown Menu *****");
                    jsClick(driver.findElement(rotationsDropDownMenu));
                    Log.info("***** Selecting " + rotation + " from Dropdown Menu *****");
                    selectOptionFromDropDownMenu(dropDownMenuOptionsLst, rotation);
                    Log.info("***** Clicking on Select Trainer Dropdown Menu *****");
                    jsClick(driver.findElement(trainersDropDownMenu));
                    Log.info("***** Selecting " + trainingDM.getTrainerName() + " from Dropdown Menu *****");
                    jsClick(driver.findElement(By.xpath(trainerNameFld.replace("<<<>>>", trainingDM.getTrainerName()))));
                } catch (Exception exception) {
                    Log.info("***** All Trainees are assigned with rotations *****");
                }
            }
            setImplicitWait(GeneralConstants.GLOBAL_TIMEOUT);
            Log.info("***** Clicking on Next Button *****");
            jsClick(nextBtn);
            Log.info("***** Clicking on Finish Button *****");
            jsClick(driver.findElement(finishBtn));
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
