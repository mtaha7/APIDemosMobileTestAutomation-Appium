package org.scfhs.unified.solution.automation.tests;

import org.scfhs.unified.solution.automation.constants.GeneralConstants;
import org.scfhs.unified.solution.automation.constants.excelIndices.ClassificationExcelIndices;
import org.scfhs.unified.solution.automation.dataModels.ClassificationDM;
import org.scfhs.unified.solution.automation.pages.crm.CrmHomePage;
import org.scfhs.unified.solution.automation.pages.crm.RequestDetailsPage;
import org.scfhs.unified.solution.automation.pages.us.*;
import org.scfhs.unified.solution.automation.pages.us.registration.*;
import org.scfhs.unified.solution.automation.utils.Log;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.util.ArrayList;

public class UpdateClassificationServiceTests extends BaseTest {
    ArrayList checkTestData = new ArrayList();
    ArrayList onGoingTestData = new ArrayList();
    ArrayList returnTestData = new ArrayList();
    ArrayList existTestData = new ArrayList();
    ArrayList assignTestData = new ArrayList();
    ArrayList reAssignTestData = new ArrayList();
    ArrayList approveTestData = new ArrayList();

    private static String requestNumber;

    @Test(description = "Apply for Classification Service - Suspended User", dataProvider = "checkClassificationDP")
    public void applyForUpdateClassificationRequestWithSuspendedUser(ClassificationDM classificationDM) {
        //Create extent test to be loggUpdate ed in report using test case title
        test = extent.createTest(classificationDM.getTestCaseTitle());
        Log.test = test;
        Log.startTestCase(classificationDM.getTestCaseTitle());

        super.loginToApplication(GeneralConstants.UNIFIED_SOLUTION, GeneralConstants.US_SECOND_SUSPENDED_USER, classificationDM);

        HomePage homePage = new HomePage(driver, ngDriver);
        String actual = homePage.navigateToServicesPage();
        Assert.assertEquals(actual, classificationDM.getExpectedMessage(), GeneralConstants.POM_EXCEPTION_ERR_MSG);

        ServicesPage servicesPage = new ServicesPage(driver, ngDriver);
        actual = servicesPage.navigateToAppealRequestService();
        Assert.assertEquals(actual, classificationDM.getExpectedMessage(), GeneralConstants.UI_EXCEPTION_ERR_MSG);

        ServiceDetailsPage serviceDetailsPage = new ServiceDetailsPage(driver, ngDriver);
        actual = serviceDetailsPage.validateAppealRequestServiceContent(classificationDM);
        Assert.assertEquals(actual, classificationDM.getExpectedMessage(), GeneralConstants.UI_EXCEPTION_ERR_MSG);
    }

    @Test(description = "Apply for Update Classification Service - while having an ongoing Update Classification Request", dataProvider = "onGoingClassificationDP")
    public void applyForUpdateClassificationRequestWithOngoingUpdateClassificationRequest(ClassificationDM classificationDM) {
        //Create extent test to be logged in report using test case title
        test = extent.createTest(classificationDM.getTestCaseTitle());
        Log.test = test;
        Log.startTestCase(classificationDM.getTestCaseTitle());

        super.clearBrowsingData();
        super.loginToApplication(GeneralConstants.UNIFIED_SOLUTION, GeneralConstants.US_SECOND_ONGOING_USER, classificationDM);

        applyForUpdateClassificationService(classificationDM);
    }

    @Test(description = "Return and Reject Request", dataProvider = "returnClassificationDP")
    public void returnAndRejectUpdateClassificationRequest(ClassificationDM classificationDM) {
        //Create extent test to be logged in report using test case title
        test = extent.createTest(classificationDM.getTestCaseTitle());
        Log.test = test;
        Log.startTestCase(classificationDM.getTestCaseTitle());

        super.clearBrowsingData();
        super.loginToApplication(GeneralConstants.UNIFIED_SOLUTION, GeneralConstants.US_APPROVED_USER, classificationDM);

        applyForUpdateClassificationService(classificationDM);
        classificationDM.setRequestNumber(requestNumber);
        assignRequestToUser(classificationDM, classificationDM.getCrmUserType());
        returnRequestByIsaOrFacUser(classificationDM);
        submitMissingInformation(classificationDM);
        assignRequestToUser(classificationDM, classificationDM.getCrmUserType());
        rejectRequestByIsaOrFacUser(classificationDM, classificationDM.getCrmUserType());
        checkRequestStatusInUs(classificationDM);
    }

    @Test(description = "Approve Update Classification Request - Full Cycle", dataProvider = "approveClassificationDP")
    public void approveUpdateClassificationRequest(ClassificationDM classificationDM) {
        //Create extent test to be logged in report using test case title
        test = extent.createTest(classificationDM.getTestCaseTitle());
        Log.test = test;
        Log.startTestCase(classificationDM.getTestCaseTitle());

        super.loginToApplication(GeneralConstants.UNIFIED_SOLUTION, GeneralConstants.US_APPROVED_USER, classificationDM);

        applyForUpdateClassificationService(classificationDM);
        classificationDM.setRequestNumber(requestNumber);
        assignRequestToUser(classificationDM, GeneralConstants.ISA);
        markVerifiedDocuments(classificationDM);
        editRequestAndAddComments(classificationDM);
        assignRequestToUser(classificationDM, GeneralConstants.FAC);
        approveRequestByFacUser(classificationDM);
        makePaymentActionInUs(classificationDM);
    }

    @Test(description = "Assign Update classification Request To Supervisor - Isa User", dataProvider = "assignClassificationDP")
    public void assignUpdateClassificationRequestToSupervisorByIsa(ClassificationDM classificationDM) {
        //Create extent test to be logged in report using test case title
        test = extent.createTest(classificationDM.getTestCaseTitle());
        Log.test = test;
        Log.startTestCase(classificationDM.getTestCaseTitle());

        super.loginToApplication(GeneralConstants.UNIFIED_SOLUTION, GeneralConstants.US_APPROVED_USER, classificationDM);

        applyForUpdateClassificationService(classificationDM);
        classificationDM.setRequestNumber(requestNumber);
        assignRequestToUser(classificationDM, classificationDM.getCrmUserType());
        editRequestAndAddComments(classificationDM);
        assignRequestToSupervisor();
        deleteCrmRequests(classificationDM);
    }

    @Test(description = "Assign Update classification Request To Supervisor - Fac User", dataProvider = "reAssignClassificationDP")
    public void assignUpdateClassificationRequestToSupervisorByFac(ClassificationDM classificationDM) {
        //Create extent test to be logged in report using test case title
        test = extent.createTest(classificationDM.getTestCaseTitle());
        Log.test = test;
        Log.startTestCase(classificationDM.getTestCaseTitle());

        super.loginToApplication(GeneralConstants.UNIFIED_SOLUTION, GeneralConstants.US_APPROVED_USER, classificationDM);

        applyForUpdateClassificationService(classificationDM);
        classificationDM.setRequestNumber(requestNumber);
        assignRequestToUser(classificationDM, classificationDM.getCrmUserType());
        editRequestAndAddComments(classificationDM);
        assignRequestToSupervisor();
        deleteCrmRequests(classificationDM);
    }

    @Test(description = "Apply for Update Classification while having an ongoing National Exam Eligibility Request", dataProvider = "existClassificationDP")
    public void applyWhileHavingOngoingNationalExamRequest(ClassificationDM classificationDM) {
        //Create extent test to be logged in report using test case title
        test = extent.createTest(classificationDM.getTestCaseTitle());
        Log.test = test;
        Log.startTestCase(classificationDM.getTestCaseTitle());

        super.loginToApplication(GeneralConstants.UNIFIED_SOLUTION, GeneralConstants.US_THIRD_ONGOING_USER, classificationDM);

        applyForUpdateClassificationService(classificationDM);
    }

    public void applyForUpdateClassificationService(ClassificationDM classificationDM) {

        HomePage homePage = new HomePage(driver, ngDriver);
        String actual = homePage.navigateToServicesPage();
        Assert.assertEquals(actual, classificationDM.getExpectedMessage(), GeneralConstants.POM_EXCEPTION_ERR_MSG);

        ServicesPage servicesPage = new ServicesPage(driver, ngDriver);
        actual = servicesPage.navigateToUpdateClassificationService();
        Assert.assertEquals(actual, classificationDM.getExpectedMessage(), GeneralConstants.UI_EXCEPTION_ERR_MSG);

        ServiceDetailsPage serviceDetailsPage = new ServiceDetailsPage(driver, ngDriver);

        actual = serviceDetailsPage.validateUpdateClassificationServiceContent(classificationDM);
        Assert.assertEquals(actual, classificationDM.getExpectedMessage(), GeneralConstants.UI_EXCEPTION_ERR_MSG);

        actual = serviceDetailsPage.applyForUpdateClassificationService(classificationDM);
        Assert.assertEquals(actual, classificationDM.getExpectedMessage(), GeneralConstants.UI_EXCEPTION_ERR_MSG);

        if (!(classificationDM.getTestType().equalsIgnoreCase(GeneralConstants.TEST_CASE_METHOD_EXIST) ||
                classificationDM.getTestType().equalsIgnoreCase(GeneralConstants.TEST_CASE_METHOD_ONGOING))) {

            EducationDetailsPage educationDetailsPage = new EducationDetailsPage(driver, ngDriver);
            actual = educationDetailsPage.confirmEducationDetails(classificationDM);
            Assert.assertEquals(actual, classificationDM.getExpectedMessage(), GeneralConstants.UI_EXCEPTION_ERR_MSG);

            WorkDetailsPage workDetailsPage = new WorkDetailsPage(driver, ngDriver);
            actual = workDetailsPage.confirmWorkDetails(classificationDM);
            Assert.assertEquals(actual, classificationDM.getExpectedMessage(), GeneralConstants.UI_EXCEPTION_ERR_MSG);

            actual = serviceDetailsPage.selectReasonForUpdateClassificationService(classificationDM);
            Assert.assertEquals(actual, classificationDM.getExpectedMessage(), GeneralConstants.UI_EXCEPTION_ERR_MSG);

            ServiceSummaryPage serviceSummaryPage = new ServiceSummaryPage(driver, ngDriver);
            actual = serviceSummaryPage.approveSummary();
            Assert.assertEquals(actual, classificationDM.getExpectedMessage(), GeneralConstants.UI_EXCEPTION_ERR_MSG);

            PaymentPage paymentPage = new PaymentPage(driver, ngDriver);
            actual = paymentPage.payRequest(classificationDM);
            Assert.assertEquals(actual, classificationDM.getExpectedMessage(), GeneralConstants.UI_EXCEPTION_ERR_MSG);

            actual = homePage.navigateToRequestsPage();
            Assert.assertEquals(actual, classificationDM.getExpectedMessage(), GeneralConstants.POM_EXCEPTION_ERR_MSG);

            RequestsPage requestsPage = new RequestsPage(driver, ngDriver);
            actual = requestsPage.getActiveRequest(classificationDM);
            requestNumber = classificationDM.getRequestNumber();
            Assert.assertEquals(actual, classificationDM.getExpectedMessage(), GeneralConstants.UI_EXCEPTION_ERR_MSG);

            ApplicationReviewPage applicationReviewPage = new ApplicationReviewPage(driver, ngDriver);
            actual = applicationReviewPage.checkRequestStatusInPortal(GeneralConstants.REQUEST_SUBMITTED);
            Assert.assertEquals(actual, classificationDM.getExpectedMessage(), GeneralConstants.UI_EXCEPTION_ERR_MSG);
        }
    }

    private void assignRequestToIsaUser(ClassificationDM classificationDM, String status) {

        super.clearBrowsingData();
        super.loginToApplication(GeneralConstants.CRM, GeneralConstants.CRM_ADMIN_USER, classificationDM);

        CrmHomePage crmHomePage = new CrmHomePage(driver, ngDriver);
        String actual = crmHomePage.openRequest(classificationDM);
        Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);

        RequestDetailsPage requestDetailsPage = new RequestDetailsPage(driver, ngDriver);
        actual = requestDetailsPage.checkRequestStatusInCrm(GeneralConstants.SUBMITTED_TO_SCFHS);
        Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);

        actual = requestDetailsPage.assignRequest(classificationDM, GeneralConstants.CRM_ISA_USER);
        Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);

        super.clearBrowsingData();
        super.loginToApplication(GeneralConstants.CRM, GeneralConstants.CRM_ISA_USER, classificationDM);

        actual = crmHomePage.openRequest(classificationDM);
        Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);

        actual = requestDetailsPage.checkRequestStatusInCrm(status);
        Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);
    }

    private void assignRequestToFacUser(ClassificationDM classificationDM, String status) {

        super.clearBrowsingData();
        super.loginToApplication(GeneralConstants.CRM, GeneralConstants.CRM_ADMIN_USER, classificationDM);

        CrmHomePage crmHomePage = new CrmHomePage(driver, ngDriver);
        String actual = crmHomePage.openRequest(classificationDM);
        Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);

        RequestDetailsPage requestDetailsPage = new RequestDetailsPage(driver, ngDriver);
        actual = requestDetailsPage.checkRequestStatusInCrm(GeneralConstants.PRESENTED_FOR_REVISION);
        Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);

        actual = requestDetailsPage.assignRequest(classificationDM, GeneralConstants.CRM_FAC_USER);
        Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);

        super.clearBrowsingData();
        super.loginToApplication(GeneralConstants.CRM, GeneralConstants.CRM_FAC_USER, classificationDM);

        actual = crmHomePage.openRequest(classificationDM);
        Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);

        actual = requestDetailsPage.checkRequestStatusInCrm(status);
        Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);
    }

    private void assignRequestToUser(ClassificationDM classificationDM, String crmUserType) {

        String crmUser = "";
        String status = "";

        if (classificationDM.getTestType().equalsIgnoreCase(GeneralConstants.TEST_CASE_METHOD_RETURN) ||
                classificationDM.getTestType().equalsIgnoreCase(GeneralConstants.TEST_CASE_METHOD_ASSIGN) ||
                classificationDM.getTestType().equalsIgnoreCase(GeneralConstants.TEST_CASE_METHOD_REASSIGN)) {
            if (crmUserType.equalsIgnoreCase(GeneralConstants.ISA))
                crmUser = GeneralConstants.CRM_ISA_USER;
            else if (crmUserType.equalsIgnoreCase(GeneralConstants.FAC))
                crmUser = GeneralConstants.CRM_FAC_USER;
            status = GeneralConstants.SUBMITTED_TO_SCFHS;

        } else if (classificationDM.getTestType().equalsIgnoreCase(GeneralConstants.TEST_CASE_METHOD_APPROVE)) {
            if (crmUserType.equalsIgnoreCase(GeneralConstants.ISA)) {
                crmUser = GeneralConstants.CRM_ISA_USER;
                status = GeneralConstants.SUBMITTED_TO_SCFHS;
            } else if (crmUserType.equalsIgnoreCase(GeneralConstants.FAC)) {
                crmUser = GeneralConstants.CRM_FAC_USER;
                status = GeneralConstants.PRESENTED_FOR_REVISION;
            }
        }

        super.clearBrowsingData();
        super.loginToApplication(GeneralConstants.CRM, GeneralConstants.CRM_ADMIN_USER, classificationDM);

        CrmHomePage crmHomePage = new CrmHomePage(driver, ngDriver);
        String actual = crmHomePage.openRequest(classificationDM);
        Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);

        RequestDetailsPage requestDetailsPage = new RequestDetailsPage(driver, ngDriver);
        actual = requestDetailsPage.checkRequestStatusInCrm(status);
        Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);

        actual = requestDetailsPage.assignRequest(classificationDM, crmUser);
        Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);

        super.clearBrowsingData();
        super.loginToApplication(GeneralConstants.CRM, crmUser, classificationDM);

        actual = crmHomePage.openRequest(classificationDM);
        Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);

        actual = requestDetailsPage.checkRequestStatusInCrm(GeneralConstants.PRESENTED_FOR_REVISION);
        Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);
    }

    private void approveRequestByFacUser(ClassificationDM classificationDM) {

        CrmHomePage crmHomePage = new CrmHomePage(driver, ngDriver);

        super.clearBrowsingData();
        super.loginToApplication(GeneralConstants.CRM, GeneralConstants.CRM_FAC_USER, classificationDM);

        String actual = crmHomePage.openRequest(classificationDM);
        Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);

        RequestDetailsPage requestDetailsPage = new RequestDetailsPage(driver, ngDriver);
        actual = requestDetailsPage.approveRequest(classificationDM);
        Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);

        actual = requestDetailsPage.checkRequestStatusInCrm(GeneralConstants.PAYMENT_PENDING);
        Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);
    }

    private void assignRequestToSupervisor() {

        CrmHomePage crmHomePage = new CrmHomePage(driver, ngDriver);
        String actual = crmHomePage.navigateToCurrentOpenedRequest();
        Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);

        RequestDetailsPage requestDetailsPage = new RequestDetailsPage(driver, ngDriver);
        actual = requestDetailsPage.checkRequestStatusInCrm(GeneralConstants.PRESENTED_FOR_REVISION);
        Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);

        actual = requestDetailsPage.assignRequestToSupervisor();
        Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);

        actual = requestDetailsPage.checkRequestStatusInCrm(GeneralConstants.ASSIGNED_TO_SUPERVISOR);
        Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);
    }

    private void returnRequestByIsaOrFacUser(ClassificationDM classificationDM) {

        RequestDetailsPage requestDetailsPage = new RequestDetailsPage(driver, ngDriver);
        String actual = requestDetailsPage.markVerifiedRequestDocuments(classificationDM);
        Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);

        actual = requestDetailsPage.returnRequest(classificationDM);
        Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);

        actual = requestDetailsPage.checkRequestStatusInCrm(GeneralConstants.RETURNED_TO_THE_APPLICANT);
        Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);
    }

    private void submitMissingInformation(ClassificationDM classificationDM) {

        if (classificationDM.getUserType().equalsIgnoreCase(GeneralConstants.NEW))
            super.loginToApplication(GeneralConstants.UNIFIED_SOLUTION, GeneralConstants.NEW, classificationDM);
        else if (classificationDM.getUserType().equalsIgnoreCase(GeneralConstants.APPROVED))
            super.loginToApplication(GeneralConstants.UNIFIED_SOLUTION, GeneralConstants.US_APPROVED_USER, classificationDM);

        HomePage homePage = new HomePage(driver, ngDriver);
        String actual = homePage.navigateToRequestsPage();
        Assert.assertEquals(actual, classificationDM.getExpectedMessage(), GeneralConstants.POM_EXCEPTION_ERR_MSG);

        RequestsPage requestsPage = new RequestsPage(driver, ngDriver);
        actual = requestsPage.getActiveRequest(classificationDM);
        Assert.assertEquals(actual, classificationDM.getExpectedMessage(), GeneralConstants.UI_EXCEPTION_ERR_MSG);

        ApplicationReviewPage applicationReviewPage = new ApplicationReviewPage(driver, ngDriver);
        actual = applicationReviewPage.resubmitMissingDocs(classificationDM, GeneralConstants.REQUEST_SUBMITTED);
        Assert.assertEquals(actual, classificationDM.getExpectedMessage(), GeneralConstants.UI_EXCEPTION_ERR_MSG);
    }

    private void rejectRequestByIsaOrFacUser(ClassificationDM classificationDM, String crmUserType) {

        String crmUser = "";

        if (crmUserType.equalsIgnoreCase(GeneralConstants.ISA))
            crmUser = GeneralConstants.CRM_ISA_USER;
        else if (crmUserType.equalsIgnoreCase(GeneralConstants.FAC))
            crmUser = GeneralConstants.CRM_FAC_USER;

        super.clearBrowsingData();
        super.loginToApplication(GeneralConstants.CRM, crmUser, classificationDM);

        CrmHomePage crmHomePage = new CrmHomePage(driver, ngDriver);

        String actual = crmHomePage.openRequest(classificationDM);
        Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);

        RequestDetailsPage requestDetailsPage = new RequestDetailsPage(driver, ngDriver);
        actual = requestDetailsPage.rejectRequest(classificationDM);
        Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);

        if (classificationDM.getUserType().equalsIgnoreCase(GeneralConstants.NEW))
            actual = requestDetailsPage.checkRequestStatusInCrm(GeneralConstants.CLASSIFICATION_REJECTED);
        else if (classificationDM.getUserType().equalsIgnoreCase(GeneralConstants.APPROVED))
            actual = requestDetailsPage.checkRequestStatusInCrm(GeneralConstants.RE_CLASSIFICATION_REJECTED);

        Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);
    }

    private void checkRequestStatusInUs(ClassificationDM classificationDM) {

        if (classificationDM.getUserType().equalsIgnoreCase(GeneralConstants.NEW))
            super.loginToApplication(GeneralConstants.UNIFIED_SOLUTION, GeneralConstants.NEW, classificationDM);
        else if (classificationDM.getUserType().equalsIgnoreCase(GeneralConstants.APPROVED))
            super.loginToApplication(GeneralConstants.UNIFIED_SOLUTION, GeneralConstants.US_APPROVED_USER, classificationDM);

        HomePage homePage = new HomePage(driver, ngDriver);
        String actual = homePage.navigateToRequestsPage();
        Assert.assertEquals(actual, classificationDM.getExpectedMessage(), GeneralConstants.POM_EXCEPTION_ERR_MSG);

        RequestsPage requestsPage = new RequestsPage(driver, ngDriver);
        actual = requestsPage.getCompletedRequest(classificationDM);
        Assert.assertEquals(actual, classificationDM.getExpectedMessage(), GeneralConstants.UI_EXCEPTION_ERR_MSG);

        CompletedPage completedPage = new CompletedPage(driver, ngDriver);
        actual = completedPage.checkRequestStatusInPortal(GeneralConstants.REQUEST_REJECTED);
        Assert.assertEquals(actual, classificationDM.getExpectedMessage(), GeneralConstants.UI_EXCEPTION_ERR_MSG);
    }

    private void markVerifiedDocuments(ClassificationDM classificationDM) {

        RequestDetailsPage requestDetailsPage = new RequestDetailsPage(driver, ngDriver);
        String actual = requestDetailsPage.markVerifiedRequestDocuments(classificationDM);
        Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);
    }

    private void editRequestAndAddComments(ClassificationDM classificationDM) {

        RequestDetailsPage requestDetailsPage = new RequestDetailsPage(driver, ngDriver);
        String actual = requestDetailsPage.editRequestAndAddComment(classificationDM);
        Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);
    }

    private void makePaymentActionInUs(ClassificationDM classificationDM) {

        super.loginToApplication(GeneralConstants.UNIFIED_SOLUTION, GeneralConstants.US_APPROVED_USER, classificationDM);

        HomePage homePage = new HomePage(driver, ngDriver);
        String actual = homePage.navigateToRequestsPage();
        Assert.assertEquals(actual, classificationDM.getExpectedMessage(), GeneralConstants.POM_EXCEPTION_ERR_MSG);

        RequestsPage requestsPage = new RequestsPage(driver, ngDriver);
        actual = requestsPage.takePaymentAction(classificationDM);
        Assert.assertEquals(actual, classificationDM.getExpectedMessage(), GeneralConstants.UI_EXCEPTION_ERR_MSG);

        LastPaymentPage lastPaymentPage = new LastPaymentPage(driver, ngDriver);
        actual = lastPaymentPage.makeLastPayment(classificationDM);
        Assert.assertEquals(actual, classificationDM.getExpectedMessage(), GeneralConstants.UI_EXCEPTION_ERR_MSG);

        CompletedPage completedPage = new CompletedPage(driver, ngDriver);
        actual = completedPage.checkRequestStatusInPortal(GeneralConstants.CLASSIFICATION_REQUEST_ISSUED);
        Assert.assertEquals(actual, classificationDM.getExpectedMessage(), GeneralConstants.UI_EXCEPTION_ERR_MSG);
    }

    public void deleteCrmRequests(ClassificationDM classificationDM) {
        //Create extent test to be logged in report using test case title

        super.clearBrowsingData();
        super.loginToApplication(GeneralConstants.CRM, GeneralConstants.CRM_ADMIN_USER, classificationDM);

        CrmHomePage crmHomePage = new CrmHomePage(driver, ngDriver);
        String actual = crmHomePage.openRequest(classificationDM);
        Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);

        RequestDetailsPage requestDetailsPage = new RequestDetailsPage(driver, ngDriver);
        actual = requestDetailsPage.deletePreviousRequest(classificationDM);
        Assert.assertEquals(actual, GeneralConstants.SUCCESS, GeneralConstants.POM_EXCEPTION_ERR_MSG);

    }

    @DataProvider(name = "checkClassificationDP")
    public Object[][] checkClassificationDP() {
        Object[][] DP = new Object[checkTestData.size()][1];
        for (int i = 0; i < checkTestData.size(); i++)
            DP[i][0] = checkTestData.get(i);

        return DP;
    }

    @DataProvider(name = "onGoingClassificationDP")
    public Object[][] onGoingClassificationDP() {
        Object[][] DP = new Object[onGoingTestData.size()][1];
        for (int i = 0; i < onGoingTestData.size(); i++)
            DP[i][0] = onGoingTestData.get(i);

        return DP;
    }

    @DataProvider(name = "returnClassificationDP")
    public Object[][] returnClassificationDP() {
        Object[][] DP = new Object[returnTestData.size()][1];
        for (int i = 0; i < returnTestData.size(); i++)
            DP[i][0] = returnTestData.get(i);

        return DP;
    }

    @DataProvider(name = "existClassificationDP")
    public Object[][] existClassificationDP() {
        Object[][] DP = new Object[existTestData.size()][1];
        for (int i = 0; i < existTestData.size(); i++)
            DP[i][0] = existTestData.get(i);

        return DP;
    }

    @DataProvider(name = "assignClassificationDP")
    public Object[][] assignClassificationDP() {
        Object[][] DP = new Object[assignTestData.size()][1];
        for (int i = 0; i < assignTestData.size(); i++)
            DP[i][0] = assignTestData.get(i);

        return DP;
    }

    @DataProvider(name = "reAssignClassificationDP")
    public Object[][] reAssignClassificationDP() {
        Object[][] DP = new Object[reAssignTestData.size()][1];
        for (int i = 0; i < reAssignTestData.size(); i++)
            DP[i][0] = reAssignTestData.get(i);

        return DP;
    }

    @DataProvider(name = "approveClassificationDP")
    public Object[][] approveClassificationDP() {
        Object[][] DP = new Object[approveTestData.size()][1];
        for (int i = 0; i < approveTestData.size(); i++)
            DP[i][0] = approveTestData.get(i);

        return DP;
    }

    @BeforeClass
    public void updateClassificationServiceTD() {

        ArrayList<ArrayList<Object>> resultArray = provideTestData("updateClassificationService");

        for (int i = 0; i < resultArray.size(); i++) {
            ClassificationDM classificationDM = new ClassificationDM();

            // fill Classification data model.
            classificationDM.setTestCaseTitle(resultArray.get(i).get(ClassificationExcelIndices.TEST_CASE_TITLE_INDEX).toString());
            classificationDM.setTestScope(resultArray.get(i).get(ClassificationExcelIndices.TEST_CASE_TITLE_INDEX).toString());
            classificationDM.setExpectedMessage(resultArray.get(i).get(ClassificationExcelIndices.TEST_EXPECTED_MESSAGE).toString());
            classificationDM.setTestType(resultArray.get(i).get(ClassificationExcelIndices.TEST_TYPE_INDEX).toString());
            classificationDM.setSuccessMessage(resultArray.get(i).get(ClassificationExcelIndices.SUCCESS_MESSAGE_INDEX).toString());
            classificationDM.setErrorMessage(resultArray.get(i).get(ClassificationExcelIndices.ERROR_MESSAGE_INDEX).toString());
            classificationDM.setUserType(resultArray.get(i).get(ClassificationExcelIndices.USER_TYPE).toString());
            classificationDM.setUserEmail(resultArray.get(i).get(ClassificationExcelIndices.USER_EMAIL).toString());
            classificationDM.setPassword(resultArray.get(i).get(ClassificationExcelIndices.PASSWORD).toString());
            classificationDM.setRequestNumber(resultArray.get(i).get(ClassificationExcelIndices.REQUEST_NUMBER).toString());
            classificationDM.setAdminFee(resultArray.get(i).get(ClassificationExcelIndices.ADMIN_FEE).toString());
            classificationDM.setTotalAmount(resultArray.get(i).get(ClassificationExcelIndices.TOTAL_AMOUNT).toString());
            classificationDM.setServiceDescription(resultArray.get(i).get(ClassificationExcelIndices.SERVICE_DESCRIPTION).toString());
            classificationDM.setServiceRequirements(resultArray.get(i).get(ClassificationExcelIndices.SERVICE_REQUIREMENTS).toString());
            classificationDM.setServiceProcess(resultArray.get(i).get(ClassificationExcelIndices.SERVICE_PROCESS).toString());
            classificationDM.setProfession(resultArray.get(i).get(ClassificationExcelIndices.PROFESSION).toString());
            classificationDM.setRank(resultArray.get(i).get(ClassificationExcelIndices.RANK).toString());
            classificationDM.setTracks(resultArray.get(i).get(ClassificationExcelIndices.TRACKS).toString());
            classificationDM.setAdministrationFees(resultArray.get(i).get(ClassificationExcelIndices.ADMINISTRATION_FEES).toString());
            classificationDM.setServiceFees(resultArray.get(i).get(ClassificationExcelIndices.SERVICE_FEES).toString());
            classificationDM.setTotalFees(resultArray.get(i).get(ClassificationExcelIndices.TOTAL_FEES).toString());
            classificationDM.setProfessionPractice(resultArray.get(i).get(ClassificationExcelIndices.PROFESSION_PRACTICE).toString());
            classificationDM.setQualifications(resultArray.get(i).get(ClassificationExcelIndices.QUALIFICATIONS).toString());
            classificationDM.setQualificationCountry(resultArray.get(i).get(ClassificationExcelIndices.QUALIFICATION_COUNTRY).toString());
            classificationDM.setQualificationAwardingAuthority(resultArray.get(i).get(ClassificationExcelIndices.QUALIFICATION_AWARDING_AUTHORITY).toString());
            classificationDM.setQualificationDegree(resultArray.get(i).get(ClassificationExcelIndices.QUALIFICATION_DEGREE).toString());
            classificationDM.setQualificationTitle(resultArray.get(i).get(ClassificationExcelIndices.QUALIFICATION_TITLE).toString());
            classificationDM.setPeriodOfStudy(resultArray.get(i).get(ClassificationExcelIndices.PERIOD_OF_STUDY).toString());
            classificationDM.setFilename(resultArray.get(i).get(ClassificationExcelIndices.FILENAME).toString());
            classificationDM.setCountryOfEmployment(resultArray.get(i).get(ClassificationExcelIndices.COUNTRY_OF_EMPLOYMENT).toString());
            classificationDM.setCityOfEmployment(resultArray.get(i).get(ClassificationExcelIndices.CITY_OF_EMPLOYMENT).toString());
            classificationDM.setSectorType(resultArray.get(i).get(ClassificationExcelIndices.SECTOR_TYPE).toString());
            classificationDM.setInstituation(resultArray.get(i).get(ClassificationExcelIndices.INSTITUATION).toString());
            classificationDM.setSpeciality(resultArray.get(i).get(ClassificationExcelIndices.SPECIALITY).toString());
            classificationDM.setJobTitle(resultArray.get(i).get(ClassificationExcelIndices.JOB_TITLE).toString());
            classificationDM.setDescription(resultArray.get(i).get(ClassificationExcelIndices.DESCRIPTION).toString());
            classificationDM.setCountry(resultArray.get(i).get(ClassificationExcelIndices.COUNTRY).toString());
            classificationDM.setAuthority(resultArray.get(i).get(ClassificationExcelIndices.AUTHORITY).toString());
            classificationDM.setVerificationReferenceNumber(resultArray.get(i).get(ClassificationExcelIndices.VERIFICATION_REFERENCE_NUMBER).toString());
            classificationDM.setProfessionalField(resultArray.get(i).get(ClassificationExcelIndices.PROFESSIONAL_FIELD).toString());
            classificationDM.setSpecialityMedicalField(resultArray.get(i).get(ClassificationExcelIndices.SPECIALITY_MEDICAL_FIELD).toString());
            classificationDM.setQualification(resultArray.get(i).get(ClassificationExcelIndices.QUALIFICATION).toString());
            classificationDM.setPassportNumber(resultArray.get(i).get(ClassificationExcelIndices.PASSPORT_NUMBER).toString());
            classificationDM.setPassportCountry(resultArray.get(i).get(ClassificationExcelIndices.PASSPORT_COUNTRY).toString());
            classificationDM.setAssignedTo(resultArray.get(i).get(ClassificationExcelIndices.ASSIGNED_TO).toString());
            classificationDM.setReasonForReturn(resultArray.get(i).get(ClassificationExcelIndices.REASON_FOR_RETURN).toString());
            classificationDM.setReasonForReject(resultArray.get(i).get(ClassificationExcelIndices.REASON_FOR_REJECT).toString());
            classificationDM.setReasonForApproval(resultArray.get(i).get(ClassificationExcelIndices.REASON_FOR_APPROVAL).toString());
            classificationDM.setServiceFee(resultArray.get(i).get(ClassificationExcelIndices.SERVICE_FEE).toString());
            classificationDM.setRegistrationAdminFee(resultArray.get(i).get(ClassificationExcelIndices.REGISTRATION_ADMIN_FEE).toString());
            classificationDM.setRegistrationServiceFee(resultArray.get(i).get(ClassificationExcelIndices.REGISTRATION_SERVICE_FEE).toString());
            classificationDM.setCrmUserType(resultArray.get(i).get(ClassificationExcelIndices.CRM_USER_TYPE).toString());
            classificationDM.setUpdateClassificationReason(resultArray.get(i).get(ClassificationExcelIndices.UPDATE_CLASSIFICATION_REASON).toString());
            classificationDM.setDetailedReason(resultArray.get(i).get(ClassificationExcelIndices.DETAILED_REASON).toString());
            classificationDM.setOtherDocuments(resultArray.get(i).get(ClassificationExcelIndices.OTHER_DOCUMENTS).toString());

            if (resultArray.get(i).get(ClassificationExcelIndices.TEST_TYPE_INDEX).toString()
                    .equalsIgnoreCase(GeneralConstants.TEST_CASE_METHOD_CHECK))
                checkTestData.add(classificationDM);
            else if (resultArray.get(i).get(ClassificationExcelIndices.TEST_TYPE_INDEX).toString()
                    .equalsIgnoreCase(GeneralConstants.TEST_CASE_METHOD_ONGOING))
                onGoingTestData.add(classificationDM);
            else if (resultArray.get(i).get(ClassificationExcelIndices.TEST_TYPE_INDEX).toString()
                    .equalsIgnoreCase(GeneralConstants.TEST_CASE_METHOD_RETURN))
                returnTestData.add(classificationDM);
            else if (resultArray.get(i).get(ClassificationExcelIndices.TEST_TYPE_INDEX).toString()
                    .equalsIgnoreCase(GeneralConstants.TEST_CASE_METHOD_EXIST))
                existTestData.add(classificationDM);
            else if (resultArray.get(i).get(ClassificationExcelIndices.TEST_TYPE_INDEX).toString()
                    .equalsIgnoreCase(GeneralConstants.TEST_CASE_METHOD_ASSIGN))
                assignTestData.add(classificationDM);
            else if (resultArray.get(i).get(ClassificationExcelIndices.TEST_TYPE_INDEX).toString()
                    .equalsIgnoreCase(GeneralConstants.TEST_CASE_METHOD_REASSIGN))
                reAssignTestData.add(classificationDM);
            else if (resultArray.get(i).get(ClassificationExcelIndices.TEST_TYPE_INDEX).toString()
                    .equalsIgnoreCase(GeneralConstants.TEST_CASE_METHOD_APPROVE))
                approveTestData.add(classificationDM);
        }
    }
}