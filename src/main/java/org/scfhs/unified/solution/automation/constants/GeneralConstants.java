package org.scfhs.unified.solution.automation.constants;

public class GeneralConstants {

// *************************    General constants used allover the app   ********************************
	public static final String UNIFIED_SOLUTION = "us";

	public static final String CRM = "crm";
	public static final String TTS = "tts";
	public static final String SERVER_URL = "url";
	public static final String CRM_URL = "crmUrl";
	public static final String TTS_URL = "ttsUrl";
	public static final String API_URL = "apiUrl";
	public static final String API_BODY = "apiBody";

	public static final String SUCCESS = "Success";
	public static final String SKIPPED = "Skipped";
	public static final String CLEAN = "Clean";
	public static final String SUCCESS_AR = "نجاح";
	public static final String SUCCESS_ADD_AR = "تم الإضافة بنجاح";
	public static final String SUCCESS_UPDATE_AR = "تم التعديل بنجاح";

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
	public static final String TEST_CASE_METHOD_ONGOING = "Ongoing";
	public static final String TEST_CASE_METHOD_UPDATE = "Update";
	public static final String TEST_CASE_METHOD_RESET = "Reset";
	public static final String TEST_CASE_METHOD_Delete = "Delete";
	public static final String TEST_CASE_METHOD_Block = "Block";
	public static final String TEST_CASE_METHOD_unBlock = "UnBlock";
	public static final String TEST_CASE_FLAG_EDIT = "Edit";
	public static final String TEST_CASE_FLAG_CANCEL = "Cancel";;
	public static final String TEST_CASE_FLAG_DELETE = "Delete";;
	public static final String TEST_CASE_FLAG_REJECT = "Reject";;
	public static final String TEST_CASE_FLAG_UPDATE = "Update";;
	public static final String TEST_CASE_METHOD_DELETE = "Delete";
	public static final String TEST_CASE_METHOD_RETURN = "Return";
	public static final String TEST_CASE_METHOD_ASSIGN = "Assign";
	public static final String TEST_CASE_METHOD_REASSIGN = "ReAssign";
	public static final String TEST_CASE_METHOD_APPROVE = "approve";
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
	public static final String STRING_DELIMITER = "#";
	public static final String FILE_DELIMITER = "/";
	public static final String DELIMITER = ":";
	public static final String URL_DELIMITER = ":";
	public static final String URL_DOMAIN_DELIMITER = "@";
	public static final String RANDOM = "Random";
	public static final String MOBILE_KEY = "010";
	public static final String EMAIL_PREFIX = "Automation_Testing_";
	public static final String EMAIL_DOMAIN = "@scfhs.org.sa";
	public static final int GLOBAL_TIMEOUT = 60;
	public static final int MIN_TIMEOUT = 2;
	public static final int MED_TIMEOUT= 4;
	public static final int LOADING_TIMEOUT= 7;
	public static final String CONTENT_DESC = "";
	public static final String POM_EXCEPTION_ERR_MSG = "Test Failed due to an exception occurred in POM's method";
	public static final String UI_EXCEPTION_ERR_MSG = "Test Failed due to Actual not equal to expected with expected and actual equal to: ";
	public static final String SWIPE = "Swipe";
	public static final String SCROLL = "Scroll";
	public static final String NATIVE_APP = "NATIVE_APP";
	public static final String WEB_VIEW = "WEBVIEW";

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
    public static final String DEFAULT_DOWNLOAD_PATH = "defaultDownloadPath";
    public static final String DEFAULT_UPLOAD_PATH = "defaultUploadPath";
    public static final String DEFAULT_BATCHES_PATH = "defaultBatchesPath";

	//**********************  Unified Solutions and CRM Statuses ***************************
	public static final String USER_NOT_FOUND = "Requested User is not found";
	public static final String INVALID_LOGIN_DATA = "Invalid Login Data";
	public static final String REQUEST_SUBMITTED = "Request Submitted";
	public static final String SUBMITTED_TO_SCFHS = "Submitted to SCFHS";
	public static final String CLASSIFICATION_REQUEST_IN_REVIEW = "Classification Request in Review";
	public static final String ASSIGNED_TO_SUPERVISOR = "Assigned to Supervisor";
	public static final String ONGOING_NATIONAL_EXAM = "Ongoing National exam eligibility Present";
	public static final String ONGOING_CLASSIFICATION_REQUEST = "Ongoing Applications Found";
	public static final String ONGOING_REQUEST_EXISTS = "Ongoing Request Exists";
	public static final String IN_REVIEW = "We are reviewing your application";
	public static final String MISSING_CARD_DOCUMENT = "Missing Document";
	public static final String CLASSIFICATION_REJECTED = "Classification Rejected";
	public static final String RE_CLASSIFICATION_REJECTED = "Re-Classification Rejected";
	public static final String REQUEST_REJECTED = "Request Rejected";
	public static final String CLASSIFICATION_REQUEST_ISSUED = "Request Issued";
	public static final String VERIFIED = "Verified";
	public static final String RETURNED = "Returned";
	public static final String REASON_FOR_RETURN = "Reason";
	public static final String PRESENTED_FOR_REVISION = "Presented for revision";
	public static final String PENDING_FINAL_DECISION = "Pending Final Decision";
	public static final String PAYMENT_PENDING = "Payment Pending";
	public static final String RETURNED_TO_THE_APPLICANT = "Returned to the applicant";

	//**********************  Unified Solutions and CRM Statuses ***************************

	// Extent report configs
	public static final String SCREENSHOT_TESTS_PATH = "screenshotsOfTestsPath";
	public static final String EXTENT_REPORT_FILE_PATH = "extentReportFilepath";
	public static final String EXTENT_REPORT_TITLE = "extentReportTitle";
	public static final String EXTENT_REPORT_NAME = "extentReportName";
	public static final String ADD_STEPS_TO_EXTENT_REPORT = "addStepsToExtentReport";
	public static final String ADD_LOG_TO_EXTENT_REPORT = "addLogToExtentReport";

	//Unified Solutions login credentials
	public static final String NEW = "New";
	public static final String APPROVED = "Approved";
	public static final String SUSPENDED = "Suspended";
	public static final String ONGOING = "Ongoing";
	public static final String CREATED = "Created";
	public static final String US_NON_SAUDI_USER = "usNonSaudiUser";
	public static final String US_NON_SAUDI_USER_PASSWORD = "usNonSaudiUserPassword";
	public static final String US_SAUDI_USER = "usSaudiUser";
	public static final String US_SAUDI_USER_PASSWORD = "usSaudiUserPassword";
	public static final String US_ONGOING_USER = "usOngoingUser";
	public static final String US_ONGOING_USER_PASSWORD = "usOngoingUserPassword";
	public static final String US_SECOND_ONGOING_USER = "usSecondOngoingUser";
	public static final String US_SECOND_ONGOING_USER_PASSWORD = "usSecondOngoingUserPassword";
	public static final String US_THIRD_ONGOING_USER = "usThirdOngoingUser";
	public static final String US_THIRD_ONGOING_USER_PASSWORD = "usThirdOngoingUserPassword";
	public static final String US_SUSPENDED_USER = "usSuspendedUser";
	public static final String US_SUSPENDED_USER_PASSWORD = "usSuspendedUserPassword";
	public static final String US_SECOND_SUSPENDED_USER = "usSecondSuspendedUser";
	public static final String US_SECOND_SUSPENDED_USER_PASSWORD = "usSecondSuspendedUserPassword";
	public static final String US_APPROVED_USER = "usApprovedUser";
	public static final String US_APPROVED_USER_PASSWORD = "usApprovedUserPassword";
	public static final String CRM_ADMIN_USER = "crmAdminUser";
	public static final String CRM_ADMIN_USER_PASSWORD = "crmAdminUserPassword";
	public static final String CRM_ISA_USER = "crmIsaUser";
	public static final String CRM_ISA_USER_PASSWORD = "crmIsaUserPassword";
	public static final String CRM_FAC_USER = "crmFacUser";
	public static final String CRM_FAC_USER_PASSWORD = "crmFacUserPassword";
	public static final String ISA = "ISA";
	public static final String FAC = "FAC";
	public static final String TTS_ADMIN_USER = "ttsAdminUser";
	public static final String TTS_ADMIN_USER_PASSWORD = "ttsAdminUserPassword";
	public static final String TTS_PD_USER = "ttsPDUser";
	public static final String TTS_PD_USER_PASSWORD = "ttsPDUserPassword";
	public static final String TTS_PD_USER_CLASSIFICATION_ID = "ttsPDUserClassificationId";
	public static final String TTS_TRAINER_USER = "ttsTrainerUser";
	public static final String TTS_TRAINER_USER_PASSWORD = "ttsTrainerUserPassword";
	public static final String TTS_TRAINER_USER_CLASSIFICATION_ID = "ttsTrainerUserClassificationId";
	public static final String TTS_TRAINEE_USER = "ttsTraineeUser";
	public static final String TTS_TRAINEE_USER_PASSWORD = "ttsTraineeUserPassword";
	public static final String TTS_TRAINEE_USER_CLASSIFICATION_ID = "ttsTraineeUserClassificationId";
	public static final String CARD_NUMBER = "cardNumber";
	public static final String CARD_HOLDER_NAME = "cardHolderName";
	public static final String CARD_EXPIRY_DATE = "cardExpiryDate";
	public static final String CARD_CVV = "cardCvv";

	public static final String OTP = "otp";
	public static final String ONE_TIME_PASSWORD = "oneTimePassword";
	public static final String PASSWORD = "P@ssw0rd";
	public static final String API_USERNAME = "v3e6rAzrqfbnkBaSe9JE266fL54a";
	public static final String API_PASSWORD = "d8mIDq4D8XMLySmLNtziEnPrtuoa";

	public static final String GRANT_TYPE = "grant_type";
	public static final String CLIENT_CREDENTIALS = "client_credentials";
	public static final String TOKEN_RESOURCE = "/token";
	public static final String AUTHORIZATION_BEARER = "Authorization : Bearer ACCESS_TOKEN";
	public static final String ACTIVATE_ACCOUNT_RESOURCE = "/UserActivation/1.0.0/UserActivation";
	public static final String CONTENT_TYPE = "Content-Type";
	public static final String APPLICATION_JSON = "application/json";
	public static final String PAYMENT_SUCCESS_MESSAGE = "payment completed successfully.";
	public static final String NO_RESULTS_FOUND = "No results found";
	public static final String APPEAL_REQUEST = "You can appeal if your services are temporarily suspended by the Saudi Commission for Health Specialties.";
	public static String REPLACEABLE_STRING = "<<<>>>";

	//**********************  Training Tracking System - TTS ***************************

	public static final String NEW_PROGRAM = "New Program";
	public static final String CENTER_PROFILE_LIST = "Center Profiles List";
	public static final String SHORT_ANSWER = "Short Answer";
	public static final String MATRIX = "Question Matrix";
	public static final String MULTI_OPTIONS = "Multi Options";
	public static final String UPDATE_PD = "Update PD";
	public static final String MULTI = "Multi";
	public static final String ASSESSMENT_QUESTIONS = "Assessments Questions";

	// Deployment server's OS type to get application's log file accordingly using strategy
	public static final String LOG_SERVER_TYPE = "logServerOS";
	public static final String LOG_SERVER_TYPE_CLASS_PATH = "serverLogStrategyClassPath_";

	public static final String LOG_SERVER_IP = "logServerIp";
	public static final String LOG_SERVER_USERNAME = "logServerUserName";
	public static final String LOG_SERVER_PASSWORD = "logServerPassword";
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

	// *****************     screen URLs     **************************
	public static final String BROWSER_SETTINGS = "chrome://settings/clearBrowserData";

}
