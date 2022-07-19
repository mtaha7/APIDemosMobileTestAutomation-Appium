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


public class OtherAuditingPage extends MainPage {

    @FindBy(xpath = "//mat-panel-title[contains(text(),'Search')]/ancestor::*[@role='button']")
    public WebElement searchBar;
    @FindBy(xpath = "//input[@placeholder='Entity']")
    public WebElement searchBarEntityFld;
    @FindBy(xpath = "//span[contains(text(),'Search')]/parent::button")
    public WebElement searchBtn;
    @FindBy(id = "goDifference")
    public WebElement showDifferencesBtn;


    //invoke parent's constructor
    public OtherAuditingPage(WebDriver driver, NgWebDriver ngWebDriver) {
        super(driver, ngWebDriver);
    }

//    list page's actions

    public String searchByBatchNameInSearchResults(EmployeeDM employeeDM) {
        try {
            waitForPageToLoad();
            WebDriverWait wait = new WebDriverWait(driver, 10);
            wait.until(ExpectedConditions.visibilityOf(searchBar));
            searchBar.click();
            wait.until(ExpectedConditions.visibilityOf(searchBarEntityFld));
            setTextValue(searchBarEntityFld, employeeDM.getBatchName());
            searchBtn.click();
        } catch (Exception e) {
            Log.error("Error occured in " + new Object() {
            }.getClass().getName() + "." + new Object() {
            }.getClass().getEnclosingMethod().getName(), e);
            return GeneralConstants.FAILED;
        }
        return GeneralConstants.SUCCESS;
    }

    public String checkSearchResults(EmployeeDM employeeDM) {
        try {
            WebDriverWait wait = new WebDriverWait(driver, 10);
            wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath("//*[contains(@class,'Entity')]/p[contains(text(),'" + employeeDM.getBatchName() + "')]")));
            jsClick(wait.ignoring(StaleElementReferenceException.class).until(ExpectedConditions.visibilityOf(showDifferencesBtn)));
        } catch (Exception e) {
            Log.error("Error occured in " + new Object() {
            }.getClass().getName() + "." + new Object() {
            }.getClass().getEnclosingMethod().getName(), e);
            return GeneralConstants.FAILED;
        }
        return GeneralConstants.SUCCESS;
    }
}
