package com.fawry.corp.Automation.tests;

import com.fawry.corp.automation.backendServices.ServicesDelegate;
import com.fawry.corp.automation.constants.GeneralConstants;
import com.fawry.corp.automation.constants.database.AdminsDBTable;
import com.fawry.corp.automation.constants.excelIndices.AdminIndices;
import com.fawry.corp.automation.constants.excelIndices.CorporateIndices;
import com.fawry.corp.automation.dataModels.AdminDM;
import com.fawry.corp.automation.pages.BatchesPage;
import com.fawry.corp.automation.pages.LoginPage;
import com.fawry.corp.automation.pages.superuser.SuperAdminUsersPage;
import com.fawry.corp.automation.utils.FilesHandler;
import com.fawry.corp.automation.utils.Log;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import java.util.ArrayList;

public class AdminTests extends BaseTest {

    ArrayList addTestData = new ArrayList();
    ArrayList updateTestData = new ArrayList();
    ArrayList checkTestData = new ArrayList();
    ArrayList existTestData = new ArrayList();
    ArrayList searchTestData = new ArrayList();
    ArrayList exportTestData = new ArrayList();


    @Test(description = "Validate User Privileges", priority = 0, dataProvider = "checkAdminDP")
    public void validateUsersPrivileges(AdminDM adminDM) {
        //Create extent test to be logged in report using test case title
        test = extent.createTest(adminDM.getTestCaseTitle());
        Log.test = test;
        Log.startTestCase(adminDM.getTestCaseTitle());

        String actual;
        if (!adminDM.getFlag().equalsIgnoreCase(GeneralConstants.CORP_ADMIN_USER)) {
            actual = superHomePage.selectSpecificCorporateInSearchResults(adminDM);
            Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);
        } else {
            LoginPage loginPage = new LoginPage(driver, ngDriver);
            loginPage.logOut();
            loginPage.loginWithCorpAdminOrMakerOrChecker(GeneralConstants.CORP_ADMIN_USER);
        }
        actual = superHomePage.navigateToAdminUsersTab();
        Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);
        SuperAdminUsersPage superAdminUsersPage = new SuperAdminUsersPage(driver, ngDriver);
        actual = superAdminUsersPage.validateAdminsCreationRole();
        Assert.assertEquals(actual, adminDM.getExpectedMessage(), GeneralConstants.POM_EXCEPTION_ERR_MSG);
    }

    @Test(description = "Update Admin Details", priority = 0, dataProvider = "updateAdminDP")
    public void updateAdmin(AdminDM adminDM) {

        LoginPage loginPage = new LoginPage(driver, ngDriver);
        loginPage.logOut();
        loginPage.loginWithSuperAdmin(GeneralConstants.ORANGE_APP);

        //Create extent test to be logged in report using test case title
        test = extent.createTest(adminDM.getTestCaseTitle());
        Log.test = test;
        Log.startTestCase(adminDM.getTestCaseTitle());

        String actual;
        if (!adminDM.getFlag().equalsIgnoreCase(GeneralConstants.CORP_ADMIN_USER)) {
            actual = superHomePage.selectSpecificCorporateInSearchResults(adminDM);
            Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);
        } else {
            loginPage.logOut();
            loginPage.loginWithCorpAdminOrMakerOrChecker(GeneralConstants.CORP_ADMIN_USER);
        }
        actual = superHomePage.navigateToAdminUsersTab();
        Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);
        SuperAdminUsersPage superAdminUsersPage = new SuperAdminUsersPage(driver, ngDriver);
        superAdminUsersPage.searchAdminInSearchResults(adminDM);
        actual = superAdminUsersPage.selectSpecificAdminInSearchResults(adminDM);
        Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);
        actual = superAdminUsersPage.updateAdminDetails(adminDM);
        Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);
        actual = superAdminUsersPage.checkUpdatedAdminInSearchResults(adminDM);
        Assert.assertEquals(actual, adminDM.getExpectedMessage(), GeneralConstants.POM_EXCEPTION_ERR_MSG);
    }

    @Test(description = "Validate Admin Page Layout", priority = 0, dataProvider = "existAdminDP")
    public void checkAdminPageLayout(AdminDM adminDM) {

        LoginPage loginPage = new LoginPage(driver, ngDriver);
        loginPage.logOut();
        loginPage.loginWithSuperAdmin(GeneralConstants.ORANGE_APP);

        //Create extent test to be logged in report using test case title
        test = extent.createTest(adminDM.getTestCaseTitle());
        Log.test = test;
        Log.startTestCase(adminDM.getTestCaseTitle());

        String actual = superHomePage.selectSpecificCorporateInSearchResults(adminDM);
        Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);
        actual = superHomePage.navigateToAdminUsersTab();
        Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);
        SuperAdminUsersPage superAdminUsersPage = new SuperAdminUsersPage(driver, ngDriver);
        actual = superAdminUsersPage.validateMandatoryFields(adminDM);
        Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);
        actual = superAdminUsersPage.addNewAdminDetails(adminDM);
        Assert.assertEquals(actual, adminDM.getExpectedMessage(), GeneralConstants.POM_EXCEPTION_ERR_MSG);
        superAdminUsersPage.clickBackBtn();
        superAdminUsersPage.clickBackBtn();
    }

    @Test(description = "Search Admin", priority = 0, dataProvider = "searchAdminDP")
    public void searchAdmin(AdminDM adminDM) {

        LoginPage loginPage = new LoginPage(driver, ngDriver);
        loginPage.logOut();
        loginPage.loginWithSuperAdmin(GeneralConstants.ORANGE_APP);

        //Create extent test to be logged in report using test case title
        test = extent.createTest(adminDM.getTestCaseTitle());
        Log.test = test;
        Log.startTestCase(adminDM.getTestCaseTitle());

        String actual = superHomePage.selectSpecificCorporateInSearchResults(adminDM);
        Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);
        actual = superHomePage.navigateToAdminUsersTab();
        Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);
        SuperAdminUsersPage superAdminUsersPage = new SuperAdminUsersPage(driver, ngDriver);
        actual = superAdminUsersPage.searchAdminInSearchResults(adminDM);
        Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);
        actual = superAdminUsersPage.checkAdminInSearchResults(adminDM);
        Assert.assertEquals(actual, adminDM.getExpectedMessage(), GeneralConstants.POM_EXCEPTION_ERR_MSG);
    }

    @Test(description = "Validate Adding Invalid Admin Details By Batch", priority = 0, dataProvider = "exportAdminDP")
    public void addInvalidAdminDetailsByBatch(AdminDM adminDM) {

        LoginPage loginPage = new LoginPage(driver, ngDriver);
        loginPage.logOut();
        loginPage.loginWithSuperAdmin(GeneralConstants.ORANGE_APP);

        //Create extent test to be logged in report using test case title
        test = extent.createTest(adminDM.getTestCaseTitle());
        Log.test = test;
        Log.startTestCase(adminDM.getTestCaseTitle());

        String actual = superHomePage.selectSpecificCorporateInSearchResults(adminDM);
        Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);
        actual = superHomePage.navigateToAdminUsersTab();
        Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);
        SuperAdminUsersPage superAdminUsersPage = new SuperAdminUsersPage(driver, ngDriver);
        superAdminUsersPage.navigateToAddAdminByBatchPage();
        Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);
        BatchesPage batchesPage = new BatchesPage(driver, ngDriver);

        batchesPage.DeleteTemplateFiles(adminDM.getFileName());
        batchesPage.copyFile(adminDM.getTemplateName());
        batchesPage.enrichTemplateData(adminDM);
        String[][] arr = {{adminDM.getAdminName(), adminDM.getAdminEmail(),
                adminDM.getAdminMobileNum(), adminDM.getAdminRole(),
                adminDM.getAdminBranch()}};

        FilesHandler.updateExistingExcelFile(uploadPath, adminDM.getTemplateName(), arr);
        batchesPage.uploadBatchTemplate(adminDM.getTemplateName());

        String filename = batchesPage.downloadResultFile();
        ArrayList<String> getStatusColumnData = batchesPage.getCSVColumnData(filename, 6);
        ArrayList<String> getErrorMessageColumnData = batchesPage.getCSVColumnData(filename, 7);
        String status = getStatusColumnData.get(1);
        String message = getErrorMessageColumnData.get(1);
        String expectedMsg = adminDM.getExpectedMessage();
        String expectedFlag = adminDM.getFlag();

        Assert.assertEquals(status, expectedMsg,
                adminDM.getTestCaseTitle() + " " + GeneralConstants.FAILED);
        Assert.assertEquals(message, expectedFlag,
                adminDM.getTestCaseTitle() + " " + GeneralConstants.FAILED);
    }

    @Test(description = "Validate Adding Admin Details From Home Screen By Batch", priority = 0, dataProvider = "addAdminDP")
    public void addAdminDetailsFromHomeScreenByBatch(AdminDM adminDM) {

        LoginPage loginPage = new LoginPage(driver, ngDriver);
        loginPage.logOut();
        loginPage.loginWithSuperAdmin(GeneralConstants.ORANGE_APP);

        //Create extent test to be logged in report using test case title
        test = extent.createTest(adminDM.getTestCaseTitle());
        Log.test = test;
        Log.startTestCase(adminDM.getTestCaseTitle());

        String actual = superHomePage.navigateToAddAdminByBatchPage();
        Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);
        BatchesPage batchesPage = new BatchesPage(driver, ngDriver);

        batchesPage.DeleteTemplateFiles(adminDM.getFileName().split("\\.")[0]);
        batchesPage.copyFile(adminDM.getTemplateName());
        batchesPage.enrichTemplateData(adminDM);
        String[][] arr = {{adminDM.getAdminName(), adminDM.getAdminEmail(),
                adminDM.getAdminMobileNum(), adminDM.getAdminRole(), adminDM.getAdminBranch(), adminDM.getCorpCode(),
                adminDM.getCorpHostId()}};

        FilesHandler.updateExistingExcelFile(uploadPath, adminDM.getTemplateName(), arr);
        batchesPage.uploadBatchTemplate(adminDM.getTemplateName());

        String filename = batchesPage.downloadResultFile();
        ArrayList<String> getStatusColumnData = batchesPage.getCSVColumnData(filename, 7);
        String status = getStatusColumnData.get(1);
        if (status.equalsIgnoreCase(GeneralConstants.FAILED)) {
            ArrayList<String> getErrorMessageColumnData = batchesPage.getCSVColumnData(filename, 8);
            String message = getErrorMessageColumnData.get(1);
            String expectedFlag = adminDM.getFlag();
            Assert.assertEquals(message, expectedFlag,
                    adminDM.getTestCaseTitle() + " " + GeneralConstants.FAILED);
        }

        if (status.equalsIgnoreCase(GeneralConstants.SUCCESS)) {
            String expectedMsg = adminDM.getExpectedMessage();
            Assert.assertEquals(status, expectedMsg,
                    adminDM.getTestCaseTitle() + " " + GeneralConstants.FAILED);
            assertAddAdmin(adminDM);
        }
    }

    public void assertAddAdmin(AdminDM frontEndModel) {

        Log.info(" *********  Start backend Assertion  ********");
        // Backend verification. Assert that all data inserted in screen are the same
        // inserted to corresponding DB columns
        SoftAssert softAssert = new SoftAssert();
        ServicesDelegate backendService = new ServicesDelegate();
        AdminDM adminInDBDM = backendService.getAddedAdmin(frontEndModel);

        // Use soft assert to validate all data and identify all failures if exist

        softAssert.assertEquals(adminInDBDM.getAdminName(), frontEndModel.getAdminName(),
                AdminsDBTable.DB_TABLE_NAME + "." + AdminsDBTable.ADMIN_NAME
                        + GeneralConstants.MISMATCH_ERR_MSG);
        softAssert.assertEquals(adminInDBDM.getAdminEmail(), frontEndModel.getAdminEmail(),
                AdminsDBTable.DB_TABLE_NAME + "." + AdminsDBTable.ADMIN_EMAIL
                        + GeneralConstants.MISMATCH_ERR_MSG);
        softAssert.assertEquals(adminInDBDM.getAdminMobileNum(), frontEndModel.getAdminMobileNum(),
                AdminsDBTable.DB_TABLE_NAME + "." + AdminsDBTable.MOBILE_NUMBER
                        + GeneralConstants.MISMATCH_ERR_MSG);
        softAssert.assertEquals(adminInDBDM.getAdminRole(), frontEndModel.getAdminRole(),
                AdminsDBTable.DB_TABLE_NAME + "." + AdminsDBTable.ROLE
                        + GeneralConstants.MISMATCH_ERR_MSG);
        softAssert.assertEquals(adminInDBDM.getAdminBranch(), frontEndModel.getAdminBranch(),
                AdminsDBTable.DB_TABLE_NAME + "." + AdminsDBTable.BRANCH_CODE
                        + GeneralConstants.MISMATCH_ERR_MSG);
        softAssert.assertEquals(adminInDBDM.getCorpCode(), frontEndModel.getCorpCode(),
                AdminsDBTable.DB_TABLE_NAME + "." + AdminsDBTable.CORP_CODE
                        + GeneralConstants.MISMATCH_ERR_MSG);
        softAssert.assertEquals(adminInDBDM.getCorpHostId(), frontEndModel.getCorpHostId(),
                AdminsDBTable.DB_TABLE_NAME + "." + AdminsDBTable.HOST_ID
                        + GeneralConstants.MISMATCH_ERR_MSG);

        softAssert.assertAll();
        Log.info(" *********  Backend Assertion passed successfully  ********");
    }

    @DataProvider(name = "addAdminDP")
    public Object[][] addAdminDP() {
        Object[][] DP = new Object[addTestData.size()][1];
        for (int i = 0; i < addTestData.size(); i++)
            DP[i][0] = addTestData.get(i);

        return DP;
    }

    @DataProvider(name = "updateAdminDP")
    public Object[][] updateAdminDP() {
        Object[][] DP = new Object[updateTestData.size()][1];
        for (int i = 0; i < updateTestData.size(); i++)
            DP[i][0] = updateTestData.get(i);

        return DP;
    }

    @DataProvider(name = "checkAdminDP")
    public Object[][] checkAdminDP() {
        Object[][] DP = new Object[checkTestData.size()][1];
        for (int i = 0; i < checkTestData.size(); i++)
            DP[i][0] = checkTestData.get(i);

        return DP;
    }

    @DataProvider(name = "existAdminDP")
    public Object[][] existAdminDP() {
        Object[][] DP = new Object[existTestData.size()][1];
        for (int i = 0; i < existTestData.size(); i++)
            DP[i][0] = existTestData.get(i);

        return DP;
    }

    @DataProvider(name = "searchAdminDP")
    public Object[][] searchAdminDP() {
        Object[][] DP = new Object[searchTestData.size()][1];
        for (int i = 0; i < searchTestData.size(); i++)
            DP[i][0] = searchTestData.get(i);

        return DP;
    }

    @DataProvider(name = "exportAdminDP")
    public Object[][] exportAdminDP() {
        Object[][] DP = new Object[exportTestData.size()][1];
        for (int i = 0; i < exportTestData.size(); i++)
            DP[i][0] = exportTestData.get(i);

        return DP;
    }

    @BeforeClass
    public void addAdminTD() {

        ArrayList<ArrayList<Object>> resultArray = provideTestData("admins");

        for (int i = 0; i < resultArray.size(); i++) {
            AdminDM adminDM = new AdminDM();

            // fill Admin data model
            adminDM.setTestCaseTitle(resultArray.get(i).get(AdminIndices.TEST_CASE_TITLE_INDEX).toString());
            adminDM.setExpectedMessage(resultArray.get(i).get(AdminIndices.TEST_EXPECTED_MESSAGE).toString());
            adminDM.setFlag(resultArray.get(i).get(AdminIndices.FLAG_INDEX).toString());
            adminDM.setUserName(resultArray.get(i).get(AdminIndices.USERNAME).toString());
            adminDM.setPassword(resultArray.get(i).get(AdminIndices.PASSWORD).toString());
            adminDM.setAdminName(resultArray.get(i).get(AdminIndices.ADMIN_NAME).toString());
            adminDM.setAdminEmail(resultArray.get(i).get(AdminIndices.ADMIN_EMAIL).toString());
            adminDM.setCorpCode(resultArray.get(i).get(AdminIndices.CORP_CODE).toString());
            adminDM.setCorpHostId(resultArray.get(i).get(AdminIndices.CORP_HOST_ID).toString());
            adminDM.setAdminMobileNum(resultArray.get(i).get(AdminIndices.ADMIN_MOBILE_NUMBER).toString());
            adminDM.setAdminRole(resultArray.get(i).get(AdminIndices.ADMIN_ROLE).toString());
            adminDM.setAdminBranch(resultArray.get(i).get(AdminIndices.ADMIN_BRANCH).toString());
            adminDM.setTemplateName(resultArray.get(i).get(AdminIndices.TEMPLATE_NAME).toString());
            adminDM.setFileName(resultArray.get(i).get(AdminIndices.FILENAME).toString());


            if (resultArray.get(i).get(CorporateIndices.TEST_TYPE_INDEX).toString()
                    .equalsIgnoreCase(GeneralConstants.TEST_CASE_METHOD_ADD))
                addTestData.add(adminDM);
            if (resultArray.get(i).get(CorporateIndices.TEST_TYPE_INDEX).toString()
                    .equalsIgnoreCase(GeneralConstants.TEST_CASE_METHOD_UPDATE))
                updateTestData.add(adminDM);
            if (resultArray.get(i).get(CorporateIndices.TEST_TYPE_INDEX).toString()
                    .equalsIgnoreCase(GeneralConstants.TEST_CASE_METHOD_CHECK))
                checkTestData.add(adminDM);
            if (resultArray.get(i).get(CorporateIndices.TEST_TYPE_INDEX).toString()
                    .equalsIgnoreCase(GeneralConstants.TEST_CASE_METHOD_EXIST))
                existTestData.add(adminDM);
            if (resultArray.get(i).get(CorporateIndices.TEST_TYPE_INDEX).toString()
                    .equalsIgnoreCase(GeneralConstants.TEST_CASE_METHOD_SEARCH))
                searchTestData.add(adminDM);
            if (resultArray.get(i).get(CorporateIndices.TEST_TYPE_INDEX).toString()
                    .equalsIgnoreCase(GeneralConstants.TEST_CASE_METHOD_EXPORT))
                exportTestData.add(adminDM);
        }

    }
}
