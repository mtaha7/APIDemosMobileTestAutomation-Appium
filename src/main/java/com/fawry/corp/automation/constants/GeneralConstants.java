package com.fawry.corp.automation.constants;

public class GeneralConstants {

// *************************    General constants used allover the app   ********************************
	public static final String SERVER_URL = "url";
	public static final String ORANGE_APP = "orange";
	public static final String MFI_APP = "mfi";
	public static final String SUCCESS = "Success";
	public static final String CLEAN = "Clean";
	public static final String SUCCESS_AR = "نجاح";
	public static final String SUCCESS_ADD_AR = "تم الإضافة بنجاح";
	public static final String SUCCESS_UPDATE_AR = "تم التعديل بنجاح";
	public static final String FAILED = "Failed";
	public static final String TRUE = "true";
	public static final String FALSE = "false";
	public static final String TEST_SCOPE_SMOKE = "Smoke";
	public static final String TEST_SCOPE_FULL = "Full";
	public static final String TEST_CASE_METHOD_ADD = "Add";
	public static final String TEST_CASE_METHOD_EXIST = "Exist";
	public static final String TEST_CASE_METHOD_NON_EXIST = "New";
	public static final String TEST_CASE_METHOD_EDIT = "Edit";
	public static final String TEST_CASE_METHOD_CHECK = "Check";
	public static final String TEST_CASE_METHOD_SEARCH = "Search";
	public static final String TEST_CASE_METHOD_UPDATE = "Update";
	public static final String TEST_CASE_METHOD_RESETPASS = "Reset";
	public static final String TEST_CASE_METHOD_Delete = "Delete";
	public static final String TEST_CASE_METHOD_Block = "Block";
	public static final String TEST_CASE_METHOD_unBlock = "UnBlock";
	public static final String TEST_CASE_FLAG_EDIT = "Edit";
	public static final String TEST_CASE_FLAG_CANCEL = "Cancel";;
	public static final String TEST_CASE_FLAG_DELETE = "Delete";;
	public static final String TEST_CASE_FLAG_REJECT = "Reject";;
	public static final String TEST_CASE_FLAG_UPDATE = "Update";;
	public static final String TEST_CASE_METHOD_DELETE = "Delete";
	public static final String TEST_CASE_METHOD_REJECT = "Reject";
	public static final String TEST_CASE_METHOD_EXPORT = "Export";
	public static final String TEST_CASE_METHODE_ACTIVATE = "Activate";
	public static final String TEST_CASE_METHODE_BLOCK_USER = "BlockUser";
	public static final String TEST_CASE_METHODE_UN_BLOCK_USER = "UnBlockUser";
	public static final String TEST_CASE_METHODE_DUPLICATE_USER = "DuplicateAdd";
	public static final String TEST_CASE_METHODE_UN_BLOCK_TERMINAL = "UnBlockTerminal";
	public static final String TEST_CASE_METHODE_BLOCK_TERMINAL = "BlockTerminal";
	public static final String TEST_CASE_METHOD_ENABLE_LOGGING = "enableLogging";
	public static final String TEST_CASE_METHOD_PUBLISH = "Publish";
	public static final String TEST_CASE_METHOD_UN_PUBLISH = "UnPublish";
	public static final String TEST_CASE_METHOD_ADD_PUBLISH = "AddAndPublish";
	public static final String TEST_CASE_METHOD_ADD_WITHOUT_REQUIRED_DATA = "AddWithoutRequiredData";
	public static final String TEST_CASE_METHOD_DISABLE_LOGGING = "disableLogging";
	public static final String STRING_DELIMETER = "#";
	public static final String FILE_DELIMETER = "/";
	public static final String RANDOM = "Random";
	public static final String MOBILE_KEY = "010";
	public static final String LANDLINE_KEY = "050";
	public static final String EMAIL_DOMAIN = "@Demo.com";
	public static final String NAT_ID_KEY = "292";
	public static final String NEXT = "Next";
	public static final String PREVIOUS = "Previous";
	public static final String SKIP = "Skip";
	public static final String SAVE = "Save";

	public static final String POM_EXCEPTION_ERR_MSG = "Test Failed due to an exception occurred in POM's method";
	public static final String UI_EXCEPTION_ERR_MSG = "Test Failed due to Actual not equal to expected with expected and actual equal to: ";
	public static final String DB_QUERY_EXECUTION_EXCEPTION_ERR_MSG = "Test Failed due to DB query execution failed ";
	public static final String MISMATCH_ERR_MSG = " Column data is NOT equal to Expected";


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

    public static final String SMOKE_TEST_FLAG = "isSmockTestScopeEnabled";

    public static final String DEFAULT_DOWNLOAD_PATH = "defaultDownloadPath";
    public static final String DEFAULT_UPLOAD_PATH = "defaultUploadPath";
    public static final String DEFAULT_BATCHES_PATH = "defaultBatchesPath";

	public static final String PENDING_CHECKER_STATUS = "Pending Checker";
	public static final String CHECKER_ACCEPTED_STATUS = "Checker Accepted";
	public static final String CHECKER_REJECTED_STATUS = "Checker Rejected";
	public static final String RETURN_FOR_UPDATE_STATUS = "Return For Update";
	public static final String PENDING_FOR_REVIEW_UPDATES_STATUS = "Pending For Review Updates";
	public static final String DEACTIVATE_STATUS = "Deactivate";
	public static final String BLOCK_STATUS = "Block";

	// Extent report configs
	public static final String SCREENSHOT_FAILD_TESTS_PATH = "screenshotsOfFailedTestsPath";
	public static final String EXTENT_REPORT_FILE_PATH = "extentReportFilepath";
	public static final String EXTENT_REPORT_TITLE = "extentReportTitle";
	public static final String EXTENT_REPORT_NAME = "extentReportName";
	public static final String ADD_STEPS_TO_EXTENT_REPORT = "addStepsToExtentReport";
	public static final String ADD_LOG_TO_EXTENT_REPORT = "addLogToExtentReport";
	//CORP login credentials
	public static final String SUPER_ADMIN_USER = "super_admin";
	public static final String CORP_ADMIN_USER = "corp_admin";
	public static final String ORANGE_CORP_CODE = "orange_corp_code";
	public static final String MFI_CORP_CODE = "mfi_corp_code";
	public static final String MAKER_USER = "maker";
	public static final String CHECKER_USER = "checker";
	public static final String ORANGE_SUPER_ADMIN_USER_MAIL = "orange_super_admin.userMail";
	public static final String ORANGE_SUPER_ADMIN_USER_PASSWORD = "orange_super_admin.userPassword";
	public static final String ORANGE_CORP_ADMIN_USER_MAIL = "orange_corp_admin.userMail";
	public static final String ORANGE_CORP_ADMIN_USER_PASSWORD = "orange_corp_admin.userPassword";
	public static final String ORANGE_MAKER_USER_MAIL = "orange_maker.userMail";
	public static final String ORANGE_MAKER_USER_PASSWORD = "orange_maker.userPassword";
	public static final String ORANGE_CHECKER_USER_MAIL = "orange_checker.userMail";
	public static final String ORANGE_CHECKER_USER_PASSWORD = "orange_checker.userPassword";
	public static final String MFI_SUPER_ADMIN_USER_MAIL = "mfi_super_admin.userMail";
	public static final String MFI_SUPER_ADMIN_USER_PASSWORD = "mfi_super_admin.userPassword";
	public static final String MFI_CORP_ADMIN_USER_MAIL = "mfi_corp_admin.userMail";
	public static final String MFI_CORP_ADMIN_USER_PASSWORD = "mfi_corp_admin.userPassword";
	public static final String MFI_MAKER_USER_MAIL = "mfi_maker.userMail";
	public static final String MFI_MAKER_USER_PASSWORD = "mfi_maker.userPassword";
	public static final String MFI_CHECKER_USER_MAIL = "mfi_checker.userMail";
	public static final String MFI_CHECKER_USER_PASSWORD = "mfi_checker.userPassword";

	// Deployment server's OS type to get application's log file accordingly using strategy
	public static final String LOG_SERVER_TYPE = "logServerOS";
	public static final String LOG_SERVER_TYPE_CLASS_PATH = "serverLogStrategyClassPath_";

	public static final String LOG_SERVER_IP = "logServerIp";
	public static final String LOG_SERVER_USERNAME = "logServerUserName";
	public static final String LOG_SERVER_PASSWRD = "logServerPassword";
	public static final String LOG_SERVER_PORT = "logServerPort";
	public static final String LOG_SERVER_IN_CONTAINER = "isDockerContainer";
	public static final String LOG_SERVER_FILE_PATH_IN_CONTAINER = "logFilePathOnServerInContainer";
	public static final String SSH_CMD_TO_GET_CONTAINER_ID = "sshRunCmdToGetContainerID";
	public static final String LOG_SERVER_FILE_PATH = "logFilePathOnServer";
	public static final String LOG_LOCAL_FILE_PATH = "localLogFileDirectory";
	public static final String LOG_LOCAL_FILE_SIZE = "logFileSizeInBytes";
// **********************************************************************************************************


// *****************     Database config file and its properties key names     **************************
	public static final String DB_CONFIG_FILE_NAME = "configFiles//DBConfigs.properties";

	//Different DB configs
	public static final String MFC_DB_NAME = "MFC";
	public static final String GW_DB_NAME = "GW";
	public static final String SOF_DB_NAME = "SOF";
	public static final String SW_DB_NAME = "SW";
	public static final String CORP_DB_NAME = "CORP";

	public static final String MFC_DB_URL_KEY = "MFC_DB_URL";
	public static final String MFC_DB_USERNAME_KEY = "MFC_DB_Username";
	public static final String MFC_DB_PASSWORD_KEY = "MFC_DB_Password";

	public static final String GW_DB_URL_KEY = "GW_DB_URL";
	public static final String GW_DB_USERNAME_KEY = "GW_DB_Username";
	public static final String GW_DB_PASSWORD_KEY = "GW_DB_Password";

	public static final String SOF_DB_URL_KEY = "SOF_DB_URL";
	public static final String SOF_DB_USERNAME_KEY = "SOF_DB_Username";
	public static final String SOF_DB_PASSWORD_KEY = "SOF_DB_Password";

	public static final String SW_DB_URL_KEY = "SW_DB_URL";
	public static final String SW_DB_USERNAME_KEY = "SW_DB_Username";
	public static final String SW_DB_PASSWORD_KEY = "SW_DB_Password";

	public static final String CORP_DB_URL_KEY = "CORP_DB_URL";
	public static final String CORP_DB_USERNAME_KEY = "CORP_DB_Username";
	public static final String CORP_DB_PASSWORD_KEY = "CORP_DB_Password";

// **********************************************************************************************************

//  **********************   Screens URL ***************************

	public static final String MANAGE_CLIENTS_URL = "/clients";
	public static final String MANAGE_LOANS_URL = "/loans";
	public static final String SUPER_ADMIN = "/admin-login";
	public static final String CORP_ADMIN_MAKER_CHECKER = "/login";
	public static final String ORANGE_RESOURCE = "/orange";
	public static final String MFI_RESOURCE = "/mfi";
}
