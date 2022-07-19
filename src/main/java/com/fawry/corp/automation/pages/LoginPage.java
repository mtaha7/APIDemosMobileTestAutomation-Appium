package com.fawry.corp.automation.pages;

import com.fawry.corp.automation.constants.GeneralConstants;
import com.fawry.corp.automation.dataModels.LoginDM;
import com.fawry.corp.automation.dataModels.MainDataModel;
import com.fawry.corp.automation.utils.Log;
import com.paulhammant.ngwebdriver.NgWebDriver;
import org.openqa.selenium.Alert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;


public class LoginPage extends MainPage {


    @FindBy(id = "adminLogin-username")
    WebElement adminUserName;
    @FindBy(id = "adminLogin-password")
    WebElement adminPassword;
    @FindBy(id = "adminLogin-loginSubmit")
    WebElement adminLoginBtn;
    @FindBy(id = "login-smeCode")
    WebElement corpCode;
    @FindBy(id = "login-username")
    WebElement userName;
    @FindBy(id = "login-password")
    WebElement password;
    @FindBy(id = "login-loginSubmit")
    WebElement loginBtn;
    @FindBy(xpath = "//mat-icon[contains(text(),'keyboard_arrow_down')]/ancestor::button[@class='user-button mat-button']")
    public WebElement logOutMenu;
    @FindBy(xpath = "//button/span[contains(text(),'Logout')]")
    public WebElement logOutBtn;

    public LoginPage(WebDriver driver, NgWebDriver ngWebDriver) {
        super(driver, ngWebDriver);
    }

    // login action
    public String login(LoginDM loginObj) {
        String errorsMessage = "";
        try {
            adminUserName.clear();
            adminPassword.clear();
            adminUserName.sendKeys(loginObj.getUserMail());
            adminPassword.sendKeys(loginObj.getPassword());
            adminLoginBtn.click();

            //Check if there is any error message displayed due to missing required or invalid data
            if (!loginObj.getExpectedMessage().trim().equalsIgnoreCase(GeneralConstants.SUCCESS)) {
                if (loginObj.getExpectedMessage().trim().contains("Authentication")) {
                    //errorsMessage = alertError.getText();
                    WebDriverWait wait = new WebDriverWait(driver, 5);
                    wait.until(ExpectedConditions.alertIsPresent());
                    Alert alert = driver.switchTo().alert();
                    errorsMessage = alert.getText();
                    alert.accept();
                } else
                    errorsMessage = getAllErrMsgs();
                //In case user didn't login successfully, return all displayed error messages in one string separated by #
                if (!errorsMessage.isEmpty())
                    return errorsMessage;
            }

        } catch (Exception e) {
            Log.error("Error occured in " + new Object() {
            }
                    .getClass().getName() + "." + new Object() {
            }
                    .getClass()
                    .getEnclosingMethod()
                    .getName() + " for testcase *** " + loginObj.getTestCaseTitle() + " ***", e);
            return GeneralConstants.FAILED;
        }

        // else it the case that user logged in successfully then return success
        return GeneralConstants.SUCCESS;

    }

    // login successfully to the app to be able to navigate to application's page and perform tests
    public String loginSuccessfully(String userMail, String Password) {
        try {
            waitForPageToLoad();
            adminUserName.sendKeys(userMail);
            adminPassword.sendKeys(Password);
            adminLoginBtn.click();
        } catch (Exception e) {
            Log.fatal("BLOCKING ISSUE - CAN NOT LOGIN TO APPLIATION");
            Log.error("Error occured While logging in " + new Object() {
            }
                    .getClass().getName() + "." + new Object() {
            }
                    .getClass()
                    .getEnclosingMethod()
                    .getName(), e);
            // User could not login to application. This is a blocking issue
            return GeneralConstants.FAILED;
        }
        // else it the case that user logged in successfully then return success
        return GeneralConstants.SUCCESS;
    }

    public String loginWithSuperAdmin(String application) {
        try {
            String userName="";
            String password="";
            waitForPageToLoad();
            WebDriverWait wait = new WebDriverWait(driver, 60);
            if (application.equalsIgnoreCase(GeneralConstants.ORANGE_APP)) {
                driver.get(generalCofigsProps.getProperty(GeneralConstants.SERVER_URL) + GeneralConstants.ORANGE_RESOURCE + GeneralConstants.SUPER_ADMIN);
                userName = generalCofigsProps.getProperty(GeneralConstants.ORANGE_SUPER_ADMIN_USER_MAIL);
                password = generalCofigsProps.getProperty(GeneralConstants.ORANGE_SUPER_ADMIN_USER_PASSWORD);
            }
            else if (application.equalsIgnoreCase(GeneralConstants.MFI_APP)) {
                driver.get(generalCofigsProps.getProperty(GeneralConstants.SERVER_URL) + GeneralConstants.MFI_RESOURCE + GeneralConstants.SUPER_ADMIN);
                userName = generalCofigsProps.getProperty(GeneralConstants.MFI_SUPER_ADMIN_USER_MAIL);
                password = generalCofigsProps.getProperty(GeneralConstants.MFI_SUPER_ADMIN_USER_PASSWORD);
            }
            wait.until(ExpectedConditions.visibilityOf(adminUserName));
            adminUserName.sendKeys(userName);
            adminPassword.sendKeys(password);
            adminLoginBtn.click();
        } catch (Exception e) {
            Log.fatal("BLOCKING ISSUE - CAN NOT LOGIN TO APPLIATION");
            Log.error("Error occured While logging in " + new Object() {
            }
                    .getClass().getName() + "." + new Object() {
            }
                    .getClass()
                    .getEnclosingMethod()
                    .getName(), e);
            // User could not login to application. This is a blocking issue
            return GeneralConstants.FAILED;
        }
        // else it the case that user logged in successfully then return success
        return GeneralConstants.SUCCESS;
    }

    public String logOut() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, 60);
            Log.info("Logout from Current User");
            wait.until(ExpectedConditions.visibilityOf(logOutMenu));
            logOutMenu.click();
            wait.until(ExpectedConditions.visibilityOf(logOutBtn));
            logOutBtn.click();
        } catch (Exception e) {
            Log.error("Error occured in " + new Object() {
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

    public String loginWithCorpAdminOrMakerOrChecker(MainDataModel mainDataModel) {
        try {
            if (driver.getCurrentUrl().contains(GeneralConstants.ORANGE_RESOURCE))
                driver.get(generalCofigsProps.getProperty(GeneralConstants.SERVER_URL) + GeneralConstants.ORANGE_RESOURCE + GeneralConstants.CORP_ADMIN_MAKER_CHECKER);
            else if (driver.getCurrentUrl().contains(GeneralConstants.MFI_RESOURCE))
                driver.get(generalCofigsProps.getProperty(GeneralConstants.SERVER_URL) + GeneralConstants.MFI_RESOURCE + GeneralConstants.CORP_ADMIN_MAKER_CHECKER);
            WebDriverWait wait = new WebDriverWait(driver, 60);
            wait.until(ExpectedConditions.visibilityOf(loginBtn));
            Log.info("Login With " + mainDataModel.getUserName() + " and Password " + mainDataModel.getPassword() + " and Corporate Code " + mainDataModel.getCorpCode());
            corpCode.sendKeys(mainDataModel.getCorpCode());
            userName.sendKeys(mainDataModel.getUserName());
            password.sendKeys(mainDataModel.getPassword());
            loginBtn.click();
        } catch (Exception e) {
            Log.fatal("BLOCKING ISSUE - CAN NOT LOGIN TO APPLIATION");
            Log.error("Error occured While logging in " + new Object() {
            }
                    .getClass().getName() + "." + new Object() {
            }
                    .getClass()
                    .getEnclosingMethod()
                    .getName(), e);
            // User could not login to application. This is a blocking issue
            return GeneralConstants.FAILED;
        }
        // else it the case that user logged in successfully then return success
        return GeneralConstants.SUCCESS;
    }

    public String loginWithCorpAdminOrMakerOrChecker(String userType) {
        try {
            String corporateCode="";
            String userEmail="";
            String userPassword="";
            if (driver.getCurrentUrl().contains(GeneralConstants.ORANGE_RESOURCE)) {
                driver.get(generalCofigsProps.getProperty(GeneralConstants.SERVER_URL) + GeneralConstants.ORANGE_RESOURCE + GeneralConstants.CORP_ADMIN_MAKER_CHECKER);
                corporateCode = generalCofigsProps.getProperty(GeneralConstants.ORANGE_CORP_CODE);
                switch (userType) {
                    case (GeneralConstants.CORP_ADMIN_USER):
                        userEmail = generalCofigsProps.getProperty(GeneralConstants.ORANGE_CORP_ADMIN_USER_MAIL);
                        userPassword = generalCofigsProps.getProperty(GeneralConstants.ORANGE_CORP_ADMIN_USER_PASSWORD);
                        break;
                    case (GeneralConstants.MAKER_USER):
                        userEmail = generalCofigsProps.getProperty(GeneralConstants.ORANGE_MAKER_USER_MAIL);
                        userPassword = generalCofigsProps.getProperty(GeneralConstants.ORANGE_MAKER_USER_PASSWORD);
                        break;
                    case (GeneralConstants.CHECKER_USER):
                        userEmail = generalCofigsProps.getProperty(GeneralConstants.ORANGE_CHECKER_USER_MAIL);
                        userPassword = generalCofigsProps.getProperty(GeneralConstants.ORANGE_CHECKER_USER_PASSWORD);
                        break;
                }

            } else if (driver.getCurrentUrl().contains(GeneralConstants.MFI_RESOURCE)) {
                driver.get(generalCofigsProps.getProperty(GeneralConstants.SERVER_URL) + GeneralConstants.MFI_RESOURCE + GeneralConstants.CORP_ADMIN_MAKER_CHECKER);
                corporateCode = generalCofigsProps.getProperty(GeneralConstants.MFI_CORP_CODE);
                switch (userType) {
                    case (GeneralConstants.CORP_ADMIN_USER):
                        userEmail = generalCofigsProps.getProperty(GeneralConstants.MFI_CORP_ADMIN_USER_MAIL);
                        userPassword = generalCofigsProps.getProperty(GeneralConstants.MFI_CORP_ADMIN_USER_PASSWORD);
                        break;
                    case (GeneralConstants.MAKER_USER):
                        userEmail = generalCofigsProps.getProperty(GeneralConstants.MFI_MAKER_USER_MAIL);
                        userPassword = generalCofigsProps.getProperty(GeneralConstants.MFI_MAKER_USER_PASSWORD);
                        break;
                    case (GeneralConstants.CHECKER_USER):
                        userEmail = generalCofigsProps.getProperty(GeneralConstants.MFI_CHECKER_USER_MAIL);
                        userPassword = generalCofigsProps.getProperty(GeneralConstants.MFI_CHECKER_USER_PASSWORD);
                        break;
                }
            }
            WebDriverWait wait = new WebDriverWait(driver, 60);
            wait.until(ExpectedConditions.visibilityOf(loginBtn));
            Log.info("Login With " + userEmail + " and Password " + userPassword + " and Corporate Code  " + corporateCode);
            corpCode.sendKeys(corporateCode);
            userName.sendKeys(userEmail);
            password.sendKeys(userPassword);
            loginBtn.click();
        } catch (Exception e) {
            Log.fatal("BLOCKING ISSUE - CAN NOT LOGIN TO APPLIATION");
            Log.error("Error occured While logging in " + new Object() {
            }
                    .getClass().getName() + "." + new Object() {
            }
                    .getClass()
                    .getEnclosingMethod()
                    .getName(), e);
            // User could not login to application. This is a blocking issue
            return GeneralConstants.FAILED;
        }
        // else it the case that user logged in successfully then return success
        return GeneralConstants.SUCCESS;
    }
}