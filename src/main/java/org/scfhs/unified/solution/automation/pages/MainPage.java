package org.scfhs.unified.solution.automation.pages;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.PerformsTouchActions;
import io.appium.java_client.remote.SupportsContextSwitching;
import io.appium.java_client.touch.WaitOptions;
import io.appium.java_client.touch.offset.PointOption;
import org.openqa.selenium.Point;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Pause;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.remote.CapabilityType;
import org.openqa.selenium.support.ui.Select;
import org.scfhs.unified.solution.automation.constants.GeneralConstants;
import org.scfhs.unified.solution.automation.utils.Log;
import org.scfhs.unified.solution.automation.utils.PropertiesFilesHandler;
import org.openqa.selenium.*;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.pagefactory.AjaxElementLocatorFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.*;
import java.util.function.BooleanSupplier;

import static java.time.Duration.ofMillis;
import static org.openqa.selenium.interactions.PointerInput.Kind.TOUCH;
import static org.openqa.selenium.interactions.PointerInput.MouseButton.LEFT;
import static org.openqa.selenium.interactions.PointerInput.Origin.viewport;


public class MainPage {

    // Initialize driver
    AppiumDriver driver;

    protected String randomName = new SimpleDateFormat("yyyyMMdd").format(new Date());
    protected String randomMobile = new SimpleDateFormat("ddhhmmss").format(new Date());
    protected int globalTimeOut = GeneralConstants.GLOBAL_TIMEOUT;

    PropertiesFilesHandler propHandler = new PropertiesFilesHandler();
    protected Properties generalConfigsProps = propHandler.loadPropertiesFile(GeneralConstants.GENERAL_CONFIG_FILE_NAME);
    protected String currentPlatform = generalConfigsProps.getProperty(GeneralConstants.CURRENT_PLATFORM);

    public MainPage(AppiumDriver driver) {
        this.driver = driver;
        AjaxElementLocatorFactory factory = new AjaxElementLocatorFactory(driver, globalTimeOut);
        PageFactory.initElements(factory, this);
    }

    protected By homeBtn = By.xpath("//android.widget.ImageView[@content-desc='Home']");
    protected By nextBtn = By.xpath("//android.view.View[@content-desc='Next'] | //button[contains(text(),'Next')]");
    protected By noBtn = By.xpath("//android.view.View[@content-desc='No']");
    protected By submitBtn = By.xpath("//button[contains(text(),'Submit')]");
    protected By applyBtn = By.xpath("//android.view.View[@content-desc='Apply']");

    protected String option = "//android.view.View[@content-desc='" + GeneralConstants.REPLACEABLE_STRING + "']";


    public void verifyElementExist(By by) {
        try {
            waitUntilElementVisible(by);
            Log.info(driver.findElement(by).getText() + " Object is Visible");
        } catch (Exception e) {
            Log.info("Object is not Visible");
        }
    }

    public String getText(By by) {
        int count = 0;
        //It will try 4 times to find same element using name.
        while (count < 2) {
            try {
                waitUntilElementVisible(by);

                break;
            } catch (StaleElementReferenceException e) {
                e.toString();
                System.out.println("Trying to recover from a stale element :" + "\u001B[31m");
                System.out.println(e.getMessage() + "\u001B[0m");
                count++;

            }

        }

        return driver.findElement(by).getText();
    }

    public void click(By by) {
        int count = 0;
        //It will try 3 times to find same element using name.
        while (count < 3) {
            try {
                waitUntilElementVisible(by);
                driver.findElement(by).click();
                break;
            } catch (Exception e) {
                e.toString();
                System.out.println("Normal Exception :" + "\u001B[31m");
                System.out.println(e.getMessage() + "\u001B[0m");
                count++;

            }

        }

    }

    public void setText(By by, String data) {

        int count = 0;
        //It will try 4 times to find same element using name.
        while (count < 2) {
            try {
                waitUntilElementVisible(by);
                driver.findElement(by).sendKeys(data);
                break;
            } catch (StaleElementReferenceException e) {
                e.toString();
                System.out.println("Trying to recover from a stale element :" + "\u001B[31m");
                System.out.println(e.getMessage() + "\u001B[0m");
                count++;

            }

        }

    }

    public void selectFromDropDownMenu(By dropDown, String displayedText) {
        Select menu = new Select(driver.findElement(dropDown));
        menu.selectByVisibleText(displayedText);
    }

    public void jsClick(WebElement element) {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].click();", element);
    }

    public void setImplicitWait(int timeout) {
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(timeout));
    }

    public void waitUntilElementVisible(By by) {

        new WebDriverWait(driver, Duration.ofSeconds(globalTimeOut))
                .pollingEvery(ofMillis(5))
                .until(ExpectedConditions.visibilityOf(driver.findElement(by)));
    }

    public void waitUntilElementClickable(By by) {

        new WebDriverWait(driver, Duration.ofSeconds(globalTimeOut))
                .pollingEvery(ofMillis(5))
                .until(ExpectedConditions.elementToBeClickable(driver.findElement(by)));
    }

    public void waitUntilElementPresent(By by) {

        new WebDriverWait(driver, Duration.ofSeconds(globalTimeOut))
                .pollingEvery(ofMillis(5))
                .until(ExpectedConditions.presenceOfElementLocated(by));


    }

    public void waitUntilElementInvisible(By by) {

        new WebDriverWait(driver, Duration.ofSeconds(globalTimeOut))
                .pollingEvery(ofMillis(5))
                .until(ExpectedConditions.invisibilityOf(driver.findElement(by)));


    }

    public void waitUntilAllElementVisible(By by) {

        new WebDriverWait(driver, Duration.ofSeconds(globalTimeOut))
                .pollingEvery(ofMillis(5))
                .until(ExpectedConditions.visibilityOfAllElements(driver.findElements(by)));
    }

    public void waitUntilAllElementPresent(By elements) {

        new WebDriverWait(driver, Duration.ofSeconds(globalTimeOut))
                .pollingEvery(ofMillis(5))
                .until(ExpectedConditions.presenceOfAllElementsLocatedBy(elements));
    }

    public void waitUntilElementToClick(int time, By by) {
        new WebDriverWait(driver, Duration.ofSeconds(time)).pollingEvery(ofMillis(5))
                .until(ExpectedConditions.elementToBeClickable(driver.findElement(by)));
    }

    public void waitUntil(BooleanSupplier condition, int seconds) {

        new WebDriverWait(driver, Duration.ofSeconds(seconds)).pollingEvery(ofMillis(5))
                .until((WebDriver driver) -> condition.getAsBoolean());


    }

    public void waitUntil(BooleanSupplier condition) {
        waitUntil(condition, globalTimeOut);
    }

    public void clickOnlyIfElementPresent(By by) {
        waitUntilElementVisible(by);
        if (isDisplayed(by)) click(by);
    }

    public boolean isDisplayed(By by) {
        try {
            return driver.findElement(by).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    private final static PointerInput FINGER = new PointerInput(TOUCH, "finger");

    public void doSwipe(AppiumDriver driver, Point start, Point end, int duration) {
        Sequence swipe = new Sequence(FINGER, 1)
                .addAction(FINGER.createPointerMove(ofMillis(0), viewport(), start.getX(), start.getY()))
                .addAction(FINGER.createPointerDown(LEFT.asArg()))
                .addAction(FINGER.createPointerMove(ofMillis(duration), viewport(), end.getX(), end.getY()))
                .addAction(FINGER.createPointerUp(LEFT.asArg()));
        driver.perform(Arrays.asList(swipe));
    }

    public void doTap(AppiumDriver driver, Point point, int duration) {
        Sequence tap = new Sequence(FINGER, 1)
                .addAction(FINGER.createPointerMove(ofMillis(0), viewport(), point.getX(), point.getY()))
                .addAction(FINGER.createPointerDown(LEFT.asArg()))
                .addAction(new Pause(FINGER, ofMillis(duration)))
                .addAction(FINGER.createPointerUp(LEFT.asArg()));
        driver.perform(Arrays.asList(tap));
    }

    public void typeRandomNumber(WebElement element, int data) {
        Random random = new Random();
        int rn = random.nextInt(100);
        String randomNumber = Integer.toString(rn);
        element.sendKeys(randomNumber);
    }

    public boolean VerifyTextEquals(By by, String expected) {
        boolean flag = false;
        if (driver.findElement(by).getText().equals(expected))
            return flag = true;
        return flag;
    }

    public String verifyTextContains(By by, String expected) {
        String actual = driver.findElement(by).getAttribute("content-desc");
        Log.info("Actual text is : " + actual + " and Expected text is : " + expected);
        if (actual.contains(expected))
            return GeneralConstants.SUCCESS;
        return GeneralConstants.FAILED;
    }

    public String validateElementsTextIntoList(By elements, String searchText) {
        int counter = 0;
        String actual = "";
        for (WebElement element : driver.findElements(elements)) {
            actual = element.getAttribute("content-desc");
            Log.info("Actual text is : " + actual + " and Expected text is : " + searchText.split(GeneralConstants.STRING_DELIMITER)[counter]);
            if (!actual.contains(searchText.split(GeneralConstants.STRING_DELIMITER)[counter]))
                return GeneralConstants.FAILED;
            counter++;
        }
        return GeneralConstants.SUCCESS;
    }

    public String verifyTextExistInList(WebElement element, String[] arr) {
        String actual = element.getText();
        for (String val : arr) {
            Log.info("Actual text is : " + actual + " and Expected text is : " + val);
            if (actual.equalsIgnoreCase(val)) {
                Log.info("***** String is Found *****");
                return GeneralConstants.SUCCESS;
            }
        }
        return GeneralConstants.FAILED;
    }

    public boolean isSelected(By by) {
        return driver.findElement(by).isSelected();
    }

    public void selectCheckBox(By by) {
        if (!isSelected(by))
            driver.findElement(by).click();
    }

    public void deSelectCheckbox(By by) {
        if (isSelected(by))
            driver.findElement(by).click();
    }

    public void selectRadioButton(By by) {
        if (!isSelected(by))
            driver.findElement(by).click();
    }

    public void deSelectRadioButton(By by) {
        if (isSelected(by))
            driver.findElement(by).click();
    }

    public void scrollUpUntilElementLocated(By by) {
        setImplicitWait(GeneralConstants.MIN_TIMEOUT);
        int width = driver.manage().window().getSize().width / 2;
        int height = driver.manage().window().getSize().height;
        io.appium.java_client.TouchAction touchAction = new io.appium.java_client.TouchAction((PerformsTouchActions) driver);

        do {
            touchAction
                    .press(PointOption.point(width, height - (height / 4)))
                    .waitAction(WaitOptions.waitOptions(ofMillis(300)))
                    .moveTo(PointOption.point(width, height - (height / 2)))
                    .release()
                    .perform();
        } while ((!isDisplayed(by)));
        setImplicitWait(GeneralConstants.GLOBAL_TIMEOUT);
    }

    public void scrollDownUntilElementLocated(By by) {
        setImplicitWait(GeneralConstants.MIN_TIMEOUT);
        int width = driver.manage().window().getSize().width / 2;
        int height = driver.manage().window().getSize().height / 2;
        io.appium.java_client.TouchAction touchAction = new io.appium.java_client.TouchAction((PerformsTouchActions) driver);
        while (!isDisplayed(by)) {
            touchAction
                    .press(PointOption.point(width, height))
                    .waitAction(WaitOptions.waitOptions(ofMillis(400)))
                    .moveTo(PointOption.point(width, height - (height / 2)))
                    .release()
                    .perform();
        }
        setImplicitWait(GeneralConstants.GLOBAL_TIMEOUT);
    }

    public void scrollFromElementToElement(By startElement, By endElement) {

        int width = driver.manage().window().getSize().width / 2;
        int startY = driver.findElement(startElement).getLocation().getY();
        int endY = driver.findElement(endElement).getLocation().getY();
        io.appium.java_client.TouchAction touchAction = new io.appium.java_client.TouchAction((PerformsTouchActions) driver);

        touchAction
                .press(PointOption.point(width, startY))
                .waitAction(WaitOptions.waitOptions(ofMillis(400)))
                .moveTo(PointOption.point(width, endY))
                .release()
                .perform();

    }

    public void scrollUp() {
        int width = driver.manage().window().getSize().width / 2;
        int height = driver.manage().window().getSize().height / 2;

        new io.appium.java_client.TouchAction((PerformsTouchActions) driver)
                .press(PointOption.point(width, height))
                .waitAction(WaitOptions.waitOptions(ofMillis(400)))
                .moveTo(PointOption.point(width, height - (height / 2)))
                .release()
                .perform();
    }

    public void scrollDown() {
        int width = driver.manage().window().getSize().width / 2;
        int height = driver.manage().window().getSize().height / 4;

        new io.appium.java_client.TouchAction((PerformsTouchActions) driver)
                .press(PointOption.point(width, height))
                .waitAction(WaitOptions.waitOptions(ofMillis(400)))
                .moveTo(PointOption.point(width, height * 3))
                .release()
                .perform();
    }

    public void miniScrollUp() {
        int width = driver.manage().window().getSize().width / 2;
        int height = driver.manage().window().getSize().height;

        new io.appium.java_client.TouchAction((PerformsTouchActions) driver)
                .press(PointOption.point(width, (int) (height * 0.5)))
                .waitAction(WaitOptions.waitOptions(ofMillis(400)))
                .moveTo(PointOption.point(width, (int) (height * 0.2)))
                .release()
                .perform();
    }

    public void miniScrollDown() {
        int width = driver.manage().window().getSize().width / 2;
        int height = driver.manage().window().getSize().height;

        new io.appium.java_client.TouchAction((PerformsTouchActions) driver)
                .press(PointOption.point(width, (int) (height * 0.2)))
                .waitAction(WaitOptions.waitOptions(ofMillis(400)))
                .moveTo(PointOption.point(width, (int) (height * 0.5)))
                .release()
                .perform();
    }

    public void horizontalSwipe() {
        int startX = (int) (driver.manage().window().getSize().width * 0.9);
        int endX = (int) (driver.manage().window().getSize().width * 0.2);
        int height = driver.manage().window().getSize().height / 2;

        new io.appium.java_client.TouchAction((PerformsTouchActions) driver)
                .press(PointOption.point(startX, height))
                .waitAction(WaitOptions.waitOptions(ofMillis(300)))
                .moveTo(PointOption.point(endX, (int) height))
                .release()
                .perform();
    }

    public void takePopupOutOfDisplay() {
        int startX = driver.manage().window().getSize().width / 2;
        int startY = (int) (driver.manage().window().getSize().height * 0.8);
        new io.appium.java_client.TouchAction((PerformsTouchActions) driver)
                .press(PointOption.point(startX, startY)).release().perform();
    }

    public void dynamicHorizontalSwipe(By elements) {
        int y = driver.findElements(elements).get(0).getLocation().getY();
        int startX = driver.manage().window().getSize().width / 2;
        int endX = driver.findElements(elements).get(0).getLocation().getX() * 0;
        new io.appium.java_client.TouchAction((PerformsTouchActions) driver)
                .press(PointOption.point(startX, y)).waitAction(WaitOptions.waitOptions(ofMillis(1000))).moveTo(PointOption.point(endX, y)).release().perform();
    }

    public void dynamicVerticalScroll(By elements) {
        int startY = driver.manage().window().getSize().height;
        int startX = driver.manage().window().getSize().width / 2;
        int endX = driver.manage().window().getSize().width / 2;
        int endY = driver.findElements(elements).get(0).getLocation().getY();
        new io.appium.java_client.TouchAction((PerformsTouchActions) driver)
                .press(PointOption.point(startX, startY)).waitAction(WaitOptions.waitOptions(ofMillis(1000))).moveTo(PointOption.point(endX, endY)).release().perform();
    }

    public String selectSpecificElementFromWithinList(By elementsList, String expectedText, String operation) {
        try {
            String actualText = "";
            int loopCounter = 0;
            boolean found = false;
            while (loopCounter < 8) {
                for (WebElement element : driver.findElements(elementsList)) {
                    actualText = element.getText().trim();
                    Log.info("Current Operator is : " + actualText);
                    switch (currentPlatform) {
                        case (GeneralConstants.IOS): {
                            if (actualText.contains(expectedText) && element.getAttribute("visible").equals("true")) {
                                found = true;
                                element.click();
                                break;
                            }
                        }
                        case (GeneralConstants.ANDROID): {
                            if (actualText.contains(expectedText) && element.getAttribute("displayed").equals("true")) {
                                found = true;
                                element.click();
                                break;
                            }
                        }
                    }
                    if (found)
                        break;
                }
                if (found) {
                    break;
                } else {
                    loopCounter++;
                    if (operation.equalsIgnoreCase(GeneralConstants.SWIPE)) {
                        Log.info("Swiping ...");
                        dynamicHorizontalSwipe(elementsList);
                    } else if (operation.equalsIgnoreCase(GeneralConstants.SCROLL)) {
                        Log.info("Scrolling ...");
                        dynamicVerticalScroll(elementsList);
                    }
                }
            }
            if (!found) {
                Log.info("***** Element with String : " + expectedText + " Is not found in the list" + " *****");
                return GeneralConstants.SKIPPED;
            }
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

    private ChromeOptions setChromeOption() {
        ChromeOptions options = new ChromeOptions();
        HashMap<String, Object> ChromePrefs = new HashMap<>();
        ChromePrefs.put("profile.default.content_settings.popups", 0);
        options.setExperimentalOption("prefs", ChromePrefs);
        options.setCapability(CapabilityType.ACCEPT_INSECURE_CERTS, true);
        options.setCapability(CapabilityType.UNHANDLED_PROMPT_BEHAVIOUR, UnexpectedAlertBehaviour.IGNORE);
        options.setAcceptInsecureCerts(true);
        return options;
    }

    public void switchToContext(String context) {
        Set<String> contextNames = ((SupportsContextSwitching) driver).getContextHandles();
        for (String contextName : contextNames) {
            Log.info("***** Current Context is : " + contextName + " *****");
            if (contextName.contains(context)) {
                Log.info("***** Switching to Context : " + contextName + " *****");
                ((SupportsContextSwitching) driver).context(contextName);
            }
        }
    }
}