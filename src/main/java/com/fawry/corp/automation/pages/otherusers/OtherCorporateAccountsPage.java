package com.fawry.corp.automation.pages.otherusers;

import com.fawry.corp.automation.constants.GeneralConstants;
import com.fawry.corp.automation.dataModels.EmployeeDM;
import com.fawry.corp.automation.pages.MainPage;
import com.fawry.corp.automation.utils.Log;
import com.paulhammant.ngwebdriver.NgWebDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;


public class OtherCorporateAccountsPage extends MainPage {

    @FindBy(xpath = "//mat-panel-title[contains(text(),'Search')]/ancestor::*[@role='button']")
    public WebElement searchBar;
    @FindBy(xpath = "//input[@placeholder='National Id']")
    public WebElement searchBarNationalIdFld;
    @FindBy(xpath = "//input[@placeholder='First Name']")
    public WebElement searchBarFirstNameFld;
    @FindBy(xpath = "//span[contains(text(),'Search')]/parent::button")
    public WebElement searchRequestBtn;
    @FindBy(xpath = "//i[contains(text(),'add_circle')]/parent::button")
    public WebElement addNewEmployeeBtn;
    @FindBy(id = "employeeRequest-firstName")
    public WebElement firstNameFld;
    @FindBy(id = "employeeRequest-lastName")
    public WebElement lastNameFld;
    @FindBy(id = "employeeRequest-mobileNumber")
    public WebElement mobileNumFld;
    @FindBy(id = "employeeRequest-email")
    public WebElement emailFld;
    @FindBy(id = "employeeRequest-gender")
    public WebElement genderDropDownMenu;
    @FindBy(id = "employeeRequest-birthdate")
    public WebElement birthDateFld;
    @FindBy(id = "employeeRequest-jobTitleLookup")
    public WebElement jobTitleDropDownMenu;
    @FindBy(id = "employeeRequest-nationalId")
    public WebElement nationalIdFld;
    @FindBy(id = "employeeRequest-officialIdExpiryDate")
    public WebElement officialIdExpiryDateFld;
    @FindBy(id = "createEmployee-Submit")
    public WebElement createBtn;
    @FindBy(id = "ConfirmingAcceptWalletRequestDialog-ok")
    public WebElement confirmRequestOkBtn;
    @FindBy(xpath = "//a[contains(text(),'View Returning Reason')]")
    public WebElement returnForUpdateReasonFld;
    @FindBy(id = "ReturningReasonDialog-ok")
    public WebElement returnForUpdateReasonOkBtn;
    @FindBy(id = "viewEditEmployee-Resubmit")
    public WebElement reSubmitBtn;
    @FindBy(id = "view-accounts-Submit")
    public WebElement viewAccountsBtn;
    @FindBy(id = "deactivateEmployee-Submit")
    public WebElement deactivateEmployeeBtn;
    @FindBy(id = "blockEmployee-Submit")
    public WebElement blockEmployeeBtn;
    @FindBy(id = "view-accounts-cancel")
    public WebElement viewAccountsCancelBtn;
    @FindBy(id = "ResubmitDialogTemplate-ok")
    public WebElement reSubmitDialogOkBtn;
    @FindBy(xpath = "//span[contains(text(),'ACCEPT')]/parent::button")
    public WebElement acceptRequestBtn;
    @FindBy(xpath = "//span[contains(text(),'REJECT')]/parent::button")
    public WebElement rejectRequestBtn;
    @FindBy(xpath = "//span[contains(text(),'RETURN')]/parent::button")
    public WebElement returnForUpdateRequestBtn;
    @FindBy(xpath = "//span[contains(text(),'ok')]/parent::button")
    public WebElement requestPopUpDialogOkBtn;
    @FindBy(xpath = "//textarea[@name='reason']")
    public WebElement reasonFld;
    @FindBy(xpath = "//span[contains(text(),'Submit')]/parent::button")
    public WebElement submitBtn;


    //invoke parent's constructor
    public OtherCorporateAccountsPage(WebDriver driver, NgWebDriver ngWebDriver) {
        super(driver, ngWebDriver);
    }

//    list page's actions

    public String addNewEmployeeDetails(EmployeeDM employeeDM) {
        try {
            WebDriverWait wait = new WebDriverWait(driver, 60);
            wait.until(ExpectedConditions.visibilityOf(addNewEmployeeBtn)).click();
            wait.until(ExpectedConditions.visibilityOf(firstNameFld));
            Log.info("Insert New Employee Details");
            if (employeeDM.getFirstName().equalsIgnoreCase(GeneralConstants.RANDOM)) {
                setTextValue(firstNameFld, employeeDM.getFirstName() + timestamp);
                employeeDM.setFirstName(employeeDM.getFirstName() + timestamp);
            } else {
                setTextValue(firstNameFld, employeeDM.getFirstName());
            }
            if (employeeDM.getLastName().equalsIgnoreCase(GeneralConstants.RANDOM)) {
                setTextValue(lastNameFld, employeeDM.getLastName() + timestamp);
                employeeDM.setLastName(employeeDM.getLastName() + timestamp);
            } else {
                setTextValue(lastNameFld, employeeDM.getLastName());
            }
            if (employeeDM.getMobileNum().equalsIgnoreCase(GeneralConstants.RANDOM)) {
                setTextValue(mobileNumFld, GeneralConstants.MOBILE_KEY + randomMobile);
                employeeDM.setMobileNum(GeneralConstants.MOBILE_KEY + randomMobile);
            } else {
                setTextValue(mobileNumFld, employeeDM.getMobileNum());
            }
            if (employeeDM.getEmail().equalsIgnoreCase(GeneralConstants.RANDOM)) {
                setTextValue(emailFld, employeeDM.getEmail() + timestamp + GeneralConstants.EMAIL_DOMAIN);
                employeeDM.setEmail(employeeDM.getEmail() + timestamp + GeneralConstants.EMAIL_DOMAIN);
            } else {
                setTextValue(emailFld, employeeDM.getEmail());
            }
            if (!employeeDM.getGender().isEmpty()) {
                selectMatOptionByDisplayedText(genderDropDownMenu, employeeDM.getGender());
            }
            if (employeeDM.getBirthDate().equalsIgnoreCase(GeneralConstants.RANDOM)) {
                setTextValue(birthDateFld, randomName);
                employeeDM.setBirthDate(randomName);
            } else {
                setTextValue(birthDateFld, employeeDM.getBirthDate());
            }
            scrollToElement(jobTitleDropDownMenu);
            if (!employeeDM.getJobTitle().isEmpty()) {
                selectMatOptionByDisplayedText(jobTitleDropDownMenu, employeeDM.getJobTitle());
            }
            scrollToElement(createBtn);
            if (employeeDM.getNationalId().equalsIgnoreCase(GeneralConstants.RANDOM)) {
                setTextValue(nationalIdFld, GeneralConstants.NAT_ID_KEY + GeneralConstants.MOBILE_KEY + FourthRandomMobile);
                employeeDM.setNationalId(GeneralConstants.NAT_ID_KEY + GeneralConstants.MOBILE_KEY + FourthRandomMobile);
            } else {
                setTextValue(nationalIdFld, employeeDM.getNationalId());
            }
            if (employeeDM.getOfficialIdExpiryDate().equalsIgnoreCase(GeneralConstants.RANDOM)) {
                setTextValue(officialIdExpiryDateFld, randomName);
                employeeDM.setOfficialIdExpiryDate(randomName);
            } else {
                setTextValue(officialIdExpiryDateFld, employeeDM.getOfficialIdExpiryDate());
            }
            createBtn.click();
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

    public String searchRequestWithNationalIdInSearchResults(EmployeeDM employeeDM) {
        try {
            waitForPageToLoad();
            WebDriverWait wait = new WebDriverWait(driver, 10);
            wait.until(ExpectedConditions.visibilityOf(searchBar));
            searchBar.click();
            wait.until(ExpectedConditions.visibilityOf(searchBarNationalIdFld));
            setTextValue(searchBarNationalIdFld, employeeDM.getNationalId());
            searchRequestBtn.click();
        } catch (Exception e) {
            Log.error("Error occured in " + new Object() {
            }.getClass().getName() + "." + new Object() {
            }.getClass().getEnclosingMethod().getName(), e);
            return GeneralConstants.FAILED;
        }
        return GeneralConstants.SUCCESS;
    }

    public String searchRequestWithFirstNameInSearchResults(EmployeeDM employeeDM) {
        try {
            waitForPageToLoad();
            WebDriverWait wait = new WebDriverWait(driver, 10);
            wait.until(ExpectedConditions.visibilityOf(searchBar));
            searchBar.click();
            wait.until(ExpectedConditions.visibilityOf(searchBarFirstNameFld));
            setTextValue(searchBarFirstNameFld, employeeDM.getFirstName());
            searchRequestBtn.click();
        } catch (Exception e) {
            Log.error("Error occured in " + new Object() {
            }.getClass().getName() + "." + new Object() {
            }.getClass().getEnclosingMethod().getName(), e);
            return GeneralConstants.FAILED;
        }
        return GeneralConstants.SUCCESS;
    }

    public String validateSubAccountsCreation(EmployeeDM employeeDM) {
        try {
            WebDriverWait wait = new WebDriverWait(driver, 10);
            wait.until(ExpectedConditions.visibilityOf(firstNameFld));
            scrollToElement(viewAccountsBtn);
            viewAccountsBtn.click();
            wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath("//*[contains(@class,'accountNumber')]/p[contains(text(),'" + employeeDM.getMobileNum() + "-" + employeeDM.getCorpCode() + "')]")));
            viewAccountsCancelBtn.click();
        } catch (Exception e) {
            Log.error("Error occured in " + new Object() {
            }.getClass().getName() + "." + new Object() {
            }.getClass().getEnclosingMethod().getName(), e);
            return GeneralConstants.FAILED;
        }
        return GeneralConstants.SUCCESS;
    }

    public String selectEmployeeByNationalIdInRequestsScreen(EmployeeDM employeeDM) {
        try {
            waitForPageToLoad();
            WebDriverWait wait = new WebDriverWait(driver, 10);
            jsClick(wait.ignoring(StaleElementReferenceException.class).until(ExpectedConditions.elementToBeClickable(By.xpath("//*[contains(@class,'column-nationalId')]/p[contains(text(),'" + employeeDM.getNationalId() + "')]"))));
        } catch (Exception e) {
            Log.error("Error occured in " + new Object() {
            }.getClass().getName() + "." + new Object() {
            }.getClass().getEnclosingMethod().getName(), e);
            return GeneralConstants.FAILED;
        }
        return GeneralConstants.SUCCESS;
    }

    public String selectEmployeeByFirstNameInAccountsScreen(EmployeeDM employeeDM) {
        try {
            waitForPageToLoad();
            WebDriverWait wait = new WebDriverWait(driver, 60);
            jsClick(wait.ignoring(StaleElementReferenceException.class).until(ExpectedConditions.elementToBeClickable(By.xpath("//*[contains(@class,'column-firstName')]/p[contains(text(),'" + employeeDM.getFirstName() + "')]"))));
        } catch (Exception e) {
            Log.error("Error occured in " + new Object() {
            }.getClass().getName() + "." + new Object() {
            }.getClass().getEnclosingMethod().getName(), e);
            return GeneralConstants.FAILED;
        }
        return GeneralConstants.SUCCESS;
    }

    public String acceptRequest(EmployeeDM employeeDM) {
        try {
            waitForPageToLoad();
            WebDriverWait wait = new WebDriverWait(driver, 60);
            wait.until(ExpectedConditions.visibilityOf(firstNameFld));
            scrollToElement(acceptRequestBtn);
            wait.until(ExpectedConditions.visibilityOf(acceptRequestBtn)).click();
            wait.until(ExpectedConditions.visibilityOf(confirmRequestOkBtn)).click();
            waitForPageToLoad();
            if (employeeDM.getFlag().equalsIgnoreCase(GeneralConstants.DEACTIVATE_STATUS) ||
                    employeeDM.getFlag().equalsIgnoreCase(GeneralConstants.BLOCK_STATUS))
                wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//*[contains(@class,'type')]/p[contains(text(),'" + employeeDM.getRequestFinalStatus().toUpperCase() + "')])[1]")));
            else if (!(employeeDM.getRequestFinalStatus().equalsIgnoreCase(GeneralConstants.DEACTIVATE_STATUS) ||
                    employeeDM.getRequestFinalStatus().equalsIgnoreCase(GeneralConstants.BLOCK_STATUS)))
                wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//*[contains(@class,'status')]/p[contains(text(),'" + employeeDM.getRequestFinalStatus() + "')])[1]")));
        } catch (Exception e) {
            Log.error("Error occured in " + new Object() {
            }.getClass().getName() + "." + new Object() {
            }.getClass().getEnclosingMethod().getName(), e);
            return GeneralConstants.FAILED;
        }
        return GeneralConstants.SUCCESS;
    }

    public String rejectOrReturnRequestForUpdateOrDeactivateOrBlock(EmployeeDM employeeDM) {
        try {
            waitForPageToLoad();
            WebDriverWait wait = new WebDriverWait(driver, 60);
            wait.until(ExpectedConditions.visibilityOf(firstNameFld));
            if (employeeDM.getRequestFinalStatus().equalsIgnoreCase(GeneralConstants.CHECKER_REJECTED_STATUS)) {
                scrollToElement(rejectRequestBtn);
                wait.until(ExpectedConditions.elementToBeClickable(rejectRequestBtn)).click();
            } else if (employeeDM.getRequestFinalStatus().equalsIgnoreCase(GeneralConstants.RETURN_FOR_UPDATE_STATUS)) {
                scrollToElement(returnForUpdateRequestBtn);
                wait.until(ExpectedConditions.elementToBeClickable(returnForUpdateRequestBtn)).click();
            } else if (employeeDM.getRequestFinalStatus().equalsIgnoreCase(GeneralConstants.DEACTIVATE_STATUS)) {
                scrollToElement(deactivateEmployeeBtn);
                wait.until(ExpectedConditions.elementToBeClickable(deactivateEmployeeBtn)).click();
                employeeDM.setFlag(GeneralConstants.DEACTIVATE_STATUS);
            } else if (employeeDM.getRequestFinalStatus().equalsIgnoreCase(GeneralConstants.BLOCK_STATUS)) {
                scrollToElement(blockEmployeeBtn);
                wait.until(ExpectedConditions.elementToBeClickable(blockEmployeeBtn)).click();
                employeeDM.setFlag(GeneralConstants.BLOCK_STATUS);
            }
            wait.until(ExpectedConditions.visibilityOf(reasonFld)).sendKeys(employeeDM.getFlag());
            submitBtn.click();
            waitForPageToLoad();
            if (!(employeeDM.getRequestFinalStatus().equalsIgnoreCase(GeneralConstants.DEACTIVATE_STATUS) ||
                    employeeDM.getRequestFinalStatus().equalsIgnoreCase(GeneralConstants.BLOCK_STATUS)))
                wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//*[contains(@class,'status')]/p[contains(text(),'" + employeeDM.getRequestFinalStatus() + "')])[1]")));
        } catch (Exception e) {
            Log.error("Error occured in " + new Object() {
            }.getClass().getName() + "." + new Object() {
            }.getClass().getEnclosingMethod().getName(), e);
            return GeneralConstants.FAILED;
        }
        return GeneralConstants.SUCCESS;
    }

    public String checkReturnForUpdateReason(EmployeeDM employeeDM) {
        try {
            waitForPageToLoad();
            WebDriverWait wait = new WebDriverWait(driver, 60);
            wait.until(ExpectedConditions.visibilityOf(returnForUpdateReasonFld)).click();
            wait.until(ExpectedConditions.elementToBeClickable(returnForUpdateReasonOkBtn)).click();
            scrollToElement(reSubmitBtn);
            wait.until(ExpectedConditions.visibilityOf(reSubmitBtn)).click();
            wait.until(ExpectedConditions.elementToBeClickable(reSubmitDialogOkBtn)).click();
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//*[contains(@class,'status')]/p[contains(text(),'" + GeneralConstants.PENDING_FOR_REVIEW_UPDATES_STATUS + "')])[1]")));
        } catch (Exception e) {
            Log.error("Error occured in " + new Object() {
            }.getClass().getName() + "." + new Object() {
            }.getClass().getEnclosingMethod().getName(), e);
            return GeneralConstants.FAILED;
        }
        return GeneralConstants.SUCCESS;
    }

    public String validateDeactivateOrBlockStatus(EmployeeDM employeeDM) {
        try {
            WebDriverWait wait = new WebDriverWait(driver, 10);
            if (employeeDM.getRequestFinalStatus().equalsIgnoreCase(GeneralConstants.DEACTIVATE_STATUS))
                wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath("//*[contains(@class,'active')]/img[contains(@src,'assets/images/Icons/failed_submission.png')]")));
            else if (employeeDM.getRequestFinalStatus().equalsIgnoreCase(GeneralConstants.BLOCK_STATUS))
                wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath("//*[contains(@class,'status')]/img[contains(@src,'assets/images/Icons/successful_submission.png')]")));
        } catch (Exception e) {
            Log.error("Error occured in " + new Object() {
            }.getClass().getName() + "." + new Object() {
            }.getClass().getEnclosingMethod().getName(), e);
            return GeneralConstants.FAILED;
        }
        return GeneralConstants.SUCCESS;
    }
}
