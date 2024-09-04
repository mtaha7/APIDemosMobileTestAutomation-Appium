package org.scfhs.unified.solution.automation.pages.common;

import org.bouncycastle.jcajce.provider.asymmetric.ec.KeyFactorySpi;
import org.openqa.selenium.support.ui.Select;
import org.scfhs.unified.solution.automation.constants.GeneralConstants;
import org.scfhs.unified.solution.automation.utils.FilesHandler;
import org.scfhs.unified.solution.automation.utils.Log;
import org.scfhs.unified.solution.automation.utils.PropertiesFilesHandler;
import com.paulhammant.ngwebdriver.NgWebDriver;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.pagefactory.AjaxElementLocatorFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.awt.*;
import java.awt.event.KeyEvent;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.*;
import java.util.List;
import java.util.concurrent.TimeUnit;


public class MainPage {

    protected String randomPhone = new SimpleDateFormat("hhmmsss").format(new Date());
    protected String randomMobile = new SimpleDateFormat("ddhhmmss").format(new Date());
    protected String SecondRandomMobile = new SimpleDateFormat("hhmmssmm").format(new Date());
    protected String ThirdRandomMobile = new SimpleDateFormat("mmssmmmm").format(new Date());
    protected String FourthRandomMobile = new SimpleDateFormat("ssmmmmmm").format(new Date());
    protected String randomName = new SimpleDateFormat("yyyyMMdd").format(new Date());
    protected String randomNationalId = new SimpleDateFormat("yyyyMMddhhmmss").format(new Date());
    protected String SecondRandomNationalId = new SimpleDateFormat("MMddhhmmssmmmm").format(new Date());
    protected String ThirdRandomNationalId = new SimpleDateFormat("ddhhmmssmmmmmm").format(new Date());
    protected String timestamp = new SimpleDateFormat("Mdssmmm").format(Calendar.getInstance().getTime());
    // Initialize web drivers
    public WebDriver driver;
    public NgWebDriver ngDriver;
    public JavascriptExecutor jsDriver;
    PropertiesFilesHandler propHandler = new PropertiesFilesHandler();
    protected Properties generalConfigsProps = propHandler.loadPropertiesFile(GeneralConstants.GENERAL_CONFIG_FILE_NAME);
    public FilesHandler filesHandler;
    public String downloadPath = System.getProperty("user.dir") + generalConfigsProps.getProperty(GeneralConstants.DEFAULT_DOWNLOAD_PATH);
    public String uploadPath = System.getProperty("user.dir") + generalConfigsProps.getProperty(GeneralConstants.DEFAULT_UPLOAD_PATH);
    public String batchesPath = System.getProperty("user.dir") + generalConfigsProps.getProperty(GeneralConstants.DEFAULT_BATCHES_PATH);
    String actual;
    String errorMsgs;
    public WebDriverWait wait;
    //locate all mat error messages displayed in the page
    @FindBy(xpath = "//*[contains(@class,'summary-errors')]//ul/li")
    public List<WebElement> displayedErrMessagesLst;

    @FindBy(xpath = "//img[contains(@src,'loader')]")
    public WebElement loadingImg;

    @FindBy(xpath = "//span[contains(text(),'Succeed')]")
    public WebElement succeedMsg;

    @FindBy(xpath = "//mat-icon[contains(text(),'arrow_back')]/ancestor::button | //button[contains(text(),'Back')]")
    public WebElement backBtn;
    @FindBy(xpath = "//button[contains(text(),'Next')]")
    public WebElement nextBtn;
    @FindBy(xpath = "//button[contains(text(),'Submit')]")
    public WebElement submitBtn;
    @FindBy(xpath = "//button[text()='Send']")
    public WebElement sendBtn;
    @FindBy(xpath = "//button[contains(@class,'close')]")
    public WebElement closeIcon;
    @FindBy(xpath = "//button[contains(text(),'Close')]")
    public WebElement closeBtn;
    @FindBy(xpath = "//button[contains(text(),'Save')]")
    public WebElement saveBtn;
    @FindBy(xpath = "//button[contains(text(),'Edit')]")
    public WebElement editBtn;
    @FindBy(xpath = "//button[contains(text(),'Update')]")
    public WebElement updateBtn;
    @FindBy(xpath = "//button[contains(text(),'Confirm')]")
    public WebElement confirmBtn;
    @FindBy(xpath = "//a[contains(text(),'Apply')] | //button[contains(text(),'Apply')]")
    public WebElement applyBtn;
    @FindBy(xpath = "//button[contains(text(),' ReSubmit ')]")
    public WebElement reSubmitBtn;
    @FindBy(xpath = "//button[contains(text(),'Continue')]")
    public WebElement continueBtn;
    @FindBy(xpath = "//button[contains(text(),'Add')]")
    public WebElement addBtn;
    @FindBy(xpath = "//button[contains(text(),'Skip')]")
    public WebElement skipBtn;
    @FindBy(xpath = "//button[contains(text(),'Save And Finsih')]")
    public WebElement saveAndFinishBtn;
    @FindBy(xpath = "//button[contains(text(),'Preview')]")
    public WebElement previewBtn;
    @FindBy(xpath = "//p-dropdownitem/li/span | //ul[contains(@class,'show')]/li/a[@class='dropdown-item'] | //p-multiselectitem/li/span")
    public List<WebElement> dropDownMenuOptionsLst;
    @FindBy(xpath = "//div[not (contains(@class,'text-muted')) and @ngbdatepickerdayview]")
    public WebElement firstDayFld;
    @FindBy(xpath = "(//div[not (contains(@class,'text-muted')) and @ngbdatepickerdayview])[last()]")
    public WebElement lastDayFld;
    @FindBy(xpath = "//a[contains(text(),'Cancel Request')]")
    public WebElement cancelRequestBtn;
    @FindBy(xpath = "//label[contains(@class,'radio') and contains(text(),'No')]//input[@type='radio']/following-sibling::span")
    public List<WebElement> radioButtonsLst;
    @FindBy(xpath = "//div[@role='progressbar' and @aria-valuenow='100']")
    public WebElement progressBarFld;
    @FindBy(xpath = "//a[contains(text(),'Cancel')]")
    public WebElement cancelBtn;
    @FindBy(xpath = "//button[contains(text(),'Yes')]")
    public WebElement yesBtn;
    @FindBy(id = "reloadButton")
    public WebElement reloadBtn;

    protected String alternateCloseIcon = "//button[contains(@class,'close')]";
    protected String alternateSaveAndFinishBtn = "//button[contains(text(),'Save And Finsih')]";

    public MainPage(WebDriver driver, NgWebDriver ngDriver) {
        this.driver = driver;
        this.ngDriver = ngDriver;
        this.jsDriver = (JavascriptExecutor) driver;

        //Set a delay of secs to wait for elements' visibility
        AjaxElementLocatorFactory factory = new AjaxElementLocatorFactory(driver, GeneralConstants.GLOBAL_TIMEOUT);
        PageFactory.initElements(factory, this);
        wait = new WebDriverWait(this.driver, Duration.ofSeconds(GeneralConstants.GLOBAL_TIMEOUT));
        //this.waitForPageToLoad();
        try {
            ngDriver.waitForAngularRequestsToFinish();
        } catch (UnhandledAlertException exception) {
            try {
                Alert alert = driver.switchTo().alert();
                String alertText = alert.getText();
                Log.info("Alert Text is : " + alertText);
                alert.accept();
                ngDriver.waitForAngularRequestsToFinish();
            } catch (NoAlertPresentException e) {
                e.printStackTrace();
            }
        }

    }


    // Get all error messages whether mat-error or pop-up notification into one string separated with GeneralConstants.STRING_DELIMITER
    public String getAllErrorMessages() {
        String allErrorMsgsString = "";


        Log.info("Number of displayed mat error messages in page" + displayedErrMessagesLst.size());
        for (int i = 0; i < displayedErrMessagesLst.size(); i++) {
            if (displayedErrMessagesLst.get(i).getText().isEmpty())
                continue;
            allErrorMsgsString = allErrorMsgsString + displayedErrMessagesLst.get(i).getText();
            if (i != displayedErrMessagesLst.size() - 1)
                allErrorMsgsString = allErrorMsgsString + GeneralConstants.STRING_DELIMITER;
        }

        Log.info("Error Messages are : " + allErrorMsgsString);
        return allErrorMsgsString;
    }

    public void selectFromDropDownMenu(WebElement dropDown, String displayedText) {
        Select menu = new Select(dropDown);
        menu.selectByVisibleText(displayedText);
    }

    // wait for the loading image to disappear before berforing any acion in the page
    public void waitForPageToLoad() {
        Log.info("***** Waiting for Page Loading *****");
        WebDriverWait webDriverWait = new WebDriverWait(this.driver, Duration.ofSeconds(GeneralConstants.LOADING_TIMEOUT));
        webDriverWait.until(ExpectedConditions.not(ExpectedConditions.visibilityOf(loadingImg)));
    }

    // get mat-select's options after locating matselect and click it
    public ArrayList<WebElement> getMatSelectOptions(WebElement matSelect) {
        ArrayList<WebElement> selectOptions = new ArrayList<>();

        String selectOptionsIDSString = matSelect.getAttribute("aria-owns");
        String[] selectOptionsIDs = selectOptionsIDSString.split(" ");
        for (int i = 0; i < selectOptionsIDs.length; i++)
            selectOptions.add(driver.findElement(By.id(selectOptionsIDs[i])));

        return selectOptions;
    }

    public String errorMessagesAndSuccessMessage() {
        Log.info("Checking success or error messages");

        actual = "";

        if (driver.findElements(By.className("toast-message")).size() != 0) {
            actual = driver.findElement(By.className("toast-message")).getText();
        } else if (driver.findElements(By.xpath("//mat-error[@role='alert']")).size() != 0) {
            errorMsgs = displayedErrMessagesLst.get(0).getText();
            for (int i = 1; i < displayedErrMessagesLst.size(); i++) {
                errorMsgs = errorMsgs + GeneralConstants.STRING_DELIMITER + displayedErrMessagesLst.get(i).getText();
            }
            actual = errorMsgs;
        } else if (driver.findElements(By.xpath("//*[@aria-invalid='true']")).size() != 0) {
            actual = "Total number of empty mandatory fields is " + driver.findElements(By.xpath("//*[@aria-invalid='true']")).size();
        } else if (driver.findElements(By.className("swal-text")).size() != 0) {
            actual = driver.findElement(By.className("swal-text")).getText();
        }
        Log.info("Displayed message is" + actual);
        return actual;
    }

    public String getsucceedMsg() {
        String succedMsg = "";
        try {
            succedMsg = succeedMsg.getText();
            System.out.println(succedMsg);

        } catch (Exception e) {
            Log.error("Error occured in " + new Object() {
            }
                    .getClass().getName() + "." + new Object() {
            }
                    .getClass()
                    .getEnclosingMethod()
                    .getName(), e);
            return GeneralConstants.FAILED;
        }
        return succedMsg;
    }

    // clear a multiple selection mat-select's options by unselecting all options
    public void unselectAllMatSelectOptions(WebElement matSelect) {
        String selectOptionsIDSString = matSelect.getAttribute("aria-owns");
        if (selectOptionsIDSString == null) {
            matSelect.click();
            selectOptionsIDSString = matSelect.getAttribute("aria-owns");
        }
        String[] selectOptionsIDs = selectOptionsIDSString.split(" ");
        for (int i = 0; i < selectOptionsIDs.length; i++) {
            if (driver.findElement(By.id(selectOptionsIDs[i])).getAttribute("class").contains("mat-selected"))
                driver.findElement(By.id(selectOptionsIDs[i])).click();
        }
    }

    // select mat-select's option(s) by displayed text
    public void selectOptionByDisplayedText(WebElement matSelect, String displayedText) {
        // check if matselect is not disabled and selected option(s) are not empty
        if (matSelect.getAttribute("aria-disabled").equalsIgnoreCase(GeneralConstants.FALSE) && !displayedText.isEmpty() && displayedText != null) {
            matSelect.click();
            // check if dropdown is multiple selection and it is required to select more than one option that are separated with ;
            String[] selectedOptions = null;

            // check if it is a multiple select dropdown list
            if (matSelect.getAttribute("aria-multiselectable").equalsIgnoreCase(GeneralConstants.TRUE)) {
                unselectAllMatSelectOptions(matSelect);
                if (displayedText.contains(GeneralConstants.STRING_DELIMITER)) {
                    selectedOptions = displayedText.split(GeneralConstants.STRING_DELIMITER);
                    for (int i = 0; i < selectedOptions.length; i++)
                        driver.findElement(By.xpath("//mat-option/span[contains(text(),'" + selectedOptions[i].trim() + "')]")).click();
                } else
                    driver.findElement(By.xpath("//mat-option/span[contains(text(),'" + displayedText.trim() + "')]")).click();
            }
            // else it is a single-select dropdown list
            else
                driver.findElement(By.xpath("//mat-option/span[contains(text(),'" + displayedText.trim() + "')]")).click();
        }
    }

    public void selectMatOptionByDisplayedText(WebElement matMenu, String displayedText) {
        // check if matselect is not disabled and selected option(s) are not empty
        if (!displayedText.isEmpty() && displayedText != null) {
            jsDriver.executeScript("return document.readyState").toString().equals("complete");
            jsDriver.executeScript("arguments[0].click();", matMenu);
            WebElement matOption = driver.findElement(By.xpath("//mat-option//span[contains(text(),'" + displayedText.trim() + "')]"));
            jsDriver.executeScript("arguments[0].click();", matOption);
        }
        ngDriver.waitForAngularRequestsToFinish();
    }

    public void selectMultipleMatOptionsByDisplayedText(WebElement matMenu, ArrayList<String> displayedText) {
        // check if matselect is not disabled and selected option(s) are not empty
        if (!displayedText.isEmpty() && displayedText != null) {
            waitForPageToLoad();
            jsDriver.executeScript("return document.readyState").toString().equals("complete");
            new WebDriverWait(driver, Duration.ofSeconds(10)).until(ExpectedConditions.elementToBeClickable(matMenu));
            jsDriver.executeScript("arguments[0].click();", matMenu);
            for (int i = 0; i < displayedText.size(); i++) {
                Log.info("Selecting option: " + displayedText.get(i));
                WebElement matOption = driver.findElement(By.xpath("//mat-option//span[contains(text(),'" + displayedText.get(i).trim() + "')]"));
                jsDriver.executeScript("arguments[0].click();", matOption);
                waitForPageToLoad();
            }
            matMenu.sendKeys(Keys.ESCAPE);
        }
        ngDriver.waitForAngularRequestsToFinish();
    }

    // get mat-select's option by index after locating matselect and click it
    public void selectOptionByindex(WebElement matSelect, String optionIndex) {
        // check if matselect is not disabled and selected option(s) are not empty
        if (!optionIndex.isEmpty() && optionIndex != null && matSelect.getAttribute("aria-disabled").equalsIgnoreCase(GeneralConstants.FALSE)) {
            String selectOptionsIDSString = matSelect.getAttribute("aria-owns");
            String[] selectOptionsIDs = selectOptionsIDSString.split(GeneralConstants.STRING_DELIMITER);
            driver.findElement(By.id(selectOptionsIDs[Integer.getInteger(optionIndex)])).click();
        }
    }

    //Set checkbox value to checked or unchecked as required
    public void setCheckboxValue(WebElement checkbox, String requiredToBeChecked) {
        if (!requiredToBeChecked.isEmpty() && requiredToBeChecked != null && !checkbox.getAttribute("class").contains("disabled"))
            if ((requiredToBeChecked.equalsIgnoreCase(GeneralConstants.TRUE) && !checkbox.getAttribute("class").contains("mat-checked"))
                    || ((requiredToBeChecked.equalsIgnoreCase(GeneralConstants.FALSE) && checkbox.getAttribute("class").contains("mat-checked"))))
                checkbox.click();
    }

    //Do not perform action on input text unless  text in test data sheet contains a values. Otherwise, keep it value as is.
    public void setTextValue(WebElement inputText, String testDataText) {
        if ((!testDataText.isEmpty() && testDataText != null) && inputText.getAttribute("aria-invalid").equalsIgnoreCase(GeneralConstants.FALSE)) {
            new Actions(driver).moveToElement(inputText).perform();
            inputText.clear();
            inputText.sendKeys(testDataText);
        }
    }

    public void doubleClick(WebElement element) {
        new Actions(driver).moveToElement(element).doubleClick().perform();
    }


    public void scrollToElement(WebElement element) {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView();", element);
    }

    public void scrollToEndOfPage() {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollBy(0,document.body.scrollHeight);");
    }

    public void jsClick(WebElement element) {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].click();", element);
    }

    public void selectOptionByText(WebElement ele, String text) {
        ngDriver.waitForAngularRequestsToFinish();
        waitForPageToLoad();
        ele.click();
        WebElement option = driver.findElement(By.xpath("//span[contains(text(),'" + text + "')]"));
        option.click();
        ngDriver.waitForAngularRequestsToFinish();
        waitForPageToLoad();
    }

    public void uploadFile(WebElement webElement, String fileName) {
        String filePath = System.getProperty("user.dir") + generalConfigsProps.getProperty(GeneralConstants.DEFAULT_UPLOAD_PATH) + fileName;
        webElement.sendKeys(filePath);
    }

    public WebElement findElementInList(List<WebElement> elements, String attribute, String partialAttributeValue) {
        WebElement requiredElement = null;
        for (int i = 0; i < elements.size(); i++) {
            System.out.println(elements.get(i).getAttribute(attribute));
            if (elements.get(i).getAttribute(attribute).contains(partialAttributeValue)) {
                requiredElement = elements.get(i);
                break;
            }
        }
        return requiredElement;
    }

    public String determineFlag(String actions, int index) {
        String action = "";
        String[] allFlags = actions.split(GeneralConstants.STRING_DELIMITER);
        action = allFlags[index].trim();
        return action;
    }

    public void clickBackBtn() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(backBtn));
        jsClick(backBtn);
    }

    public void delay(Integer seconds) {
        try {
            Thread.sleep(TimeUnit.SECONDS.toMillis(seconds));
        } catch (Exception e) {
            Log.error("Error occurred in " + new Object() {
            }.getClass().getName() + "." + new Object() {
            }.getClass().getEnclosingMethod().getName(), e);

        }
    }

    public void setImplicitWait(int duration) {
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(duration));
    }

    public void waitUntilElementVisible(WebElement webElement) {
        wait.until(ExpectedConditions.visibilityOf(webElement));
    }
    public void waitUntilElementPresent(By by) {
        wait.until(ExpectedConditions.presenceOfElementLocated(by));
    }

    public void waitUntilAllElementVisible(List<WebElement> webElements) {
        wait.until(ExpectedConditions.visibilityOfAllElements(webElements));
    }

    public void waitUntilElementClickable(WebElement webElement) {
        wait.until(ExpectedConditions.elementToBeClickable(webElement));
    }

    public boolean verifyTextContains(WebElement webElement, String expectedText) {
        String actualText = webElement.getText().trim();
        Log.info("Expected Text is : " + expectedText);
        Log.info("Actual Text is : " + actualText);
        return actualText.contains(expectedText);
    }

    public String validateElementsTextIntoList(List<WebElement> elements, String searchText) {
        int counter = 0;
        for (WebElement element : elements) {
            if (!verifyTextContains(element, searchText.split(GeneralConstants.STRING_DELIMITER)[counter++]))
                return GeneralConstants.FAILED;
        }
        return GeneralConstants.SUCCESS;
    }

    public void selectOptionFromDropDownMenu(List<WebElement> dropDownMenu, String option) {
        for (WebElement item : dropDownMenu) {
            if (item.getText().trim().equalsIgnoreCase(option)) {
                jsClick(item);
                break;
            }
        }
    }

    public void selectValueForRadioButtonList(List<WebElement> radioButtons) {
        for (WebElement button : radioButtons) {
            scrollToElement(button);
            jsClick(button);
        }
    }

    public void setValueForElementsList(String elements) {
        List<WebElement> elementList = driver.findElements(By.xpath(elements));
        for (WebElement element : elementList) {
            delay(GeneralConstants.MIN_TIMEOUT);
            WebElement nextElement = driver.findElement(By.xpath(elements));
            scrollToElement(nextElement);
            nextElement.click();
            delay(GeneralConstants.MIN_TIMEOUT);
            nextElement.click();
            try {
                Robot robot = new Robot();
                robot.keyPress(KeyEvent.VK_DOWN);
                delay(GeneralConstants.MIN_TIMEOUT);
                robot.keyPress(KeyEvent.VK_ENTER);
                delay(GeneralConstants.MIN_TIMEOUT);
            } catch (Exception e) {
                Log.info("***** Couldn't set all Values *****");
            }
        }
    }

    public String switchToNewTab() {
        Log.info("***** Switching to New Opened Tab *****");
        String current = driver.getWindowHandle();
        Set<String> handles = driver.getWindowHandles();
        for (String handle : handles) {
            Log.info("***** Window Handle is : " + handle + " *****");
            if (!handle.equalsIgnoreCase(current))
                driver.switchTo().window(handle);
        }
        return current;
    }

    public void switchToOriginalTab(String tab) {
        Log.info("***** Switching to Original Tab *****");
        driver.switchTo().window(tab);
    }

    public void switchToIFrame(WebElement frame) {
        Log.info("***** Switching to Frame *****");
        driver.switchTo().frame(frame);
    }

    public void switchBackToDefaultContent() {
        Log.info("***** Switching back to Default Content *****");
        driver.switchTo().defaultContent();
    }

    public void closeCurrentWindow() {
        Log.info("***** Closing Opened Tab *****");
        if (driver != null)
            driver.close();
    }

    public String getElementIndexIntoList(List<WebElement> lst, String searchText) {
        int index = 1;
        for (WebElement element : lst) {
            if (element.getText().trim().contains(searchText))
                break;
            else index++;
        }
        return Integer.toString(index);
    }

    public void setText(WebElement element, String text) {
        jsDriver.executeScript("return document.readyState").toString().equals("complete");
        jsDriver.executeScript("arguments[0].value = " + text + ", element");
        ngDriver.waitForAngularRequestsToFinish();
    }

    public void clickOnCloseIcon() {
        setImplicitWait(GeneralConstants.MED_TIMEOUT);
        try {
            Log.info("***** Clicking On Close Icon *****");
            jsClick(driver.findElement(By.xpath(alternateCloseIcon)));
        } catch (Exception e) {
            Log.info("***** Close Icon is not Present *****");
        }
        setImplicitWait(GeneralConstants.GLOBAL_TIMEOUT);
    }
}
