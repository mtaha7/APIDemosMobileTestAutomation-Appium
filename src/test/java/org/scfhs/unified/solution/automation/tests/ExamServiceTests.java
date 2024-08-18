package org.scfhs.unified.solution.automation.tests;

import org.scfhs.unified.solution.automation.constants.GeneralConstants;
import org.scfhs.unified.solution.automation.constants.excelIndices.ExamExcelIndices;
import org.scfhs.unified.solution.automation.dataModels.ExamDM;
import org.scfhs.unified.solution.automation.dataModels.MainDataModel;
import org.scfhs.unified.solution.automation.pages.us.HomePage;
import org.scfhs.unified.solution.automation.pages.us.PaymentPage;
import org.scfhs.unified.solution.automation.pages.us.RequestsPage;
import org.scfhs.unified.solution.automation.pages.us.ServicesPage;
import org.scfhs.unified.solution.automation.pages.us.registration.*;
import org.scfhs.unified.solution.automation.utils.Log;
import org.testng.Assert;
import org.testng.annotations.*;

import java.util.ArrayList;

public class ExamServiceTests extends BaseTest {
    ArrayList addTestData = new ArrayList();
    @Test(description = "Apply for National Exam Service", dataProvider = "addExamDP", dependsOnMethods = "org.scfhs.unified.solution.automation.tests.SignUpTests.signUpForNewAccount")
    public void applyForNationalExamService(ExamDM examDM) {
        //Create extent test to be logged in report using test case title
        test = extent.createTest(examDM.getTestCaseTitle());
        Log.test = test;
        Log.startTestCase(examDM.getTestCaseTitle());

        HomePage homePage = new HomePage(driver, ngDriver);
        String actual = homePage.navigateToServicesPage();
        Assert.assertEquals(actual, examDM.getExpectedMessage(), GeneralConstants.POM_EXCEPTION_ERR_MSG);

        ServicesPage servicesPage = new ServicesPage(driver, ngDriver);
        actual = servicesPage.navigateToNationalExamEligibilityService();
        Assert.assertEquals(actual, examDM.getExpectedMessage(), GeneralConstants.UI_EXCEPTION_ERR_MSG);

        ServiceDetailsPage serviceDetailsPage = new ServiceDetailsPage(driver, ngDriver);

        actual = serviceDetailsPage.validateNationalExamServiceContent(examDM);
        Assert.assertEquals(actual, examDM.getExpectedMessage(), GeneralConstants.UI_EXCEPTION_ERR_MSG);

        actual = serviceDetailsPage.applyForNationalExamService(examDM);
        Assert.assertEquals(actual, examDM.getExpectedMessage(), GeneralConstants.UI_EXCEPTION_ERR_MSG);

        ServiceSummaryPage serviceSummaryPage = new ServiceSummaryPage(driver, ngDriver);
        actual = serviceSummaryPage.approveSummary();
        Assert.assertEquals(actual, examDM.getExpectedMessage(), GeneralConstants.UI_EXCEPTION_ERR_MSG);

        PaymentPage paymentPage = new PaymentPage(driver, ngDriver);
        actual = paymentPage.payRequest(examDM);
        Assert.assertEquals(actual, examDM.getExpectedMessage(), GeneralConstants.UI_EXCEPTION_ERR_MSG);

        actual = homePage.navigateToRequestsPage();
        Assert.assertEquals(actual, examDM.getExpectedMessage(), GeneralConstants.POM_EXCEPTION_ERR_MSG);

        RequestsPage requestsPage = new RequestsPage(driver, ngDriver);
        actual = requestsPage.getActiveRequest(examDM);
        Assert.assertEquals(actual, examDM.getExpectedMessage(), GeneralConstants.UI_EXCEPTION_ERR_MSG);

        ApplicationReviewPage applicationReviewPage = new ApplicationReviewPage(driver, ngDriver);
        actual = applicationReviewPage.checkRequestStatusInPortal(GeneralConstants.IN_REVIEW);
        Assert.assertEquals(actual, examDM.getExpectedMessage(), GeneralConstants.UI_EXCEPTION_ERR_MSG);
    }
    @DataProvider(name = "addExamDP")
    public Object[][] addExamDP() {
        Object[][] DP = new Object[addTestData.size()][1];
        for (int i = 0; i < addTestData.size(); i++)
            DP[i][0] = addTestData.get(i);

        return DP;
    }

    @BeforeClass
    public void examServiceTD() {

        ArrayList<ArrayList<Object>> resultArray = provideTestData("examService");

        for (int i = 0; i < resultArray.size(); i++) {
            ExamDM examDM = new ExamDM();

            // fill Exam data model.
            examDM.setTestCaseTitle(resultArray.get(i).get(ExamExcelIndices.TEST_CASE_TITLE_INDEX).toString());
            examDM.setTestScope(resultArray.get(i).get(ExamExcelIndices.TEST_CASE_TITLE_INDEX).toString());
            examDM.setExpectedMessage(resultArray.get(i).get(ExamExcelIndices.TEST_EXPECTED_MESSAGE).toString());
            examDM.setTestType(resultArray.get(i).get(ExamExcelIndices.TEST_TYPE_INDEX).toString());
            examDM.setSuccessMessage(resultArray.get(i).get(ExamExcelIndices.SUCCESS_MESSAGE_INDEX).toString());
            examDM.setErrorMessage(resultArray.get(i).get(ExamExcelIndices.ERROR_MESSAGE_INDEX).toString());
            examDM.setUserType(resultArray.get(i).get(ExamExcelIndices.USER_TYPE).toString());
            examDM.setUserEmail(resultArray.get(i).get(ExamExcelIndices.USER_EMAIL).toString());
            examDM.setPassword(resultArray.get(i).get(ExamExcelIndices.PASSWORD).toString());
            examDM.setRequestNumber(resultArray.get(i).get(ExamExcelIndices.REQUEST_NUMBER).toString());
            examDM.setAdminFee(resultArray.get(i).get(ExamExcelIndices.ADMIN_FEE).toString());
            examDM.setTotalAmount(resultArray.get(i).get(ExamExcelIndices.TOTAL_AMOUNT).toString());
            examDM.setServiceDescription(resultArray.get(i).get(ExamExcelIndices.SERVICE_DESCRIPTION).toString());
            examDM.setServiceRequirements(resultArray.get(i).get(ExamExcelIndices.SERVICE_REQUIREMENTS).toString());
            examDM.setServiceProcess(resultArray.get(i).get(ExamExcelIndices.SERVICE_PROCESS).toString());
            examDM.setServiceFees(resultArray.get(i).get(ExamExcelIndices.SERVICE_FEES).toString());
            examDM.setApplicantType(resultArray.get(i).get(ExamExcelIndices.APPLICANT_TYPE).toString());
            examDM.setProfessionalField(resultArray.get(i).get(ExamExcelIndices.PROFESSIONAL_FIELD).toString());
            examDM.setExamCode(resultArray.get(i).get(ExamExcelIndices.EXAM_CODE).toString());
            examDM.setInternshipCountry(resultArray.get(i).get(ExamExcelIndices.INTERNSHIP_COUNTRY).toString());
            examDM.setInternshipCity(resultArray.get(i).get(ExamExcelIndices.INTERNSHIP_CITY).toString());
            examDM.setInternshipUniversity(resultArray.get(i).get(ExamExcelIndices.INTERNSHIP_UNIVERSITY).toString());
            examDM.setQualificationCountry(resultArray.get(i).get(ExamExcelIndices.QUALIFICATION_COUNTRY).toString());
            examDM.setQualificationCity(resultArray.get(i).get(ExamExcelIndices.QUALIFICATION_CITY).toString());
            examDM.setQualificationUniversity(resultArray.get(i).get(ExamExcelIndices.QUALIFICATION_UNIVERSITY).toString());
            examDM.setFilename(resultArray.get(i).get(ExamExcelIndices.FILENAME).toString());

            if (resultArray.get(i).get(ExamExcelIndices.TEST_TYPE_INDEX).toString()
                    .equalsIgnoreCase(GeneralConstants.TEST_CASE_METHOD_ADD))
                addTestData.add(examDM);
        }
    }
}