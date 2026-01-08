package io.appium.android.apis.constants;

public class GeneralConstants {

	// *************************    General constants used allover the app   ********************************
	public static final String SERVER_URL = "url";
	public static final String SUCCESS = "Success";
	public static final String SKIPPED = "Skipped";

	public static final String FAILED = "Failed";
	public static final String TRUE = "true";
	public static final String FALSE = "false";
	public static final String YES = "Yes";
	public static final String NO = "No";
	public static final String TEST_SCOPE_SMOKE = "Smoke";
	public static final String TEST_SCOPE_FULL = "Full";
	public static final String TEST_CASE_METHOD_ADD = "Add";
	public static final String TEST_CASE_METHOD_EXIST = "Exist";
	public static final String TEST_CASE_METHOD_NON_EXIST = "New";
	public static final String TEST_CASE_METHOD_EDIT = "Edit";
	public static final String TEST_CASE_METHOD_CHECK = "Check";
	public static final String TEST_CASE_METHOD_SEARCH = "Search";
	public static final String STRING_DELIMITER = "#";
	public static final String FILE_DELIMITER = "/";
	public static final String DELIMITER = ":";
	public static final String URL_DELIMITER = ":";
	public static final String RANDOM = "Random";
	public static final int GLOBAL_TIMEOUT = 60;
	public static final int MIN_TIMEOUT = 2;
	public static final int MED_TIMEOUT = 4;
	public static final int LOADING_TIMEOUT = 7;
	public static final String POM_EXCEPTION_ERR_MSG = "Test Failed due to an exception occurred in POM's method";
	public static final String UI_EXCEPTION_ERR_MSG = "Test Failed due to Actual not equal to expected with expected and actual equal to: ";
	public static final String SWIPE = "Swipe";
	public static final String SCROLL = "Scroll";

// **********************************************************************************************************

//  **********************   Test Data config file and its properties key names ***************************

	//Test data configs file and its properties key names
	public static final String TEST_DATA_CONFIG_FILE_NAME = "configFiles//TestDataConfig.properties";

	// Test data strategy to get test data source type and implementing classes
	public static final String TEST_DATA_TYPE = "TestDataType";
	public static final String TEST_DATA_TYPE_CLASS_PATH = "TestDataStrategyClassPath_";
// **********************************************************************************************************

	//  **********************   General config file and its properties key names ***************************
	public static final String GENERAL_CONFIG_FILE_NAME = "configFiles//GeneralConfigs.properties";
	public static final String CURRENT_PLATFORM = "currentPlatform";
	public static final String ANDROID = "android";
	public static final String IOS = "ios";
	//Android Caps
	public static final String ANDROID_CAPS = "androidCaps";
	//IOS Caps
	public static final String IOS_CAPS = "iosCaps";
	public static final String SMOKE_TEST_FLAG = "isSmockTestScopeEnabled";

	// Extent report configs
	public static final String SCREENSHOT_TESTS_PATH = "screenshotsOfTestsPath";
	public static final String EXTENT_REPORT_FILE_PATH = "extentReportFilepath";
	public static final String EXTENT_REPORT_TITLE = "extentReportTitle";
	public static final String EXTENT_REPORT_NAME = "extentReportName";
	public static final String ADD_STEPS_TO_EXTENT_REPORT = "addStepsToExtentReport";
	public static final String ADD_LOG_TO_EXTENT_REPORT = "addLogToExtentReport";
	public static final String ONE_TIME_PASSWORD = "oneTimePassword";
	public static String REPLACEABLE_STRING = "<<<>>>";
}