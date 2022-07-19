package com.fawry.corp.automation.pages.superuser;

import com.fawry.corp.automation.constants.GeneralConstants;
import com.fawry.corp.automation.dataModels.CorporateDM;
import com.fawry.corp.automation.dataModels.MainDataModel;
import com.fawry.corp.automation.pages.MainPage;
import com.fawry.corp.automation.utils.Log;
import com.paulhammant.ngwebdriver.NgWebDriver;
import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;


public class SuperHomePage extends MainPage {
    @FindBy(linkText = "Users")
    public WebElement usersMenuItem;
    @FindBy(partialLinkText = "Manage Us")
    public WebElement manageUserMenuItem;
    @FindBy(partialLinkText = "Activate Users Bat")
    public WebElement activateUsersBatchMenuItem;
    @FindBy(partialLinkText = "Upgrade User Termina")
    public WebElement upgradeUserTerminalBatchMenuItem;
    @FindBy(partialLinkText = "Upgrade Device Termi")
    public WebElement upgradeDeviceTerminalBatchMenuItem;
    @FindBy(partialLinkText = "Update User CSP Bat")
    public WebElement updateUserCSPBatchMenuItem;
    @FindBy(partialLinkText = "Expire User Password")
    public WebElement expireUserPasswordBatchMenuItem;
    @FindBy(partialLinkText = "Register Subscriber")
    public WebElement registerSubscriberBatchMenuItem;
    @FindBy(linkText = "Organizations")
    public WebElement organizationsMenuItem;
    @FindBy(partialLinkText = "Manage Organizati")
    public WebElement manageOrganizationMenuItem;
    @FindBy(linkText = "Terminal Versioning")
    public WebElement terminalVersioningMenuItem;
    @FindBy(xpath = "//a[@href=\'/mcc-portal/devices/appterminaltype\']")
    public WebElement manageTerminalTypesMenuItem;
    @FindBy(xpath = "//a[@href=\'/mcc-portal/devices/appterminaltypeversion\']")
    public WebElement manageTerminalTypeVersionsMenuItem;
    @FindBy(css = "a[href='#exceptionSubmenu']")
    public WebElement errorManagementMenuItem;
    @FindBy(css = "a[href='/mcc-portal/exceptions']")
    public WebElement manageErrorMessagesMenuItem;
    @FindBy(linkText = "Audit Management")
    public WebElement auditManagementMenuItem;
    @FindBy(partialLinkText = "Manage Auditi")
    public WebElement manageAuditingMenuItem;
    @FindBy(partialLinkText = "Manage Message Loggi")
    public WebElement manageMessageLoggingMenuItem;
    @FindBy(linkText = "Notification Message")
    public WebElement notificationMessageMenuItem;
    @FindBy(partialLinkText = "Manage Notificatio")
    public WebElement manageNotificationsMenuItem;
    @FindBy(partialLinkText = "إدارة العملاء")
    public WebElement manageClientsBtn;
    @FindBy(linkText = "Administration")
    public WebElement administrationMenuItem;
    @FindBy(partialLinkText = "Manage Cac")
    public WebElement manageCacheMenuItem;
    @FindBy(partialLinkText = "Manage Setti")
    public WebElement manageSettingMenuItem;
    @FindBy(partialLinkText = "Admin Use")
    public WebElement adminUsersMenuItem;
    @FindBy(partialLinkText = "Roles")
    public WebElement rolesMenuItem;
    @FindBy(xpath = "//mat-icon[contains(text(),'keyboard_arrow_down')]/ancestor::button[@class='user-button mat-button']")
    public WebElement logOutMenu;
    @FindBy(xpath = "//button/span[contains(text(),'Logout')]")
    public WebElement logOutBtn;
    @FindBy(xpath = "//div[contains(text(),'Are you sure you want to execute operation [Log Out] ?')]")
    public WebElement logOutMsg;
    @FindBy(xpath = "//span[contains(text(),'Ok')]/parent::button")
    public WebElement okBtn;
    @FindBy(xpath = "//span[contains(text(),'Cancel')]/parent::button")
    public WebElement cancelBtn;
    @FindBy(linkText = "الإعدادات")
    public WebElement settingsBtn;
    @FindBy(linkText = "إدارة نوع النشاط")
    public WebElement businessTypesManagementBtn;
    @FindBy(xpath = "//h2[@class='client-title']")
    public WebElement pageTitle;
    @FindBy(xpath = "//ul[@class='breadcrumb']")
    public WebElement pageBreadCrumb;
    // Initialize web elements
    @FindBy(xpath = "//button/span/div/span")
    WebElement welcomeMsg;
    @FindBy(xpath = "(//a[@href='#BatchesDropdown'])[2]")
    public WebElement uploadBatchesMenuBtn;
    @FindBy(xpath = "(//a[@href='/batches/bulk-client'])[2]")
    public WebElement clientBatchesBtn;
    @FindBy(xpath = "(//a[@href='/batches/bulk-loan'])[2]")
    public WebElement loanBatchesBtn;
    @FindBy(xpath = "//span[contains(text(),'New Corp')]/parent::button")
    public WebElement newCorpBtn;
    @FindBy(xpath = "//span[contains(text(),'Upload Corp')]/parent::button")
    public WebElement uploadCorpBtn;
    @FindBy(xpath = "//span[contains(text(),'Upload Admins')]/parent::button")
    public WebElement uploadAdminBtn;
    @FindBy(xpath = "//span[contains(text(),'Upload Acc')]/parent::button")
    public WebElement uploadAccBtn;
    @FindBy(xpath = "//input[@placeholder='Search by name or official id value']")
    public WebElement searchCorpFld;
    @FindBy(xpath = "//span[@class='countStyle'][1]/div[1]")
    public WebElement corpsCountFld;
    @FindBy(xpath = "//span[@class='countStyle'][2]/div[1]")
    public WebElement adminsCountFld;
    @FindBy(xpath = "//span[@class='countStyle'][3]/div[1]")
    public WebElement employeesCountFld;
    @FindBy(xpath = "//div[contains(text(),'Pool Account')]/parent::div")
    public WebElement poolAccountTab;
    @FindBy(xpath = "//div[contains(text(),'Accounts')]/parent::div")
    public WebElement accountsTab;
    @FindBy(xpath = "//div[contains(text(),'Corporate Branches')]/parent::div")
    public WebElement branchesTab;
    @FindBy(xpath = "//div[contains(text(),'Admin Users')]/parent::div")
    public WebElement adminUsersTab;
    @FindBy(xpath = "//div[contains(@class,'mat-tab-header-pagination-after')]")
    public WebElement nextBtn;
    @FindBy(xpath = "(//div[contains(text(),'Loans')]/parent::div)[1]")
    public WebElement loansTab;
    @FindBy(xpath = "(//div[contains(text(),'Loans')]/parent::div)[2]")
    public WebElement loansRequestsTab;
    @FindBy(xpath = "(//div[contains(text(),'Customers Accounts')]/parent::div)[1]")
    public WebElement customerAccountsTab;
    @FindBy(xpath = "(//div[contains(text(),'Customers Accounts')]/parent::div)[2]")
    public WebElement customerAccountsRequestsTab;
    @FindBy(xpath = "//div[contains(text(),'Auditing')]/parent::div")
    public WebElement auditingTab;

    //invoke parent's constructor
    public SuperHomePage(WebDriver driver, NgWebDriver ngWebDriver) {
        super(driver, ngWebDriver);
    }

//    list page's actions

    //get welcome message
    public String getWelcomeMsg() {
        String welocmeMsg = "";
        try {
            WebDriverWait wait = new WebDriverWait(driver, 60);
            welocmeMsg = wait.until(ExpectedConditions.visibilityOf(welcomeMsg)).getText();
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
        return welocmeMsg;
    }

    // Users Module

    public void selectUserMenuLink() {
        if (usersMenuItem.getAttribute("aria-expanded").equalsIgnoreCase("false"))
            usersMenuItem.sendKeys(Keys.RETURN);
    }

    public String navigateToManageUser() {
        try {
            Log.info("Navigate to Manage User page");
            selectUserMenuLink();
            manageUserMenuItem.sendKeys(Keys.RETURN);
            waitForPageToLoad();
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


    public String navigateToActivateUsersBatch() {
        try {
            Log.info("Navigate to Activate Users Batch page");
            selectUserMenuLink();
            activateUsersBatchMenuItem.sendKeys(Keys.RETURN);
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

    public String navigateToUpgradeUserTerminalBatch() {
        try {
            Log.info("Navigate to Upgrade User Terminal Batch page");
            selectUserMenuLink();
            upgradeUserTerminalBatchMenuItem.sendKeys(Keys.RETURN);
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

    public String navigateToUpgradeDeviceTerminalBatch() {
        try {
            Log.info("Navigate to Upgrade Device Terminal Batch page");
            selectUserMenuLink();
            upgradeUserTerminalBatchMenuItem.sendKeys(Keys.RETURN);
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

    public String navigateToUpdateUserCSPBatch() {
        try {
            Log.info("Navigate to Update User CSP Batch page");
            selectUserMenuLink();
            updateUserCSPBatchMenuItem.sendKeys(Keys.RETURN);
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

    public String navigateToExpireUserPasswordBatch() {
        try {
            Log.info("Navigate to Expire User Password Batch page");
            selectUserMenuLink();
            expireUserPasswordBatchMenuItem.sendKeys(Keys.RETURN);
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

    public String navigateToRegisterSubscriberBatch() {
        try {
            Log.info("Navigate to Register Subscriber Batch page");
            selectUserMenuLink();
            registerSubscriberBatchMenuItem.sendKeys(Keys.RETURN);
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

    // Organizations Module

    public void selectOrganizationsMenuLink() {
        if (organizationsMenuItem.getAttribute("aria-expanded").equalsIgnoreCase("false"))
            organizationsMenuItem.sendKeys(Keys.RETURN);
    }

    public String navigateToManageOrganization() {
        try {
            Log.info("Navigate to Manage Organization page");
            selectOrganizationsMenuLink();
            manageOrganizationMenuItem.sendKeys(Keys.RETURN);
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

    // Terminal Versioning Module

    public void selectTerminalVersioningLink() {
        if (terminalVersioningMenuItem.getAttribute("aria-expanded").equalsIgnoreCase("false"))
            terminalVersioningMenuItem.sendKeys(Keys.RETURN);
    }

    public String navigateToManageTerminalTypes() {
        try {
            Log.info("Navigate to Manage Terminal Types page");
            selectTerminalVersioningLink();
            manageTerminalTypesMenuItem.sendKeys(Keys.RETURN);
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

    public String navigateManageTerminalTypeVersions() {
        try {
            Log.info("Navigate to Manage Terminal Type Versions page");
            selectTerminalVersioningLink();
            manageTerminalTypeVersionsMenuItem.sendKeys(Keys.RETURN);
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

    // Error Management
    public void selectErrorManagement() {
        if (errorManagementMenuItem.getAttribute("aria-expanded").equalsIgnoreCase("false"))
            errorManagementMenuItem.sendKeys(Keys.RETURN);
    }

    public String navigateToManageErrorMessages() {
        try {
            Log.info("Navigate to Manage Error Messages page");
            selectErrorManagement();
            manageErrorMessagesMenuItem.sendKeys(Keys.RETURN);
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

    // Audit Management
    public void selectAuditManagement() {
        if (auditManagementMenuItem.getAttribute("aria-expanded").equalsIgnoreCase("false"))
            auditManagementMenuItem.sendKeys(Keys.RETURN);
    }

    public String navigateToAuditManagement() {
        try {
            Log.info("Navigate to Audit Management page");
            selectAuditManagement();
            manageAuditingMenuItem.sendKeys(Keys.RETURN);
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

    public String navigateToManageMessageLogging() {
        try {
            Log.info("Navigate to Manage Message Logging page");
            selectAuditManagement();
            manageMessageLoggingMenuItem.sendKeys(Keys.RETURN);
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


    public String navigateToManageClientsPage() {
        try {
            Log.info("Navigate to Send Clients management page");
            manageClientsBtn.click();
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

    //Administration
    public void selectAdministration() {
        if (administrationMenuItem.getAttribute("aria-expanded").equalsIgnoreCase("false"))
            administrationMenuItem.sendKeys(Keys.RETURN);
    }

    public String navigateToManageCache() {
        try {
            Log.info("Navigate to Manage Cache page");
            selectAdministration();
            manageCacheMenuItem.sendKeys(Keys.RETURN);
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

    public String navigateToManageSetting() {
        try {
            Log.info("Navigate to Manage Setting page");
            selectAdministration();
            manageSettingMenuItem.sendKeys(Keys.RETURN);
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

    public String navigateToAdminUsers() {
        try {
            Log.info("Navigate to Admin Users page");
            selectAdministration();
            adminUsersMenuItem.sendKeys(Keys.RETURN);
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

    public String navigateToRoles() {
        try {
            Log.info("Navigate to Roles page");
            selectAdministration();
            rolesMenuItem.sendKeys(Keys.RETURN);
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

    public String logOut() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, 60);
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

    public String navigateToSettingsBusinessTypes() {
        try {
            Log.info("Navigate To Settings Business Types page");
            driver.navigate().refresh();
            if (settingsBtn.getAttribute("aria-expanded").equalsIgnoreCase("false")) {
                settingsBtn.sendKeys(Keys.RETURN);
            }
            businessTypesManagementBtn.sendKeys(Keys.RETURN);
            Assert.assertEquals(pageTitle.getText(), "إدارة نوع النشاط\n" +
                    "إضافة نوع النشاط", "Could not navigate to Settings Business Types page successfully");
            Assert.assertEquals(pageBreadCrumb.getText(), "الرئيسية\n" +
                    "إدارة نوع النشاط", "Could not navigate to Settings Business Types page successfully");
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
        waitForPageToLoad();
        return GeneralConstants.SUCCESS;
    }

    public String validateUploadBatchesMenuBtn() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, 60);
            wait.until(ExpectedConditions.visibilityOf(uploadBatchesMenuBtn));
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

    public String validateUploadBatchesSubMenu() {
        if (uploadBatchesMenuBtn.getAttribute("aria-expanded").equalsIgnoreCase("false"))
            uploadBatchesMenuBtn.click();
        try {
            WebDriverWait wait = new WebDriverWait(driver, 60);
            wait.until(ExpectedConditions.visibilityOf(clientBatchesBtn));
            wait.until(ExpectedConditions.visibilityOf(loanBatchesBtn));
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

    public String navigateToClientBatches() {
        try {
            Log.info("Navigate to Client Batches page");
            if (uploadBatchesMenuBtn.getAttribute("aria-expanded").equalsIgnoreCase("false"))
                uploadBatchesMenuBtn.click();
                jsClick(clientBatchesBtn);
            return GeneralConstants.SUCCESS;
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
    }

    public String navigateToLoanBatches() {
        try {
            Log.info("Navigate to Loan Batches page");
            if (uploadBatchesMenuBtn.getAttribute("aria-expanded").equalsIgnoreCase("false"))
                uploadBatchesMenuBtn.click();
                jsClick(loanBatchesBtn);
            return GeneralConstants.SUCCESS;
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
    }

    public String navigateToAddCorporatePage() {
        try {
            Log.info("Navigate to Add New Corp page");
            newCorpBtn.sendKeys(Keys.RETURN);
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

    public String navigateToAddCorporateByBatchPage() {
        try {
            Log.info("Navigate to Add New Corp page");
            uploadCorpBtn.sendKeys(Keys.RETURN);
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

    public String validateCorporatesCounter() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, 10);
            wait.until(ExpectedConditions.visibilityOfAllElements(corpsCountFld,employeesCountFld,adminsCountFld));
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

    public String searchCorporate(CorporateDM corporateDM) {
        try {
            waitForPageToLoad();
            WebDriverWait wait = new WebDriverWait(driver, 10);
            wait.until(ExpectedConditions.visibilityOf(searchCorpFld)).sendKeys(corporateDM.getCorpName());
            searchCorpFld.sendKeys(Keys.RETURN);
            wait.ignoring(StaleElementReferenceException.class).until(ExpectedConditions
                    .visibilityOfElementLocated(By.xpath("//*[contains(@class,'column-name')]/p[contains(text(),'" + corporateDM.getCorpName() + "')]"))).click();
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

    public String selectSpecificCorporateInSearchResults(MainDataModel mainDataModel) {
        try {
            WebDriverWait wait = new WebDriverWait(driver, 10);
            wait.until(ExpectedConditions.visibilityOf(searchCorpFld)).clear();
            searchCorpFld.sendKeys(mainDataModel.getCorpCode());
            searchCorpFld.sendKeys(Keys.RETURN);
            waitForPageToLoad();
            wait.ignoring(StaleElementReferenceException.class).until(ExpectedConditions
                    .elementToBeClickable(By.xpath("//*[contains(@class,'column-code')]/p[contains(text(),'" + mainDataModel.getCorpCode() + "')]"))).click();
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

    public String navigateToBranchesTab() {
        try {
            Log.info("Navigate to Branches page");
            WebDriverWait wait = new WebDriverWait(driver, 10);
            wait.until(ExpectedConditions.elementToBeClickable(branchesTab)).click();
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

    public String navigateToAdminUsersTab() {
        try {
            Log.info("Navigate to Admin Users page");
            WebDriverWait wait = new WebDriverWait(driver, 10);
            wait.until(ExpectedConditions.elementToBeClickable(adminUsersTab)).click();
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

    public String navigateToAddAdminByBatchPage() {
        try {
            Log.info("Navigate to Upload Admins page");
            waitForPageToLoad();
            WebDriverWait wait = new WebDriverWait(driver, 10);
            wait.until(ExpectedConditions.elementToBeClickable(uploadAdminBtn)).click();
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

    public String navigateToLoansTab() {
        try {
            Log.info("Navigate to Loans page");
            waitForPageToLoad();
            WebDriverWait wait = new WebDriverWait(driver, 10);
            jsClick(wait.until(ExpectedConditions.elementToBeClickable(nextBtn)));
            jsClick(wait.until(ExpectedConditions.elementToBeClickable(loansTab)));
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

    public String navigateToLoansRequestsTab() {
        try {
            Log.info("Navigate to Loans Requests page");
            waitForPageToLoad();
            WebDriverWait wait = new WebDriverWait(driver, 10);
            jsClick(wait.until(ExpectedConditions.elementToBeClickable(nextBtn)));
            jsClick(wait.until(ExpectedConditions.elementToBeClickable(loansRequestsTab)));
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

    public String navigateToPoolAccountTab() {
        try {
            Log.info("Navigate to Pool Account page");
            waitForPageToLoad();
            WebDriverWait wait = new WebDriverWait(driver, 10);
            jsClick(wait.until(ExpectedConditions.elementToBeClickable(poolAccountTab)));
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

    public String navigateToAccountsTab() {
        try {
            Log.info("Navigate to Accounts page");
            waitForPageToLoad();
            WebDriverWait wait = new WebDriverWait(driver, 10);
            jsClick(wait.until(ExpectedConditions.elementToBeClickable(accountsTab)));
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

    public String navigateToCustomerAccountsTab() {
        try {
            Log.info("Navigate to Customer Accounts page");
            waitForPageToLoad();
            WebDriverWait wait = new WebDriverWait(driver, 60);
            wait.until(ExpectedConditions.elementToBeClickable(customerAccountsTab)).click();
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

    public String navigateToCustomerAccountsRequestsTab() {
        try {
            Log.info("Navigate to Customer Accounts Requests page");
            waitForPageToLoad();
            WebDriverWait wait = new WebDriverWait(driver, 60);
            jsClick(wait.until(ExpectedConditions.visibilityOf(customerAccountsRequestsTab)));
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

    public String navigateToAuditingTab() {
        try {
            Log.info("Navigate to Auditing page");
            waitForPageToLoad();
            WebDriverWait wait = new WebDriverWait(driver, 10);
            jsClick(wait.until(ExpectedConditions.elementToBeClickable(nextBtn)));
            jsClick(wait.until(ExpectedConditions.elementToBeClickable(auditingTab)));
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
