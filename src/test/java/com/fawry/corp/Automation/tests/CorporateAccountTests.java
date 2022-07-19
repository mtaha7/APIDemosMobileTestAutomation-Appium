package com.fawry.corp.Automation.tests;


import com.fawry.corp.automation.constants.GeneralConstants;
import com.fawry.corp.automation.constants.excelIndices.PoolAccountIndices;
import com.fawry.corp.automation.constants.excelIndices.CorporateIndices;
import com.fawry.corp.automation.dataModels.PoolAccountDM;
import com.fawry.corp.automation.pages.LoginPage;
import com.fawry.corp.automation.pages.otherusers.OtherLoadCorporateAccountPage;
import com.fawry.corp.automation.utils.Log;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import java.util.ArrayList;


public class CorporateAccountTests extends BaseTest {

    ArrayList addTestData = new ArrayList();
    ArrayList updateTestData = new ArrayList();
    ArrayList checkTestData = new ArrayList();
    ArrayList editTestData = new ArrayList();
    ArrayList searchTestData = new ArrayList();
    ArrayList rejectTestData = new ArrayList();
    ArrayList publishTestData = new ArrayList();


    @Test(description = "Validate New Load Request Page Layout", priority = 0, dataProvider = "checkAccountDP")
    public void checkNewLoadRequestPageLayout(PoolAccountDM poolAccountDM) {
        //Create extent test to be logged in report using test case title
        test = extent.createTest(poolAccountDM.getTestCaseTitle());
        Log.test = test;
        Log.startTestCase(poolAccountDM.getTestCaseTitle());

        LoginPage loginPage = new LoginPage(driver, ngDriver);
        String actual = loginPage.logOut();
        Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);
        loginPage.loginWithCorpAdminOrMakerOrChecker(poolAccountDM);
        Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);
        actual = othersHomePage.navigateToNewLoadRequestSubMenuItem();
        Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);
        OtherLoadCorporateAccountPage otherLoadCorporateAccountPage = new OtherLoadCorporateAccountPage(driver, ngDriver);
        otherLoadCorporateAccountPage.validatePageLayout(poolAccountDM);
        Assert.assertEquals(actual, poolAccountDM.getExpectedMessage(), poolAccountDM.getTestCaseTitle() + " " + GeneralConstants.FAILED);
    }

    @Test(description = "Add New Load Request", priority = 0, dataProvider = "addAccountDP")
    public void addNewLoadRequest(PoolAccountDM poolAccountDM) {
        //Create extent test to be logged in report using test case title
        test = extent.createTest(poolAccountDM.getTestCaseTitle());
        Log.test = test;
        Log.startTestCase(poolAccountDM.getTestCaseTitle());

        LoginPage loginPage = new LoginPage(driver, ngDriver);
        String actual = loginPage.logOut();
        Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);
        loginPage.loginWithCorpAdminOrMakerOrChecker(poolAccountDM);
        Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);
        actual = othersHomePage.navigateToNewLoadRequestSubMenuItem();
        Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);
        OtherLoadCorporateAccountPage otherLoadCorporateAccountPage = new OtherLoadCorporateAccountPage(driver, ngDriver);
        otherLoadCorporateAccountPage.addNewLoadRequest(poolAccountDM);
        Assert.assertEquals(actual, poolAccountDM.getExpectedMessage(), poolAccountDM.getTestCaseTitle() + " " + GeneralConstants.FAILED);
        actual = othersHomePage.navigateToLoadRequestsSubMenuItem();
        Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);
        otherLoadCorporateAccountPage.validateAddedLoadRequest(poolAccountDM);
        Assert.assertEquals(actual, poolAccountDM.getExpectedMessage(), poolAccountDM.getTestCaseTitle() + " " + GeneralConstants.FAILED);
    }

    @Test(description = "Search Request", priority = 0, dataProvider = "searchAccountDP")
    public void searchRequest(PoolAccountDM poolAccountDM) {
        //Create extent test to be logged in report using test case title
        test = extent.createTest(poolAccountDM.getTestCaseTitle());
        Log.test = test;
        Log.startTestCase(poolAccountDM.getTestCaseTitle());

        LoginPage loginPage = new LoginPage(driver, ngDriver);
        String actual = loginPage.logOut();
        Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);
        loginPage.loginWithCorpAdminOrMakerOrChecker(poolAccountDM);
        Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);

        OtherLoadCorporateAccountPage otherLoadCorporateAccountPage = new OtherLoadCorporateAccountPage(driver, ngDriver);
        actual = othersHomePage.navigateToLoadHistorySubMenuItem();
        Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);

        actual = otherLoadCorporateAccountPage.searchRequestInSearchResults(poolAccountDM);
        Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);
        actual = otherLoadCorporateAccountPage.checkRequestInSearchResults(poolAccountDM);
        Assert.assertEquals(actual, poolAccountDM.getExpectedMessage(), poolAccountDM.getTestCaseTitle() + " " + GeneralConstants.FAILED);
    }

    @Test(description = "Accept request by Checker", priority = 0, dataProvider = "updateAccountDP")
    public void updateLoadRequest(PoolAccountDM poolAccountDM) {
        //Create extent test to be logged in report using test case title
        test = extent.createTest(poolAccountDM.getTestCaseTitle());
        Log.test = test;
        Log.startTestCase(poolAccountDM.getTestCaseTitle());

        LoginPage loginPage = new LoginPage(driver, ngDriver);
        String actual = loginPage.logOut();
        Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);
        loginPage.loginWithCorpAdminOrMakerOrChecker(poolAccountDM);
        Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);

        OtherLoadCorporateAccountPage otherLoadCorporateAccountPage = new OtherLoadCorporateAccountPage(driver, ngDriver);
        actual = othersHomePage.navigateToLoadRequestsSubMenuItem();
        Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);

        otherLoadCorporateAccountPage.selectLoadRequestInLoadRequestsScreen(poolAccountDM);
        Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);
        otherLoadCorporateAccountPage.acceptLoadRequestInRequestDetails(poolAccountDM);
        Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);

        actual = othersHomePage.navigateToLoadHistorySubMenuItem();
        Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);

        otherLoadCorporateAccountPage.selectLoadRequestInLoadHistoryScreen(poolAccountDM);
        Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);
        otherLoadCorporateAccountPage.validateLoadRequestDetailsInLoadHistory(poolAccountDM);
        Assert.assertEquals(actual, poolAccountDM.getExpectedMessage(), poolAccountDM.getTestCaseTitle() + " " + GeneralConstants.FAILED);
    }

    @Test(description = "Accept Invalid request by Checker", priority = 0, dataProvider = "editAccountDP")
    public void updateInvalidLoadRequest(PoolAccountDM poolAccountDM) {
        //Create extent test to be logged in report using test case title
        test = extent.createTest(poolAccountDM.getTestCaseTitle());
        Log.test = test;
        Log.startTestCase(poolAccountDM.getTestCaseTitle());

        LoginPage loginPage = new LoginPage(driver, ngDriver);
        String actual = loginPage.logOut();
        Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);
        loginPage.loginWithCorpAdminOrMakerOrChecker(poolAccountDM);
        Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);

        OtherLoadCorporateAccountPage otherLoadCorporateAccountPage = new OtherLoadCorporateAccountPage(driver, ngDriver);
        actual = othersHomePage.navigateToLoadRequestsSubMenuItem();
        Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);

        otherLoadCorporateAccountPage.selectLoadRequestInLoadRequestsScreen(poolAccountDM);
        Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);
        actual = otherLoadCorporateAccountPage.validateInvalidLoadRequestInRequestDetails(poolAccountDM);
        Assert.assertEquals(actual, poolAccountDM.getExpectedMessage(), poolAccountDM.getTestCaseTitle() + " " + GeneralConstants.FAILED);
    }

    @Test(description = "Reject Or Return Load request for update by Checker", priority = 0, dataProvider = "rejectAccountDP")
    public void rejectOrReturnLoadRequestForUpdate(PoolAccountDM poolAccountDM) {
        //Create extent test to be logged in report using test case title
        test = extent.createTest(poolAccountDM.getTestCaseTitle());
        Log.test = test;
        Log.startTestCase(poolAccountDM.getTestCaseTitle());

        LoginPage loginPage = new LoginPage(driver, ngDriver);
        String actual = loginPage.logOut();
        Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);
        loginPage.loginWithCorpAdminOrMakerOrChecker(poolAccountDM);
        Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);

        OtherLoadCorporateAccountPage otherLoadCorporateAccountPage = new OtherLoadCorporateAccountPage(driver, ngDriver);
        actual = othersHomePage.navigateToLoadRequestsSubMenuItem();
        Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);

        otherLoadCorporateAccountPage.selectLoadRequestInLoadRequestsScreen(poolAccountDM);
        Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);
        actual = otherLoadCorporateAccountPage.rejectOrReturnLoadRequestForUpdateInRequestDetails(poolAccountDM);
        Assert.assertEquals(actual, poolAccountDM.getExpectedMessage(), poolAccountDM.getTestCaseTitle() + " " + GeneralConstants.FAILED);
    }

    @Test(description = "ReSubmit request and send back to Checker by maker", priority = 0, dataProvider = "publishAccountDP")
    public void reSubmitLoadRequestForReview(PoolAccountDM poolAccountDM) {
        //Create extent test to be logged in report using test case title
        test = extent.createTest(poolAccountDM.getTestCaseTitle());
        Log.test = test;
        Log.startTestCase(poolAccountDM.getTestCaseTitle());

        LoginPage loginPage = new LoginPage(driver, ngDriver);
        String actual = loginPage.logOut();
        Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);
        loginPage.loginWithCorpAdminOrMakerOrChecker(poolAccountDM);
        Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);

        OtherLoadCorporateAccountPage otherLoadCorporateAccountPage = new OtherLoadCorporateAccountPage(driver, ngDriver);
        actual = othersHomePage.navigateToLoadRequestsSubMenuItem();
        Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);

        otherLoadCorporateAccountPage.selectLoadRequestInLoadRequestsScreen(poolAccountDM);
        Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);
        actual = otherLoadCorporateAccountPage.reSubmitLoadRequestForReviewInRequestDetails(poolAccountDM);
        Assert.assertEquals(actual, poolAccountDM.getExpectedMessage(), poolAccountDM.getTestCaseTitle() + " " + GeneralConstants.FAILED);
    }

    @DataProvider(name = "addAccountDP")
    public Object[][] addAccountDP() {
        Object[][] DP = new Object[addTestData.size()][1];
        for (int i = 0; i < addTestData.size(); i++)
            DP[i][0] = addTestData.get(i);

        return DP;
    }

    @DataProvider(name = "updateAccountDP")
    public Object[][] updateAccountDP() {
        Object[][] DP = new Object[updateTestData.size()][1];
        for (int i = 0; i < updateTestData.size(); i++)
            DP[i][0] = updateTestData.get(i);

        return DP;
    }

    @DataProvider(name = "checkAccountDP")
    public Object[][] checkAccountDP() {
        Object[][] DP = new Object[checkTestData.size()][1];
        for (int i = 0; i < checkTestData.size(); i++)
            DP[i][0] = checkTestData.get(i);

        return DP;
    }

    @DataProvider(name = "editAccountDP")
    public Object[][] editAccountDP() {
        Object[][] DP = new Object[editTestData.size()][1];
        for (int i = 0; i < editTestData.size(); i++)
            DP[i][0] = editTestData.get(i);

        return DP;
    }

    @DataProvider(name = "searchAccountDP")
    public Object[][] searchAccountDP() {
        Object[][] DP = new Object[searchTestData.size()][1];
        for (int i = 0; i < searchTestData.size(); i++)
            DP[i][0] = searchTestData.get(i);

        return DP;
    }

    @DataProvider(name = "rejectAccountDP")
    public Object[][] rejectAccountDP() {
        Object[][] DP = new Object[rejectTestData.size()][1];
        for (int i = 0; i < rejectTestData.size(); i++)
            DP[i][0] = rejectTestData.get(i);

        return DP;
    }

    @DataProvider(name = "publishAccountDP")
    public Object[][] publishAccountDP() {
        Object[][] DP = new Object[publishTestData.size()][1];
        for (int i = 0; i < publishTestData.size(); i++)
            DP[i][0] = publishTestData.get(i);

        return DP;
    }

    @BeforeClass
    public void addCorporateAccountTD() {

        ArrayList<ArrayList<Object>> resultArray = provideTestData("pools");

        for (int i = 0; i < resultArray.size(); i++) {
            PoolAccountDM poolAccountDM = new PoolAccountDM();

            // fill Corporate Account data model
            poolAccountDM.setTestCaseTitle(resultArray.get(i).get(PoolAccountIndices.TEST_CASE_TITLE_INDEX).toString());
            poolAccountDM.setExpectedMessage(resultArray.get(i).get(PoolAccountIndices.TEST_EXPECTED_MESSAGE).toString());
            poolAccountDM.setFlag(resultArray.get(i).get(PoolAccountIndices.FLAG_INDEX).toString());
            poolAccountDM.setUserName(resultArray.get(i).get(PoolAccountIndices.USERNAME).toString());
            poolAccountDM.setPassword(resultArray.get(i).get(PoolAccountIndices.PASSWORD).toString());
            poolAccountDM.setAccountNum(resultArray.get(i).get(PoolAccountIndices.ACCOUNT_NUM).toString());
            poolAccountDM.setCategoryCode(resultArray.get(i).get(PoolAccountIndices.CATEGORY_CODE).toString());
            poolAccountDM.setCorpCode(resultArray.get(i).get(PoolAccountIndices.CORP_CODE).toString());
            poolAccountDM.setThresholdAmount(resultArray.get(i).get(PoolAccountIndices.THRESHOLD_AMOUNT).toString());
            poolAccountDM.setCeilingAmount(resultArray.get(i).get(PoolAccountIndices.CEILING_AMOUNT).toString());
            poolAccountDM.setNotificationSMS(resultArray.get(i).get(PoolAccountIndices.NOTIFICATION_SMS).toString());
            poolAccountDM.setNotificationEmail(resultArray.get(i).get(PoolAccountIndices.NOTIFICATION_EMAIL).toString());
            poolAccountDM.setDailyCredit(resultArray.get(i).get(PoolAccountIndices.DAILY_CREDIT).toString());
            poolAccountDM.setDailyDebit(resultArray.get(i).get(PoolAccountIndices.DAILY_DEBIT).toString());
            poolAccountDM.setMonthlyCredit(resultArray.get(i).get(PoolAccountIndices.MONTHLY_CREDIT).toString());
            poolAccountDM.setMonthlyDebit(resultArray.get(i).get(PoolAccountIndices.MONTHLY_DEBIT).toString());
            poolAccountDM.setBalance(resultArray.get(i).get(PoolAccountIndices.BALANCE).toString());
            poolAccountDM.setBankAccount(resultArray.get(i).get(PoolAccountIndices.BANK_ACCOUNT).toString());
            poolAccountDM.setFromAccount(resultArray.get(i).get(PoolAccountIndices.FROM_ACCOUNT).toString());
            poolAccountDM.setToAccount(resultArray.get(i).get(PoolAccountIndices.TO_ACCOUNT).toString());
            poolAccountDM.setIntermediateAccount(resultArray.get(i).get(PoolAccountIndices.INTERMEDIATE_ACCOUNT).toString());
            poolAccountDM.setAmount(resultArray.get(i).get(PoolAccountIndices.AMOUNT).toString());
            poolAccountDM.setGeneratedCode(resultArray.get(i).get(PoolAccountIndices.GENERATED_CODE).toString());
            poolAccountDM.setRequestInitialStatus(resultArray.get(i).get(PoolAccountIndices.REQUEST_INITIAL_STATUS).toString());
            poolAccountDM.setRequestFinalStatus(resultArray.get(i).get(PoolAccountIndices.REQUEST_FINAL_STATUS).toString());


            if (resultArray.get(i).get(CorporateIndices.TEST_TYPE_INDEX).toString()
                    .equalsIgnoreCase(GeneralConstants.TEST_CASE_METHOD_ADD))
                addTestData.add(poolAccountDM);
            if (resultArray.get(i).get(CorporateIndices.TEST_TYPE_INDEX).toString()
                    .equalsIgnoreCase(GeneralConstants.TEST_CASE_METHOD_UPDATE))
                updateTestData.add(poolAccountDM);
            if (resultArray.get(i).get(CorporateIndices.TEST_TYPE_INDEX).toString()
                    .equalsIgnoreCase(GeneralConstants.TEST_CASE_METHOD_CHECK))
                checkTestData.add(poolAccountDM);
            if (resultArray.get(i).get(CorporateIndices.TEST_TYPE_INDEX).toString()
                    .equalsIgnoreCase(GeneralConstants.TEST_CASE_METHOD_EDIT))
                editTestData.add(poolAccountDM);
            if (resultArray.get(i).get(CorporateIndices.TEST_TYPE_INDEX).toString()
                    .equalsIgnoreCase(GeneralConstants.TEST_CASE_METHOD_SEARCH))
                searchTestData.add(poolAccountDM);
            if (resultArray.get(i).get(CorporateIndices.TEST_TYPE_INDEX).toString()
                    .equalsIgnoreCase(GeneralConstants.TEST_CASE_METHOD_REJECT))
                rejectTestData.add(poolAccountDM);
            if (resultArray.get(i).get(CorporateIndices.TEST_TYPE_INDEX).toString()
                    .equalsIgnoreCase(GeneralConstants.TEST_CASE_METHOD_PUBLISH))
                publishTestData.add(poolAccountDM);
        }
    }
}
