package com.fawry.corp.Automation.tests;

import com.fawry.corp.automation.backendServices.ServicesDelegate;
import com.fawry.corp.automation.constants.GeneralConstants;
import com.fawry.corp.automation.constants.database.CorporatesDBTable;
import com.fawry.corp.automation.constants.excelIndices.CorporateIndices;
import com.fawry.corp.automation.dataModels.CorporateDM;
import com.fawry.corp.automation.pages.*;
import com.fawry.corp.automation.pages.otherusers.OthersBasicInfoPage;
import com.fawry.corp.automation.pages.superuser.SuperAccountsPage;
import com.fawry.corp.automation.pages.superuser.SuperBasicInfoPage;
import com.fawry.corp.automation.pages.superuser.SuperCorporateProgramsPage;
import com.fawry.corp.automation.pages.superuser.SuperPoolAccountPage;
import com.fawry.corp.automation.utils.FilesHandler;
import com.fawry.corp.automation.utils.Log;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import java.util.ArrayList;

public class CorporateCreationTests extends BaseTest {

    ArrayList addTestData = new ArrayList();
    ArrayList exportTestData = new ArrayList();
    ArrayList checkTestData = new ArrayList();
    ArrayList existTestData = new ArrayList();
    ArrayList searchTestData = new ArrayList();


    @Test(description = "Validate Add New Corporate", priority = 0, dataProvider = "addCorporateDP")
    public void addNewCorporate(CorporateDM corporateDM) {
        if (corporateDM.getFlag().equalsIgnoreCase(GeneralConstants.MFI_APP)) {
            LoginPage loginPage = new LoginPage(driver, ngDriver);
            loginPage.logOut();
            loginPage.loginWithSuperAdmin(GeneralConstants.MFI_APP);
        }
        //Create extent test to be logged in report using test case title
        test = extent.createTest(corporateDM.getTestCaseTitle());
        Log.test = test;
        Log.startTestCase(corporateDM.getTestCaseTitle());

        String actual = superHomePage.navigateToAddCorporatePage();
        Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);
        SuperBasicInfoPage superBasicInfoPage = new SuperBasicInfoPage(driver, ngDriver);
        actual = superBasicInfoPage.addNewCorpDetails(corporateDM);
        Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);

        SuperCorporateProgramsPage superCorporateProgramsPage = new SuperCorporateProgramsPage(driver, ngDriver);
        actual = superCorporateProgramsPage.addCorporatePrograms(corporateDM);
        Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);

        SuperPoolAccountPage superPoolAccountPage = new SuperPoolAccountPage(driver, ngDriver);
        SuperAccountsPage superAccountsPage = new SuperAccountsPage(driver, ngDriver);
        actual = superPoolAccountPage.addPoolAccount(corporateDM);
        Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);

        if (corporateDM.getFlag().equalsIgnoreCase(GeneralConstants.MFI_APP)) {
            actual = superAccountsPage.addNewAccount(corporateDM);
            Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);
        }
        actual = superHomePage.searchCorporate(corporateDM);
        Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);
        if (corporateDM.getFlag().equalsIgnoreCase(GeneralConstants.ORANGE_APP)) {
            actual = superHomePage.navigateToPoolAccountTab();
            Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);
            actual = superPoolAccountPage.validateAdditionalPoolAccountFields(corporateDM);
            Assert.assertEquals(actual, corporateDM.getExpectedMessage(), corporateDM.getTestCaseTitle() + " " + GeneralConstants.FAILED);
        } else if (corporateDM.getFlag().equalsIgnoreCase(GeneralConstants.MFI_APP)) {
            actual = superHomePage.navigateToAccountsTab();
            Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);
            actual = superAccountsPage.selectSpecificAccountInList(corporateDM);
            Assert.assertEquals(actual, corporateDM.getExpectedMessage(), corporateDM.getTestCaseTitle() + " " + GeneralConstants.FAILED);
        }
        assertAddCorporate(corporateDM);
    }

    @Test(description = "Validate Add New Corporate By Batch", priority = 0, dataProvider = "exportCorporateDP")
    public void addCorporateByBatch(CorporateDM corporateDM) {

        LoginPage loginPage = new LoginPage(driver, ngDriver);
        loginPage.logOut();
        loginPage.loginWithSuperAdmin(GeneralConstants.ORANGE_APP);

        //Create extent test to be logged in report using test case title
        test = extent.createTest(corporateDM.getTestCaseTitle());
        Log.test = test;
        Log.startTestCase(corporateDM.getTestCaseTitle());

        ServicesDelegate servicesDelegate = new ServicesDelegate();
        String actual = servicesDelegate.setOnTheFlySettings(corporateDM);
        Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);

        actual = superHomePage.navigateToAddCorporateByBatchPage();
        Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);
        BatchesPage corpBatchesPage = new BatchesPage(driver, ngDriver);

        corpBatchesPage.DeleteTemplateFiles(corporateDM.getFileName());
        corpBatchesPage.copyFile(corporateDM.getTemplateName());
        corpBatchesPage.enrichTemplateData(corporateDM);

        String[][] arr = new String[0][];
        if (corporateDM.getFlag().equalsIgnoreCase("1"))
        arr = new String[][]{{corporateDM.getCorpName(), corporateDM.getCorpLocalizedName(),
                corporateDM.getCorpCode(), corporateDM.getCorpAddress(),
                corporateDM.getCorpDescription(), corporateDM.getCorpOfficialIdType(),
                corporateDM.getCorpOfficialIdValue(), corporateDM.getPoolAccNum(),
                corporateDM.getPoolCategory(), corporateDM.getBankAccount(),
                corporateDM.getAllowedPayouts(), corporateDM.getVoucherPoolAccNum()
                , corporateDM.getVoucherNum(), corporateDM.getCorpHostId()}};
        else if (corporateDM.getFlag().equalsIgnoreCase("0"))
            arr = new String[][]{{corporateDM.getCorpName(), corporateDM.getCorpLocalizedName(),
                    corporateDM.getCorpCode(), corporateDM.getCorpAddress(),
                    corporateDM.getCorpDescription(), corporateDM.getCorpOfficialIdType(),
                    corporateDM.getCorpOfficialIdValue(), corporateDM.getPoolAccNum(),
                    corporateDM.getPoolCategory(), corporateDM.getBankAccount(),
                    corporateDM.getAllowedPayouts(), corporateDM.getCorpHostId()}};

        FilesHandler.updateExistingExcelFile(uploadPath, corporateDM.getTemplateName(), arr);
        corpBatchesPage.uploadBatchTemplate(corporateDM.getTemplateName());

        String filename = corpBatchesPage.downloadResultFile();
        ArrayList<String> getStatusColumnData = corpBatchesPage.getCSVColumnData(filename, 15);
        ArrayList<String> getErrorMessageColumnData = corpBatchesPage.getCSVColumnData(filename, 16);
        String status = getStatusColumnData.get(1);
        String message = getErrorMessageColumnData.get(1);
        String expectedMsg = corporateDM.getExpectedMessage().split(",")[0];
        String expectedFlag = corporateDM.getExpectedMessage().split(",")[1];
        Assert.assertEquals(status, expectedMsg,
                corporateDM.getTestCaseTitle() + " " + GeneralConstants.FAILED);
        Assert.assertEquals(message, expectedFlag,
                corporateDM.getTestCaseTitle() + " " + GeneralConstants.FAILED);
    }

    @Test(description = "Validate Corporate Page Layout", priority = 0, dataProvider = "checkCorporateDP")
    public void checkCorporatePageLayout(CorporateDM corporateDM) {

        LoginPage loginPage = new LoginPage(driver, ngDriver);
        loginPage.logOut();
        loginPage.loginWithSuperAdmin(GeneralConstants.ORANGE_APP);

        //Create extent test to be logged in report using test case title
        test = extent.createTest(corporateDM.getTestCaseTitle());
        Log.test = test;
        Log.startTestCase(corporateDM.getTestCaseTitle());

        String actual = superHomePage.navigateToAddCorporatePage();
        Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);
        SuperBasicInfoPage superBasicInfoPage = new SuperBasicInfoPage(driver, ngDriver);

        actual = superBasicInfoPage.validateMandatoryFields(corporateDM);
        Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);
        actual = superBasicInfoPage.validateReadOnlyFields(corporateDM);
        Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);
        actual = superBasicInfoPage.validateOptionalFields();
        Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);
        superBasicInfoPage.clickBackBtn();
        actual = superHomePage.validateCorporatesCounter();
        Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);
    }

    @Test(description = "Validate Corporate Admin Privileges", priority = 0, dataProvider = "existCorporateDP")
    public void validateOtherUsersPrivileges(CorporateDM corporateDM) {
        //Create extent test to be logged in report using test case title
        test = extent.createTest(corporateDM.getTestCaseTitle());
        Log.test = test;
        Log.startTestCase(corporateDM.getTestCaseTitle());

        LoginPage loginPage = new LoginPage(driver, ngDriver);
        String actual = loginPage.logOut();
        Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);
        loginPage.loginWithCorpAdminOrMakerOrChecker(corporateDM.getFlag());
        actual = othersHomePage.validateOtherUsersRoles();
        Assert.assertEquals(actual, GeneralConstants.FAILED, GeneralConstants.POM_EXCEPTION_ERR_MSG);
        if (corporateDM.getFlag().equalsIgnoreCase(GeneralConstants.MAKER_USER))
            othersHomePage.navigateToCorporateBasicInfoSubMenuItem();
        OthersBasicInfoPage othersBasicInfoPage = new OthersBasicInfoPage(driver, ngDriver);
        actual = othersBasicInfoPage.validateReadOnlyFieldsByOtherUsers(corporateDM);
        Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);
    }

    @Test(description = "Search Corporate", priority = 0, dataProvider = "searchCorporateDP")
    public void searchCorporate(CorporateDM corporateDM) {

        LoginPage loginPage = new LoginPage(driver, ngDriver);
        loginPage.logOut();
        loginPage.loginWithSuperAdmin(GeneralConstants.ORANGE_APP);

        //Create extent test to be logged in report using test case title
        test = extent.createTest(corporateDM.getTestCaseTitle());
        Log.test = test;
        Log.startTestCase(corporateDM.getTestCaseTitle());

        String actual = superHomePage.searchCorporate(corporateDM);
        Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);
    }

    public void assertAddCorporate(CorporateDM frontEndModel) {
        
        Log.info(" *********  Start backend Assertion  ********");
        // Backend verification. Assert that all data inserted in screen are the same
        // inserted to corresponding DB columns
        SoftAssert softAssert = new SoftAssert();
        ServicesDelegate backendService = new ServicesDelegate();
        CorporateDM corporateInDBDM = backendService.getAddedCorporate(frontEndModel);

        // Use soft assert to validate all data and identify all failures if exist

        softAssert.assertEquals(corporateInDBDM.getCorpName(), frontEndModel.getCorpName(),
                CorporatesDBTable.DB_TABLE_NAME + "." + CorporatesDBTable.CORPORATE_NAME
                        + GeneralConstants.MISMATCH_ERR_MSG);
        softAssert.assertEquals(corporateInDBDM.getCorpCountry(), frontEndModel.getCorpCountry(),
                CorporatesDBTable.DB_TABLE_NAME + "." + CorporatesDBTable.COUNTRY
                        + GeneralConstants.MISMATCH_ERR_MSG);
        softAssert.assertEquals(corporateInDBDM.getCorpDescription(), frontEndModel.getCorpDescription(),
                CorporatesDBTable.DB_TABLE_NAME + "." + CorporatesDBTable.DESCRIPTION
                        + GeneralConstants.MISMATCH_ERR_MSG);
        softAssert.assertEquals(corporateInDBDM.getCorpAddress(), frontEndModel.getCorpAddress(),
                CorporatesDBTable.DB_TABLE_NAME + "." + CorporatesDBTable.ADDRESS
                        + GeneralConstants.MISMATCH_ERR_MSG);
        softAssert.assertEquals(corporateInDBDM.getCorpCode(), frontEndModel.getCorpCode(),
                CorporatesDBTable.DB_TABLE_NAME + "." + CorporatesDBTable.CORPORATE_CODE
                        + GeneralConstants.MISMATCH_ERR_MSG);
        softAssert.assertEquals(corporateInDBDM.getCorpGwConfig(), frontEndModel.getCorpGwConfig(),
                CorporatesDBTable.DB_TABLE_NAME + "." + CorporatesDBTable.CORPORATE_GW_CONFIG_CODE
                        + GeneralConstants.MISMATCH_ERR_MSG);
        softAssert.assertEquals(corporateInDBDM.getCorpOfficialIdValue(), frontEndModel.getCorpOfficialIdValue(),
                CorporatesDBTable.DB_TABLE_NAME + "." + CorporatesDBTable.OFFICIAL_ID_VALUE
                        + GeneralConstants.MISMATCH_ERR_MSG);
        softAssert.assertEquals(corporateInDBDM.getPersonName(), frontEndModel.getPersonName(),
                CorporatesDBTable.DB_TABLE_NAME + "." + CorporatesDBTable.CONTACT_INFO_NAME
                        + GeneralConstants.MISMATCH_ERR_MSG);
        softAssert.assertEquals(corporateInDBDM.getPersonEmail(), frontEndModel.getPersonEmail(),
                CorporatesDBTable.DB_TABLE_NAME + "." + CorporatesDBTable.CONTACT_INFO_EMAIL
                        + GeneralConstants.MISMATCH_ERR_MSG);
        softAssert.assertEquals(corporateInDBDM.getPersonMobile(), frontEndModel.getPersonMobile(),
                CorporatesDBTable.DB_TABLE_NAME + "." + CorporatesDBTable.CONTACT_INFO_MOBILE_NUMBER
                        + GeneralConstants.MISMATCH_ERR_MSG);
        softAssert.assertEquals(corporateInDBDM.getVoucherDuration(), frontEndModel.getVoucherDuration(),
                CorporatesDBTable.DB_TABLE_NAME + "." + CorporatesDBTable.VOUCHER_DURATION
                        + GeneralConstants.MISMATCH_ERR_MSG);
        softAssert.assertEquals(corporateInDBDM.getVoucherPoolAccNum(), frontEndModel.getVoucherPoolAccNum(),
                CorporatesDBTable.DB_TABLE_NAME + "." + CorporatesDBTable.VOUCHER_POOL_ACC_NO
                        + GeneralConstants.MISMATCH_ERR_MSG);
        if (frontEndModel.getFlag().equalsIgnoreCase(GeneralConstants.MFI_APP))
        softAssert.assertEquals(corporateInDBDM.getAccountNum(), frontEndModel.getAccountNum(),
                CorporatesDBTable.DB_TABLE_NAME + "." + CorporatesDBTable.ACCOUNT_NUMBER
                        + GeneralConstants.MISMATCH_ERR_MSG);
        softAssert.assertEquals(corporateInDBDM.getPoolCategory(), frontEndModel.getPoolCategory(),
                CorporatesDBTable.DB_TABLE_NAME + "." + CorporatesDBTable.CATEGORY_CODE
                        + GeneralConstants.MISMATCH_ERR_MSG);
        softAssert.assertEquals(corporateInDBDM.getCorPayCode(), frontEndModel.getCorPayCode(),
                CorporatesDBTable.DB_TABLE_NAME + "." + CorporatesDBTable.ACC_CORPAY_CODE
                        + GeneralConstants.MISMATCH_ERR_MSG);
        softAssert.assertEquals(corporateInDBDM.getBankCode(), frontEndModel.getBankCode(),
                CorporatesDBTable.DB_TABLE_NAME + "." + CorporatesDBTable.ACC_BANK_CODE
                        + GeneralConstants.MISMATCH_ERR_MSG);

        softAssert.assertAll();
        Log.info(" *********  Backend Assertion passed successfully  ********");
    }

    @DataProvider(name = "addCorporateDP")
    public Object[][] addCorporateDP() {
        Object[][] DP = new Object[addTestData.size()][1];
        for (int i = 0; i < addTestData.size(); i++)
            DP[i][0] = addTestData.get(i);

        return DP;
    }

    @DataProvider(name = "exportCorporateDP")
    public Object[][] exportCorporateDP() {
        Object[][] DP = new Object[exportTestData.size()][1];
        for (int i = 0; i < exportTestData.size(); i++)
            DP[i][0] = exportTestData.get(i);

        return DP;
    }

    @DataProvider(name = "checkCorporateDP")
    public Object[][] checkCorporateDP() {
        Object[][] DP = new Object[checkTestData.size()][1];
        for (int i = 0; i < checkTestData.size(); i++)
            DP[i][0] = checkTestData.get(i);

        return DP;
    }

    @DataProvider(name = "existCorporateDP")
    public Object[][] existCorporateDP() {
        Object[][] DP = new Object[existTestData.size()][1];
        for (int i = 0; i < existTestData.size(); i++)
            DP[i][0] = existTestData.get(i);

        return DP;
    }

    @DataProvider(name = "searchCorporateDP")
    public Object[][] searchCorporateDP() {
        Object[][] DP = new Object[searchTestData.size()][1];
        for (int i = 0; i < searchTestData.size(); i++)
            DP[i][0] = searchTestData.get(i);

        return DP;
    }

    @BeforeClass
    public void addCorporateTD() {

        ArrayList<ArrayList<Object>> resultArray = provideTestData("corporates");

        for (int i = 0; i < resultArray.size(); i++) {
            CorporateDM corporateDM = new CorporateDM();

            // fill Corporate data model
            corporateDM.setTestCaseTitle(resultArray.get(i).get(CorporateIndices.TEST_CASE_TITLE_INDEX).toString());
            corporateDM.setExpectedMessage(resultArray.get(i).get(CorporateIndices.TEST_EXPECTED_MESSAGE).toString());
            corporateDM.setFlag(resultArray.get(i).get(CorporateIndices.FLAG_INDEX).toString());
            corporateDM.setUserName(resultArray.get(i).get(CorporateIndices.USERNAME).toString());
            corporateDM.setPassword(resultArray.get(i).get(CorporateIndices.PASSWORD).toString());
            corporateDM.setCorpName(resultArray.get(i).get(CorporateIndices.CORP_NAME).toString());
            corporateDM.setCorpCountry(resultArray.get(i).get(CorporateIndices.CORP_COUNTRY).toString());
            corporateDM.setCorpCode(resultArray.get(i).get(CorporateIndices.CORP_CODE).toString());
            corporateDM.setCorpAddress(resultArray.get(i).get(CorporateIndices.CORP_ADDRESS).toString());
            corporateDM.setCorpDescription(resultArray.get(i).get(CorporateIndices.CORP_DESCRIPTION).toString());
            corporateDM.setCorpLocalizedName(resultArray.get(i).get(CorporateIndices.LOCALIZED_NAME).toString());
            corporateDM.setCorpHostId(resultArray.get(i).get(CorporateIndices.HOST_ID).toString());
            corporateDM.setCorpSerialNum(resultArray.get(i).get(CorporateIndices.SERIAL_NUM).toString());
            corporateDM.setCorpOfficialIdType(resultArray.get(i).get(CorporateIndices.CORP_OFFICIAL_ID_TYPE).toString());
            corporateDM.setCorpOfficialIdValue(resultArray.get(i).get(CorporateIndices.CORP_OFFICIAL_ID_VALUE).toString());
            corporateDM.setCorpKycLevel(resultArray.get(i).get(CorporateIndices.CORP_OFFICIAL_ID_VALUE).toString());
            corporateDM.setCorpIsLinkCardAllowed(resultArray.get(i).get(CorporateIndices.CORP_OFFICIAL_ID_VALUE).toString());
            corporateDM.setCorpGwConfig(resultArray.get(i).get(CorporateIndices.CORP_GW_CONFIG).toString());
            corporateDM.setPersonName(resultArray.get(i).get(CorporateIndices.PERSON_NAME).toString());
            corporateDM.setPersonMobile(resultArray.get(i).get(CorporateIndices.PERSON_MOBILE).toString());
            corporateDM.setPersonEmail(resultArray.get(i).get(CorporateIndices.PERSON_EMAIL).toString());
            corporateDM.setBankAccount(resultArray.get(i).get(CorporateIndices.BANK_ACCOUNT).toString());
            corporateDM.setAllowedPayouts(resultArray.get(i).get(CorporateIndices.ALLOWED_PAYOUTS).toString());
            corporateDM.setVoucherDuration(resultArray.get(i).get(CorporateIndices.VOUCHER_DURATION).toString());
            corporateDM.setVoucherPoolAccNum(resultArray.get(i).get(CorporateIndices.VOUCHER_POOL_ACC_NUM).toString());
            corporateDM.setVoucherNum(resultArray.get(i).get(CorporateIndices.VOUCHER_NUM).toString());
            corporateDM.setPoolAccNum(resultArray.get(i).get(CorporateIndices.POOL_ACC_NUM).toString());
            corporateDM.setAccountType(resultArray.get(i).get(CorporateIndices.ACCOUNT_TYPE).toString());
            corporateDM.setAccountNum(resultArray.get(i).get(CorporateIndices.ACCOUNT_NUM).toString());
            corporateDM.setCorPayCode(resultArray.get(i).get(CorporateIndices.CORPAY_CODE).toString());
            corporateDM.setBankCode(resultArray.get(i).get(CorporateIndices.BANK_CODE).toString());
            corporateDM.setPoolCategory(resultArray.get(i).get(CorporateIndices.POOL_CATEGORY).toString());
            corporateDM.setTemplateName(resultArray.get(i).get(CorporateIndices.TEMPLATE_NAME).toString());
            corporateDM.setFileName(resultArray.get(i).get(CorporateIndices.FILENAME).toString());


            if (resultArray.get(i).get(CorporateIndices.TEST_TYPE_INDEX).toString()
                    .equalsIgnoreCase(GeneralConstants.TEST_CASE_METHOD_ADD))
                addTestData.add(corporateDM);
            if (resultArray.get(i).get(CorporateIndices.TEST_TYPE_INDEX).toString()
                    .equalsIgnoreCase(GeneralConstants.TEST_CASE_METHOD_EXPORT))
                exportTestData.add(corporateDM);
            if (resultArray.get(i).get(CorporateIndices.TEST_TYPE_INDEX).toString()
                    .equalsIgnoreCase(GeneralConstants.TEST_CASE_METHOD_CHECK))
                checkTestData.add(corporateDM);
            if (resultArray.get(i).get(CorporateIndices.TEST_TYPE_INDEX).toString()
                    .equalsIgnoreCase(GeneralConstants.TEST_CASE_METHOD_EXIST))
                existTestData.add(corporateDM);
            if (resultArray.get(i).get(CorporateIndices.TEST_TYPE_INDEX).toString()
                    .equalsIgnoreCase(GeneralConstants.TEST_CASE_METHOD_SEARCH))
                searchTestData.add(corporateDM);
        }

    }
}
