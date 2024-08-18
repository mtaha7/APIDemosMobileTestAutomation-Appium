package org.scfhs.unified.solution.automation.pages.us;

import com.paulhammant.ngwebdriver.NgWebDriver;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.scfhs.unified.solution.automation.constants.GeneralConstants;
import org.scfhs.unified.solution.automation.dataModels.ClassificationDM;
import org.scfhs.unified.solution.automation.dataModels.MainDataModel;
import org.scfhs.unified.solution.automation.utils.Log;

public class RequestsPage extends HomePage {

    @FindBy(id = "saved_drafts")
    WebElement savedRequestsTab;
    @FindBy(id = "active_request")
    WebElement activeRequestsTab;
    @FindBy(id = "completed_services")
    WebElement completedRequestsTab;
    @FindBy(xpath = "//div[contains(@class,'req-head')]//h6/following-sibling::p")
    WebElement requestNumberFld;
    @FindBy(xpath = "//button[contains(text(),'Upload Missing Document')]")
    WebElement uploadMissingDocsBtn;
    @FindBy(xpath = "//button[contains(text(),'Take Action')]")
    WebElement takeActionBtn;
    @FindBy(xpath = "(//button[contains(text(),'Details') or contains(text(),'Upload Missing Document')])[1]")
    WebElement detailsOrUploadMissingDocsBtn;

    public RequestsPage(WebDriver driver, NgWebDriver ngWebDriver) {
        super(driver, ngWebDriver);
    }

    public String getSavedRequest(ClassificationDM classificationDM) {
        try {
            Log.info("***** Clicking On Saved Requests Tab *****");
            jsClick(savedRequestsTab);
            waitUntilElementVisible(requestNumberFld);
            Log.info("***** Request Number is : " + requestNumberFld.getText().trim() + " *****");
            classificationDM.setRequestNumber(requestNumberFld.getText().trim().split(GeneralConstants.DELIMITER)[1].trim());
        } catch (Exception e) {
            Log.error("Error occurred in " + new Object() {
            }
                    .getClass().getName() + "." + new Object() {
            }
                    .getClass()
                    .getEnclosingMethod()
                    .getName(), e);
            return GeneralConstants.FAILED;
        }
        return GeneralConstants.SUCCESS;
    }

    public String getActiveRequest(MainDataModel mainDataModel) {
        try {
            Log.info("***** Clicking On Active Requests Tab *****");
            jsClick(activeRequestsTab);
            waitUntilElementVisible(requestNumberFld);
            Log.info("***** Request Number is : " + requestNumberFld.getText().trim() + " *****");
            mainDataModel.setRequestNumber(requestNumberFld.getText().trim().split(GeneralConstants.DELIMITER)[1].trim());
            Log.info("***** Clicking On " + detailsOrUploadMissingDocsBtn.getText().trim() + " Button *****");
            jsClick(detailsOrUploadMissingDocsBtn);
        } catch (Exception e) {
            Log.error("Error occurred in " + new Object() {
            }
                    .getClass().getName() + "." + new Object() {
            }
                    .getClass()
                    .getEnclosingMethod()
                    .getName(), e);
            return GeneralConstants.FAILED;
        }
        return GeneralConstants.SUCCESS;
    }

    public String continueSavedRequest() {
        try {
            Log.info("***** Clicking On Saved Requests Tab *****");
            jsClick(savedRequestsTab);
            waitUntilElementVisible(requestNumberFld);
            Log.info("***** Request Number is : " + requestNumberFld.getText().trim() + " *****");
            continueBtn.click();
        } catch (Exception e) {
            Log.error("Error occurred in " + new Object() {
            }
                    .getClass().getName() + "." + new Object() {
            }
                    .getClass()
                    .getEnclosingMethod()
                    .getName(), e);
            return GeneralConstants.FAILED;
        }
        return GeneralConstants.SUCCESS;
    }

    public String cancelSavedRequest() {
        try {
            Log.info("***** Clicking On Saved Requests Tab *****");
            jsClick(savedRequestsTab);
            waitUntilElementVisible(cancelBtn);
            Log.info("***** Clicking On Cancel Button *****");
            cancelBtn.click();
            Log.info("***** Clicking On Yes Button *****");
            yesBtn.click();
        } catch (Exception e) {
            Log.error("Error occurred in " + new Object() {
            }
                    .getClass().getName() + "." + new Object() {
            }
                    .getClass()
                    .getEnclosingMethod()
                    .getName(), e);
            return GeneralConstants.FAILED;
        }
        return GeneralConstants.SUCCESS;
    }

//    public String uploadMissingDocs() {
//        try {
//            Log.info("***** Clicking On Upload Missing Documents Button *****");
//            uploadMissingDocsBtn.click();
//        } catch (Exception e) {
//            Log.error("Error occurred in " + new Object() {
//            }
//                    .getClass().getName() + "." + new Object() {
//            }
//                    .getClass()
//                    .getEnclosingMethod()
//                    .getName(), e);
//            return GeneralConstants.FAILED;
//        }
//        return GeneralConstants.SUCCESS;
//    }

    public String getCompletedRequest(ClassificationDM classificationDM) {
        try {
            Log.info("***** Clicking On Completed Requests Tab *****");
            jsClick(completedRequestsTab);
            waitUntilElementVisible(requestNumberFld);
            Log.info("***** Request Number is : " + requestNumberFld.getText().trim() + " *****");
            classificationDM.setRequestNumber(requestNumberFld.getText().trim().split(GeneralConstants.DELIMITER)[1].trim());
            Log.info("***** Clicking On Details Button *****");
            jsClick(detailsOrUploadMissingDocsBtn);
        } catch (Exception e) {
            Log.error("Error occurred in " + new Object() {
            }
                    .getClass().getName() + "." + new Object() {
            }
                    .getClass()
                    .getEnclosingMethod()
                    .getName(), e);
            return GeneralConstants.FAILED;
        }
        return GeneralConstants.SUCCESS;
    }

    public String takePaymentAction(ClassificationDM classificationDM) {
        try {
            Log.info("***** Clicking On Active Requests Tab *****");
            jsClick(activeRequestsTab);
            waitUntilElementVisible(requestNumberFld);
            Log.info("***** Request Number is : " + requestNumberFld.getText().trim() + " *****");
            classificationDM.setRequestNumber(requestNumberFld.getText().trim().split(GeneralConstants.DELIMITER)[1].trim());
            Log.info("***** Clicking On Take Action Button *****");
            jsClick(takeActionBtn);
        } catch (Exception e) {
            Log.error("Error occurred in " + new Object() {
            }
                    .getClass().getName() + "." + new Object() {
            }
                    .getClass()
                    .getEnclosingMethod()
                    .getName(), e);
            return GeneralConstants.FAILED;
        }
        return GeneralConstants.SUCCESS;
    }
}
