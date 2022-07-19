package com.fawry.corp.Automation.tests;


import com.fawry.corp.automation.constants.GeneralConstants;
import com.fawry.corp.automation.constants.excelIndices.CorporateIndices;
import com.fawry.corp.automation.constants.excelIndices.LoanDisbursementIndices;
import com.fawry.corp.automation.dataModels.LoanDisbursementDM;
import com.fawry.corp.automation.pages.BatchesPage;
import com.fawry.corp.automation.pages.LoginPage;
import com.fawry.corp.automation.pages.otherusers.OtherLoanDisbursementPage;
import com.fawry.corp.automation.utils.FilesHandler;
import com.fawry.corp.automation.utils.Log;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import java.util.ArrayList;

public class LoanDisbursementTests extends BaseTest {

    ArrayList addTestData = new ArrayList();
    ArrayList searchTestData = new ArrayList();

    @Test(description = "Search Request", priority = 0, dataProvider = "searchLoanDP")
    public void searchRequest(LoanDisbursementDM loanDisbursementDM) {
        //Create extent test to be logged in report using test case title
        test = extent.createTest(loanDisbursementDM.getTestCaseTitle());
        Log.test = test;
        Log.startTestCase(loanDisbursementDM.getTestCaseTitle());

        String actual;
        LoginPage loginPage = new LoginPage(driver, ngDriver);
        loginPage.logOut();
        loginPage.loginWithCorpAdminOrMakerOrChecker(GeneralConstants.MAKER_USER);

        actual = othersHomePage.navigateToLoanDisbursementRequestsSubMenuItem();
        Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);

        OtherLoanDisbursementPage otherLoanDisbursementPage = new OtherLoanDisbursementPage(driver, ngDriver);

        actual = otherLoanDisbursementPage.searchRequestInSearchResults(loanDisbursementDM);
        Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);
        actual = otherLoanDisbursementPage.checkRequestInSearchResults(loanDisbursementDM);
        Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);

        actual = othersHomePage.navigateToLoanDisbursementHistorySubMenuItem();
        Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);

        actual = otherLoanDisbursementPage.searchRequestInHistory(loanDisbursementDM);
        Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);
        actual = otherLoanDisbursementPage.checkRequestInHistory(loanDisbursementDM);
        Assert.assertEquals(actual, loanDisbursementDM.getExpectedMessage(), loanDisbursementDM.getTestCaseTitle() + " " + GeneralConstants.FAILED);
    }

    @Test(description = "Validate Creating LoanDisbursement Request By Batch", priority = 0, dataProvider = "addLoanDP")
    public void createLoanDisbursementRequestByBatch(LoanDisbursementDM loanDisbursementDM) {
        //Create extent test to be logged in report using test case title
        test = extent.createTest(loanDisbursementDM.getTestCaseTitle());
        Log.test = test;
        Log.startTestCase(loanDisbursementDM.getTestCaseTitle());

        String actual;
        LoginPage loginPage = new LoginPage(driver, ngDriver);
        loginPage.logOut();
        loginPage.loginWithCorpAdminOrMakerOrChecker(GeneralConstants.MAKER_USER);

        actual = othersHomePage.navigateToUploadLoanDisbursementSubMenuItem();
        Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);

        BatchesPage batchesPage = new BatchesPage(driver, ngDriver);

        batchesPage.DeleteTemplateFiles(loanDisbursementDM.getBatchName());
        batchesPage.copyFile(loanDisbursementDM.getTemplateName());

        String[][] arr = {{loanDisbursementDM.getFirstName(), loanDisbursementDM.getLastName(),
                loanDisbursementDM.getMobileNum(), loanDisbursementDM.getAmount(), loanDisbursementDM.getAccountNum()
                , loanDisbursementDM.getAccountType()}};

        FilesHandler.updateExistingExcelFile(uploadPath, loanDisbursementDM.getTemplateName(), arr);
        batchesPage.uploadBatchTemplate(loanDisbursementDM.getTemplateName());
        batchesPage.enrichTemplateData(loanDisbursementDM);

        String filename = batchesPage.exportResultFile();
        ArrayList<String> getStatusColumnData = batchesPage.getCSVColumnData(filename, 7);
        String status = getStatusColumnData.get(1);
        if (status.equalsIgnoreCase(GeneralConstants.FAILED)) {
            ArrayList<String> getErrorMessageColumnData = batchesPage.getCSVColumnData(filename, 8);
            String message = getErrorMessageColumnData.get(1);
            String expectedFlag = loanDisbursementDM.getFlag();
            Assert.assertEquals(message, expectedFlag,
                    loanDisbursementDM.getTestCaseTitle() + " " + GeneralConstants.FAILED);
        }
        else if (status.equalsIgnoreCase(GeneralConstants.SUCCESS)) {

            loginPage.logOut();
            loginPage.loginWithCorpAdminOrMakerOrChecker(GeneralConstants.CHECKER_USER);

            actual = othersHomePage.navigateToLoanDisbursementRequestsSubMenuItem();
            Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);

            OtherLoanDisbursementPage otherLoanDisbursementPage = new OtherLoanDisbursementPage(driver, ngDriver);

            actual = otherLoanDisbursementPage.searchRequestWithBatchNameInSearchResults(loanDisbursementDM);
            Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);
            actual = otherLoanDisbursementPage.selectLoanDisbursementRequestBySheetNameInRequestsScreen(loanDisbursementDM);
            Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);
            switch (loanDisbursementDM.getRequestFinalStatus()) {
                case (GeneralConstants.CHECKER_ACCEPTED_STATUS):
                    actual = otherLoanDisbursementPage.acceptRequest(loanDisbursementDM);
                    Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);
                    actual = othersHomePage.navigateToLoanDisbursementHistorySubMenuItem();
                    Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);
                    actual = otherLoanDisbursementPage.searchRequestWithBatchNameInSearchResults(loanDisbursementDM);
                    Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);
                    actual = otherLoanDisbursementPage.selectLoanDisbursementRequestBySheetNameInHistory(loanDisbursementDM);
                    Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);

                    loginPage.logOut();
                    loginPage.loginWithCorpAdminOrMakerOrChecker(GeneralConstants.CORP_ADMIN_USER);

                    actual = superHomePage.navigateToLoansTab();
                    Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);
                    actual = otherLoanDisbursementPage.searchRequestWithBatchNameInSearchResults(loanDisbursementDM);
                    Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);
                    actual = otherLoanDisbursementPage.selectLoanDisbursementRequestBySheetNameInRequestsScreen(loanDisbursementDM);
                    Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);

                    superHomePage.clickBackBtn();

                    actual = superHomePage.navigateToLoansRequestsTab();
                    Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);
                    actual = otherLoanDisbursementPage.searchRequestWithBatchNameInSearchResults(loanDisbursementDM);
                    Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);
                    actual = otherLoanDisbursementPage.selectLoanDisbursementRequestBySheetNameInRequestsScreen(loanDisbursementDM);

                    Assert.assertEquals(actual, loanDisbursementDM.getExpectedMessage(),
                            loanDisbursementDM.getTestCaseTitle() + " " + GeneralConstants.FAILED);
                    break;
                case (GeneralConstants.CHECKER_REJECTED_STATUS):
                case (GeneralConstants.RETURN_FOR_UPDATE_STATUS):
                    actual = otherLoanDisbursementPage.rejectOrReturnRequestForUpdate(loanDisbursementDM);
                    Assert.assertEquals(actual, loanDisbursementDM.getExpectedMessage(),
                            loanDisbursementDM.getTestCaseTitle() + " " + GeneralConstants.FAILED);
                    break;
            }
        }
    }

    @DataProvider(name = "searchLoanDP")
    public Object[][] searchLoanDP() {
        Object[][] DP = new Object[searchTestData.size()][1];
        for (int i = 0; i < searchTestData.size(); i++)
            DP[i][0] = searchTestData.get(i);

        return DP;
    }

    @DataProvider(name = "addLoanDP")
    public Object[][] addLoanDP() {
        Object[][] DP = new Object[addTestData.size()][1];
        for (int i = 0; i < addTestData.size(); i++)
            DP[i][0] = addTestData.get(i);

        return DP;
    }

    @BeforeClass
    public void addLoanDisbursementTD() {

        ArrayList<ArrayList<Object>> resultArray = provideTestData("loans");

        for (int i = 0; i < resultArray.size(); i++) {
            LoanDisbursementDM loanDisbursementDM = new LoanDisbursementDM();

            // fill Loan Disbursement data model
            loanDisbursementDM.setTestCaseTitle(resultArray.get(i).get(LoanDisbursementIndices.TEST_CASE_TITLE_INDEX).toString());
            loanDisbursementDM.setExpectedMessage(resultArray.get(i).get(LoanDisbursementIndices.TEST_EXPECTED_MESSAGE).toString());
            loanDisbursementDM.setFlag(resultArray.get(i).get(LoanDisbursementIndices.FLAG_INDEX).toString());
            loanDisbursementDM.setUserName(resultArray.get(i).get(LoanDisbursementIndices.USERNAME).toString());
            loanDisbursementDM.setPassword(resultArray.get(i).get(LoanDisbursementIndices.PASSWORD).toString());
            loanDisbursementDM.setBatchId(resultArray.get(i).get(LoanDisbursementIndices.BATCH_ID).toString());
            loanDisbursementDM.setBatchName(resultArray.get(i).get(LoanDisbursementIndices.BATCH_NAME).toString());
            loanDisbursementDM.setCorpCode(resultArray.get(i).get(LoanDisbursementIndices.CORP_CODE).toString());
            loanDisbursementDM.setFirstName(resultArray.get(i).get(LoanDisbursementIndices.FIRST_NAME).toString());
            loanDisbursementDM.setLastName(resultArray.get(i).get(LoanDisbursementIndices.LAST_NAME).toString());
            loanDisbursementDM.setMobileNum(resultArray.get(i).get(LoanDisbursementIndices.MOBILE_NUM).toString());
            loanDisbursementDM.setAmount(resultArray.get(i).get(LoanDisbursementIndices.AMOUNT).toString());
            loanDisbursementDM.setAccountNum(resultArray.get(i).get(LoanDisbursementIndices.ACCOUNT_NUM).toString());
            loanDisbursementDM.setFromAccount(resultArray.get(i).get(LoanDisbursementIndices.FROM_ACCOUNT).toString());
            loanDisbursementDM.setAccountType(resultArray.get(i).get(LoanDisbursementIndices.ACCOUNT_TYPE).toString());
            loanDisbursementDM.setPayoutStatus(resultArray.get(i).get(LoanDisbursementIndices.PAYOUT_STATUS).toString());
            loanDisbursementDM.setValidationStatus(resultArray.get(i).get(LoanDisbursementIndices.VALIDATION_STATUS).toString());
            loanDisbursementDM.setValidationResult(resultArray.get(i).get(LoanDisbursementIndices.VALIDATION_RESULT).toString());
            loanDisbursementDM.setRequestInitialStatus(resultArray.get(i).get(LoanDisbursementIndices.REQUEST_INITIAL_STATUS).toString());
            loanDisbursementDM.setRequestFinalStatus(resultArray.get(i).get(LoanDisbursementIndices.REQUEST_FINAL_STATUS).toString());
            loanDisbursementDM.setTemplateName(resultArray.get(i).get(LoanDisbursementIndices.TEMPLATE_NAME).toString());
            loanDisbursementDM.setPayrollStatus(resultArray.get(i).get(LoanDisbursementIndices.PAYROLL_STATUS).toString());


            if (resultArray.get(i).get(CorporateIndices.TEST_TYPE_INDEX).toString()
                    .equalsIgnoreCase(GeneralConstants.TEST_CASE_METHOD_ADD))
                addTestData.add(loanDisbursementDM);
            if (resultArray.get(i).get(CorporateIndices.TEST_TYPE_INDEX).toString()
                    .equalsIgnoreCase(GeneralConstants.TEST_CASE_METHOD_SEARCH))
                searchTestData.add(loanDisbursementDM);

        }
    }
}
