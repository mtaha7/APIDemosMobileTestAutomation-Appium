package org.scfhs.unified.solution.automation.pages.crm;

import com.paulhammant.ngwebdriver.NgWebDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.scfhs.unified.solution.automation.constants.GeneralConstants;
import org.scfhs.unified.solution.automation.dataModels.ClassificationDM;
import org.scfhs.unified.solution.automation.utils.Log;

import java.awt.*;
import java.awt.event.KeyEvent;
import java.util.List;


public class RequestDetailsPage extends CrmHomePage {


    @FindBy(xpath = "//label[contains(@id,'Application Status_label')]")
    WebElement requestStatusFld;
    @FindBy(id = "moreCommands")
    WebElement moreCommandsDropDownMenu;
    @FindBy(xpath = "//span[contains(text(),'Delete')]")
    WebElement deleteBtn;
    @FindBy(xpath = "//span[contains(text(),'Assign') and contains(@class,'ms-crm-CommandBar-Menu')]")
    WebElement assignBtn;
    @FindBy(xpath = "//span[contains(text(),'Approve') and contains(@class,'ms-crm-CommandBar-Menu')]")
    WebElement approveBtn;
    @FindBy(xpath = "//span[contains(text(),'Save & Close') and contains(@class,'ms-crm-CommandBar-Menu')]")
    WebElement saveAndCloseBtn;
    @FindBy(xpath = "//span[text() = ' Save ' and contains(@class,'ms-crm-CommandBar-Menu')]")
    WebElement saveRequestBtn;
    @FindBy(xpath = "//span[contains(text(),'Assign To Supervisor') and contains(@class,'ms-crm-CommandBar-Menu')]")
    WebElement assignToSupervisorBtn;
    @FindBy(xpath = "//span[contains(text(),'RETURN') and contains(@class,'ms-crm-CommandBar-Menu')]")
    WebElement returnBtn;
    @FindBy(xpath = "//span[text() = 'Review']")
    WebElement reviewTab;
    @FindBy(xpath = "(//span[text() = 'Pending Final Approval'])[last()]")
    WebElement pendingFinalApprovalTab;
    @FindBy(xpath = "(//label[contains(@id,'Application Status_label')])[last()]")
    WebElement applicationStatusFld;
    @FindBy(id = "header_process_scfhs_reasonforreject_KeyImage")
    WebElement reasonForRejectBtn;
    @FindBy(id = "header_process_scfhs_reasonforreject_i")
    WebElement reasonForRejectDropDownMenu;
    @FindBy(id = "header_process_scfhs_appliedclassification_cl")
    WebElement classificationRankBtn;
    @FindBy(id = "header_process_scfhs_nextexamevaluationaction_cl")
    WebElement conditionBtn;
    @FindBy(xpath = "//*[@id='header_process_scfhs_nextexamevaluationaction']/div/label")
    WebElement conditionLabelFld;
    @FindBy(id = "header_process_scfhs_description_cl")
    WebElement reviewerCommentBtn;
    @FindBy(id = "header_process_scfhs_appliedclassification_IMenu")
    WebElement classificationRankDropDownMenu;
    @FindBy(id = "header_process_scfhs_appliedclassification_ledit")
    WebElement classificationRankEditFld;
    @FindBy(id = "header_process_scfhs_description_i")
    WebElement reviewerCommentEditFld;
    @FindBy(xpath = "//span[contains(text(),'Reject') and contains(@class,'ms-crm-CommandBar-Menu')]")
    WebElement rejectBtn;
    @FindBy(xpath = "//button[contains(@id,'butBegin') and contains(@title,'Delete')]")
    WebElement confirmDeletionBtn;
    @FindBy(xpath = "//iframe[contains(@id,'InlineDialog_Iframe')]")
    WebElement popupIFrame;
    @FindBy(xpath = "//iframe[contains(@id,'WebResource_PersonalDocumentsEasyGrid')]")
    WebElement personalDocumentsIFrame;
    @FindBy(xpath = "//h2[contains(text(),'Personal Documents')]")
    WebElement personalDocumentsSection;
    @FindBy(xpath = "//iframe[contains(@id,'WebResource_EducationDocumentsEasyGrid')]")
    WebElement educationDocumentsIFrame;
    @FindBy(xpath = "//h2[contains(text(),'Education Documents')]")
    WebElement educationDocumentsSection;
    @FindBy(xpath = "//h2[contains(text(),'Experience Documents')]")
    WebElement experienceDocumentsSection;
    @FindBy(xpath = "//iframe[contains(@id,'WebResource_ExperienceDocumentsEasyGrid')]")
    WebElement experienceDocumentsIFrame;
    @FindBy(xpath = "//table[@class='ms-crm-List-Data']//th/a")
    List<WebElement> tableHeadersLst;
    @FindBy(id = "scfhs_reasonforreturn")
    WebElement reasonForReturnFld;
    @FindBy(id = "scfhs_reasonforreturn_i")
    WebElement reasonForReturnDropDownMenu;
    @FindBy(id = "Verified?_label")
    WebElement verifiedBtn;
    @FindBy(id = "Returned?_label")
    WebElement returnedBtn;
    @FindBy(id = "Reasons_addImageButtonImage")
    WebElement addReturnReasonBtn;
    @FindBy(xpath = "//label[contains(@id,'Assign To_label')]/..")
    WebElement assignToFld;
    @FindBy(xpath = "//label[contains(@id,'User or team_label')]/..")
    WebElement userOrTeamFld;
    @FindBy(id = "systemuserview_id_ledit")
    WebElement userOrTeamInputFld;
    @FindBy(id = "ok_id")
    WebElement okayBtn;
    @FindBy(id = "butBegin")

    WebElement ignoreErrorBtn;
    @FindBy(xpath = "//div[contains(text(),'Education Return Reason')]")
    WebElement educationReturnPopup;
    @FindBy(xpath = "//iframe[contains(@id,'NavBarGloablQuickCreate')]")
    WebElement quickCreateIframe;
    @FindBy(id = "scfhs_name_i")
    WebElement reasonNameInputFld;
    @FindBy(id = "scfhs_practitionerreason_i")
    WebElement practitionerReasonInputFld;
    @FindBy(id = "scfhs_reasonforreturn")
    WebElement reasonForReturnInputFld;
    @FindBy(id = "globalquickcreate_save_button_NavBarGloablQuickCreate")
    WebElement saveBtn;
    @FindBy(className = "stageFinishedText")
    WebElement finishedFld;

    public RequestDetailsPage(WebDriver driver, NgWebDriver ngWebDriver) {
        super(driver, ngWebDriver);
    }

    String tableRow = "//table[@class='ms-crm-List-Data']//td[<<<>>>]";
    String unverifiedTableRows = "//table[@class='ms-crm-List-Data']//td[<<<>>>][contains(text(),'No')]";
    String cellSearchBtn = "//table[@class='ms-crm-List-Data']//td[<<<>>>]/*";
    String assignedTo = "//span[contains(text(),'<<<>>>')]";
    String rank = "//a[@title = '<<<>>>']";

    public String checkRequestStatusInCrm(String status) {
        try {
            waitUntilElementVisible(requestStatusFld);
            Log.info("***** Current Request Status Is : *****");
            if (!verifyTextContains(requestStatusFld, status))
                return GeneralConstants.FAILED;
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

    public String deletePreviousRequest(ClassificationDM classificationDM) {
        try {
            switchBackToDefaultContent();
            waitUntilElementVisible(moreCommandsDropDownMenu);
            Log.info("***** Proceeding to Delete Request Number : " + classificationDM.getRequestNumber() + " *****");
            Log.info("***** Clicking on more commands drop down Menu *****");
            moreCommandsDropDownMenu.click();
            Log.info("***** Clicking on delete Button *****");
            jsClick(deleteBtn);
            waitUntilElementVisible(popupIFrame);
            switchToIFrame(popupIFrame);
            Log.info("***** Clicking on confirm deletion Button *****");
            waitUntilElementVisible(confirmDeletionBtn);
            confirmDeletionBtn.click();
            switchBackToDefaultContent();
            switchToIFrame(searchIFrame);
            waitUntilElementVisible(searchCriteriaFld);
            if (!verifyTextContains(searchCriteriaFld, GeneralConstants.NO_RESULTS_FOUND))
                return GeneralConstants.FAILED;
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

    public String assignRequest(ClassificationDM classificationDM, String userType) {

        String assignee = "";
        try {
            switch (userType) {
                case (GeneralConstants.CRM_ISA_USER): {
                    assignee = classificationDM.getAssignedTo().split(GeneralConstants.STRING_DELIMITER)[0];
                    break;
                }
                case (GeneralConstants.CRM_FAC_USER): {
                    assignee = classificationDM.getAssignedTo().split(GeneralConstants.STRING_DELIMITER)[1];
                    break;
                }
            }
            switchBackToDefaultContent();
            Log.info("***** Proceeding to Assign the request To : " + assignee + " *****");
            Log.info("***** Clicking on more commands drop down Menu *****");
            waitUntilElementVisible(moreCommandsDropDownMenu);
            jsClick(moreCommandsDropDownMenu);
            waitUntilElementVisible(assignBtn);
            Log.info("***** Clicking on Assign Button *****");
            jsClick(assignBtn);
            waitUntilElementVisible(popupIFrame);
            switchToIFrame(popupIFrame);
            waitUntilElementVisible(assignToFld);
            delay(GeneralConstants.MIN_TIMEOUT);
            jsClick(assignToFld);
            delay(GeneralConstants.MIN_TIMEOUT);
            jsClick(userOrTeamFld);
            delay(GeneralConstants.MIN_TIMEOUT);
            userOrTeamInputFld.sendKeys(assignee.split(" ")[0]);
            delay(GeneralConstants.MIN_TIMEOUT);
            userOrTeamInputFld.sendKeys(Keys.ENTER);
            WebElement element = driver.findElement(By.xpath(assignedTo.replace("<<<>>>", assignee)));
            jsClick(element);
            Log.info("***** Clicking on Okay Button *****");
            okayBtn.click();
            delay(GeneralConstants.MED_TIMEOUT);
            switchBackToDefaultContent();
            switchToIFrame(mainIFrame);
            Log.info("***** Clicking on Pending Final Approval Tab *****");
            jsClick(pendingFinalApprovalTab);
            delay(GeneralConstants.MIN_TIMEOUT);
            Log.info("***** Clicking on Application Status DropDown Menu *****");
            jsClick(applicationStatusFld);
            delay(GeneralConstants.MIN_TIMEOUT);
            while (true) {
                try {
                    setImplicitWait(GeneralConstants.MIN_TIMEOUT);
                    Robot robot = new Robot();
                    robot.keyPress(KeyEvent.VK_P);
                    delay(GeneralConstants.MIN_TIMEOUT);
                    if (requestStatusFld.getText().trim().equalsIgnoreCase(GeneralConstants.PRESENTED_FOR_REVISION)) {
                        robot.keyPress(KeyEvent.VK_ENTER);
                        setImplicitWait(GeneralConstants.GLOBAL_TIMEOUT);
                        break;
                    }
                } catch (Exception e) {
                    Log.info("***** Couldn't set all Values *****");
                }
            }
            delay(GeneralConstants.MIN_TIMEOUT);
            switchBackToDefaultContent();
            Log.info("***** Clicking on Save & Close Button *****");
            jsClick(saveAndCloseBtn);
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

    public String assignRequestToSupervisor() {
        try {
            switchBackToDefaultContent();
            Log.info("***** Proceeding to Assign the request To Supervisor *****");
            Log.info("***** Clicking on more commands drop down Menu *****");
            waitUntilElementVisible(moreCommandsDropDownMenu);
            moreCommandsDropDownMenu.click();
            waitUntilElementVisible(assignToSupervisorBtn);
            Log.info("***** Clicking on Assign To Supervisor Button *****");
            jsClick(assignToSupervisorBtn);
            delay(GeneralConstants.MIN_TIMEOUT);
            switchToIFrame(mainIFrame);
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

    public String markVerifiedRequestDocuments(ClassificationDM classificationDM) {
        try {
            String val = "";
            String elementsXpath = "";
            waitUntilElementVisible(requestStatusFld);
            if (classificationDM.getUpdateClassificationReason().isEmpty()) {
                scrollToElement(personalDocumentsSection);
                switchToIFrame(personalDocumentsIFrame);
                Log.info("***** Marking Personal Documents as Verified *****");
                val = getElementIndexIntoList(tableHeadersLst, GeneralConstants.VERIFIED);
                elementsXpath = unverifiedTableRows.replace("<<<>>>", val);
                delay(GeneralConstants.MIN_TIMEOUT);
                setValueForElementsList(elementsXpath);
                switchBackToDefaultContent();
                switchToIFrame(mainIFrame);
            }
            scrollToElement(educationDocumentsSection);
            switchToIFrame(educationDocumentsIFrame);
            Log.info("***** Marking Education Documents as Verified *****");
            val = getElementIndexIntoList(tableHeadersLst, GeneralConstants.VERIFIED);
            elementsXpath = unverifiedTableRows.replace("<<<>>>", val);
            delay(GeneralConstants.MIN_TIMEOUT);
            setValueForElementsList(elementsXpath);
            switchBackToDefaultContent();
            switchToIFrame(mainIFrame);
            if (classificationDM.getUpdateClassificationReason().isEmpty()) {
                scrollToElement(experienceDocumentsSection);
                switchToIFrame(experienceDocumentsIFrame);
                Log.info("***** Marking Experience Documents as Verified *****");
                val = getElementIndexIntoList(tableHeadersLst, GeneralConstants.VERIFIED);
                elementsXpath = unverifiedTableRows.replace("<<<>>>", val);
                delay(GeneralConstants.MIN_TIMEOUT);
                setValueForElementsList(elementsXpath);
            }
            switchBackToDefaultContent();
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

    public String returnRequest(ClassificationDM classificationDM) {
        try {
            switchToIFrame(mainIFrame);
            waitUntilElementVisible(requestStatusFld);
            scrollToElement(educationDocumentsSection);
            switchToIFrame(educationDocumentsIFrame);
            Log.info("***** Returning Request *****");
            String val = getElementIndexIntoList(tableHeadersLst, GeneralConstants.REASON_FOR_RETURN);
            WebElement element = driver.findElement(By.xpath(tableRow.replace("<<<>>>", val)));
            delay(GeneralConstants.MIN_TIMEOUT);
            doubleClick(element);
            String originalTab = switchToNewTab();
            waitUntilElementVisible(mainIFrame);
            switchToIFrame(mainIFrame);
            waitUntilElementVisible(reasonForReturnFld);
            Log.info("***** Making Document Un-Verified and Returned *****");
            jsClick(verifiedBtn);
            delay(GeneralConstants.MIN_TIMEOUT);
            jsClick(returnedBtn);
            delay(GeneralConstants.MIN_TIMEOUT);
            jsClick(reasonForReturnFld);
            delay(GeneralConstants.MIN_TIMEOUT);
            Log.info("***** Selecting " + classificationDM.getReasonForReturn().split(GeneralConstants.STRING_DELIMITER)[0] + " as Reason for Return *****");
            selectFromDropDownMenu(reasonForReturnDropDownMenu, classificationDM.getReasonForReturn().split(GeneralConstants.STRING_DELIMITER)[0]);
            delay(GeneralConstants.MIN_TIMEOUT);
            scrollToElement(addReturnReasonBtn);
            Log.info("***** Adding return Reason *****");
            addReturnReasonBtn.click();
            switchBackToDefaultContent();
            waitUntilElementVisible(educationReturnPopup);
            Log.info("***** Clicking On Education Return Popup *****");
            jsClick(educationReturnPopup);
            switchToIFrame(quickCreateIframe);
            waitUntilElementVisible(reasonNameInputFld);
            Log.info("***** Setting " + GeneralConstants.RETURNED + " as Reason *****");
            reasonNameInputFld.sendKeys(GeneralConstants.RETURNED);
            Log.info("***** Setting " + classificationDM.getReasonForReturn().split(GeneralConstants.STRING_DELIMITER)[1] + " as Reason for Return *****");
            reasonForReturnInputFld.sendKeys(classificationDM.getReasonForReturn().split(GeneralConstants.STRING_DELIMITER)[1]);
            delay(GeneralConstants.MIN_TIMEOUT);
            jsClick(practitionerReasonInputFld);
            switchBackToDefaultContent();
            delay(GeneralConstants.MIN_TIMEOUT);
            Log.info("***** Clicking On Save Button *****");
            saveBtn.click();
            waitUntilElementVisible(saveFormBtn);
            Log.info("***** Clicking On Save Changes Button *****");
            jsClick(saveFormBtn);
            closeCurrentWindow();
            switchToOriginalTab(originalTab);
            jsClick(moreCommandsDropDownMenu);
            Log.info("***** Clicking on Return Button *****");
            jsClick(returnBtn);
            switchToIFrame(mainIFrame);
            /*Log.info("***** Clicking on Pending Final Approval Tab *****");
            pendingFinalApprovalTab.click();
            delay(GeneralConstants.MIN_TIMEOUT);
            Log.info("***** Clicking on Application Status DropDown Menu *****");
            jsClick(applicationStatusFld);
            delay(GeneralConstants.MIN_TIMEOUT);
            while (true) {
                try {
                    setImplicitWait(GeneralConstants.MIN_TIMEOUT);
                    Robot robot = new Robot();
                    robot.keyPress(KeyEvent.VK_R);
                    delay(GeneralConstants.MIN_TIMEOUT);
                    if (requestStatusFld.getText().trim().equalsIgnoreCase(GeneralConstants.RETURNED_TO_THE_APPLICANT)) {
                        robot.keyPress(KeyEvent.VK_ENTER);
                        setImplicitWait(GeneralConstants.GLOBAL_TIMEOUT);
                        break;
                    }
                } catch (Exception e) {
                    Log.info("***** Couldn't set all Values *****");
                }
            }
            delay(GeneralConstants.MIN_TIMEOUT);
            switchBackToDefaultContent();
            waitUntilElementVisible(moreCommandsDropDownMenu);
            moreCommandsDropDownMenu.click();
            Log.info("***** Clicking on Save & Close Button *****");
            saveAndCloseBtn.click();
            navigateToCurrentOpenedRequest();*/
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

    public String rejectRequest(ClassificationDM classificationDM) {
        try {
            waitUntilElementVisible(reviewTab);
            scrollToElement(educationDocumentsSection);
            switchToIFrame(educationDocumentsIFrame);
            Log.info("***** Marking Education Documents as Verified *****");
            String val = getElementIndexIntoList(tableHeadersLst, GeneralConstants.VERIFIED);
            String elementsXpath = unverifiedTableRows.replace("<<<>>>", val);
            delay(GeneralConstants.MIN_TIMEOUT);
            setValueForElementsList(elementsXpath);
            switchBackToDefaultContent();
            switchToIFrame(mainIFrame);
            Log.info("***** Clicking on Review Tab *****");
            reviewTab.click();
            waitUntilElementVisible(reasonForRejectBtn);
            Log.info("***** Clicking on Reason For Reject *****");
            jsClick(reasonForRejectBtn);
            waitUntilElementVisible(reasonForRejectDropDownMenu);
            Log.info("***** Selecting " + classificationDM.getReasonForReject() + " as Reason for Reject *****");
            selectFromDropDownMenu(reasonForRejectDropDownMenu, classificationDM.getReasonForReject());
            delay(GeneralConstants.MIN_TIMEOUT);
            switchBackToDefaultContent();
            moreCommandsDropDownMenu.click();
            Log.info("***** Clicking on Reject Button *****");
            jsClick(rejectBtn);
            switchToIFrame(mainIFrame);
            delay(GeneralConstants.MED_TIMEOUT);
            /*Log.info("***** Adding Comments for Review *****");
            jsClick(reviewerCommentBtn);
            delay(GeneralConstants.MIN_TIMEOUT);
            waitUntilElementVisible(reviewerCommentEditFld);
            reviewerCommentEditFld.sendKeys(classificationDM.getDescription());
            delay(GeneralConstants.MIN_TIMEOUT);
            Log.info("***** Clicking on Application Status DropDown Menu *****");
            jsClick(applicationStatusFld);
            delay(GeneralConstants.MIN_TIMEOUT);
            while (true) {
                try {
                    setImplicitWait(GeneralConstants.MIN_TIMEOUT);
                    Robot robot = new Robot();
                    robot.keyPress(KeyEvent.VK_E);
                    delay(GeneralConstants.MIN_TIMEOUT);
                    if (requestStatusFld.getText().trim().equalsIgnoreCase(GeneralConstants.EVALUATION_FAILED)) {
                        robot.keyPress(KeyEvent.VK_ENTER);
                        setImplicitWait(GeneralConstants.GLOBAL_TIMEOUT);
                        break;
                    }
                } catch (Exception e) {
                    Log.info("***** Couldn't set all Values *****");
                }
            }
            delay(GeneralConstants.MIN_TIMEOUT);
            switchBackToDefaultContent();
            Log.info("***** Clicking on Save & Close Button *****");
            saveAndCloseBtn.click();
            navigateToCurrentOpenedRequest();
            waitUntilElementVisible(rejectBtn);
            Log.info("***** Clicking on Reject Button *****");
            jsClick(rejectBtn);
            delay(GeneralConstants.MIN_TIMEOUT);
            switchToIFrame(mainIFrame);
            waitUntilElementVisible(finishedFld);*/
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

    public String approveRequest(ClassificationDM classificationDM) {
        try {
            waitUntilElementVisible(reviewTab);
            Log.info("***** Clicking on Review Tab *****");
            delay(GeneralConstants.MIN_TIMEOUT);
            reviewTab.click();
            waitUntilElementVisible(conditionBtn);
            Log.info("***** Selecting " + classificationDM.getReasonForApproval() + " as Condition *****");

            while (true) {
                try {
                    Log.info("***** Clicking on Condition *****");
                    jsClick(conditionBtn);
                    setImplicitWait(GeneralConstants.MIN_TIMEOUT);
                    Robot robot = new Robot();
                    robot.keyPress(KeyEvent.VK_D);
                    delay(GeneralConstants.MIN_TIMEOUT);
                    robot.keyPress(KeyEvent.VK_ENTER);
                    delay(GeneralConstants.MIN_TIMEOUT);
                    if (conditionLabelFld.getText().trim().equalsIgnoreCase(classificationDM.getReasonForApproval())) {
                        setImplicitWait(GeneralConstants.GLOBAL_TIMEOUT);
                        break;
                    }
                } catch (Exception e) {
                    Log.info("***** Couldn't Perform Action *****");
                }
            }

            switchBackToDefaultContent();
            waitUntilElementVisible(approveBtn);
            Log.info("***** Clicking on Approve Button *****");
            jsClick(approveBtn);
            delay(GeneralConstants.MIN_TIMEOUT);
            switchToIFrame(mainIFrame);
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

    public String editRequestAndAddComment(ClassificationDM classificationDM) {
        try {
            if (!(classificationDM.getTestType().equalsIgnoreCase(GeneralConstants.TEST_CASE_METHOD_ASSIGN) ||
                    classificationDM.getTestType().equalsIgnoreCase(GeneralConstants.TEST_CASE_METHOD_REASSIGN)))
                switchToIFrame(mainIFrame);
            waitUntilElementVisible(reviewTab);
            Log.info("***** Clicking on Review Tab *****");
            delay(GeneralConstants.MIN_TIMEOUT);
            reviewTab.click();
            waitUntilElementVisible(classificationRankBtn);
            Log.info("***** Clicking on Classification Rank *****");
            jsClick(classificationRankBtn);
            Log.info("***** Selecting " + classificationDM.getRank() + " as Classification Rank *****");
            try {
                Robot robot = new Robot();
                robot.keyPress(KeyEvent.VK_BACK_SPACE);
                delay(GeneralConstants.MIN_TIMEOUT);
            } catch (Exception e) {
                Log.info("***** Couldn't Perform Action *****");
            }
            delay(GeneralConstants.MIN_TIMEOUT);
            classificationRankEditFld.sendKeys(classificationDM.getRank());
            classificationRankEditFld.sendKeys(Keys.ENTER);
            waitUntilElementVisible(classificationRankDropDownMenu);
            WebElement element = driver.findElement(By.xpath(rank.replace("<<<>>>", classificationDM.getRank())));
            element.click();
            Log.info("***** Adding Comments for Review *****");
            jsClick(reviewerCommentBtn);
            delay(GeneralConstants.MIN_TIMEOUT);
            waitUntilElementVisible(reviewerCommentEditFld);
            reviewerCommentEditFld.sendKeys(classificationDM.getDescription());
            switchBackToDefaultContent();
            Log.info("***** Saving Request Details *****");
            jsClick(saveRequestBtn);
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