package org.scfhs.unified.solution.automation.tests;

import org.scfhs.unified.solution.automation.constants.GeneralConstants;
import org.scfhs.unified.solution.automation.constants.excelIndices.LoginExcelIndices;
import org.scfhs.unified.solution.automation.dataModels.LoginDM;
import org.scfhs.unified.solution.automation.dataModels.MainDataModel;
import org.scfhs.unified.solution.automation.pages.us.LoginPage;
import org.scfhs.unified.solution.automation.utils.Log;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import org.testng.reporters.jq.Main;

import java.util.ArrayList;

public class LoginTests extends BaseTest {
    ArrayList checkTestData = new ArrayList();

    @Test(description = "Validate Different Login Scenarios", dataProvider = "checkLoginDP")
    public void validateLoginScenarios(LoginDM loginDM) {
        //Create extent test to be logged in report using test case title
        test = extent.createTest(loginDM.getTestCaseTitle());
        Log.test = test;
        Log.startTestCase(loginDM.getTestCaseTitle());

        LoginPage loginPage = new LoginPage(driver, ngDriver);
        String actual;
        if (!loginDM.getErrorMessage().isEmpty())
            actual = loginPage.validateLoginScenarios(loginDM);
        else
            actual = loginPage.loginSuccessfully(loginDM.getUserEmail(), loginDM.getPassword());
        Assert.assertEquals(actual, loginDM.getExpectedMessage(), GeneralConstants.UI_EXCEPTION_ERR_MSG);
    }

    @DataProvider(name = "checkLoginDP")
    public Object[][] checkLoginDP() {
        Object[][] DP = new Object[checkTestData.size()][1];
        for (int i = 0; i < checkTestData.size(); i++)
            DP[i][0] = checkTestData.get(i);

        return DP;
    }

    @BeforeClass
    public void loginTD() {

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

            if (resultArray.get(i).get(LoginExcelIndices.TEST_TYPE_INDEX).toString()
                    .equalsIgnoreCase(GeneralConstants.TEST_CASE_METHOD_CHECK))
                checkTestData.add(loginDM);
        }
    }

    @Override
    @Parameters({"userType", "applicationName"})
    @BeforeClass
    public void loginToApplication(String userType, String applicationName, MainDataModel mainDataModel) {
        Log.info("***** Skipping default Login in BaseTest *****");
    }
}