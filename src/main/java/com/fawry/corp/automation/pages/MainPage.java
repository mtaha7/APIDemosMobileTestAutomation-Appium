package com.fawry.corp.automation.pages;

import com.fawry.corp.automation.constants.GeneralConstants;
import com.fawry.corp.automation.utils.FilesHandler;
import com.fawry.corp.automation.utils.Log;
import com.fawry.corp.automation.utils.PropertiesFilesHandler;
import com.paulhammant.ngwebdriver.NgWebDriver;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.pagefactory.AjaxElementLocatorFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.text.SimpleDateFormat;
import java.util.*;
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
    protected Properties generalCofigsProps = propHandler.loadPropertiesFile(GeneralConstants.GENERAL_CONFIG_FILE_NAME);
    public FilesHandler filesHandler;
    public String downloadPath = System.getProperty("user.dir") + generalCofigsProps.getProperty(GeneralConstants.DEFAULT_DOWNLOAD_PATH);
    public String uploadPath = System.getProperty("user.dir") + generalCofigsProps.getProperty(GeneralConstants.DEFAULT_UPLOAD_PATH);
    public String batchesPath = System.getProperty("user.dir") + generalCofigsProps.getProperty(GeneralConstants.DEFAULT_BATCHES_PATH);
    String actual;
    String errorMsgs;
    //public WebDriverWait wait = new WebDriverWait(driver,10);
    //locate all mat error messages dispalyed in the page
    @FindBy(xpath = "//*[@aria-invalid='true']")
    public List<WebElement> matErrMsgs;

    @FindBy(xpath = "//div[@class='spinner']")
    WebElement loadingImg;

    @FindBy(xpath = "//span[contains(text(),'Succeed')]")
    WebElement succeedMsg;

    @FindBy(xpath = "//mat-icon[contains(text(),'arrow_back')]/ancestor::button")
    public WebElement backBtn;

    public MainPage(WebDriver driver, NgWebDriver ngDriver) {
        this.driver = driver;
        this.ngDriver = ngDriver;
        this.jsDriver = (JavascriptExecutor) driver;

        //Set a delay of 30 secs to wait for elements' visibility
        AjaxElementLocatorFactory factory = new AjaxElementLocatorFactory(driver, 10);
        PageFactory.initElements(factory, this);
        this.waitForPageToLoad();
        ngDriver.waitForAngularRequestsToFinish();
    }


    // Get all error messages whether mat-error or pop-up notification into one string separated with GeneralConstants.STRING_DELIMETER
    public String getAllErrMsgs() {
        String allErrorMsgsString = "";


        Log.info("Number of displayed mat error messages in page" + matErrMsgs.size());
        for (int i = 0; i < matErrMsgs.size(); i++) {
            if (matErrMsgs.get(i).getText().isEmpty())
                continue;
            allErrorMsgsString = allErrorMsgsString + matErrMsgs.get(i).getText();
            if (i != matErrMsgs.size() - 1)
                allErrorMsgsString = allErrorMsgsString + GeneralConstants.STRING_DELIMETER;
        }


        System.out.println("allErrorMsgsString " + allErrorMsgsString);
        return allErrorMsgsString;
    }


    // wait for the loading image to disappear before berforing any acion in the page
    public void waitForPageToLoad() {
        WebDriverWait wait = new WebDriverWait(driver, 100);
        wait.until(ExpectedConditions.invisibilityOf(loadingImg));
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
            errorMsgs = matErrMsgs.get(0).getText();
            for (int i = 1; i < matErrMsgs.size(); i++) {
                errorMsgs = errorMsgs + GeneralConstants.STRING_DELIMETER + matErrMsgs.get(i).getText();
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
                if (displayedText.contains(GeneralConstants.STRING_DELIMETER)) {
                    selectedOptions = displayedText.split(GeneralConstants.STRING_DELIMETER);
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
            new WebDriverWait(driver, 10).until(ExpectedConditions.elementToBeClickable(matMenu));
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
            String[] selectOptionsIDs = selectOptionsIDSString.split(GeneralConstants.STRING_DELIMETER);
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


    public void scrollToElement(WebElement element) {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView();", element);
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
        String filePath = System.getProperty("user.dir") + generalCofigsProps.getProperty(GeneralConstants.DEFAULT_UPLOAD_PATH) + fileName;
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
        String[] allFlags = actions.split(GeneralConstants.STRING_DELIMETER);
        action = allFlags[index].trim();
        return action;
    }

    public void clickBackBtn() {
        WebDriverWait wait = new WebDriverWait(driver, 60);
        wait.until(ExpectedConditions.elementToBeClickable(backBtn));
        jsClick(backBtn);
    }

    public void delay(Integer seconds) {
        try {
            Thread.sleep(TimeUnit.SECONDS.toMillis(seconds));
        } catch (Exception e) {
            Log.error("Error occured in " + new Object() {
            }.getClass().getName() + "." + new Object() {
            }.getClass().getEnclosingMethod().getName(), e);

        }
    }
}
