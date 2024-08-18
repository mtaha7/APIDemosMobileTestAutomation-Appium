package org.scfhs.unified.solution.automation.tests;

import com.jayway.jsonpath.JsonPath;
import io.restassured.http.ContentType;
import org.scfhs.unified.solution.automation.constants.GeneralConstants;
import org.scfhs.unified.solution.automation.constants.excelIndices.LoginExcelIndices;
import org.scfhs.unified.solution.automation.dataModels.LoginDM;
import org.scfhs.unified.solution.automation.dataModels.MainDataModel;
import org.scfhs.unified.solution.automation.pages.us.LoginPage;
import org.scfhs.unified.solution.automation.pages.us.SignUpPage;
import org.scfhs.unified.solution.automation.utils.FilesHandler;
import org.scfhs.unified.solution.automation.utils.Log;
import org.scfhs.unified.solution.automation.utils.PropertiesFilesHandler;
import org.testng.Assert;
import org.testng.annotations.*;

import java.io.File;
import java.util.ArrayList;
import java.util.Properties;

import static io.restassured.RestAssured.baseURI;
import static io.restassured.RestAssured.given;

public class SignUpTests extends BaseTest {
    ArrayList addTestData = new ArrayList();

    @BeforeClass
    public void navigateToUsPortal() {
        driver.get(serverUrl);
    }

    @Test(description = "Sign up for New Account", dataProvider = "signUpDP")
    public void signUpForNewAccount(LoginDM loginDM) {
        //Create extent test to be logged in report using test case title
        test = extent.createTest(loginDM.getTestCaseTitle());
        Log.test = test;
        Log.startTestCase(loginDM.getTestCaseTitle());

        LoginPage loginPage = new LoginPage(driver, ngDriver);
        String actual = loginPage.navigateToSignUpPage();
        Assert.assertEquals(actual, loginDM.getExpectedMessage(), GeneralConstants.POM_EXCEPTION_ERR_MSG);

        SignUpPage signUpPage = new SignUpPage(driver, ngDriver);
        actual = signUpPage.registerNewAccount(loginDM);
        Assert.assertEquals(actual, loginDM.getExpectedMessage(), GeneralConstants.UI_EXCEPTION_ERR_MSG);

        activateCreatedAccount(loginDM);
        loginWithNewlyCreatedAccount(loginDM);
    }

    public void activateCreatedAccount(LoginDM loginDM) {

        Log.info("***** Activating Newly Created Account : " + loginDM.getUserEmail() + " *****");

        PropertiesFilesHandler propHandler = new PropertiesFilesHandler();
        Properties generalConfigsProps = propHandler.loadPropertiesFile(GeneralConstants.GENERAL_CONFIG_FILE_NAME);
        Properties testDataConfigsProps = propHandler.loadPropertiesFile(GeneralConstants.TEST_DATA_CONFIG_FILE_NAME);
        String apiBody = testDataConfigsProps.getProperty(GeneralConstants.API_BODY);

        File body = new File(apiBody);
        String jsonObject = FilesHandler.convertFileToString(body);
        jsonObject = JsonPath.parse(jsonObject).
                set("$.email", loginDM.getUserEmail()).
                jsonString();
        Log.info("API Body is : " + jsonObject);

        Log.info("***** Generating Access Token *****");

        baseURI = generalConfigsProps.getProperty(GeneralConstants.API_URL);
        String token = given().
                accept(ContentType.JSON).
                auth().basic(GeneralConstants.API_USERNAME, GeneralConstants.API_PASSWORD).
                queryParam(GeneralConstants.GRANT_TYPE, GeneralConstants.CLIENT_CREDENTIALS).
                when().
                post(GeneralConstants.TOKEN_RESOURCE).
                then().
                extract().
                path("access_token");

        Log.info("Access Token is " + token);

        Log.info("***** Activating Account *****");

        given()
                .headers(
                        GeneralConstants.AUTHORIZATION_BEARER, token,
                        GeneralConstants.CONTENT_TYPE, GeneralConstants.APPLICATION_JSON).
                body(jsonObject)
                .when()
                .post(GeneralConstants.ACTIVATE_ACCOUNT_RESOURCE)
                .then()
                .log().all();
    }

    public void loginWithNewlyCreatedAccount(LoginDM loginDM) {
        try {
            LoginPage loginPage = new LoginPage(driver, ngDriver);
            loginPage.loginSuccessfully(loginDM.getUserEmail(), loginDM.getPassword());
        } catch (Exception e) {
            Log.error("Error occurred in " + new Object() {
            }.getClass().getName() + "." + new Object() {
            }.getClass().getEnclosingMethod().getName(), e);
        }
    }

    @DataProvider(name = "signUpDP")
    public Object[][] signUpDP() {
        Object[][] DP = new Object[addTestData.size()][1];
        for (int i = 0; i < addTestData.size(); i++)
            DP[i][0] = addTestData.get(i);

        return DP;
    }

    @BeforeClass
    public void signUpTD() {

        ArrayList<ArrayList<Object>> resultArray = provideTestData("login");

        for (int i = 0; i < resultArray.size(); i++) {
            LoginDM loginDM = new LoginDM();

            // fill Login data model.
            loginDM.setTestCaseTitle(resultArray.get(i).get(LoginExcelIndices.TEST_CASE_TITLE_INDEX).toString());
            loginDM.setTestScope(resultArray.get(i).get(LoginExcelIndices.TEST_CASE_TITLE_INDEX).toString());
            loginDM.setExpectedMessage(resultArray.get(i).get(LoginExcelIndices.TEST_EXPECTED_MESSAGE).toString());
            loginDM.setTestType(resultArray.get(i).get(LoginExcelIndices.TEST_TYPE_INDEX).toString());
            loginDM.setSuccessMessage(resultArray.get(i).get(LoginExcelIndices.SUCCESS_MESSAGE_INDEX).toString());
            loginDM.setErrorMessage(resultArray.get(i).get(LoginExcelIndices.ERROR_MESSAGE_INDEX).toString());
            loginDM.setUserType(resultArray.get(i).get(LoginExcelIndices.USER_TYPE).toString());
            loginDM.setUserEmail(resultArray.get(i).get(LoginExcelIndices.USER_EMAIL).toString());
            loginDM.setPassword(resultArray.get(i).get(LoginExcelIndices.PASSWORD).toString());
            loginDM.setRequestNumber(resultArray.get(i).get(LoginExcelIndices.REQUEST_NUMBER).toString());
            loginDM.setAdminFee(resultArray.get(i).get(LoginExcelIndices.ADMIN_FEE).toString());
            loginDM.setTotalAmount(resultArray.get(i).get(LoginExcelIndices.TOTAL_AMOUNT).toString());
            loginDM.setDocumentType(resultArray.get(i).get(LoginExcelIndices.DOCUMENT_TYPE).toString());
            loginDM.setDocumentNumber(resultArray.get(i).get(LoginExcelIndices.DOCUMENT_NUMBER).toString());
            loginDM.setDateOfBirth(resultArray.get(i).get(LoginExcelIndices.DATE_OF_BIRTH).toString());
            loginDM.setFirstName(resultArray.get(i).get(LoginExcelIndices.FIRST_NAME).toString());
            loginDM.setLastName(resultArray.get(i).get(LoginExcelIndices.LAST_NAME).toString());
            loginDM.setCountry(resultArray.get(i).get(LoginExcelIndices.COUNTRY).toString());
            loginDM.setNationality(resultArray.get(i).get(LoginExcelIndices.NATIONALITY).toString());
            loginDM.setReligion(resultArray.get(i).get(LoginExcelIndices.RELIGION).toString());
            loginDM.setMaritalStatus(resultArray.get(i).get(LoginExcelIndices.MARITAL_STATUS).toString());
            loginDM.setCity(resultArray.get(i).get(LoginExcelIndices.CITY).toString());
            loginDM.setDistrict(resultArray.get(i).get(LoginExcelIndices.DISTRICT).toString());
            loginDM.setStreetName(resultArray.get(i).get(LoginExcelIndices.STREET_NAME).toString());
            loginDM.setBuildingNumber(resultArray.get(i).get(LoginExcelIndices.BUILDING_NUMBER).toString());
            loginDM.setUnitNumber(resultArray.get(i).get(LoginExcelIndices.UNIT_NUMBER).toString());
            loginDM.setZipCode(resultArray.get(i).get(LoginExcelIndices.ZIP_CODE).toString());
            loginDM.setIsdCode(resultArray.get(i).get(LoginExcelIndices.ISD_CODE).toString());
            loginDM.setMobileNumber(resultArray.get(i).get(LoginExcelIndices.MOBILE_NUMBER).toString());

            if (resultArray.get(i).get(LoginExcelIndices.TEST_TYPE_INDEX).toString()
                    .equalsIgnoreCase(GeneralConstants.TEST_CASE_METHOD_ADD))
                addTestData.add(loginDM);
        }
    }
}