package org.training.tracking.system.automation.tests;

import org.scfhs.unified.solution.automation.constants.GeneralConstants;
import org.scfhs.unified.solution.automation.constants.excelIndices.TrainingExcelIndices;
import org.scfhs.unified.solution.automation.dataModels.TrainingDM;
import org.scfhs.unified.solution.automation.pages.tts.AssessmentPage;
import org.scfhs.unified.solution.automation.pages.tts.CenterPage;
import org.scfhs.unified.solution.automation.pages.tts.ProgramPage;
import org.scfhs.unified.solution.automation.pages.tts.TtsHomePage;
import org.scfhs.unified.solution.automation.pages.us.HomePage;
import org.scfhs.unified.solution.automation.pages.us.ProgramDirectorPage;
import org.scfhs.unified.solution.automation.tests.BaseTest;
import org.scfhs.unified.solution.automation.utils.Log;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.util.ArrayList;

public class TrainingTests extends BaseTest {
    ArrayList addTestData = new ArrayList();
    @Test(description = "Adding New Program", dataProvider = "addProgramDP")
    public void addNewProgram(TrainingDM trainingDM) {
        //Create extent test to be logged in report using test case title
        test = extent.createTest(trainingDM.getTestCaseTitle());
        Log.test = test;
        Log.startTestCase(trainingDM.getTestCaseTitle());

        String actual = "";

//        super.loginToApplication(GeneralConstants.TTS, GeneralConstants.TTS_ADMIN_USER, trainingDM);
//
//        TtsHomePage ttsHomePage = new TtsHomePage(driver, ngDriver);
//        actual = ttsHomePage.navigateToAddNewProgram();
//        Assert.assertEquals(actual, trainingDM.getExpectedMessage(), GeneralConstants.POM_EXCEPTION_ERR_MSG);
//
//        ProgramPage programPage = new ProgramPage(driver, ngDriver);
//        actual = programPage.addNewProgram(trainingDM);
//        Assert.assertEquals(actual, trainingDM.getExpectedMessage(), GeneralConstants.UI_EXCEPTION_ERR_MSG);
//
//        actual = ttsHomePage.navigateToAssessments();
//        Assert.assertEquals(actual, trainingDM.getExpectedMessage(), GeneralConstants.POM_EXCEPTION_ERR_MSG);
//
//        AssessmentPage assessmentPage = new AssessmentPage(driver, ngDriver);
//        actual = assessmentPage.addNewAssessment(trainingDM);
//        Assert.assertEquals(actual, trainingDM.getExpectedMessage(), GeneralConstants.POM_EXCEPTION_ERR_MSG);
//
//        actual = ttsHomePage.navigateToCenterProfileList();
//        Assert.assertEquals(actual, trainingDM.getExpectedMessage(), GeneralConstants.POM_EXCEPTION_ERR_MSG);
//
//        CenterPage centerPage = new CenterPage(driver, ngDriver);
//        actual = centerPage.assignProgramDirector(trainingDM);
//        Assert.assertEquals(actual, trainingDM.getExpectedMessage(), GeneralConstants.POM_EXCEPTION_ERR_MSG);

        super.loginToApplication(GeneralConstants.UNIFIED_SOLUTION, GeneralConstants.TTS_PD_USER, trainingDM);

        HomePage homePage = new HomePage(driver, ngDriver);
        actual = homePage.navigateToProgramDirectorPage();
        Assert.assertEquals(actual, trainingDM.getExpectedMessage(), GeneralConstants.POM_EXCEPTION_ERR_MSG);

        ProgramDirectorPage programDirectorPage = new ProgramDirectorPage(driver, ngDriver);
//        actual = programDirectorPage.addTrainer(trainingDM);
//        Assert.assertEquals(actual, trainingDM.getExpectedMessage(), GeneralConstants.POM_EXCEPTION_ERR_MSG);

        actual = programDirectorPage.addSchedule(trainingDM);
        Assert.assertEquals(actual, trainingDM.getExpectedMessage(), GeneralConstants.POM_EXCEPTION_ERR_MSG);

    }
    @DataProvider(name = "addProgramDP")
    public Object[][] addProgramDP() {
        Object[][] DP = new Object[addTestData.size()][1];
        for (int i = 0; i < addTestData.size(); i++)
            DP[i][0] = addTestData.get(i);

        return DP;
    }

    @BeforeClass
    public void trainingTD() {

        ArrayList<ArrayList<Object>> resultArray = provideTestData("training");

        for (int i = 0; i < resultArray.size(); i++) {
            TrainingDM trainingDM = new TrainingDM();

            // fill Training Data model.
            trainingDM.setTestCaseTitle(resultArray.get(i).get(TrainingExcelIndices.TEST_CASE_TITLE_INDEX).toString());
            trainingDM.setTestScope(resultArray.get(i).get(TrainingExcelIndices.TEST_CASE_TITLE_INDEX).toString());
            trainingDM.setExpectedMessage(resultArray.get(i).get(TrainingExcelIndices.TEST_EXPECTED_MESSAGE).toString());
            trainingDM.setTestType(resultArray.get(i).get(TrainingExcelIndices.TEST_TYPE_INDEX).toString());
            trainingDM.setSuccessMessage(resultArray.get(i).get(TrainingExcelIndices.SUCCESS_MESSAGE_INDEX).toString());
            trainingDM.setErrorMessage(resultArray.get(i).get(TrainingExcelIndices.ERROR_MESSAGE_INDEX).toString());
            trainingDM.setUserType(resultArray.get(i).get(TrainingExcelIndices.USER_TYPE).toString());
            trainingDM.setUserEmail(resultArray.get(i).get(TrainingExcelIndices.USER_EMAIL).toString());
            trainingDM.setPassword(resultArray.get(i).get(TrainingExcelIndices.PASSWORD).toString());
            trainingDM.setRequestNumber(resultArray.get(i).get(TrainingExcelIndices.REQUEST_NUMBER).toString());
            trainingDM.setAdminFee(resultArray.get(i).get(TrainingExcelIndices.ADMIN_FEE).toString());
            trainingDM.setTotalAmount(resultArray.get(i).get(TrainingExcelIndices.TOTAL_AMOUNT).toString());
            trainingDM.setProgramCode(resultArray.get(i).get(TrainingExcelIndices.PROGRAM_CODE).toString());
            trainingDM.setProgramEnglishName(resultArray.get(i).get(TrainingExcelIndices.PROGRAM_ENGLISH_NAME).toString());
            trainingDM.setProgramArabicName(resultArray.get(i).get(TrainingExcelIndices.PROGRAM_ARABIC_NAME).toString());
            trainingDM.setCertificateType(resultArray.get(i).get(TrainingExcelIndices.CERTIFICATE_TYPE).toString());
            trainingDM.setProfessionalField(resultArray.get(i).get(TrainingExcelIndices.PROFESSIONAL_FIELD).toString());
            trainingDM.setProgramStartDate(resultArray.get(i).get(TrainingExcelIndices.PROGRAM_START_DATE).toString());
            trainingDM.setProgramDuration(resultArray.get(i).get(TrainingExcelIndices.PROGRAM_DURATION).toString());
            trainingDM.setSaudiFees(resultArray.get(i).get(TrainingExcelIndices.SAUDI_FEES).toString());
            trainingDM.setNonSaudiFees(resultArray.get(i).get(TrainingExcelIndices.NON_SAUDI_FEES).toString());
            trainingDM.setWeeksPerBlock(resultArray.get(i).get(TrainingExcelIndices.WEEKS_PER_BLOCK).toString());
            trainingDM.setRotation(resultArray.get(i).get(TrainingExcelIndices.ROTATION).toString());
            trainingDM.setNumberOfBlocks(resultArray.get(i).get(TrainingExcelIndices.NUMBER_OF_BLOCKS).toString());
            trainingDM.setPromotionCriteria(resultArray.get(i).get(TrainingExcelIndices.PROMOTION_CRITERIA).toString());
            trainingDM.setCount(resultArray.get(i).get(TrainingExcelIndices.COUNT).toString());
            trainingDM.setAssessmentType(resultArray.get(i).get(TrainingExcelIndices.ASSESSMENT_TYPE).toString());
            trainingDM.setAssessmentTitle(resultArray.get(i).get(TrainingExcelIndices.ASSESSMENT_TITLE).toString());
            trainingDM.setLevel(resultArray.get(i).get(TrainingExcelIndices.LEVEL).toString());
            trainingDM.setAssessmentDescription(resultArray.get(i).get(TrainingExcelIndices.ASSESSMENT_DESCRIPTION).toString());
            trainingDM.setSectionOwner(resultArray.get(i).get(TrainingExcelIndices.SECTION_OWNER).toString());
            trainingDM.setSectionTitle(resultArray.get(i).get(TrainingExcelIndices.SECTION_TITLE).toString());
            trainingDM.setSectionDescription(resultArray.get(i).get(TrainingExcelIndices.SECTION_DESCRIPTION).toString());
            trainingDM.setQuestion(resultArray.get(i).get(TrainingExcelIndices.QUESTION).toString());
            trainingDM.setQuestionType(resultArray.get(i).get(TrainingExcelIndices.QUESTION_TYPE).toString());
            trainingDM.setSelectionType(resultArray.get(i).get(TrainingExcelIndices.SELECTION_TYPE).toString());
            trainingDM.setQuestionHint(resultArray.get(i).get(TrainingExcelIndices.QUESTION_HINT).toString());
            trainingDM.setQuestionLabel(resultArray.get(i).get(TrainingExcelIndices.QUESTION_LABEL).toString());
            trainingDM.setQuestionList(resultArray.get(i).get(TrainingExcelIndices.QUESTION_LIST).toString());
            trainingDM.setCenterName(resultArray.get(i).get(TrainingExcelIndices.CENTER_NAME).toString());
            trainingDM.setProgramName(resultArray.get(i).get(TrainingExcelIndices.PROGRAM_NAME).toString());
            trainingDM.setAssignedRotations(resultArray.get(i).get(TrainingExcelIndices.ASSIGNED_ROTATIONS).toString());
            trainingDM.setTrainerName(resultArray.get(i).get(TrainingExcelIndices.TRAINER_NAME).toString());


            if (resultArray.get(i).get(TrainingExcelIndices.TEST_TYPE_INDEX).toString()
                    .equalsIgnoreCase(GeneralConstants.TEST_CASE_METHOD_ADD))
                addTestData.add(trainingDM);
        }
    }
}