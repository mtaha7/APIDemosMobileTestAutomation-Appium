package io.appium.android.apis.pages;

import io.appium.android.apis.constants.GeneralConstants;
import io.appium.android.apis.dataModels.MainDataModel;
import io.appium.android.apis.utils.Log;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;

public class AlarmControllerPage extends MainPage {

    AppiumDriver driver;
    public AlarmControllerPage(AppiumDriver driver) {
        super(driver);
        this.driver = driver;
    }
    private By oneShotAlarmBtn = By.xpath("//android.widget.Button[contains(@resource-id,'one_shot')]");

    public String setOneShotAlarm(MainDataModel mainDataModel) {
        try {
            waitUntilElementVisible(oneShotAlarmBtn);
            Log.info("***** Clicking on One Shot Alarm Button *****");
            click(oneShotAlarmBtn);
            Log.info("***** Verifying Toast Message *****");
            waitUntilElementPresent(toastMsg);
            verifyTextContains(toastMsg,mainDataModel.getExpectedMessage());
        } catch (Exception e) {
            Log.error("Error occurred in " + new Object() {
            }
                    .getClass().getName() + "." + new Object() {
            }
                    .getClass()
                    .getEnclosingMethod()
                    .getName() + " ***", e);
            return GeneralConstants.FAILED;
        }
        return GeneralConstants.SUCCESS;
    }
}
