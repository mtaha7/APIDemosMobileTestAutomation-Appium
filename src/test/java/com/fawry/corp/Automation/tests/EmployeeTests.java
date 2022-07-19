package com.fawry.corp.Automation.tests;

import com.fawry.corp.automation.constants.GeneralConstants;
import com.fawry.corp.automation.constants.excelIndices.CorporateIndices;
import com.fawry.corp.automation.constants.excelIndices.EmployeeIndices;
import com.fawry.corp.automation.dataModels.EmployeeDM;
import com.fawry.corp.automation.pages.BatchesPage;
import com.fawry.corp.automation.pages.LoginPage;
import com.fawry.corp.automation.pages.otherusers.OtherAuditingPage;
import com.fawry.corp.automation.pages.otherusers.OtherCorporateAccountsPage;
import com.fawry.corp.automation.utils.FilesHandler;
import com.fawry.corp.automation.utils.Log;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.util.ArrayList;


public class EmployeeTests extends BaseTest {

    ArrayList addTestData = new ArrayList();
    ArrayList exportTestData = new ArrayList();
    ArrayList searchTestData = new ArrayList();

    @Test(description = "Add New Employee from UI", priority = 0, dataProvider = "addEmployeeDP")
    public void addEmployee(EmployeeDM employeeDM) {
        //Create extent test to be logged in report using test case title
        test = extent.createTest(employeeDM.getTestCaseTitle());
        Log.test = test;
        Log.startTestCase(employeeDM.getTestCaseTitle());

        String actual;
        LoginPage loginPage = new LoginPage(driver, ngDriver);
        loginPage.logOut();
        loginPage.loginWithCorpAdminOrMakerOrChecker(GeneralConstants.MAKER_USER);

        actual = othersHomePage.navigateToAccountsRequestsSubMenuItem();
        Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);

        OtherCorporateAccountsPage otherCorporateAccountsPage = new OtherCorporateAccountsPage(driver, ngDriver);

        actual = otherCorporateAccountsPage.addNewEmployeeDetails(employeeDM);
        Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);
        if (actual.equalsIgnoreCase(GeneralConstants.SUCCESS)) {
            loginPage.logOut();
            loginPage.loginWithCorpAdminOrMakerOrChecker(GeneralConstants.CHECKER_USER);

            actual = othersHomePage.navigateToAccountsRequestsSubMenuItem();
            Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);
            actual = otherCorporateAccountsPage.searchRequestWithNationalIdInSearchResults(employeeDM);
            Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);
            actual = otherCorporateAccountsPage.selectEmployeeByNationalIdInRequestsScreen(employeeDM);
            Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);

            switch (employeeDM.getRequestFinalStatus()) {
                case (GeneralConstants.CHECKER_ACCEPTED_STATUS):
                    actual = otherCorporateAccountsPage.acceptRequest(employeeDM);
                    Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);
                    actual = othersHomePage.navigateToAccountsSubMenuItem();
                    Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);
                    actual = otherCorporateAccountsPage.searchRequestWithFirstNameInSearchResults(employeeDM);
                    Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);
                    actual = otherCorporateAccountsPage.selectEmployeeByFirstNameInAccountsScreen(employeeDM);
                    Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);
                    actual = otherCorporateAccountsPage.validateSubAccountsCreation(employeeDM);
                    Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);

                    loginPage.logOut();
                    loginPage.loginWithCorpAdminOrMakerOrChecker(GeneralConstants.CORP_ADMIN_USER);

                    actual = superHomePage.navigateToCustomerAccountsRequestsTab();
                    Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);
                    actual = otherCorporateAccountsPage.searchRequestWithNationalIdInSearchResults(employeeDM);
                    Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);
                    actual = otherCorporateAccountsPage.selectEmployeeByNationalIdInRequestsScreen(employeeDM);
                    Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);

                    superHomePage.clickBackBtn();

                    actual = superHomePage.navigateToCustomerAccountsTab();
                    Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);
                    actual = otherCorporateAccountsPage.searchRequestWithFirstNameInSearchResults(employeeDM);
                    Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);
                    actual = otherCorporateAccountsPage.selectEmployeeByFirstNameInAccountsScreen(employeeDM);

                    Assert.assertEquals(actual, employeeDM.getExpectedMessage(),
                            employeeDM.getTestCaseTitle() + " " + GeneralConstants.FAILED);
                    break;
                case (GeneralConstants.CHECKER_REJECTED_STATUS):
                    actual = otherCorporateAccountsPage.rejectOrReturnRequestForUpdateOrDeactivateOrBlock(employeeDM);
                    Assert.assertEquals(actual, employeeDM.getExpectedMessage(),
                            employeeDM.getTestCaseTitle() + " " + GeneralConstants.FAILED);
                    break;
                case (GeneralConstants.RETURN_FOR_UPDATE_STATUS):
                    actual = otherCorporateAccountsPage.rejectOrReturnRequestForUpdateOrDeactivateOrBlock(employeeDM);
                    Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);

                    loginPage.logOut();
                    loginPage.loginWithCorpAdminOrMakerOrChecker(GeneralConstants.MAKER_USER);

                    othersHomePage.navigateToAccountsRequestsSubMenuItem();
                    otherCorporateAccountsPage.searchRequestWithNationalIdInSearchResults(employeeDM);
                    otherCorporateAccountsPage.selectEmployeeByNationalIdInRequestsScreen(employeeDM);
                    actual = otherCorporateAccountsPage.checkReturnForUpdateReason(employeeDM);
                    Assert.assertEquals(actual, employeeDM.getExpectedMessage(),
                            employeeDM.getTestCaseTitle() + " " + GeneralConstants.FAILED);
                    break;
                case (GeneralConstants.DEACTIVATE_STATUS):
                case (GeneralConstants.BLOCK_STATUS):
                    otherCorporateAccountsPage.acceptRequest(employeeDM);

                    loginPage.logOut();
                    loginPage.loginWithCorpAdminOrMakerOrChecker(GeneralConstants.MAKER_USER);

                    othersHomePage.navigateToAccountsSubMenuItem();
                    othersHomePage.delay(15);
                    otherCorporateAccountsPage.searchRequestWithFirstNameInSearchResults(employeeDM);
                    otherCorporateAccountsPage.selectEmployeeByFirstNameInAccountsScreen(employeeDM);
                    actual = otherCorporateAccountsPage.rejectOrReturnRequestForUpdateOrDeactivateOrBlock(employeeDM);
                    Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);

                    loginPage.logOut();
                    loginPage.loginWithCorpAdminOrMakerOrChecker(GeneralConstants.CHECKER_USER);

                    othersHomePage.navigateToAccountsRequestsSubMenuItem();
                    otherCorporateAccountsPage.searchRequestWithNationalIdInSearchResults(employeeDM);
                    otherCorporateAccountsPage.selectEmployeeByNationalIdInRequestsScreen(employeeDM);
                    actual = otherCorporateAccountsPage.acceptRequest(employeeDM);
                    Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);

                    othersHomePage.navigateToAccountsSubMenuItem();
                    otherCorporateAccountsPage.searchRequestWithFirstNameInSearchResults(employeeDM);
                    actual = otherCorporateAccountsPage.validateDeactivateOrBlockStatus(employeeDM);
                    Assert.assertEquals(actual, employeeDM.getExpectedMessage(),
                            employeeDM.getTestCaseTitle() + " " + GeneralConstants.FAILED);
            }
        }
    }

    @Test(description = "Validate Creating Employee Request By Batch", priority = 0, dataProvider = "exportEmployeeDP")
    public void createEmployeeRequestByBatch(EmployeeDM employeeDM) throws InterruptedException {
        //Create extent test to be logged in report using test case title
        test = extent.createTest(employeeDM.getTestCaseTitle());
        Log.test = test;
        Log.startTestCase(employeeDM.getTestCaseTitle());

        String actual;
        LoginPage loginPage = new LoginPage(driver, ngDriver);
        loginPage.logOut();
        loginPage.loginWithCorpAdminOrMakerOrChecker(GeneralConstants.MAKER_USER);

        actual = othersHomePage.navigateToUploadAccountsRequestsSubMenuItem();
        Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);

        BatchesPage batchesPage = new BatchesPage(driver, ngDriver);

        batchesPage.DeleteTemplateFiles(employeeDM.getBatchName());
        batchesPage.copyFile(employeeDM.getTemplateName());
        batchesPage.enrichTemplateData(employeeDM);

        String[][] arr = {{employeeDM.getFirstName(), employeeDM.getLastName(),
                employeeDM.getEmail(), employeeDM.getMobileNum(), employeeDM.getNationalId()
                , employeeDM.getOfficialIdExpiryDate(), employeeDM.getNationality()
                , employeeDM.getBirthDate(), employeeDM.getSalary()
                , employeeDM.getJobTitle(), employeeDM.getDepartment()
                , employeeDM.getGender(), employeeDM.getBuildingNum()
                , employeeDM.getStreetName(), employeeDM.getCity()
                , employeeDM.getRegion(), employeeDM.getCountry()
                , employeeDM.getBirthPlaceCity(), employeeDM.getBirthPlaceCountry()
                , employeeDM.getMemo()}};

        FilesHandler.updateExistingExcelFile(uploadPath, employeeDM.getTemplateName(), arr);
        batchesPage.uploadBatchTemplate(employeeDM.getTemplateName());

        String filename = batchesPage.downloadResultFile();
        ArrayList<String> getStatusColumnData = batchesPage.getCSVColumnData(filename, 23);
        String status = getStatusColumnData.get(1);
        if (status.equalsIgnoreCase(GeneralConstants.FAILED)) {
            ArrayList<String> getErrorMessageColumnData = batchesPage.getCSVColumnData(filename, 24);
            String message = getErrorMessageColumnData.get(1);
            String expectedFlag = employeeDM.getFlag();
            Assert.assertEquals(message, employeeDM.getExpectedMessage(),
                    employeeDM.getTestCaseTitle() + " " + GeneralConstants.FAILED + " " + expectedFlag);
        }
        else if (status.equalsIgnoreCase(GeneralConstants.SUCCESS)) {
            actual = othersHomePage.navigateToAccountsRequestsSubMenuItem();
            OtherCorporateAccountsPage otherCorporateAccountsPage = new OtherCorporateAccountsPage(driver,ngDriver);
            Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);
            actual = otherCorporateAccountsPage.searchRequestWithNationalIdInSearchResults(employeeDM);
            Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);
            actual = otherCorporateAccountsPage.selectEmployeeByNationalIdInRequestsScreen(employeeDM);
            Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);
            ArrayList<String> getBatchNameColumnData = batchesPage.getCSVColumnData(filename, 22);
            employeeDM.setBatchName(getBatchNameColumnData.get(1));

            loginPage.logOut();
            loginPage.loginWithCorpAdminOrMakerOrChecker(GeneralConstants.CORP_ADMIN_USER);

            actual = superHomePage.navigateToAuditingTab();
            Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);

            OtherAuditingPage otherAuditingPage = new OtherAuditingPage(driver,ngDriver);

            actual = otherAuditingPage.searchByBatchNameInSearchResults(employeeDM);
            Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);
            actual = otherAuditingPage.checkSearchResults(employeeDM);
            Assert.assertEquals(actual, employeeDM.getExpectedMessage(),
                    employeeDM.getTestCaseTitle() + " " + GeneralConstants.FAILED);
        }
    }

    @DataProvider(name = "addEmployeeDP")
    public Object[][] addEmployeeDP() {
        Object[][] DP = new Object[addTestData.size()][1];
        for (int i = 0; i < addTestData.size(); i++)
            DP[i][0] = addTestData.get(i);

        return DP;
    }

    @DataProvider(name = "exportEmployeeDP")
    public Object[][] exportEmployeeDP() {
        Object[][] DP = new Object[exportTestData.size()][1];
        for (int i = 0; i < exportTestData.size(); i++)
            DP[i][0] = exportTestData.get(i);

        return DP;
    }

    @BeforeClass
    public void addEmployeeTD() {

        ArrayList<ArrayList<Object>> resultArray = provideTestData("employees");

        for (int i = 0; i < resultArray.size(); i++) {
            EmployeeDM employeeDM = new EmployeeDM();

            // fill Employee data model

            employeeDM.setTestCaseTitle(resultArray.get(i).get(EmployeeIndices.TEST_CASE_TITLE_INDEX).toString());
            employeeDM.setExpectedMessage(resultArray.get(i).get(EmployeeIndices.TEST_EXPECTED_MESSAGE).toString());
            employeeDM.setFlag(resultArray.get(i).get(EmployeeIndices.FLAG_INDEX).toString());
            employeeDM.setUserName(resultArray.get(i).get(EmployeeIndices.USERNAME).toString());
            employeeDM.setPassword(resultArray.get(i).get(EmployeeIndices.PASSWORD).toString());
            employeeDM.setFirstName(resultArray.get(i).get(EmployeeIndices.FIRST_NAME).toString());
            employeeDM.setLastName(resultArray.get(i).get(EmployeeIndices.LAST_NAME).toString());
            employeeDM.setCorpCode(resultArray.get(i).get(EmployeeIndices.CORP_CODE).toString());
            employeeDM.setMobileNum(resultArray.get(i).get(EmployeeIndices.MOBILE_NUM).toString());
            employeeDM.setEmail(resultArray.get(i).get(EmployeeIndices.EMAIL).toString());
            employeeDM.setGender(resultArray.get(i).get(EmployeeIndices.GENDER).toString());
            employeeDM.setNationality(resultArray.get(i).get(EmployeeIndices.NATIONALITY).toString());
            employeeDM.setBirthPlaceCity(resultArray.get(i).get(EmployeeIndices.BIRTH_PLACE_CITY).toString());
            employeeDM.setBirthPlaceCountry(resultArray.get(i).get(EmployeeIndices.BIRTH_PLACE_COUNTRY).toString());
            employeeDM.setBirthDate(resultArray.get(i).get(EmployeeIndices.BIRTH_DATE).toString());
            employeeDM.setMemo(resultArray.get(i).get(EmployeeIndices.MEMO).toString());
            employeeDM.setSalary(resultArray.get(i).get(EmployeeIndices.SALARY).toString());
            employeeDM.setJobTitle(resultArray.get(i).get(EmployeeIndices.JOB_TITLE).toString());
            employeeDM.setDepartment(resultArray.get(i).get(EmployeeIndices.DEPARTMENT).toString());
            employeeDM.setBuildingNum(resultArray.get(i).get(EmployeeIndices.BUILDING_NUM).toString());
            employeeDM.setStreetName(resultArray.get(i).get(EmployeeIndices.STREET_NAME).toString());
            employeeDM.setRegion(resultArray.get(i).get(EmployeeIndices.REGION).toString());
            employeeDM.setCity(resultArray.get(i).get(EmployeeIndices.CITY).toString());
            employeeDM.setCountry(resultArray.get(i).get(EmployeeIndices.COUNTRY).toString());
            employeeDM.setAccountType(resultArray.get(i).get(EmployeeIndices.ACCOUNT_TYPE).toString());
            employeeDM.setCardNum(resultArray.get(i).get(EmployeeIndices.CARD_NUM).toString());
            employeeDM.setKycStatus(resultArray.get(i).get(EmployeeIndices.KYC_STATUS).toString());
            employeeDM.setNationalId(resultArray.get(i).get(EmployeeIndices.NATIONAL_ID).toString());
            employeeDM.setOfficialIdExpiryDate(resultArray.get(i).get(EmployeeIndices.OFFICIAL_ID_EXPIRY_DATE).toString());
            employeeDM.setRequestInitialStatus(resultArray.get(i).get(EmployeeIndices.REQUEST_INITIAL_STATUS).toString());
            employeeDM.setRequestFinalStatus(resultArray.get(i).get(EmployeeIndices.REQUEST_FINAL_STATUS).toString());
            employeeDM.setTemplateName(resultArray.get(i).get(EmployeeIndices.TEMPLATE_NAME).toString());
            employeeDM.setBatchName(resultArray.get(i).get(EmployeeIndices.BATCH_NAME).toString());


            if (resultArray.get(i).get(CorporateIndices.TEST_TYPE_INDEX).toString()
                    .equalsIgnoreCase(GeneralConstants.TEST_CASE_METHOD_ADD))
                addTestData.add(employeeDM);
            if (resultArray.get(i).get(CorporateIndices.TEST_TYPE_INDEX).toString()
                    .equalsIgnoreCase(GeneralConstants.TEST_CASE_METHOD_EXPORT))
                exportTestData.add(employeeDM);

        }
    }
}
