package io.appium.android.apis.tests;

import io.appium.android.apis.constants.GeneralConstants;
import io.appium.android.apis.constants.excelIndices.AlarmExcelIndices;
import io.appium.android.apis.dataModels.AlarmDM;
import io.appium.android.apis.pages.AlarmControllerPage;
import io.appium.android.apis.pages.AlarmPage;
import io.appium.android.apis.pages.AppPage;
import io.appium.android.apis.pages.HomePage;
import io.appium.android.apis.utils.Log;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import java.util.ArrayList;

public class AlarmTests extends BaseTest {
    ArrayList checkTestData = new ArrayList();

    @Test(description = "Setting One Shot Alarm", dataProvider = "checkAlarmDP")
    public void setOneShotAlarm(AlarmDM alarmDM) {
        //Create extent test to be logged in report using test case title
        test = extent.createTest(alarmDM.getTestCaseTitle());
        Log.test = test;
        Log.startTestCase(alarmDM.getTestCaseTitle());

        String actual = "";

        homepage = new HomePage(driver);
        homepage.selectSpecificItem(alarmDM);
        AppPage appPage = new AppPage(driver);
        appPage.selectSpecificItem(alarmDM);
        AlarmPage alarmPage = new AlarmPage(driver);
        alarmPage.navigateToAlarmController(alarmDM);
        AlarmControllerPage alarmControllerPage = new AlarmControllerPage(driver);
        actual = alarmControllerPage.setOneShotAlarm(alarmDM);
        Assert.assertEquals(actual, alarmDM.getSuccessMessage(), GeneralConstants.UI_EXCEPTION_ERR_MSG);
    }

    @DataProvider(name = "checkAlarmDP")
    public Object[][] checkAlarmDP() {
        Object[][] DP = new Object[checkTestData.size()][1];
        for (int i = 0; i < checkTestData.size(); i++)
            DP[i][0] = checkTestData.get(i);

        return DP;
    }

    @BeforeClass
    public void alarmTD() {

        ArrayList<ArrayList<Object>> resultArray = provideTestData("alarm");

        for (int i = 0; i < resultArray.size(); i++) {
            AlarmDM alarmDM = new AlarmDM();

            // fill Alarm data model.
            alarmDM.setTestCaseTitle(resultArray.get(i).get(AlarmExcelIndices.TEST_CASE_TITLE_INDEX).toString());
            alarmDM.setTestScope(resultArray.get(i).get(AlarmExcelIndices.TEST_SCOPE_INDEX).toString());
            alarmDM.setExpectedMessage(resultArray.get(i).get(AlarmExcelIndices.TEST_EXPECTED_MESSAGE).toString());
            alarmDM.setTestType(resultArray.get(i).get(AlarmExcelIndices.TEST_TYPE_INDEX).toString());
            alarmDM.setSuccessMessage(resultArray.get(i).get(AlarmExcelIndices.SUCCESS_MESSAGE_INDEX).toString());
            alarmDM.setErrorMessage(resultArray.get(i).get(AlarmExcelIndices.ERROR_MESSAGE_INDEX).toString());
            alarmDM.setScenario(resultArray.get(i).get(AlarmExcelIndices.SCENARIO).toString());
            alarmDM.setOperation(resultArray.get(i).get(AlarmExcelIndices.OPERATION).toString());

            if (resultArray.get(i).get(AlarmExcelIndices.TEST_TYPE_INDEX).toString()
                    .equalsIgnoreCase(GeneralConstants.TEST_CASE_METHOD_CHECK))
                checkTestData.add(alarmDM);
        }
    }
}