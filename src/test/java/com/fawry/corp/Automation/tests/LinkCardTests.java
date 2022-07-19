package com.fawry.corp.Automation.tests;

import com.fawry.corp.automation.backendServices.ServicesDelegate;
import com.fawry.corp.automation.constants.GeneralConstants;
import com.fawry.corp.automation.constants.excelIndices.CorporateIndices;
import com.fawry.corp.automation.constants.excelIndices.LinkCardIndices;
import com.fawry.corp.automation.dataModels.LinkCardDM;
import com.fawry.corp.automation.pages.BatchesPage;
import com.fawry.corp.automation.pages.LoginPage;
import com.fawry.corp.automation.pages.otherusers.OtherLinkCardPage;
import com.fawry.corp.automation.utils.FilesHandler;
import com.fawry.corp.automation.utils.Log;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import java.util.ArrayList;


public class LinkCardTests extends BaseTest {

    ArrayList addTestData = new ArrayList();
    ArrayList checkTestData = new ArrayList();
    ArrayList searchTestData = new ArrayList();
    ArrayList rejectTestData = new ArrayList();
    ArrayList exportTestData = new ArrayList();


    @Test(description = "Search Request", priority = 0, dataProvider = "searchCardDP")
    public void searchRequest(LinkCardDM linkCardDM) {
        //Create extent test to be logged in report using test case title
        test = extent.createTest(linkCardDM.getTestCaseTitle());
        Log.test = test;
        Log.startTestCase(linkCardDM.getTestCaseTitle());

        String actual;
        LoginPage loginPage = new LoginPage(driver, ngDriver);
        loginPage.logOut();
        actual = loginPage.loginWithCorpAdminOrMakerOrChecker(linkCardDM);
        Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);

        actual = othersHomePage.navigateToLinkCardsRequestsSubMenuItem();
        Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);

        OtherLinkCardPage otherLinkCardPage = new OtherLinkCardPage(driver, ngDriver);

        actual = otherLinkCardPage.searchRequestInSearchResults(linkCardDM);
        Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);
        actual = otherLinkCardPage.checkRequestInSearchResults(linkCardDM);
        Assert.assertEquals(actual, linkCardDM.getExpectedMessage(), linkCardDM.getTestCaseTitle() + " " + GeneralConstants.FAILED);
    }

    @Test(description = "Validate Read Only Fields", priority = 0, dataProvider = "checkCardDP")
    public void validatePageLayout(LinkCardDM linkCardDM) {
        //Create extent test to be logged in report using test case title
        test = extent.createTest(linkCardDM.getTestCaseTitle());
        Log.test = test;
        Log.startTestCase(linkCardDM.getTestCaseTitle());

        String actual;
        LoginPage loginPage = new LoginPage(driver, ngDriver);
        loginPage.logOut();
        actual = loginPage.loginWithCorpAdminOrMakerOrChecker(linkCardDM);
        Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);

        actual = othersHomePage.navigateToLinkCardsRequestsSubMenuItem();
        Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);

        OtherLinkCardPage otherLinkCardPage = new OtherLinkCardPage(driver, ngDriver);

        actual = otherLinkCardPage.searchRequestInSearchResults(linkCardDM);
        Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);
        actual = otherLinkCardPage.checkRequestInSearchResults(linkCardDM);
        Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);
        actual = otherLinkCardPage.selectLinkCardRequestInRequestsScreen(linkCardDM);
        Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);
        if (linkCardDM.getRequestInitialStatus().equalsIgnoreCase(GeneralConstants.PENDING_CHECKER_STATUS)) {
            actual = otherLinkCardPage.validateReadOnlyFields(linkCardDM);
            Assert.assertEquals(actual, linkCardDM.getExpectedMessage(), linkCardDM.getTestCaseTitle() + " " + GeneralConstants.FAILED);
        } else if (linkCardDM.getRequestInitialStatus().equalsIgnoreCase(GeneralConstants.RETURN_FOR_UPDATE_STATUS)) {
            actual = otherLinkCardPage.checkReturnForUpdateReason(linkCardDM);
            Assert.assertEquals(actual, linkCardDM.getExpectedMessage(), linkCardDM.getTestCaseTitle() + " " + GeneralConstants.FAILED);
        }
    }

    @Test(description = "Validate Creating Link Card Request For FP CARD By Batch", priority = 0, dataProvider = "addCardDP")
    public void createFPCARDLinkCardRequestByBatch(LinkCardDM linkCardDM) {
        //Create extent test to be logged in report using test case title
        test = extent.createTest(linkCardDM.getTestCaseTitle());
        Log.test = test;
        Log.startTestCase(linkCardDM.getTestCaseTitle());

        String actual;
        LoginPage loginPage = new LoginPage(driver, ngDriver);
        loginPage.logOut();
        actual = loginPage.loginWithCorpAdminOrMakerOrChecker(GeneralConstants.MAKER_USER);
        Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);

        actual = othersHomePage.navigateToUploadLinkCardsSubMenuItem();
        Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);

        BatchesPage batchesPage = new BatchesPage(driver, ngDriver);

        batchesPage.DeleteTemplateFiles(linkCardDM.getFileName().split("\\.")[0]);
        batchesPage.copyFile(linkCardDM.getTemplateName());

        String[][] arr = {{linkCardDM.getMobileNum(), linkCardDM.getAccountType(),
                linkCardDM.getCardNum()}};

        FilesHandler.updateExistingExcelFile(uploadPath, linkCardDM.getTemplateName(), arr);
        batchesPage.uploadBatchTemplate(linkCardDM.getTemplateName());

        String filename = batchesPage.downloadResultFile();
        ArrayList<String> getStatusColumnData = batchesPage.getCSVColumnData(filename, 3);
        String status = getStatusColumnData.get(1);
        if (status.equalsIgnoreCase(GeneralConstants.FAILED)) {
            ArrayList<String> getErrorMessageColumnData = batchesPage.getCSVColumnData(filename, 4);
            String message = getErrorMessageColumnData.get(1);
            String expectedFlag = linkCardDM.getFlag();
            Assert.assertEquals(message, expectedFlag,
                    linkCardDM.getTestCaseTitle() + " " + GeneralConstants.FAILED);
        }

        loginPage.logOut();
        actual = loginPage.loginWithCorpAdminOrMakerOrChecker(GeneralConstants.CHECKER_USER);
        Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);

        actual = othersHomePage.navigateToLinkCardsRequestsSubMenuItem();
        Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);

        OtherLinkCardPage otherLinkCardPage = new OtherLinkCardPage(driver, ngDriver);

        actual = otherLinkCardPage.searchRequestInSearchResults(linkCardDM);
        Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);
        actual = otherLinkCardPage.selectLinkCardRequestInRequestsScreen(linkCardDM);
        Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);
        actual = otherLinkCardPage.acceptThenRejectLinkCardRequest(linkCardDM);
        Assert.assertEquals(actual, linkCardDM.getExpectedMessage(),
                linkCardDM.getTestCaseTitle() + " " + GeneralConstants.FAILED);
    }

    @Test(description = "Validate Creating Link Card Request For B PREP By Batch", priority = 0, dataProvider = "exportCardDP")
    public void createBPREPLinkCardRequestByBatch(LinkCardDM linkCardDM) {
        //Create extent test to be logged in report using test case title
        test = extent.createTest(linkCardDM.getTestCaseTitle());
        Log.test = test;
        Log.startTestCase(linkCardDM.getTestCaseTitle());

        String actual;
        LoginPage loginPage = new LoginPage(driver, ngDriver);
        loginPage.logOut();
        actual = loginPage.loginWithCorpAdminOrMakerOrChecker(GeneralConstants.MAKER_USER);
        Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);

        ServicesDelegate servicesDelegate = new ServicesDelegate();
        actual = servicesDelegate.cleanUpEmployeeCardData(linkCardDM);
        Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);

        actual = othersHomePage.navigateToUploadLinkCardsSubMenuItem();
        Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);

        BatchesPage batchesPage = new BatchesPage(driver, ngDriver);

        batchesPage.DeleteTemplateFiles(linkCardDM.getFileName().split("\\.")[0]);
        batchesPage.copyFile(linkCardDM.getTemplateName());

        String[][] arr = {{linkCardDM.getMobileNum(), linkCardDM.getAccountType(),
                linkCardDM.getCardNum()}};

        FilesHandler.updateExistingExcelFile(uploadPath, linkCardDM.getTemplateName(), arr);
        batchesPage.uploadBatchTemplate(linkCardDM.getTemplateName());

        String filename = batchesPage.downloadResultFile();
        ArrayList<String> getStatusColumnData = batchesPage.getCSVColumnData(filename, 3);
        String status = getStatusColumnData.get(1);
        if (status.equalsIgnoreCase(GeneralConstants.FAILED)) {
            ArrayList<String> getErrorMessageColumnData = batchesPage.getCSVColumnData(filename, 4);
            String message = getErrorMessageColumnData.get(1);
            String expectedFlag = linkCardDM.getFlag();
            Assert.assertEquals(message, expectedFlag,
                    linkCardDM.getTestCaseTitle() + " " + GeneralConstants.FAILED);
        }

        loginPage.logOut();
        actual = loginPage.loginWithCorpAdminOrMakerOrChecker(GeneralConstants.CHECKER_USER);
        Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);

        actual = othersHomePage.navigateToLinkCardsRequestsSubMenuItem();
        Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);

        OtherLinkCardPage otherLinkCardPage = new OtherLinkCardPage(driver, ngDriver);

        actual = otherLinkCardPage.searchRequestInSearchResults(linkCardDM);
        Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);
        actual = otherLinkCardPage.selectLinkCardRequestInRequestsScreen(linkCardDM);
        Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);
        actual = otherLinkCardPage.acceptLinkCardRequest(linkCardDM);
        Assert.assertEquals(actual, linkCardDM.getExpectedMessage(),
                linkCardDM.getTestCaseTitle() + " " + GeneralConstants.FAILED);
    }

    @Test(description = "Validate Creating Invalid Link Card Request By Batch", priority = 0, dataProvider = "rejectCardDP")
    public void createInvalidLinkCardRequestsByBatch(LinkCardDM linkCardDM) {
        //Create extent test to be logged in report using test case title
        test = extent.createTest(linkCardDM.getTestCaseTitle());
        Log.test = test;
        Log.startTestCase(linkCardDM.getTestCaseTitle());

        String actual;
        LoginPage loginPage = new LoginPage(driver, ngDriver);
        loginPage.logOut();
        actual = loginPage.loginWithCorpAdminOrMakerOrChecker(GeneralConstants.MAKER_USER);
        Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);

        actual = othersHomePage.navigateToUploadLinkCardsSubMenuItem();
        Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);

        BatchesPage batchesPage = new BatchesPage(driver, ngDriver);

        batchesPage.DeleteTemplateFiles(linkCardDM.getFileName().split("\\.")[0]);
        batchesPage.copyFile(linkCardDM.getTemplateName());

        String[][] arr = {{linkCardDM.getMobileNum(), linkCardDM.getAccountType(),
                linkCardDM.getCardNum()}};

        FilesHandler.updateExistingExcelFile(uploadPath, linkCardDM.getTemplateName(), arr);
        batchesPage.uploadBatchTemplate(linkCardDM.getTemplateName());

        String filename = batchesPage.downloadResultFile();
        ArrayList<String> getStatusColumnData = batchesPage.getCSVColumnData(filename, 3);
        String status = getStatusColumnData.get(1);
        if (status.equalsIgnoreCase(GeneralConstants.FAILED)) {
            ArrayList<String> getErrorMessageColumnData = batchesPage.getCSVColumnData(filename, 4);
            String message = getErrorMessageColumnData.get(1);
            String expectedFlag = linkCardDM.getFlag();
            Assert.assertEquals(message, expectedFlag,
                    linkCardDM.getTestCaseTitle() + " " + GeneralConstants.FAILED);
        }
    }

    @DataProvider(name = "addCardDP")
    public Object[][] addCardDP() {
        Object[][] DP = new Object[addTestData.size()][1];
        for (int i = 0; i < addTestData.size(); i++)
            DP[i][0] = addTestData.get(i);

        return DP;
    }

    @DataProvider(name = "checkCardDP")
    public Object[][] checkCardDP() {
        Object[][] DP = new Object[checkTestData.size()][1];
        for (int i = 0; i < checkTestData.size(); i++)
            DP[i][0] = checkTestData.get(i);

        return DP;
    }

    @DataProvider(name = "searchCardDP")
    public Object[][] searchCardDP() {
        Object[][] DP = new Object[searchTestData.size()][1];
        for (int i = 0; i < searchTestData.size(); i++)
            DP[i][0] = searchTestData.get(i);

        return DP;
    }

    @DataProvider(name = "rejectCardDP")
    public Object[][] rejectCardDP() {
        Object[][] DP = new Object[rejectTestData.size()][1];
        for (int i = 0; i < rejectTestData.size(); i++)
            DP[i][0] = rejectTestData.get(i);

        return DP;
    }

    @DataProvider(name = "exportCardDP")
    public Object[][] exportCardDP() {
        Object[][] DP = new Object[exportTestData.size()][1];
        for (int i = 0; i < exportTestData.size(); i++)
            DP[i][0] = exportTestData.get(i);

        return DP;
    }

    @BeforeClass
    public void addLinkCardTD() {

        ArrayList<ArrayList<Object>> resultArray = provideTestData("cards");

        for (int i = 0; i < resultArray.size(); i++) {
            LinkCardDM linkCardDM = new LinkCardDM();

            // fill Link Cards data model
            linkCardDM.setTestCaseTitle(resultArray.get(i).get(LinkCardIndices.TEST_CASE_TITLE_INDEX).toString());
            linkCardDM.setExpectedMessage(resultArray.get(i).get(LinkCardIndices.TEST_EXPECTED_MESSAGE).toString());
            linkCardDM.setFlag(resultArray.get(i).get(LinkCardIndices.FLAG_INDEX).toString());
            linkCardDM.setUserName(resultArray.get(i).get(LinkCardIndices.USERNAME).toString());
            linkCardDM.setPassword(resultArray.get(i).get(LinkCardIndices.PASSWORD).toString());
            linkCardDM.setCode(resultArray.get(i).get(LinkCardIndices.CODE).toString());
            linkCardDM.setFirstName(resultArray.get(i).get(LinkCardIndices.FIRST_NAME).toString());
            linkCardDM.setCorpCode(resultArray.get(i).get(LinkCardIndices.CORP_CODE).toString());
            linkCardDM.setLastName(resultArray.get(i).get(LinkCardIndices.LAST_NAME).toString());
            linkCardDM.setMobileNum(resultArray.get(i).get(LinkCardIndices.MOBILE_NUM).toString());
            linkCardDM.setEmail(resultArray.get(i).get(LinkCardIndices.EMAIL).toString());
            linkCardDM.setNationalId(resultArray.get(i).get(LinkCardIndices.NATIONAL_ID).toString());
            linkCardDM.setAccountType(resultArray.get(i).get(LinkCardIndices.ACCOUNT_TYPE).toString());
            linkCardDM.setCardNum(resultArray.get(i).get(LinkCardIndices.CARD_NUM).toString());
            linkCardDM.setRequestInitialStatus(resultArray.get(i).get(LinkCardIndices.REQUEST_INITIAL_STATUS).toString());
            linkCardDM.setRequestFinalStatus(resultArray.get(i).get(LinkCardIndices.REQUEST_FINAL_STATUS).toString());
            linkCardDM.setTemplateName(resultArray.get(i).get(LinkCardIndices.TEMPLATE_NAME).toString());
            linkCardDM.setFileName(resultArray.get(i).get(LinkCardIndices.FILE_NAME).toString());


            if (resultArray.get(i).get(CorporateIndices.TEST_TYPE_INDEX).toString()
                    .equalsIgnoreCase(GeneralConstants.TEST_CASE_METHOD_ADD))
                addTestData.add(linkCardDM);
            if (resultArray.get(i).get(CorporateIndices.TEST_TYPE_INDEX).toString()
                    .equalsIgnoreCase(GeneralConstants.TEST_CASE_METHOD_CHECK))
                checkTestData.add(linkCardDM);
            if (resultArray.get(i).get(CorporateIndices.TEST_TYPE_INDEX).toString()
                    .equalsIgnoreCase(GeneralConstants.TEST_CASE_METHOD_SEARCH))
                searchTestData.add(linkCardDM);
            if (resultArray.get(i).get(CorporateIndices.TEST_TYPE_INDEX).toString()
                    .equalsIgnoreCase(GeneralConstants.TEST_CASE_METHOD_REJECT))
                rejectTestData.add(linkCardDM);
            if (resultArray.get(i).get(CorporateIndices.TEST_TYPE_INDEX).toString()
                    .equalsIgnoreCase(GeneralConstants.TEST_CASE_METHOD_EXPORT))
                exportTestData.add(linkCardDM);
        }
    }
}
