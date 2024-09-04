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

public class CenterPage extends MainPage {
    @FindBy(xpath = "//label[contains(text(),'Search Center Name, Center Code, City')]/preceding-sibling::input")
    WebElement searchCenterFld;
    @FindBy(xpath = "//label[contains(text(),'Search Program Name, PD Classification Id')]/preceding-sibling::input")
    WebElement searchProgramFld;
    @FindBy(xpath = "//span[contains(text(),'Update PD') or contains(text(),'Assign PD')]/parent::button")
    WebElement assignOrUpdatePDBtn;
    @FindBy(id = "centerProfileProgram_PDClassificationId")
    WebElement pdClassificationIdFld;
    @FindBy(xpath = "//h5[contains(@id,'exampleModalLabel')]")
    WebElement popupTitleFld;
    @FindBy(xpath = "//h5[contains(@id,'exampleModalLabel')]/following-sibling::button[contains(@class,'close')]")
    WebElement closePopupBtn;

    String showDetailsForCertainCenterBtn = "//h4[contains(text(),'<<<>>>')]/../following-sibling::div/a[contains(text(),'Show Details')]";
    String pdClassificationId = generalConfigsProps.getProperty(GeneralConstants.TTS_PD_USER_CLASSIFICATION_ID);

    public CenterPage(WebDriver driver, NgWebDriver ngWebDriver) {
        super(driver, ngWebDriver);
    }

    public String assignProgramDirector(TrainingDM trainingDM) {
        try {
            waitUntilElementVisible(searchCenterFld);
            Log.info("***** Setting Center Name To : " + trainingDM.getCenterName() + " *****");
            searchCenterFld.sendKeys(trainingDM.getCenterName());
            Log.info("***** Clicking on Show Details Button For Center : " + trainingDM.getCenterName() + " *****");
            driver.findElement(By.xpath(showDetailsForCertainCenterBtn.replace("<<<>>>", trainingDM.getCenterName()))).click();
            scrollToElement(searchProgramFld);
            Log.info("***** Setting Program Name To : " + trainingDM.getProgramName() + " *****");
            searchProgramFld.sendKeys(trainingDM.getProgramName());
            Log.info("***** Clicking on Assign Or Update PD Button *****");
            jsClick(assignOrUpdatePDBtn);
            waitUntilElementVisible(pdClassificationIdFld);
            if (popupTitleFld.getText().equalsIgnoreCase(GeneralConstants.UPDATE_PD)) {
                Log.info("***** PD Already Assigned *****");
                Log.info("***** Clicking on Close Button *****");
                jsClick(closePopupBtn);

            } else {
                Log.info("***** Setting PD Classification ID To : " + pdClassificationId + " *****");
                pdClassificationIdFld.sendKeys(pdClassificationId);
                Log.info("***** Clicking on Save Button *****");
                jsClick(saveBtn);
            }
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
