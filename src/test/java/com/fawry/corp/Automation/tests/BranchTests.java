package com.fawry.corp.Automation.tests;

import com.fawry.corp.automation.backendServices.ServicesDelegate;
import com.fawry.corp.automation.constants.GeneralConstants;
import com.fawry.corp.automation.constants.database.BranchesDBTable;
import com.fawry.corp.automation.constants.excelIndices.BranchIndices;
import com.fawry.corp.automation.constants.excelIndices.CorporateIndices;
import com.fawry.corp.automation.dataModels.BranchDM;
import com.fawry.corp.automation.pages.LoginPage;
import com.fawry.corp.automation.pages.superuser.SuperBranchesPage;
import com.fawry.corp.automation.utils.Log;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import java.util.ArrayList;


public class BranchTests extends BaseTest {

    ArrayList addTestData = new ArrayList();
    ArrayList updateTestData = new ArrayList();
    ArrayList checkTestData = new ArrayList();
    ArrayList existTestData = new ArrayList();
    ArrayList searchTestData = new ArrayList();


    @Test(description = "Validate User Privileges", priority = 0, dataProvider = "checkBranchDP")
    public void validateUsersPrivileges(BranchDM branchDM) {
        //Create extent test to be logged in report using test case title
        test = extent.createTest(branchDM.getTestCaseTitle());
        Log.test = test;
        Log.startTestCase(branchDM.getTestCaseTitle());

        String actual;
        if (!branchDM.getFlag().equalsIgnoreCase(GeneralConstants.CORP_ADMIN_USER)) {
            actual = superHomePage.selectSpecificCorporateInSearchResults(branchDM);
            Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);
        } else {
            LoginPage loginPage = new LoginPage(driver, ngDriver);
            loginPage.logOut();
            loginPage.loginWithCorpAdminOrMakerOrChecker(GeneralConstants.CORP_ADMIN_USER);
        }
        actual = superHomePage.navigateToBranchesTab();
        Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);
        SuperBranchesPage superBranchesPage = new SuperBranchesPage(driver, ngDriver);
        actual = superBranchesPage.validateBranchesCreationRole();
        Assert.assertEquals(actual, branchDM.getExpectedMessage(), GeneralConstants.POM_EXCEPTION_ERR_MSG);
    }

    @Test(description = "Validate Branch Page Layout", priority = 0, dataProvider = "existBranchDP")
    public void checkBranchPageLayout(BranchDM branchDM) {

        LoginPage loginPage = new LoginPage(driver, ngDriver);
        loginPage.logOut();
        loginPage.loginWithSuperAdmin(GeneralConstants.ORANGE_APP);

        //Create extent test to be logged in report using test case title
        test = extent.createTest(branchDM.getTestCaseTitle());
        Log.test = test;
        Log.startTestCase(branchDM.getTestCaseTitle());

        String actual = superHomePage.selectSpecificCorporateInSearchResults(branchDM);
        Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);
        actual = superHomePage.navigateToBranchesTab();
        Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);
        SuperBranchesPage superBranchesPage = new SuperBranchesPage(driver, ngDriver);
        actual = superBranchesPage.validateMandatoryFields(branchDM);
        Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);
        superBranchesPage.clickBackBtn();
        superBranchesPage.addNewBranchDetails(branchDM);
        actual = superBranchesPage.validateBranchCodeUniqueness(branchDM);
        Assert.assertEquals(actual, branchDM.getExpectedMessage(), GeneralConstants.POM_EXCEPTION_ERR_MSG);
    }

    @Test(description = "Add new Branch", priority = 0, dataProvider = "addBranchDP")
    public void addNewBranch(BranchDM branchDM) {

        LoginPage loginPage = new LoginPage(driver, ngDriver);
        loginPage.logOut();
        loginPage.loginWithSuperAdmin(GeneralConstants.ORANGE_APP);

        //Create extent test to be logged in report using test case title
        test = extent.createTest(branchDM.getTestCaseTitle());
        Log.test = test;
        Log.startTestCase(branchDM.getTestCaseTitle());

        String actual;
        if (!branchDM.getFlag().equalsIgnoreCase(GeneralConstants.CORP_ADMIN_USER)) {
            actual = superHomePage.selectSpecificCorporateInSearchResults(branchDM);
            Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);
        } else {
            loginPage.logOut();
            loginPage.loginWithCorpAdminOrMakerOrChecker(GeneralConstants.CORP_ADMIN_USER);
        }
        actual = superHomePage.navigateToBranchesTab();
        Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);
        SuperBranchesPage superBranchesPage = new SuperBranchesPage(driver, ngDriver);
        actual = superBranchesPage.addNewBranchDetails(branchDM);
        Assert.assertEquals(actual, branchDM.getExpectedMessage(), GeneralConstants.POM_EXCEPTION_ERR_MSG);
        if (actual.equalsIgnoreCase(GeneralConstants.SUCCESS))
            assertAddBranch(branchDM);
    }

    @Test(description = "Search Branch", priority = 0, dataProvider = "searchBranchDP")
    public void searchBranch(BranchDM branchDM) {

        LoginPage loginPage = new LoginPage(driver, ngDriver);
        loginPage.logOut();
        loginPage.loginWithSuperAdmin(GeneralConstants.ORANGE_APP);

        //Create extent test to be logged in report using test case title
        test = extent.createTest(branchDM.getTestCaseTitle());
        Log.test = test;
        Log.startTestCase(branchDM.getTestCaseTitle());

        String actual = superHomePage.selectSpecificCorporateInSearchResults(branchDM);
        Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);
        actual = superHomePage.navigateToBranchesTab();
        Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);
        SuperBranchesPage superBranchesPage = new SuperBranchesPage(driver, ngDriver);
        actual = superBranchesPage.searchBranchInSearchResults(branchDM);
        Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);
        actual = superBranchesPage.checkBranchInSearchResults(branchDM);
        Assert.assertEquals(actual, branchDM.getExpectedMessage(), GeneralConstants.POM_EXCEPTION_ERR_MSG);
    }

    @Test(description = "Update Branch Details", priority = 0, dataProvider = "updateBranchDP")
    public void updateBranch(BranchDM branchDM) {

        LoginPage loginPage = new LoginPage(driver, ngDriver);
        loginPage.logOut();
        loginPage.loginWithSuperAdmin(GeneralConstants.ORANGE_APP);

        //Create extent test to be logged in report using test case title
        test = extent.createTest(branchDM.getTestCaseTitle());
        Log.test = test;
        Log.startTestCase(branchDM.getTestCaseTitle());

        String actual;
        if (!branchDM.getFlag().equalsIgnoreCase(GeneralConstants.CORP_ADMIN_USER)) {
            actual = superHomePage.selectSpecificCorporateInSearchResults(branchDM);
            Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);
        } else {
            loginPage.logOut();
            loginPage.loginWithCorpAdminOrMakerOrChecker(GeneralConstants.CORP_ADMIN_USER);
        }
        actual = superHomePage.navigateToBranchesTab();
        Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);
        SuperBranchesPage superBranchesPage = new SuperBranchesPage(driver, ngDriver);
        superBranchesPage.searchBranchInSearchResults(branchDM);
        actual = superBranchesPage.selectSpecificBranchInSearchResults(branchDM);
        Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);
        actual = superBranchesPage.updateBranchDetails(branchDM);
        Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);
        actual = superBranchesPage.checkUpdatedBranchInSearchResults(branchDM);
        Assert.assertEquals(actual, branchDM.getExpectedMessage(), GeneralConstants.POM_EXCEPTION_ERR_MSG);
    }

    public void assertAddBranch(BranchDM frontEndModel) {

        Log.info(" *********  Start backend Assertion  ********");
        // Backend verification. Assert that all data inserted in screen are the same
        // inserted to corresponding DB columns
        SoftAssert softAssert = new SoftAssert();
        ServicesDelegate backendService = new ServicesDelegate();
        BranchDM branchInDBDM = backendService.getAddedBranch(frontEndModel);

        // Use soft assert to validate all data and identify all failures if exist

        softAssert.assertEquals(branchInDBDM.getBranchCode(), frontEndModel.getBranchCode(),
                BranchesDBTable.DB_TABLE_NAME + "." + BranchesDBTable.BRANCH_CODE
                        + GeneralConstants.MISMATCH_ERR_MSG);
        softAssert.assertEquals(branchInDBDM.getBranchName(), frontEndModel.getBranchName(),
                BranchesDBTable.DB_TABLE_NAME + "." + BranchesDBTable.BRANCH_NAME
                        + GeneralConstants.MISMATCH_ERR_MSG);
        softAssert.assertEquals(branchInDBDM.getBranchAddress(), frontEndModel.getBranchAddress(),
                BranchesDBTable.DB_TABLE_NAME + "." + BranchesDBTable.BRANCH_ADDRESS
                        + GeneralConstants.MISMATCH_ERR_MSG);
       
        softAssert.assertAll();
        Log.info(" *********  Backend Assertion passed successfully  ********");
    }

    @DataProvider(name = "addBranchDP")
    public Object[][] addBranchDP() {
        Object[][] DP = new Object[addTestData.size()][1];
        for (int i = 0; i < addTestData.size(); i++)
            DP[i][0] = addTestData.get(i);

        return DP;
    }

    @DataProvider(name = "updateBranchDP")
    public Object[][] updateBranchDP() {
        Object[][] DP = new Object[updateTestData.size()][1];
        for (int i = 0; i < updateTestData.size(); i++)
            DP[i][0] = updateTestData.get(i);

        return DP;
    }

    @DataProvider(name = "checkBranchDP")
    public Object[][] checkBranchDP() {
        Object[][] DP = new Object[checkTestData.size()][1];
        for (int i = 0; i < checkTestData.size(); i++)
            DP[i][0] = checkTestData.get(i);

        return DP;
    }

    @DataProvider(name = "existBranchDP")
    public Object[][] existBranchDP() {
        Object[][] DP = new Object[existTestData.size()][1];
        for (int i = 0; i < existTestData.size(); i++)
            DP[i][0] = existTestData.get(i);

        return DP;
    }

    @DataProvider(name = "searchBranchDP")
    public Object[][] searchBranchDP() {
        Object[][] DP = new Object[searchTestData.size()][1];
        for (int i = 0; i < searchTestData.size(); i++)
            DP[i][0] = searchTestData.get(i);

        return DP;
    }

    @BeforeClass
    public void addBranchTD() {

        ArrayList<ArrayList<Object>> resultArray = provideTestData("branches");

        for (int i = 0; i < resultArray.size(); i++) {
            BranchDM branchDM = new BranchDM();

            // fill Branch data model
            branchDM.setTestCaseTitle(resultArray.get(i).get(BranchIndices.TEST_CASE_TITLE_INDEX).toString());
            branchDM.setExpectedMessage(resultArray.get(i).get(BranchIndices.TEST_EXPECTED_MESSAGE).toString());
            branchDM.setFlag(resultArray.get(i).get(BranchIndices.FLAG_INDEX).toString());
            branchDM.setUserName(resultArray.get(i).get(BranchIndices.USERNAME).toString());
            branchDM.setPassword(resultArray.get(i).get(BranchIndices.PASSWORD).toString());
            branchDM.setBranchName(resultArray.get(i).get(BranchIndices.BRANCH_NAME).toString());
            branchDM.setBranchCode(resultArray.get(i).get(BranchIndices.BRANCH_CODE).toString());
            branchDM.setCorpCode(resultArray.get(i).get(BranchIndices.CORP_CODE).toString());
            branchDM.setBranchAddress(resultArray.get(i).get(BranchIndices.BRANCH_ADDRESS).toString());


            if (resultArray.get(i).get(CorporateIndices.TEST_TYPE_INDEX).toString()
                    .equalsIgnoreCase(GeneralConstants.TEST_CASE_METHOD_ADD))
                addTestData.add(branchDM);
            if (resultArray.get(i).get(CorporateIndices.TEST_TYPE_INDEX).toString()
                    .equalsIgnoreCase(GeneralConstants.TEST_CASE_METHOD_UPDATE))
                updateTestData.add(branchDM);
            if (resultArray.get(i).get(CorporateIndices.TEST_TYPE_INDEX).toString()
                    .equalsIgnoreCase(GeneralConstants.TEST_CASE_METHOD_CHECK))
                checkTestData.add(branchDM);
            if (resultArray.get(i).get(CorporateIndices.TEST_TYPE_INDEX).toString()
                    .equalsIgnoreCase(GeneralConstants.TEST_CASE_METHOD_EXIST))
                existTestData.add(branchDM);
            if (resultArray.get(i).get(CorporateIndices.TEST_TYPE_INDEX).toString()
                    .equalsIgnoreCase(GeneralConstants.TEST_CASE_METHOD_SEARCH))
                searchTestData.add(branchDM);
        }

    }
}
