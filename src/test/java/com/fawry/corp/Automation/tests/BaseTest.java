package com.fawry.corp.Automation.tests;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Properties;
import java.util.concurrent.TimeUnit;

import com.fawry.corp.automation.pages.otherusers.OthersHomePage;
import com.fawry.corp.automation.pages.superuser.SuperHomePage;
import com.fawry.corp.automation.pages.LoginPage;
import com.fawry.corp.automation.strategy.testData.TestDataStrategy;
import com.fawry.corp.automation.utils.*;
import com.paulhammant.ngwebdriver.NgWebDriver;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.ie.InternetExplorerDriver;
import org.openqa.selenium.opera.OperaDriver;
import org.openqa.selenium.remote.CapabilityType;
import org.testng.ITestResult;
import org.testng.annotations.*;

import com.fawry.corp.automation.constants.GeneralConstants;
import io.github.bonigarcia.wdm.WebDriverManager;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentHtmlReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;


public class BaseTest {

    public static ExtentReports extent;
    //Selenium and Angular webdrivers
    public WebDriver driver;
    public NgWebDriver ngDriver;
    //Extent report objects
    public ExtentHtmlReporter htmlReporter;
    public ExtentTest test;
    public FilesHandler filesHandler;
    public CsvHandler csvHandler;
    public int success_tests = 0;
    public int fail_tests = 0;
    public int skip_tests = 0;
    JavascriptExecutor jsDriver;
    //Initialize instances of properties files to be used in all tests
    PropertiesFilesHandler propHandler = new PropertiesFilesHandler();
    Properties generalCofigsProps = propHandler.loadPropertiesFile(GeneralConstants.GENERAL_CONFIG_FILE_NAME);
    public String serverUrl = generalCofigsProps.getProperty(GeneralConstants.SERVER_URL);
    // Browser's default download path config from properties file
    public String downloadPath = System.getProperty("user.dir") + generalCofigsProps.getProperty(GeneralConstants.DEFAULT_DOWNLOAD_PATH);
    public String uploadPath = System.getProperty("user.dir") + generalCofigsProps.getProperty(GeneralConstants.DEFAULT_UPLOAD_PATH);
    public String batchesPath = System.getProperty("user.dir") + generalCofigsProps.getProperty(GeneralConstants.DEFAULT_BATCHES_PATH);
    Properties testdataCofigsProps = propHandler.loadPropertiesFile(GeneralConstants.TEST_DATA_CONFIG_FILE_NAME);
    SuperHomePage superHomePage;
    OthersHomePage othersHomePage;
    String dateTime = new SimpleDateFormat("yyyyMMddhhmmss").format(new Date());
    String date = new SimpleDateFormat("yyyyMMdd").format(new Date());
    // get report file path
    String extentReportFilePath = generalCofigsProps.getProperty(GeneralConstants.EXTENT_REPORT_FILE_PATH);

    @BeforeTest(description = "Setting up extent report", alwaysRun = true)
    @Parameters({"browserType", "buildNumber", "userType", "applicationName"})
    public void setExtent(String browserType, String buildNumber, String userType, String applicationName) {
        try {
            Log.info("Setting up extent report before test on browser: " + browserType);

            // specify location of the report
            htmlReporter = new ExtentHtmlReporter(System.getProperty("user.dir") + extentReportFilePath +
                    applicationName + GeneralConstants.STRING_DELIMETER +
                    GeneralConstants.STRING_DELIMETER +
                    buildNumber + GeneralConstants.STRING_DELIMETER +
                    userType + GeneralConstants.STRING_DELIMETER +
                    dateTime + ".html");


            htmlReporter.config().setDocumentTitle(generalCofigsProps.getProperty(GeneralConstants.EXTENT_REPORT_TITLE)); // Tile of report
            htmlReporter.config().setReportName(generalCofigsProps.getProperty(GeneralConstants.EXTENT_REPORT_NAME)); // Name of the report
            htmlReporter.config().setTheme(Theme.DARK);

            extent = new ExtentReports();
            extent.attachReporter(htmlReporter);

            // Passing General information
            extent.setSystemInfo("Environment", "QA");
            extent.setSystemInfo("Browser", browserType);
            switch (applicationName) {
                case (GeneralConstants.ORANGE_APP):
                    extent.setSystemInfo("Url", serverUrl + GeneralConstants.ORANGE_RESOURCE);
                    break;
                case (GeneralConstants.MFI_APP):
                    extent.setSystemInfo("Url", serverUrl + GeneralConstants.MFI_RESOURCE);
                    break;
            }
            extent.setSystemInfo("Build number ", buildNumber);
            extent.setSystemInfo("Date", date);
        } catch (Exception e) {
            Log.error("Error occured while setting up extent reports on " + browserType, e);
        }

    }


    @Parameters({"browserType", "userType", "applicationName"})
    @BeforeClass(description = "Setting up selenium webdriver before each class run", alwaysRun = true)
    public void loadConfiguration(String browserType, String userType, String applicationName) {
        try {
            Log.info("Initialize Selenium webdriver before tests' Class");

            // initialize selenium driver that is set as a config in testng.xml
            switch (browserType) {
                case ("Chrome"):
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
                case ("Opera"):
                    WebDriverManager.operadriver().setup();
                    driver = new OperaDriver();
                    break;
            }

            // initialize angular webdriver
            jsDriver = (JavascriptExecutor) driver;
            ngDriver = new NgWebDriver(jsDriver).withRootSelector("\"app-root\"");
            //ngDriver.waitForAngularRequestsToFinish();


            driver.manage().window().maximize();
            if (applicationName.equalsIgnoreCase(GeneralConstants.ORANGE_APP)) {
                switch (userType) {
                    case (GeneralConstants.SUPER_ADMIN_USER):
                        driver.get(serverUrl + GeneralConstants.ORANGE_RESOURCE + GeneralConstants.SUPER_ADMIN);
                        break;
                    case (GeneralConstants.CORP_ADMIN_USER):
                    case (GeneralConstants.MAKER_USER):
                    case (GeneralConstants.CHECKER_USER):
                        driver.get(serverUrl + GeneralConstants.ORANGE_RESOURCE + GeneralConstants.CORP_ADMIN_MAKER_CHECKER);
                        break;
                }
            }
            else if (applicationName.equalsIgnoreCase(GeneralConstants.MFI_APP)) {
                switch (userType) {
                    case (GeneralConstants.SUPER_ADMIN_USER):
                        driver.get(serverUrl + GeneralConstants.MFI_RESOURCE + GeneralConstants.SUPER_ADMIN);
                        break;
                    case (GeneralConstants.CORP_ADMIN_USER):
                    case (GeneralConstants.MAKER_USER):
                    case (GeneralConstants.CHECKER_USER):
                        driver.get(serverUrl + GeneralConstants.MFI_RESOURCE + GeneralConstants.CORP_ADMIN_MAKER_CHECKER);
                        break;
                }
            }
            driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);


            Log.info("Selenium webdriver was initialized successfully");


        } catch (Exception e) {
            Log.error("Error occured while initializing selenium web driver", e);
        }

    }

    @Parameters({"userType", "applicationName"})
    @BeforeClass(description = "Login successfully to the application in order to proceed in business tests", alwaysRun = true)
    public void loginSuccessfully(String userType, String applicationName) {
        try {
            Log.info("Retrieving user type to login with it's credentials");
            String validUserMail = "";
            String validUserPassword = "";
            switch (applicationName) {
                case (GeneralConstants.ORANGE_APP):
                    if (userType.equalsIgnoreCase(GeneralConstants.SUPER_ADMIN_USER)) {
                        validUserMail = generalCofigsProps.getProperty(GeneralConstants.ORANGE_SUPER_ADMIN_USER_MAIL);
                        validUserPassword = generalCofigsProps.getProperty(GeneralConstants.ORANGE_SUPER_ADMIN_USER_PASSWORD);
                    } else if (userType.equalsIgnoreCase(GeneralConstants.CORP_ADMIN_USER)) {
                        validUserMail = generalCofigsProps.getProperty(GeneralConstants.ORANGE_CORP_ADMIN_USER_MAIL);
                        validUserPassword = generalCofigsProps.getProperty(GeneralConstants.ORANGE_CORP_ADMIN_USER_PASSWORD);
                    } else if (userType.equalsIgnoreCase(GeneralConstants.MAKER_USER)) {
                        validUserMail = generalCofigsProps.getProperty(GeneralConstants.ORANGE_MAKER_USER_MAIL);
                        validUserPassword = generalCofigsProps.getProperty(GeneralConstants.ORANGE_MAKER_USER_PASSWORD);
                    } else if (userType.equalsIgnoreCase(GeneralConstants.CHECKER_USER)) {
                        validUserMail = generalCofigsProps.getProperty(GeneralConstants.ORANGE_CHECKER_USER_MAIL);
                        validUserPassword = generalCofigsProps.getProperty(GeneralConstants.ORANGE_CHECKER_USER_PASSWORD);
                    }
                    break;
                case (GeneralConstants.MFI_APP):
                    if (userType.equalsIgnoreCase(GeneralConstants.SUPER_ADMIN_USER)) {
                        validUserMail = generalCofigsProps.getProperty(GeneralConstants.MFI_SUPER_ADMIN_USER_MAIL);
                        validUserPassword = generalCofigsProps.getProperty(GeneralConstants.MFI_SUPER_ADMIN_USER_PASSWORD);
                    } else if (userType.equalsIgnoreCase(GeneralConstants.CORP_ADMIN_USER)) {
                        validUserMail = generalCofigsProps.getProperty(GeneralConstants.MFI_CORP_ADMIN_USER_MAIL);
                        validUserPassword = generalCofigsProps.getProperty(GeneralConstants.MFI_CORP_ADMIN_USER_PASSWORD);
                    } else if (userType.equalsIgnoreCase(GeneralConstants.MAKER_USER)) {
                        validUserMail = generalCofigsProps.getProperty(GeneralConstants.MFI_MAKER_USER_MAIL);
                        validUserPassword = generalCofigsProps.getProperty(GeneralConstants.MFI_MAKER_USER_PASSWORD);
                    } else if (userType.equalsIgnoreCase(GeneralConstants.CHECKER_USER)) {
                        validUserMail = generalCofigsProps.getProperty(GeneralConstants.MFI_CHECKER_USER_MAIL);
                        validUserPassword = generalCofigsProps.getProperty(GeneralConstants.MFI_CHECKER_USER_PASSWORD);
                    }
                    break;
            }

            Log.info("credentials retrieved, using: " + validUserMail + " And " + validUserPassword + " to login");
            Log.info("Login with valid credentials before class tests to be able to navigate to required pages from homepage");

            LoginPage loginPage = new LoginPage(driver, ngDriver);
            String loggedInSuccessfully = loginPage.loginSuccessfully(validUserMail, validUserPassword);
            //Check if logged in to the application successfully
            if (loggedInSuccessfully.equals(GeneralConstants.SUCCESS)) {
                superHomePage = new SuperHomePage(driver, ngDriver);
                othersHomePage = new OthersHomePage(driver, ngDriver);
            } else {
                Log.fatal("User Couldn't Login");
            }
            //If user couldn't log in to application then it's a blocking issue. Exit
        } catch (Exception e) {
            Log.error("Error occured in " + new Object() {
            }.getClass().getName() + "." + new Object() {
            }.getClass().getEnclosingMethod().getName(), e);
        }
    }

    private ChromeOptions setChromeOption() {
        ChromeOptions options = new ChromeOptions();
        HashMap<String, Object> ChromePrefs = new HashMap<>();
        ChromePrefs.put("profile.default.content_settings.popups", 0);
        ChromePrefs.put("download.default_directory", downloadPath);
        options.setExperimentalOption("prefs", ChromePrefs);
        options.setCapability(CapabilityType.ACCEPT_SSL_CERTS, true);
        options.setCapability(CapabilityType.UNEXPECTED_ALERT_BEHAVIOUR, UnexpectedAlertBehaviour.IGNORE);
        options.setAcceptInsecureCerts(true);
        return options;
    }

    private FirefoxOptions setFireFoxOption() {
        FirefoxOptions option = new FirefoxOptions();
        option.addPreference("browser.download.folderlist", 2);
        option.addPreference("browser.download.dir", downloadPath);
        option.addPreference("browser.helperApps.neverAsk.saveToDisk", "application/octet-stream");
        option.addPreference("browser.download.manager.showWhenStarting", false);
        return option;
    }


    @AfterMethod(description = "Logging test status to log file and extent report", alwaysRun = true)
    public void logTestStatusForReport(ITestResult result) {
        try {
            if (result.getStatus() == ITestResult.FAILURE) {
                Log.info("logging Testcase FAILED " + result.getName() + " in Extent Report");
                test.log(Status.FAIL, "Test Case Name FAILED is " + result.getName()); // to add name in extent report
                test.log(Status.FAIL, "EXCEPTION Thrown is " + result.getThrowable()); // to add error/exception in extent report
                fail_tests++;
                // adding log file
                String isAddingServerLogRequired = generalCofigsProps.getProperty(GeneralConstants.ADD_LOG_TO_EXTENT_REPORT);
                if (isAddingServerLogRequired.equalsIgnoreCase(GeneralConstants.TRUE)) {
                    ServerLog serverLog = new ServerLog();
                    String logFilePath = serverLog.getLocalLogFilePath(result.getName());
                    test.log(Status.FAIL, "Application's log file <a href='" + logFilePath + "'>log</a>");
                }
                // adding screenshot.
                String screenshotPath = getScreenshot(driver, result.getName());
                test.addScreenCaptureFromPath(screenshotPath);

            } else if (result.getStatus() == ITestResult.SKIP) {
                Log.info("logging Testcase SKIPPED " + result.getName() + " in Extent Report");
                test.log(Status.SKIP, "Test Case SKIPPED is " + result.getName());
                skip_tests++;
            } else if (result.getStatus() == ITestResult.SUCCESS) {
                Log.info("logging Testcase SUCCESS " + result.getName() + " in Extent Report");
                test.log(Status.PASS, "Test Case PASSED is " + result.getName());
                success_tests++;
            }
            // log that test case has ended
            Log.endTestCase(result.getName());
        } catch (Exception e) {
            Log.warn("Error occured while logging testcase " + result.getName() + " result to extent report", e);
            e.printStackTrace();
        }
    }

    private String getScreenshot(WebDriver driver, String screenshotName) throws IOException {

        dateTime = new SimpleDateFormat("yyyyMMddhhmmss").format(new Date());
        Log.info("Taking Screenshot for the FAILED Testcase");

        TakesScreenshot ts = (TakesScreenshot) driver;
        File source = ts.getScreenshotAs(OutputType.FILE);

        //get the path of failed tests screenshots
        String screenShotsPath = generalCofigsProps.getProperty(GeneralConstants.SCREENSHOT_FAILD_TESTS_PATH);

        // after execution, you could see a folder "FailedTestsScreenshots" under src folder
        String destination = System.getProperty("user.dir") + screenShotsPath + date + GeneralConstants.FILE_DELIMETER + screenshotName + dateTime + ".png";
        File finalDestination = new File(destination);
        FileUtils.copyFile(source, finalDestination);
        return destination;
    }

    @AfterClass(description = "Quitting selenium driver after each class run", alwaysRun = true)
    public void closeDriver() {
        Log.info("Closing selenium Webdriver after Class");
        if (driver != null)
            driver.quit();
    }

    @Parameters({"browserType", "buildNumber", "userType"})
    @AfterTest(description = "Closing extent report after running Test", alwaysRun = true)
    public void endReport(String browserType, String buildNumber, String userType) {
        Log.info("Closing Extent report after Test");
        if (extent != null)
            extent.flush();

        Log.info("Update Extent report name with Test Cases Status");
        File extentReportNameBeforeAddTestCaseStatus = new File(htmlReporter.getFilePath());
        File extentReportNameAfterAddTestCaseStatus = new File(System.getProperty("user.dir") + extentReportFilePath +
                GeneralConstants.STRING_DELIMETER +
                buildNumber + GeneralConstants.STRING_DELIMETER +
                userType + GeneralConstants.STRING_DELIMETER +
                dateTime + GeneralConstants.STRING_DELIMETER + "SuccessTCs" + success_tests + GeneralConstants.STRING_DELIMETER + "FailedTCs" + fail_tests + GeneralConstants.STRING_DELIMETER + "SkippedTCs" + skip_tests + ".html");
        if (extentReportNameBeforeAddTestCaseStatus.renameTo(extentReportNameAfterAddTestCaseStatus)) {
            Log.info("File renamed");
        } else {
            Log.info("Sorry! the file can't be renamed");
        }
    }


    /// Check testdata type and retrieve it from its source accordingly
    protected ArrayList<ArrayList<Object>> provideTestData(String methodName) {
        Log.info("Retrieving Test data of testcase " + methodName);

        String connectionProperties = testdataCofigsProps.getProperty(methodName);

        ArrayList<ArrayList<Object>> result = null;
        TestDataStrategy testData;
        String testDataType;
        String testDataTypeClassPath;
        try {
            //get test data type to connect to the proper test data source accordingly
            testDataType = testdataCofigsProps.getProperty(GeneralConstants.TEST_DATA_TYPE);

            //get class path of the class that implements methods of proper class path
            testDataTypeClassPath = testdataCofigsProps.getProperty(GeneralConstants.TEST_DATA_TYPE_CLASS_PATH + testDataType);
            //create instance from the proper class of specified data source
            testData = (TestDataStrategy) Class.forName(testDataTypeClassPath).newInstance();

            //load test data from the proper source
            result = testData.loadTestData(connectionProperties);


        } catch (InstantiationException | IllegalAccessException | ClassNotFoundException e) {
            Log.error("Error occured while retriving test data for Test: " + methodName, e);
        }

        return result;

    }
}
