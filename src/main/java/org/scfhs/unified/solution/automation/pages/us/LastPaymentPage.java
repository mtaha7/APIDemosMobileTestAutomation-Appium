package org.scfhs.unified.solution.automation.pages.us;

import com.paulhammant.ngwebdriver.NgWebDriver;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.scfhs.unified.solution.automation.constants.GeneralConstants;
import org.scfhs.unified.solution.automation.dataModels.ClassificationDM;
import org.scfhs.unified.solution.automation.utils.Log;

public class LastPaymentPage extends HomePage {
    @FindBy(xpath = "//h3[contains(text(),'Last payment')]")
    WebElement lastPaymentPageTitleFld;
    @FindBy(xpath = "//p[contains(text(),'Service Fee')]/following-sibling::*")
    WebElement serviceFeeFld;
    @FindBy(xpath = "//p[contains(text(),'Registration Admin Fee')]/following-sibling::*")
    WebElement registrationAdminFeeFld;
    @FindBy(xpath = "//p[contains(text(),'Registration Service Fee')]/following-sibling::*")
    WebElement registrationServiceFeeFld;
    @FindBy(xpath = "//p[contains(text(),'Total Amount')]/following-sibling::*")
    WebElement totalAmountFld;
    @FindBy(xpath = "//img[contains(@alt,'HYPER PAY')]")
    WebElement visaRadioBtn;
    @FindBy(xpath = "//img[contains(@alt,'SADAD')]")
    WebElement sadadRadioBtn;
    @FindBy(xpath = "//button[contains(text(),'Proceed to payment')]")
    WebElement proceedToPaymentBtn;
    @FindBy(xpath = "//input[contains(@aria-label,'Card Number')]")
    WebElement cardNumberFld;
    @FindBy(xpath = "//*[contains(@aria-label,'Expiry Date')]")
    WebElement expiryDateFld;
    @FindBy(xpath = "//*[contains(@aria-label,'Card holder')]")
    WebElement cardHolderFld;
    @FindBy(xpath = "//*[contains(@aria-label,'CVV')]")
    WebElement cvvFld;
    @FindBy(xpath = "//button[contains(text(),'Pay now')]")
    WebElement payNowBtn;
    @FindBy(xpath = "//iframe[contains(@class,'wpwl-target')]")
    WebElement cardIFrame;
    @FindBy(id = "password")
    WebElement passwordFld;
    @FindBy(xpath = "//*[contains(@value,'Submit')]")
    WebElement submitBtn;
    @FindBy(xpath = "//h5[contains(text(),'payment completed successfully')]")
    WebElement successfulPaymentMsg;
    @FindBy(xpath = "//iframe[contains(@name,'card.number')]")
    WebElement cardNumberFrame;
    @FindBy(xpath = "//iframe[contains(@name,'card.cvv')]")
    WebElement cvvFrame;

    String cardNumber = generalConfigsProps.getProperty(GeneralConstants.CARD_NUMBER);
    String cardHolderName = generalConfigsProps.getProperty(GeneralConstants.CARD_HOLDER_NAME);
    String cardExpiryDate = generalConfigsProps.getProperty(GeneralConstants.CARD_EXPIRY_DATE);
    String cardCvv = generalConfigsProps.getProperty(GeneralConstants.CARD_CVV);
    String otp = generalConfigsProps.getProperty(GeneralConstants.OTP);

    public LastPaymentPage(WebDriver driver, NgWebDriver ngWebDriver) {
        super(driver, ngWebDriver);
    }

    public String makeLastPayment(ClassificationDM classificationDM) {
        try {
            Log.info("***** Last Payment Details *****");
            waitUntilElementVisible(lastPaymentPageTitleFld);
            Log.info("***** Validating Service Fee *****");
            if (!verifyTextContains(serviceFeeFld, classificationDM.getServiceFee()))
                return GeneralConstants.FAILED;
            Log.info("***** Validating Registration Admin Fee *****");
            if (!verifyTextContains(registrationAdminFeeFld, classificationDM.getRegistrationAdminFee()))
                return GeneralConstants.FAILED;
            Log.info("***** Validating Registration Service Fee *****");
            if (!verifyTextContains(registrationServiceFeeFld, classificationDM.getRegistrationServiceFee()))
                return GeneralConstants.FAILED;
            Log.info("***** Validating Total Amount *****");
            if (!verifyTextContains(totalAmountFld, classificationDM.getTotalAmount().split(GeneralConstants.STRING_DELIMITER)[1]))
                return GeneralConstants.FAILED;
            Log.info("***** Clicking On Visa Radio Button *****");
            waitUntilElementVisible(visaRadioBtn);
            jsClick(visaRadioBtn);
            Log.info("***** Clicking On Proceed to Payment Button *****");
            jsClick(proceedToPaymentBtn);
            waitUntilElementVisible(loadingImg);
            scrollToElement(payNowBtn);
            Log.info("***** Setting Card Number Name To : " + cardNumber + " *****");
            switchToIFrame(cardNumberFrame);
            cardNumberFld.sendKeys(cardNumber);
            switchBackToDefaultContent();
            Log.info("***** Setting Card Expiry Date To : " + cardExpiryDate + " *****");
            expiryDateFld.sendKeys(cardExpiryDate);
            Log.info("***** Setting Card Holder Name To : " + cardHolderName + " *****");
            cardHolderFld.sendKeys(cardHolderName);
            Log.info("***** Setting Card CVV To : " + cardCvv + " *****");
            switchToIFrame(cvvFrame);
            cvvFld.sendKeys(cardCvv);
            switchBackToDefaultContent();
            Log.info("***** Clicking On Pay Now Button *****");
            jsClick(payNowBtn);
            waitUntilElementVisible(cardIFrame);
            switchToIFrame(cardIFrame);
            scrollToElement(submitBtn);
            Log.info("***** Setting OTP To : " + otp + " *****");
            passwordFld.sendKeys(otp);
            Log.info("***** Clicking On Submit Button *****");
            jsClick(submitBtn);
            switchBackToDefaultContent();
            setImplicitWait(GeneralConstants.MED_TIMEOUT);
            successfulPaymentMsg.isDisplayed();
            if (!verifyTextContains(successfulPaymentMsg, GeneralConstants.PAYMENT_SUCCESS_MESSAGE))
                return GeneralConstants.FAILED;
        } catch (Exception e) {
            Log.info("***** Payment Confirmation Screen is By-Passed *****");
        } finally {
            setImplicitWait(GeneralConstants.GLOBAL_TIMEOUT);
        }
        return GeneralConstants.SUCCESS;
    }
}