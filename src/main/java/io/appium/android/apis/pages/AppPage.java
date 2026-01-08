package io.appium.android.apis.pages;

import io.appium.android.apis.constants.GeneralConstants;
import io.appium.android.apis.dataModels.AlarmDM;
import io.appium.android.apis.dataModels.MainDataModel;
import io.appium.android.apis.utils.Log;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;

public class AppPage extends MainPage {

    AppiumDriver driver;
    public AppPage(AppiumDriver driver) {
        super(driver);
        this.driver = driver;
    }
    private By optionsLst = By.xpath("//android.widget.TextView[@resource-id='android:id/text1']");

    public String selectSpecificItem(AlarmDM alarmDM) {
        try {
            waitUntilElementVisible(optionsLst);
            Log.info("***** Clicking on " + alarmDM.getOperation() +  " *****");
            selectSpecificElementFromWithinList(optionsLst, alarmDM.getOperation(), GeneralConstants.SCROLL);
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
