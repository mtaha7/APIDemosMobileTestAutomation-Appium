package com.fawry.corp.automation.pages.otherusers;

import com.fawry.corp.automation.constants.GeneralConstants;
import com.fawry.corp.automation.pages.MainPage;
import com.fawry.corp.automation.utils.Log;
import com.paulhammant.ngwebdriver.NgWebDriver;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;


public class OthersHomePage extends MainPage {
    @FindBy(xpath = "//span[contains(text(),'New Corp')]/parent::button")
    public WebElement newCorpBtn;
    @FindBy(xpath = "//span[contains(text(),'Corporate Info')]/parent::a")
    public WebElement corporateInfoMenuItem;
    @FindBy(xpath = "//a[@href='/corporate-wallets/orange/info/basicinfo']")
    public WebElement basicInfoSubMenuItem;
    @FindBy(xpath = "//a[@href='/corporate-wallets/orange/info/contactinfo']")
    public WebElement contactInfoSubMenuItem;
    @FindBy(xpath = "//span[contains(text(),'Load Corporate Account')]/parent::a")
    public WebElement loadCorporateAccountInfoMenuItem;
    @FindBy(xpath = "//span[contains(text(),'Link Cards')]/parent::a")
    public WebElement linkCardsMenuItem;
    @FindBy(xpath = "//span[contains(text(),'Loans Disbursement')]/parent::a")
    public WebElement loanDisbursementMenuItem;
    @FindBy(xpath = "//a[@href='/corporate-wallets/mfi/refill/new-request']")
    public WebElement newLoadRequestSubMenuItem;
    @FindBy(xpath = "//a[@href='/corporate-wallets/mfi/refill/requests']")
    public WebElement loadRequestsSubMenuItem;
    @FindBy(xpath = "//a[@href='/corporate-wallets/mfi/refill/history']")
    public WebElement loadHistorySubMenuItem;
    @FindBy(xpath = "//a[@href='/corporate-wallets/mfi/cards/requests']")
    public WebElement linkCardsRequestsSubMenuItem;
    @FindBy(xpath = "//a[@href='/corporate-wallets/mfi/cards/upload']")
    public WebElement uploadLinkCardsSubMenuItem;
    @FindBy(xpath = "//a[@href='/corporate-wallets/mfi/payroll/review']")
    public WebElement loanDisbursementRequestsSubMenuItem;
    @FindBy(xpath = "//a[@href='/corporate-wallets/mfi/payroll/upload']")
    public WebElement uploadLoanDisbursementSubMenuItem;
    @FindBy(xpath = "//a[@href='/corporate-wallets/mfi/payroll/history']")
    public WebElement loanDisbursementHistorySubMenuItem;
    @FindBy(xpath = "//span[contains(text(),'Corporate Accounts')]/parent::a")
    public WebElement corporateAccountsMenuItem;
    @FindBy(xpath = "//a[@href='/corporate-wallets/mfi/wallets/accounts']")
    public WebElement accountsSubMenuItem;
    @FindBy(xpath = "//a[@href='/corporate-wallets/mfi/wallets/accounts-requests']")
    public WebElement accountsRequestsSubMenuItem;
    @FindBy(xpath = "//a[@href='/corporate-wallets/mfi/employee/upload']")
    public WebElement uploadAccountsSubMenuItem;

    //invoke parent's constructor
    public OthersHomePage(WebDriver driver, NgWebDriver ngWebDriver) {
        super(driver, ngWebDriver);
    }

//    list page's actions

    public String validateOtherUsersRoles() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, 2);
            wait.until(ExpectedConditions.visibilityOf(newCorpBtn));
        } catch (Exception e) {
            return GeneralConstants.FAILED;
        }
        return GeneralConstants.SUCCESS;
    }

    public String navigateToCorporateBasicInfoSubMenuItem() {
        try {
            Log.info("Navigate to Corporate Basic Info Sub Menu Item");
            WebDriverWait wait = new WebDriverWait(driver, 60);
            wait.until(ExpectedConditions.visibilityOf(corporateInfoMenuItem)).click();
            basicInfoSubMenuItem.click();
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

    public String navigateToCorporateContactInfoSubMenuItem() {
        try {
            Log.info("Navigate to Corporate Contact Info Sub Menu Item");
            WebDriverWait wait = new WebDriverWait(driver, 60);
            wait.until(ExpectedConditions.visibilityOf(corporateInfoMenuItem)).click();
            corporateInfoMenuItem.click();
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

    public String navigateToNewLoadRequestSubMenuItem() {
        try {
            Log.info("Navigate to New Load Request Sub Menu Item");
            WebDriverWait wait = new WebDriverWait(driver, 60);
            wait.until(ExpectedConditions.visibilityOf(loadCorporateAccountInfoMenuItem)).click();
            newLoadRequestSubMenuItem.click();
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

    public String navigateToLoadRequestsSubMenuItem() {
        try {
            Log.info("Navigate to Load Requests Sub Menu Item");
            WebDriverWait wait = new WebDriverWait(driver, 60);
            wait.until(ExpectedConditions.visibilityOf(loadCorporateAccountInfoMenuItem)).click();
            loadRequestsSubMenuItem.click();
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

    public String navigateToLoadHistorySubMenuItem() {
        try {
            waitForPageToLoad();
            Log.info("Navigate to Load History Sub Menu Item");
            WebDriverWait wait = new WebDriverWait(driver, 60);
            wait.until(ExpectedConditions.visibilityOf(loadCorporateAccountInfoMenuItem)).click();
            loadHistorySubMenuItem.click();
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

    public String navigateToLinkCardsRequestsSubMenuItem() {
        try {
            waitForPageToLoad();
            Log.info("Navigate to Link Cards Requests Sub Menu Item");
            WebDriverWait wait = new WebDriverWait(driver, 60);
            wait.until(ExpectedConditions.visibilityOf(linkCardsMenuItem)).click();
            linkCardsRequestsSubMenuItem.click();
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

    public String navigateToUploadLinkCardsSubMenuItem() {
        try {
            waitForPageToLoad();
            Log.info("Navigate to Upload Link Cards Requests Sub Menu Item");
            WebDriverWait wait = new WebDriverWait(driver, 60);
            wait.until(ExpectedConditions.visibilityOf(linkCardsMenuItem)).click();
            uploadLinkCardsSubMenuItem.click();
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

    public String navigateToLoanDisbursementRequestsSubMenuItem() {
        try {
            waitForPageToLoad();
            Log.info("Navigate to Loan Disbursement Requests Sub Menu Item");
            WebDriverWait wait = new WebDriverWait(driver, 60);
            wait.until(ExpectedConditions.visibilityOf(loanDisbursementMenuItem)).click();
            loanDisbursementRequestsSubMenuItem.click();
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

    public String navigateToUploadLoanDisbursementSubMenuItem() {
        try {
            waitForPageToLoad();
            Log.info("Navigate to Upload Loan Disbursement Requests Sub Menu Item");
            WebDriverWait wait = new WebDriverWait(driver, 60);
            wait.until(ExpectedConditions.visibilityOf(loanDisbursementMenuItem)).click();
            uploadLoanDisbursementSubMenuItem.click();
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

    public String navigateToLoanDisbursementHistorySubMenuItem() {
        try {
            waitForPageToLoad();
            Log.info("Navigate to Loan Disbursement History Sub Menu Item");
            WebDriverWait wait = new WebDriverWait(driver, 60);
            wait.until(ExpectedConditions.visibilityOf(loanDisbursementMenuItem)).click();
            loanDisbursementHistorySubMenuItem.click();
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

    public String navigateToAccountsSubMenuItem() {
        try {
            waitForPageToLoad();
            Log.info("Navigate to Accounts Sub Menu Item");
            WebDriverWait wait = new WebDriverWait(driver, 60);
            wait.until(ExpectedConditions.visibilityOf(corporateAccountsMenuItem)).click();
            accountsSubMenuItem.click();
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

    public String navigateToAccountsRequestsSubMenuItem() {
        try {
            waitForPageToLoad();
            Log.info("Navigate to Accounts Requests Sub Menu Item");
            WebDriverWait wait = new WebDriverWait(driver, 60);
            wait.until(ExpectedConditions.visibilityOf(corporateAccountsMenuItem)).click();
            accountsRequestsSubMenuItem.click();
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

    public String navigateToUploadAccountsRequestsSubMenuItem() {
        try {
            waitForPageToLoad();
            Log.info("Navigate to Upload Accounts Requests Sub Menu Item");
            WebDriverWait wait = new WebDriverWait(driver, 60);
            wait.until(ExpectedConditions.visibilityOf(corporateAccountsMenuItem)).click();
            uploadAccountsSubMenuItem.click();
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
}
