package org.scfhs.unified.solution.automation.tests;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.*;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.ios.IOSDriver;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.remote.CapabilityType;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.scfhs.unified.solution.automation.dataModels.MainDataModel;
import org.scfhs.unified.solution.automation.pages.us.HomePage;
import org.scfhs.unified.solution.automation.pages.us.LoginPage;
import org.scfhs.unified.solution.automation.strategy.testData.TestDataStrategy;
import org.apache.commons.io.FileUtils;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.openqa.selenium.*;
import org.scfhs.unified.solution.automation.utils.*;
import org.testng.ITestResult;
import org.testng.annotations.*;
import org.scfhs.unified.solution.automation.constants.GeneralConstants;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentHtmlReporter;
import org.testng.annotations.Optional;


public class BaseTest {

    PropertiesFilesHandler propHandler = new PropertiesFilesHandler();
    Properties generalConfigsProps = propHandler.loadPropertiesFile(GeneralConstants.GENERAL_CONFIG_FILE_NAME);
    Properties testDataConfigsProps = propHandler.loadPropertiesFile(GeneralConstants.TEST_DATA_CONFIG_FILE_NAME);
    public AppiumDriver driver;
    // Extent report objects
    public ExtentHtmlReporter htmlReporter;
    public ExtentReports extent;
    public ExtentTest test;
    public String serverUrl = generalConfigsProps.getProperty(GeneralConstants.SERVER_URL);
    public String androidCaps = generalConfigsProps.getProperty(GeneralConstants.ANDROID_CAPS);
    public String iosCaps = generalConfigsProps.getProperty(GeneralConstants.IOS_CAPS);
    public String platform = generalConfigsProps.getProperty(GeneralConstants.CURRENT_PLATFORM);
    String date = new SimpleDateFormat("yyyyMMdd").format(new Date());

    HomePage homepage;

    private String getTimestamp(){
        return new SimpleDateFormat("yyyyMMddhhmmss").format(new Date());
    }

    @Parameters({"platformName"})
    @BeforeSuite
    public void setUpDriver(@Optional(value = "Android") String platformName) {

        try {

            if (platformName.equalsIgnoreCase(GeneralConstants.ANDROID)) {
                DesiredCapabilities caps = setCaps(androidCaps);
                driver = new AndroidDriver(new URL(serverUrl), caps);

            } else if (platformName.equalsIgnoreCase(GeneralConstants.IOS)) {

                DesiredCapabilities caps = setCaps(iosCaps);
                driver = new IOSDriver(new URL(serverUrl), caps);

            }
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(GeneralConstants.GLOBAL_TIMEOUT));

        } catch (Exception e) {
            Log.info("***** Couldn't Initialize Driver *****");
        }
    }

    @BeforeSuite(description = "Setting up extent report", alwaysRun = true)
    public void setExtent() {
        try {
            Log.info("Setting up extent report before test");
            // get report file path
            String extentReportFilePath = generalConfigsProps.getProperty(GeneralConstants.EXTENT_REPORT_FILE_PATH);
            // specify location of the report
            htmlReporter = new ExtentHtmlReporter(
                    System.getProperty("user.dir") + extentReportFilePath + getTimestamp() + ".html");
            htmlReporter.config()
                    .setDocumentTitle(generalConfigsProps.getProperty(GeneralConstants.EXTENT_REPORT_TITLE));
            htmlReporter.config().setReportName(generalConfigsProps.getProperty(GeneralConstants.EXTENT_REPORT_NAME));
            extent = new ExtentReports();
            extent.attachReporter(htmlReporter);

            // Passing General information
            extent.setSystemInfo("Environment", "QA");
        } catch (Exception e) {
            Log.error("Error occurred while setting up extent reports", e);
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

                Log.info("credentials retrieved, using: " + userMail + " And " + userPassword + " to login");
                LoginPage loginPage = new LoginPage(driver);
                String loggedInSuccessfully = loginPage.appLogin(userMail, userPassword);
                //Check if logged in to the application successfully
                if (loggedInSuccessfully.equals(GeneralConstants.SUCCESS)) {
                    HomePage homePage = new HomePage(driver);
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

    public static DesiredCapabilities setCaps(String url) throws IOException, org.json.simple.parser.ParseException {

        String filePath = System.getProperty("user.dir") + GeneralConstants.FILE_DELIMITER + url;
        File srcFile = new File(filePath);
        JSONParser parser = new JSONParser();
        JSONObject object = (JSONObject) parser.parse(new FileReader(srcFile));
        DesiredCapabilities caps = new DesiredCapabilities(object); // creating an object
        return caps;
    }

    @AfterMethod(description = "Logging test status to log file and extent report", alwaysRun = true)
    public void logTestStatusForReport(ITestResult result) {
        try {
            String screenshotPath;
            if (result.getStatus() == ITestResult.FAILURE) {
                Log.info("logging Testcase FAILED " + result.getName() + " in Extent Report");
                test.log(Status.FAIL, "Test Case Name FAILED is " + result.getName()); // to add name in extent report
                test.log(Status.FAIL, "EXCEPTION Thrown is " + result.getThrowable()); // to add error/exception in extent report
                screenshotPath = getScreenshot(driver, result.getName());
                test.addScreenCaptureFromPath(screenshotPath);

            } else if (result.getStatus() == ITestResult.SKIP) {
                Log.info("logging Testcase SKIPPED " + result.getName() + " in Extent Report");
                test.log(Status.SKIP, "Test Case SKIPPED is " + result.getName());
            } else if (result.getStatus() == ITestResult.SUCCESS) {
                Log.info("logging Testcase SUCCESS " + result.getName() + " in Extent Report");
                test.log(Status.PASS, "Test Case PASSED is " + result.getName());

                // adding screenshot.
                screenshotPath = getScreenshot(driver, result.getName());
                test.addScreenCaptureFromPath(screenshotPath);
            }
            // log that test case has ended
            Log.endTestCase(result.getName());
        } catch (Exception e) {
            Log.warn("Error occurred while logging testcase " + result.getName() + " result to extent report", e);
            e.printStackTrace();
        }
    }

    private String getScreenshot(WebDriver driver, String screenshotName) throws IOException {

        Log.info("Taking Screenshot for the Passed Testcase");

        TakesScreenshot ts = (TakesScreenshot) driver;
        File source = ts.getScreenshotAs(OutputType.FILE);

        //get the path of passed tests screenshots
        String screenShotsPath = generalConfigsProps.getProperty(GeneralConstants.SCREENSHOT_TESTS_PATH);

        // after execution, you could see a folder "PassedTestsScreenshots" under src folder
        String destination = System.getProperty("user.dir") + screenShotsPath + date + GeneralConstants.FILE_DELIMITER + screenshotName + getTimestamp() + ".png";
        File finalDestination = new File(destination);
        FileUtils.copyFile(source, finalDestination);
        return destination;

    }

    @AfterTest(description = "Closing all active drivers", alwaysRun = true)
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @AfterSuite(description = "Closing extent report after running all tests", alwaysRun = true)
    public void endReport() {
        Log.info("Closing Extent report after Suite");
        if (extent != null)
            extent.flush();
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
