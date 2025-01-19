package org.scfhs.unified.solution.automation.pages.us;

import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.scfhs.unified.solution.automation.constants.GeneralConstants;
import org.scfhs.unified.solution.automation.pages.MainPage;
import org.scfhs.unified.solution.automation.utils.Log;

public class HomePage extends MainPage {

    AppiumDriver driver;
    public HomePage(AppiumDriver driver) {
        super(driver);
        this.driver = driver;
    }

    private By servicesBtn = By.xpath("//android.widget.ImageView[@content-desc='Services']");
    private By moreBtn = By.xpath("//android.widget.ImageView[@content-desc='More']");

    public String navigateToServicesPage() {
        try {
            Log.info("***** Clicking On Services Menu Item *****");
            driver.findElement(servicesBtn).click();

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
