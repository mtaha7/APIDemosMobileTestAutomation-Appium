package org.scfhs.unified.solution.automation.pages.us;

import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;
import org.scfhs.unified.solution.automation.constants.GeneralConstants;
import org.scfhs.unified.solution.automation.dataModels.LoginDM;
import org.scfhs.unified.solution.automation.pages.MainPage;
import org.scfhs.unified.solution.automation.utils.Log;

public class LoginPage extends MainPage {
    AppiumDriver driver;
    public LoginPage(AppiumDriver driver) {
        super(driver);
        this.driver = driver;
    }

    private By userNameFld = By.xpath("(//android.view.View[@content-desc='Remember me']/preceding-sibling::android.widget.EditText)[1] | //*[@id='Username']");
    private By loginWithPasswordBtn = By.xpath("//android.view.View[@content-desc='Login With Password']");
    private By passwordFld = By.xpath("(//android.view.View[@content-desc='Remember me']/preceding-sibling::android.widget.EditText)[2] | //*[@id='Password']");
    private By loginBtn = By.xpath("(//android.view.View[@content-desc='Log in'])[2] | //button[contains(text(),'Login') and @type = 'submit']");
    private By otpFld = By.xpath("//android.view.View[contains(@content-desc,'We have sent you an OTP code')]/following-sibling::android.widget.EditText | //input[contains(@id,'otp')]");
    private By signUpBtn = By.xpath("//android.widget.Button[@content-desc='Sign Up']");
    private By userNotFoundMsg = By.xpath("//android.view.View[contains(@content-desc,'Requested User is not found')]");
    private By invalidLoginDataMsg = By.xpath("//android.view.View[contains(@content-desc,'Invalid Login Data')]");
    private By mummarisBtn = By.linkText("Mumaris+");

    String suspendedUserMail = generalConfigsProps.getProperty(GeneralConstants.US_SUSPENDED_USER);
    String otp = generalConfigsProps.getProperty(GeneralConstants.ONE_TIME_PASSWORD);

    public String appLogin(String userMail, String password) {
        try {

            Log.info("***** Setting User Email To : " + userMail + " *****");
            driver.findElement(userNameFld).click();
            driver.findElement(userNameFld).sendKeys(userMail);
            Log.info("***** Clicking on Next Button *****");
            driver.findElement(nextBtn).click();
            if (userMail.equalsIgnoreCase(suspendedUserMail)) {
                Log.info("***** Clicking on Login With Password Button *****");
                driver.findElement(loginWithPasswordBtn).click();
            }
            waitUntilElementVisible(passwordFld);
            Log.info("***** Setting Password To : " + password + " *****");
            driver.findElement(passwordFld).click();
            driver.findElement(passwordFld).sendKeys(password);
            Log.info("***** Clicking on Login Button *****");
            driver.findElement(loginBtn).click();
//            Log.info("***** Setting OTP To : " + otp + " *****");
//            driver.findElement(otpFld).click();
//            driver.findElement(otpFld).sendKeys(otp);
            Log.info("***** Clicking on No Button *****");
            driver.findElement(noBtn).click();
            waitUntilElementVisible(homeBtn);
        } catch (Exception e) {
            Log.error("Error occurred in " + new Object() {
            }.getClass().getName() + "." + new Object() {
            }.getClass().getEnclosingMethod().getName(), e);
            return GeneralConstants.FAILED;
        }
        return GeneralConstants.SUCCESS;
    }

    public String validateLoginScenarios(LoginDM loginDM) {
        try {
            String actual = "";
            Log.info("***** Setting User Email To : " + loginDM.getUserEmail() + " *****");
            driver.findElement(userNameFld).click();
            driver.findElement(userNameFld).clear();
            driver.findElement(userNameFld).sendKeys(loginDM.getUserEmail());
            Log.info("***** Clicking on Next Button *****");
            driver.findElement(nextBtn).click();
            if (loginDM.getErrorMessage().contains(GeneralConstants.USER_NOT_FOUND)) {
                waitUntilElementPresent(userNotFoundMsg);
                actual = verifyTextContains(userNotFoundMsg, loginDM.getErrorMessage());
                if (actual.equalsIgnoreCase(GeneralConstants.FAILED))
                    return GeneralConstants.FAILED;
            }
            else if (loginDM.getErrorMessage().contains(GeneralConstants.INVALID_LOGIN_DATA)) {
                Log.info("***** Setting Password To : " + loginDM.getPassword() + " *****");
                driver.findElement(passwordFld).click();
                driver.findElement(passwordFld).sendKeys(loginDM.getPassword());
                Log.info("***** Clicking on Login Button *****");
                driver.findElement(loginBtn).click();
                waitUntilElementPresent(invalidLoginDataMsg);
                actual = verifyTextContains(invalidLoginDataMsg, loginDM.getErrorMessage());
                if (actual.equalsIgnoreCase(GeneralConstants.FAILED))
                    return GeneralConstants.FAILED;
            }
            else {
                driver.findElement(passwordFld).click();
                driver.findElement(passwordFld).clear();
                Log.info("***** Setting Password To : " + loginDM.getPassword() + " *****");
                driver.findElement(passwordFld).click();
                driver.findElement(passwordFld).sendKeys(loginDM.getPassword());
                Log.info("***** Clicking on Login Button *****");
                driver.findElement(loginBtn).click();
                Log.info("***** Setting OTP To : " + otp + " *****");
                driver.findElement(otpFld).click();
                driver.findElement(otpFld).sendKeys(otp);
                Log.info("***** Clicking on No Button *****");
                driver.findElement(noBtn).click();
                waitUntilElementVisible(homeBtn);
            }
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
            Log.info("***** Clicking on Sign Up Button *****");
            waitUntilElementVisible(signUpBtn);
            driver.findElement(signUpBtn).click();
        } catch (Exception e) {
            Log.error("Error occurred in " + new Object() {
            }.getClass().getName() + "." + new Object() {
            }.getClass().getEnclosingMethod().getName(), e);
            return GeneralConstants.FAILED;
        }
        // else it the case that user logged in successfully then return success
        return GeneralConstants.SUCCESS;
    }

    public String loginWithNewlyCreatedAccount(String userMail, String userPassword) {
        try {
            if (userMail.contains(GeneralConstants.EMAIL_DOMAIN)) {
                try {
                    setImplicitWait(GeneralConstants.MIN_TIMEOUT);
                    Log.info("***** Clicking on Mummaris+ Button *****");
                    try {
                        driver.findElement(mummarisBtn).isDisplayed();
                        driver.findElement(mummarisBtn).click();
                    } catch (Exception exception) {
                        Log.info("***** Mummaris+ Button is not Displayed *****");
                    }
                    Log.info("***** Setting User Email to : " + userMail + " *****");
                    driver.findElement(userNameFld).sendKeys(userMail);
                    Log.info("***** Clicking on Next Button *****");
                    driver.findElement(nextBtn).click();
                } catch (Exception e) {
                    Log.info("***** Next is not visible *****");
                } finally {
                    setImplicitWait(GeneralConstants.GLOBAL_TIMEOUT);
                }

            }
            Log.info("***** Setting Password to : " + userPassword + " *****");
            driver.findElement(passwordFld).sendKeys(userPassword);
            Log.info("***** Clicking on Login Button *****");
            driver.findElement(loginBtn).click();
            Log.info("***** Setting OTP to : " + otp + " *****");
            driver.findElement(otpFld).sendKeys(otp);
            waitUntilElementVisible(homeBtn);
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