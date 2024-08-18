package org.scfhs.unified.solution.automation.tests;

import com.jayway.jsonpath.JsonPath;
import io.restassured.http.ContentType;
import org.apache.commons.io.FileUtils;
import org.json.simple.JSONObject;
import org.scfhs.unified.solution.automation.constants.GeneralConstants;
import org.scfhs.unified.solution.automation.utils.FilesHandler;
import org.scfhs.unified.solution.automation.utils.Log;
import org.scfhs.unified.solution.automation.utils.PropertiesFilesHandler;
import org.testng.annotations.Test;
import java.io.File;
import java.util.Properties;
import static io.restassured.RestAssured.baseURI;
import static io.restassured.RestAssured.given;

public class TestApi {


    @Test(description = "Testing Api", enabled = false)
    public void apiTesting() {

        PropertiesFilesHandler propHandler = new PropertiesFilesHandler();
        Properties testDataConfigsProps = propHandler.loadPropertiesFile(GeneralConstants.TEST_DATA_CONFIG_FILE_NAME);
        String apiBody = testDataConfigsProps.getProperty(GeneralConstants.API_BODY);

        File body = new File(apiBody);
        String jsonObject = FilesHandler.convertFileToString(body);


        jsonObject = JsonPath.parse(jsonObject).
                set("$.email", "Kayd").
                jsonString();
        Log.info("API Body is : " + jsonObject);
    }

    @Test(description = "Testing Automation Api", enabled = true)
    public void apiAutomationTesting() {

        PropertiesFilesHandler propHandler = new PropertiesFilesHandler();
        Properties generalConfigsProps = propHandler.loadPropertiesFile(GeneralConstants.GENERAL_CONFIG_FILE_NAME);

        baseURI = generalConfigsProps.getProperty(GeneralConstants.API_URL);
        given().
                accept(ContentType.JSON).
                auth().basic(GeneralConstants.API_USERNAME, GeneralConstants.API_PASSWORD).
                queryParam(GeneralConstants.GRANT_TYPE, GeneralConstants.CLIENT_CREDENTIALS).
                when().
                post(GeneralConstants.TOKEN_RESOURCE).
                then().
                log().all();

    }

    @Test(description = "activate", enabled = true)
    public void activate() {

        PropertiesFilesHandler propHandler = new PropertiesFilesHandler();
        Properties generalConfigsProps = propHandler.loadPropertiesFile(GeneralConstants.GENERAL_CONFIG_FILE_NAME);
        Properties testDataConfigsProps = propHandler.loadPropertiesFile(GeneralConstants.TEST_DATA_CONFIG_FILE_NAME);
        String apiBody = testDataConfigsProps.getProperty(GeneralConstants.API_BODY);

        File body = new File(apiBody);

        baseURI = generalConfigsProps.getProperty(GeneralConstants.API_URL);
        given()
                .headers(
                        GeneralConstants.AUTHORIZATION_BEARER,
                        "edd662c9-6a97-3a2a-84ba-ee2f49f57999",
                        GeneralConstants.CONTENT_TYPE,GeneralConstants.APPLICATION_JSON).
                body(body)
                .when()
                .post(GeneralConstants.ACTIVATE_ACCOUNT_RESOURCE)
                .then()
                .log().all();
    }
}