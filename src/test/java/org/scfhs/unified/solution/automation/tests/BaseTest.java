package org.scfhs.unified.solution.automation.tests;

import java.awt.*;
import java.awt.event.KeyEvent;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.concurrent.TimeUnit;

import org.scfhs.unified.solution.automation.dataModels.MainDataModel;
import org.scfhs.unified.solution.automation.pages.common.MainPage;
import org.scfhs.unified.solution.automation.pages.us.HomePage;
import org.scfhs.unified.solution.automation.pages.us.LoginPage;
import org.scfhs.unified.solution.automation.strategy.testData.TestDataStrategy;
import com.paulhammant.ngwebdriver.NgWebDriver;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.ie.InternetExplorerDriver;
import org.openqa.selenium.remote.CapabilityType;
import org.scfhs.unified.solution.automation.utils.*;
import org.testng.ITestResult;
import org.testng.annotations.*;
import org.scfhs.unified.solution.automation.constants.GeneralConstants;
import io.github.bonigarcia.wdm.WebDriverManager;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentHtmlReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import org.testng.annotations.Optional;


public class BaseTest {

    public static ExtentReports extent;
    //Selenium and Angular Web drivers
    public static WebDriver driver;
    public static NgWebDriver ngDriver;
    MainPage mainPage;
    //Extent report objects
    public ExtentHtmlReporter htmlReporter;
    public ExtentTest test;
    public int success_tests = 0;
    public int fail_tests = 0;
    public int skip_tests = 0;
    public static JavascriptExecutor jsDriver;
    //Initialize instances of properties files to be used in all tests
    PropertiesFilesHandler propHandler = new PropertiesFilesHandler();
    Properties generalConfigsProps = propHandler.loadPropertiesFile(GeneralConstants.GENERAL_CONFIG_FILE_NAME);
    public String serverUrl = generalConfigsProps.getProperty(GeneralConstants.SERVER_URL);
    public String crmUrl = generalConfigsProps.getProperty(GeneralConstants.CRM_URL);
    public String ttsUrl = generalConfigsProps.getProperty(GeneralConstants.TTS_URL);
    // Browser's default download path config from properties file
    Properties testDataConfigsProps = propHandler.loadPropertiesFile(GeneralConstants.TEST_DATA_CONFIG_FILE_NAME);
    String dateTime = new SimpleDateFormat("yyyyMMddhhmmss").format(new Date());
    String date = new SimpleDateFormat("yyyyMMdd").format(new Date());
    // get report file path
    String extentReportFilePath = generalConfigsProps.getProperty(GeneralConstants.EXTENT_REPORT_FILE_PATH);

    @BeforeSuite(description = "Setting up extent report", alwaysRun = true)
    @Parameters({"browserType", "buildNumber", "applicationName"})
    public void setExtent(String browserType, String buildNumber, String applicationName) {
        try {
            Log.info("Setting up extent report before test on browser: " + browserType);

            // specify location of the report
            htmlReporter = new ExtentHtmlReporter(System.getProperty("user.dir") + extentReportFilePath + applicationName + GeneralConstants.STRING_DELIMITER + GeneralConstants.STRING_DELIMITER + buildNumber + GeneralConstants.STRING_DELIMITER + GeneralConstants.STRING_DELIMITER + dateTime + ".html");


            htmlReporter.config().setDocumentTitle(generalConfigsProps.getProperty(GeneralConstants.EXTENT_REPORT_TITLE)); // Tile of report
            htmlReporter.config().setReportName(generalConfigsProps.getProperty(GeneralConstants.EXTENT_REPORT_NAME)); // Name of the report
            htmlReporter.config().setTheme(Theme.DARK);

            extent = new ExtentReports();
            extent.attachReporter(htmlReporter);

            // Passing General information
            extent.setSystemInfo("Environment", "PP");
            extent.setSystemInfo("Browser", browserType);
            extent.setSystemInfo("Url", serverUrl);
            extent.setSystemInfo("Build number ", buildNumber);
            extent.setSystemInfo("Date", date);
        } catch (Exception e) {
            Log.error("Error occurred while setting up extent reports on " + browserType, e);
        }

    }


    @Parameters({"browserType"})
    @BeforeTest(description = "Setting up selenium web driver before each Test run", alwaysRun = true)
    public void loadConfiguration(@Optional("Chrome") String browserType) {
        try {
            Log.info("Initialize Selenium web driver before each Test");

            // initialize selenium driver that is set as a config in login.xml
            switch (browserType) {
                case ("Chrome"):
                    WebDriverManager.chromedriver().clearResolutionCache();
                    WebDriverManager.chromedriver().setup();
                    driver = new ChromeDriver(setChromeOption());
                    break;
                case ("Firefox"):
                    WebDriverManager.firefoxdriver().setup();
                    driver = new FirefoxDriver(setFireFoxOption());
                    break;
                case ("IE"):
                    WebDriverManager.iedriver().setup();
                    driver = new InternetExplorerDriver();
                    break;
                case ("Edge"):
                    WebDriverManager.edgedriver().setup();
                    driver = new EdgeDriver();
                    break;
            }

            // initialize angular web driver
            jsDriver = (JavascriptExecutor) driver;
            ngDriver = new NgWebDriver(jsDriver).withRootSelector("\"app-root\"");
            ngDriver.waitForAngularRequestsToFinish();
            driver.manage().window().maximize();
            driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);

        } catch (Exception e) {
            Log.error("Error occurred while initializing selenium web driver", e);
        }
    }

    public void loginToApplication(String applicationName, String userType, MainDataModel mainDataModel) {

        try {
            String userMail = "";
            String userPassword = "";

            if (applicationName.equalsIgnoreCase(GeneralConstants.UNIFIED_SOLUTION)) {
                Log.info("Retrieving Unified Solution user type to login with it's credentials");
                switch (userType) {
                    case (GeneralConstants.US_NON_SAUDI_USER):
                        userMail = generalConfigsProps.getProperty(GeneralConstants.US_NON_SAUDI_USER);
                        userPassword = generalConfigsProps.getProperty(GeneralConstants.US_NON_SAUDI_USER_PASSWORD);
                        break;
                    case (GeneralConstants.US_SAUDI_USER):
                        userMail = generalConfigsProps.getProperty(GeneralConstants.US_SAUDI_USER);
                        userPassword = generalConfigsProps.getProperty(GeneralConstants.US_SAUDI_USER_PASSWORD);
                        break;
                    case (GeneralConstants.US_SUSPENDED_USER):
                        userMail = generalConfigsProps.getProperty(GeneralConstants.US_SUSPENDED_USER);
                        userPassword = generalConfigsProps.getProperty(GeneralConstants.US_SUSPENDED_USER_PASSWORD);
                        break;
                    case (GeneralConstants.US_ONGOING_USER):
                        userMail = generalConfigsProps.getProperty(GeneralConstants.US_ONGOING_USER);
                        userPassword = generalConfigsProps.getProperty(GeneralConstants.US_ONGOING_USER_PASSWORD);
                        break;
                    case (GeneralConstants.US_SECOND_ONGOING_USER):
                        userMail = generalConfigsProps.getProperty(GeneralConstants.US_SECOND_ONGOING_USER);
                        userPassword = generalConfigsProps.getProperty(GeneralConstants.US_SECOND_ONGOING_USER_PASSWORD);
                        break;
                    case (GeneralConstants.US_THIRD_ONGOING_USER):
                        userMail = generalConfigsProps.getProperty(GeneralConstants.US_THIRD_ONGOING_USER);
                        userPassword = generalConfigsProps.getProperty(GeneralConstants.US_THIRD_ONGOING_USER_PASSWORD);
                        break;
                    case (GeneralConstants.US_APPROVED_USER):
                        userMail = generalConfigsProps.getProperty(GeneralConstants.US_APPROVED_USER);
                        userPassword = generalConfigsProps.getProperty(GeneralConstants.US_APPROVED_USER_PASSWORD);
                        break;
                    case (GeneralConstants.US_SECOND_SUSPENDED_USER):
                        userMail = generalConfigsProps.getProperty(GeneralConstants.US_SECOND_SUSPENDED_USER);
                        userPassword = generalConfigsProps.getProperty(GeneralConstants.US_SECOND_SUSPENDED_USER_PASSWORD);
                        break;
                    case (GeneralConstants.TTS_PD_USER):
                        userMail = generalConfigsProps.getProperty(GeneralConstants.TTS_PD_USER);
                        userPassword = generalConfigsProps.getProperty(GeneralConstants.TTS_PD_USER_PASSWORD);
                        break;
                    case (GeneralConstants.NEW):
                        userMail = mainDataModel.getUserEmail();
                        userPassword = mainDataModel.getPassword();
                        break;
                }
                driver.get(serverUrl);
                Log.info("Selenium web driver was initialized successfully");
                Log.info("credentials retrieved, using: " + userMail + " And " + userPassword + " to login");
                LoginPage loginPage = new LoginPage(driver, ngDriver);
                String loggedInSuccessfully = loginPage.loginSuccessfully(userMail, userPassword);
                //Check if logged in to the application successfully
                if (loggedInSuccessfully.equals(GeneralConstants.SUCCESS)) {
                    HomePage homePage = new HomePage(driver, ngDriver);
                    if (mainDataModel.getUserType().equalsIgnoreCase(GeneralConstants.APPROVED) ||
                    mainDataModel.getUserType().equalsIgnoreCase(GeneralConstants.SUSPENDED) ||
                            mainDataModel.getUserType().equalsIgnoreCase(GeneralConstants.ONGOING))
                        homePage.clickOnCloseIcon();
                } else {
                    Log.fatal("User Couldn't Login");
                }
            } else if (applicationName.equalsIgnoreCase(GeneralConstants.CRM)) {
                Log.info("Retrieving CRM user type to login with it's credentials");
                switch (userType) {
                    case (GeneralConstants.CRM_ADMIN_USER):
                        userMail = generalConfigsProps.getProperty(GeneralConstants.CRM_ADMIN_USER);
                        userPassword = generalConfigsProps.getProperty(GeneralConstants.CRM_ADMIN_USER_PASSWORD);
                        break;
                    case (GeneralConstants.CRM_ISA_USER):
                        userMail = generalConfigsProps.getProperty(GeneralConstants.CRM_ISA_USER);
                        userPassword = generalConfigsProps.getProperty(GeneralConstants.CRM_ISA_USER_PASSWORD);
                        break;
                    case (GeneralConstants.CRM_FAC_USER):
                        userMail = generalConfigsProps.getProperty(GeneralConstants.CRM_FAC_USER);
                        userPassword = generalConfigsProps.getProperty(GeneralConstants.CRM_FAC_USER_PASSWORD);
                        break;
                }
                Log.info("credentials retrieved, using: " + userMail + " And " + userPassword + " to login");
                ((HasAuthentication) driver).register(UsernameAndPassword.of(userMail, userPassword));
                driver.get(crmUrl);
                Log.info("Selenium web driver was initialized successfully");
                mainPage = new MainPage(driver, ngDriver);
                mainPage.delay(GeneralConstants.MIN_TIMEOUT);
                driver.navigate().refresh();
            }
            else if (applicationName.equalsIgnoreCase(GeneralConstants.TTS)) {
                Log.info("Retrieving TTS user type to login with it's credentials");
                switch (userType) {
                    case (GeneralConstants.TTS_ADMIN_USER):
                        userMail = generalConfigsProps.getProperty(GeneralConstants.TTS_ADMIN_USER);
                        userPassword = generalConfigsProps.getProperty(GeneralConstants.TTS_ADMIN_USER_PASSWORD);
                        break;
                }
                Log.info("credentials retrieved, using: " + userMail + " And " + userPassword + " to login");
                ((HasAuthentication) driver).register(UsernameAndPassword.of(userMail, userPassword));
                driver.get(ttsUrl);
                Log.info("Selenium web driver was initialized successfully");
                mainPage = new MainPage(driver, ngDriver);
                mainPage.delay(GeneralConstants.MIN_TIMEOUT);
                driver.navigate().refresh();
                LoginPage loginPage = new LoginPage(driver, ngDriver);
                String loggedInSuccessfully = loginPage.loginToTrainingSystem(userMail, userPassword);
                //Check if logged in to the application successfully
                if (loggedInSuccessfully.equals(GeneralConstants.SUCCESS)) {
                    HomePage homePage = new HomePage(driver, ngDriver);
                } else {
                    Log.fatal("User Couldn't Login");
                }
            }
            //If user couldn't log in to application then it's a blocking issue. Exit
        } catch (Exception e) {
            Log.error("Error occurred in " + new Object() {
            }.getClass().getName() + "." + new Object() {
            }.getClass().getEnclosingMethod().getName(), e);
        }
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

    private FirefoxOptions setFireFoxOption() {
        FirefoxOptions option = new FirefoxOptions();
        option.addPreference("browser.download.folderlist", 2);
        option.addPreference("browser.helperApps.neverAsk.saveToDisk", "application/octet-stream");
        option.addPreference("browser.download.manager.showWhenStarting", false);
        return option;
    }


    @AfterMethod(description = "Logging test status to log file and extent report", alwaysRun = true)
    public void logTestStatusForReport(ITestResult result) {
        try {
            String screenshotPath = takeScreenshot(driver, result.getName());
            if (result.getStatus() == ITestResult.FAILURE) {
                Log.info("logging Testcase FAILED " + result.getName() + " in Extent Report");
                test.log(Status.FAIL, "Test Case Name FAILED is " + result.getName()); // to add name in extent report
                test.log(Status.FAIL, "EXCEPTION Thrown is " + result.getThrowable()); // to add error/exception in extent report
                fail_tests++;
                // adding log file
                String isAddingServerLogRequired = generalConfigsProps.getProperty(GeneralConstants.ADD_LOG_TO_EXTENT_REPORT);
                if (isAddingServerLogRequired.equalsIgnoreCase(GeneralConstants.TRUE)) {
                    ServerLog serverLog = new ServerLog();
                    String logFilePath = serverLog.getLocalLogFilePath(result.getName());
                    test.log(Status.FAIL, "Application's log file <a href='" + logFilePath + "'>log</a>");
                }
                // adding screenshot.
                test.addScreenCaptureFromPath(screenshotPath);

            } else if (result.getStatus() == ITestResult.SKIP) {
                Log.info("logging Testcase SKIPPED " + result.getName() + " in Extent Report");
                test.log(Status.SKIP, "Test Case SKIPPED is " + result.getName());
                skip_tests++;
            } else if (result.getStatus() == ITestResult.SUCCESS) {
                Log.info("logging Testcase SUCCESS " + result.getName() + " in Extent Report");
                test.log(Status.PASS, "Test Case PASSED is " + result.getName());
                success_tests++;
                // adding screenshot.
                test.addScreenCaptureFromPath(screenshotPath);
            }
            // log that test case has ended
            Log.endTestCase(result.getName());
        } catch (Exception e) {
            Log.warn("Error occurred while logging testcase " + result.getName() + " result to extent report", e);
            e.printStackTrace();
        }
    }

    private String takeScreenshot(WebDriver driver, String screenshotName) throws IOException {

        dateTime = new SimpleDateFormat("yyyyMMddhhmmss").format(new Date());
        Log.info("***** Taking Screenshot For Current Step *****");

        TakesScreenshot ts = (TakesScreenshot) driver;
        File source = ts.getScreenshotAs(OutputType.FILE);

        //get the path of tests screenshots
        String screenShotsPath = generalConfigsProps.getProperty(GeneralConstants.SCREENSHOT_TESTS_PATH);

        // after execution, you could see a folder "TestsScreenshots" under src folder
        String destination = System.getProperty("user.dir") + screenShotsPath + date + GeneralConstants.FILE_DELIMITER + screenshotName + dateTime + ".png";
        File finalDestination = new File(destination);
        FileUtils.copyFile(source, finalDestination);
        return destination;
    }

    @AfterTest(description = "Quitting selenium driver after each Test run", alwaysRun = true)
    public void closeDriver() {
        Log.info("Closing selenium Web driver after Test");
        if (driver != null) driver.quit();
    }

    @Parameters({"browserType", "buildNumber"})
    @AfterSuite(description = "Closing extent report after running Suite", alwaysRun = true)
    public void endReport(String browserType, String buildNumber) {
        Log.info("Closing Extent report after Test");
        if (extent != null) extent.flush();

        Log.info("Update Extent report name with Test Cases Status");
        File extentReportNameBeforeAddTestCaseStatus = new File(htmlReporter.getFilePath());
        File extentReportNameAfterAddTestCaseStatus = new File(System.getProperty("user.dir") + extentReportFilePath + GeneralConstants.STRING_DELIMITER + buildNumber + GeneralConstants.STRING_DELIMITER + GeneralConstants.STRING_DELIMITER + dateTime + GeneralConstants.STRING_DELIMITER + "SuccessTCs" + success_tests + GeneralConstants.STRING_DELIMITER + "FailedTCs" + fail_tests + GeneralConstants.STRING_DELIMITER + "SkippedTCs" + skip_tests + ".html");
        if (extentReportNameBeforeAddTestCaseStatus.renameTo(extentReportNameAfterAddTestCaseStatus)) {
            Log.info("File renamed");
        } else {
            Log.info("Sorry! the file can't be renamed");
        }
    }

    protected void clearBrowsingData() {
        Log.info("***** Clearing Browser Data *****");
        try {
            driver.get(GeneralConstants.BROWSER_SETTINGS);
            mainPage = new MainPage(driver, ngDriver);
            mainPage.delay(GeneralConstants.MIN_TIMEOUT);
            WebElement ele = (WebElement) jsDriver.executeScript("return document.querySelector('body > settings-ui').shadowRoot.querySelector('#main').shadowRoot.querySelector('settings-basic-page').shadowRoot.querySelector('#basicPage > settings-section  > settings-privacy-page').shadowRoot.querySelector('settings-clear-browsing-data-dialog').shadowRoot.querySelector('#clearBrowsingDataDialog').querySelector('#clearButton')");
            jsDriver.executeScript("arguments[0].click();", ele);
        } catch (Exception e) {
            Log.info("***** Couldn't Clear Browser Data *****");
            Log.error("Error occurred in " + new Object() {
            }.getClass().getName() + "." + new Object() {
            }.getClass().getEnclosingMethod().getName(), e);
        }
    }

    /// Check test data type and retrieve it from its source accordingly
    protected ArrayList<ArrayList<Object>> provideTestData(String methodName) {
        Log.info("Retrieving Test data of testcase " + methodName);

        String connectionProperties = testDataConfigsProps.getProperty(methodName);

        ArrayList<ArrayList<Object>> result = null;
        TestDataStrategy testData;
        String testDataType;
        String testDataTypeClassPath;
        try {
            //get test data type to connect to the proper test data source accordingly
            testDataType = testDataConfigsProps.getProperty(GeneralConstants.TEST_DATA_TYPE);

            //get class path of the class that implements methods of proper class path
            testDataTypeClassPath = testDataConfigsProps.getProperty(GeneralConstants.TEST_DATA_TYPE_CLASS_PATH + testDataType);
            //create instance from the proper class of specified data source
            testData = (TestDataStrategy) Class.forName(testDataTypeClassPath).newInstance();

            //load test data from the proper source
            result = testData.loadTestData(connectionProperties);


        } catch (InstantiationException | IllegalAccessException | ClassNotFoundException e) {
            Log.error("Error occurred while retrieving test data for Test: " + methodName, e);
        }

        return result;

    }
}
