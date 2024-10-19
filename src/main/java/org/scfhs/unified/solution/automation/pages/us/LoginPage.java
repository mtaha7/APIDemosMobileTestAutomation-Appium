package org.scfhs.unified.solution.automation.pages.us;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.scfhs.unified.solution.automation.constants.GeneralConstants;
import org.scfhs.unified.solution.automation.dataModels.LoginDM;
import org.scfhs.unified.solution.automation.pages.common.MainPage;
import org.scfhs.unified.solution.automation.utils.Log;
import com.paulhammant.ngwebdriver.NgWebDriver;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.scfhs.unified.solution.automation.utils.PropertiesFilesHandler;

public class LoginPage extends MainPage {

    @FindBy(id = "Username")
    WebElement userNameFld;
    @FindBy(id = "Password")
    WebElement passwordFld;
    @FindBy(xpath = "//button[contains(text(),'Login') and @type = 'submit']")
    WebElement loginBtn;
    @FindBy(xpath = "//button[contains(text(),'Login with Nafath')]")
    WebElement loginWithNafathBtn;
    @FindBy(xpath = "//button[contains(text(),'Login With Password')]")
    WebElement loginWithPasswordBtn;
    @FindBy(id = "Username-error")
    WebElement emptyUserNameErrorMsg;
    @FindBy(id = "Password-error")
    WebElement emptyPasswordErrorMsg;
    @FindBy(linkText = "Cancel")
    WebElement cancelBtn;
    @FindBy(linkText = "Sign up")
    WebElement signUpBtn;
    @FindBy(linkText = "Mumaris+")
    WebElement mummarisBtn;
    @FindBy(linkText = "Matching")
    WebElement matchingBtn;
    @FindBy(xpath = "//input[contains(@id,'otp')]")
    WebElement otpFld;
    @FindBy(xpath = "//label[contains(text(),'Errors')]/following-sibling::ul/li")
    WebElement emptyUSerNameOrPasswordMsg;
    @FindBy(xpath = "//a[@routerlink='dashboard']/span")
    WebElement homeMenuItem;

    String saudiUserMail = generalConfigsProps.getProperty(GeneralConstants.US_SAUDI_USER);
    String otp = generalConfigsProps.getProperty(GeneralConstants.ONE_TIME_PASSWORD);

    String alternateMummarisbtn = "Mumaris+";
    String alternateNextBtn = "//button[contains(text(),'Next')]";


    public LoginPage(WebDriver driver, NgWebDriver ngWebDriver) {
        super(driver, ngWebDriver);
    }

    // login successfully to the app to be able to navigate to application's page and perform tests
    public String loginSuccessfully(String userMail, String userPassword) {
        try {
            Log.info("***** Setting User Email to : " + userMail + " *****");
            userNameFld.sendKeys(userMail);
            Log.info("***** Clicking on Next Button *****");
            nextBtn.click();
            if (userMail.equalsIgnoreCase(saudiUserMail)) {
                Log.info("***** Clicking on Login With Password Button *****");
                loginWithPasswordBtn.click();
            } else if (userMail.contains(GeneralConstants.EMAIL_DOMAIN)) {
                try {
                    setImplicitWait(GeneralConstants.MIN_TIMEOUT);
                    Log.info("***** Clicking on Mummaris+ Button *****");
                    try {
                        driver.findElement(By.linkText(alternateMummarisbtn)).isDisplayed();
                        mummarisBtn.click();
                    } catch (Exception exception) {
                        Log.info("***** Mummaris+ Button is not Displayed *****");
                    }
                    Log.info("***** Setting User Email to : " + userMail + " *****");
                    userNameFld.sendKeys(userMail);
                    Log.info("***** Clicking on Next Button *****");
                    driver.findElement(By.xpath(alternateNextBtn)).click();
                } catch (Exception e) {
                    Log.info("***** Next is not visible *****");
                } finally {
                    setImplicitWait(GeneralConstants.GLOBAL_TIMEOUT);
                }

            }
            Log.info("***** Setting Password to : " + userPassword + " *****");
            passwordFld.sendKeys(userPassword);
            Log.info("***** Clicking on Login Button *****");
            loginBtn.click();
            Log.info("***** Setting OTP to : " + otp + " *****");
            otpFld.sendKeys(otp);
//            Log.info("***** Clicking on Send Button *****");
//            sendBtn.click();
            waitUntilElementVisible(homeMenuItem);
        } catch (Exception e) {
            Log.fatal("BLOCKING ISSUE - CAN NOT LOGIN TO APPLICATION");
            Log.error("Error occurred While logging in " + new Object() {
            }.getClass().getName() + "." + new Object() {
            }.getClass().getEnclosingMethod().getName(), e);
            // User could not log in to application. This is a blocking issue
            return GeneralConstants.FAILED;
        }
        // else it the case that user logged in successfully then return success
        return GeneralConstants.SUCCESS;
    }

    public String validateLoginScenarios(LoginDM loginDM) {
        try {
            Log.info("***** Setting User Email to : " + loginDM.getUserEmail() + " *****");
            userNameFld.sendKeys(loginDM.getUserEmail());
            Log.info("***** Clicking on Next Button *****");
            nextBtn.click();
            Log.info("***** Setting Password to : " + loginDM.getPassword() + " *****");
            passwordFld.sendKeys(loginDM.getPassword());
            Log.info("***** Clicking on Login Button *****");
            loginBtn.click();
            waitUntilElementVisible(emptyUSerNameOrPasswordMsg);
            if (!verifyTextContains(emptyUSerNameOrPasswordMsg, loginDM.getErrorMessage()))
                return GeneralConstants.FAILED;
            scrollToElement(cancelBtn);
            Log.info("***** Clicking on Cancel Button *****");
            jsClick(cancelBtn);
        } catch (Exception e) {
            Log.error("Error occurred in " + new Object() {
            }.getClass().getName() + "." + new Object() {
            }.getClass().getEnclosingMethod().getName(), e);
            return GeneralConstants.FAILED;
        }
        return GeneralConstants.SUCCESS;
    }

    public String navigateToSignUpPage() {
        try {
            Log.info("***** Clicking on Sign Up Tab *****");
            waitUntilElementVisible(signUpBtn);
            signUpBtn.click();
        } catch (Exception e) {
            Log.error("Error occurred in " + new Object() {
            }.getClass().getName() + "." + new Object() {
            }.getClass().getEnclosingMethod().getName(), e);
            return GeneralConstants.FAILED;
        }
        // else it the case that user logged in successfully then return success
        return GeneralConstants.SUCCESS;
    }

    public String loginToTrainingSystem(String userMail, String userPassword) {
        try {
            Log.info("***** Setting User Email to : " + userMail + " *****");
            userNameFld.sendKeys(userMail);
            Log.info("***** Setting Password to : " + userPassword + " *****");
            passwordFld.sendKeys(userPassword);
            Log.info("***** Clicking on Login Button *****");
            loginBtn.click();
        } catch (Exception e) {
            Log.fatal("BLOCKING ISSUE - CAN NOT LOGIN TO APPLICATION");
            Log.error("Error occurred While logging in " + new Object() {
            }.getClass().getName() + "." + new Object() {
            }.getClass().getEnclosingMethod().getName(), e);
            // User could not log in to application. This is a blocking issue
            return GeneralConstants.FAILED;
        }
        // else it the case that user logged in successfully then return success
        return GeneralConstants.SUCCESS;
    }
}