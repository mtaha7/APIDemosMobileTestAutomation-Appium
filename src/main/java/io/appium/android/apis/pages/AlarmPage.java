package io.appium.android.apis.pages;

import io.appium.android.apis.constants.GeneralConstants;
import io.appium.android.apis.dataModels.AlarmDM;
import io.appium.android.apis.utils.Log;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;

public class AlarmPage extends MainPage {

    AppiumDriver driver;
    public AlarmPage(AppiumDriver driver) {
        super(driver);
        this.driver = driver;
    }
    private By alarmControllerBtn = By.xpath("//android.widget.TextView[contains(@text,'Alarm Controller')]");

    public String navigateToAlarmController(AlarmDM alarmDM) {
        try {
            waitUntilElementVisible(alarmControllerBtn);
            Log.info("***** Clicking on Alarm Controller Button *****");
            click(alarmControllerBtn);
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
