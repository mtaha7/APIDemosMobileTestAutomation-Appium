package io.appium.android.apis.pages;

import io.appium.android.apis.constants.GeneralConstants;
import io.appium.android.apis.dataModels.MainDataModel;
import io.appium.android.apis.utils.Log;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;

public class HomePage extends MainPage {

    AppiumDriver driver;

    public HomePage(AppiumDriver driver) {
        super(driver);
        this.driver = driver;
    }

    private By optionsLst = By.xpath("//android.widget.TextView[@resource-id='android:id/text1']");

    private By appBtn = By.xpath("//android.widget.TextView[@content-desc='App']");

    public String selectSpecificItem(MainDataModel mainDataModel) {
        try {
            waitUntilElementVisible(optionsLst);
            Log.info("***** Clicking on " + mainDataModel.getScenario() + " *****");
            selectSpecificElementFromWithinList(optionsLst, mainDataModel.getScenario(), GeneralConstants.SCROLL);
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

    public void returnToHome() {
        setImplicitWait(GeneralConstants.MIN_TIMEOUT);
        Log.info("***** Tear Down Test Case .. Returning to HomePage *****");
        while (true) {
            try {
                Log.info("***** Clicking Back Button *****");
                driver.navigate().back();
                waitUntilElementVisible(appBtn);
                Log.info("***** Home Page is Visible *****");
                break;
            } catch (Exception e) {
                Log.info("***** Home Page is not Visible Yet*****");
                Log.info("***** Clicking Back Button *****");
                driver.navigate().back();
            }
        }
        setImplicitWait(GeneralConstants.GLOBAL_TIMEOUT);
    }
}
