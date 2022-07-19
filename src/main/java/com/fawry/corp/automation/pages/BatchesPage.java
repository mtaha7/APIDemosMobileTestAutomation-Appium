package com.fawry.corp.automation.pages;

import com.fawry.corp.automation.constants.GeneralConstants;
import com.fawry.corp.automation.dataModels.*;
import com.fawry.corp.automation.utils.FilesHandler;
import com.fawry.corp.automation.utils.Log;
import com.paulhammant.ngwebdriver.NgWebDriver;
import org.apache.poi.hssf.usermodel.HSSFDateUtil;
import org.apache.poi.ss.usermodel.*;
import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;

public class BatchesPage extends MainPage {
    @FindBy(id = "downloadTemplate")
    public WebElement downloadTemplateBtn;
    @FindBy(id = "uploadSheet")
    public WebElement uploadFileFld;
    @FindBy(id = "uploadSheet-input")
    public WebElement uploadFileBtn;
    @FindBy(xpath = "//span[contains(text(),'Submit')]/parent::button")
    public WebElement submitUploadBtn;
    @FindBy(xpath = "//button[@class='toast-close-button']")
    public WebElement closeMsgBtn;
    @FindBy(xpath = "//div[contains(text(),'تمت العملية بنجاح')]")
    WebElement succeedMsg;
    @FindBy(xpath = "//div[@class='swal-text']")
    WebElement errorMsg;
    @FindBy(xpath = "//button[contains(text(),'موافق')]")
    WebElement okBtn;
    @FindBy(xpath = "//tr/th[contains(text(),'اسم الملف')]")
    public WebElement filenameFld;
    @FindBy(xpath = "//tr/th[contains(text(),'التاريخ')]")
    public WebElement dateFld;
    @FindBy(xpath = "//tr/th[contains(text(),'الحالة')]")
    public WebElement statusFld;
    @FindBy(xpath = "//tr/th[contains(text(),'تم تنفيذه')]")
    public WebElement executedFld;
    @FindBy(xpath = "//tr/th[contains(text(),'تم تنفيذه بنجاح')]")
    public WebElement executedSuccessfullyFld;
    @FindBy(xpath = "//tr/th[contains(text(),'رفعت بواسطة')]")
    public WebElement uploadedByFld;
    @FindBy(xpath = "(//tr/th[contains(text(),'الملف')])[2]")
    public WebElement fileFld;
    @FindBy(xpath = "//span[contains(text(),'Download Results')]/ancestor::button")
    public WebElement downloadResultsBtn;
    @FindBy(id = "payroll-sheetName")
    public WebElement payrollSheetNameFld;
    @FindBy(id = "paroll-selectedPayoutType")
    public WebElement payrollFromAccountDropDownMenu;
    @FindBy(xpath = "//span[contains(text(),'Export')]/ancestor::button")
    public WebElement exportResultsBtn;
    @FindBy(xpath = "//div[contains(text(),'Upload IDs')]/ancestor::mat-step-header")
    public WebElement uploadIdsTab;
    @FindBy(id = "skip")
    public WebElement skipBtn;


    public BatchesPage(WebDriver driver, NgWebDriver ngDriver) {
        super(driver, ngDriver);
    }

    WebDriverWait wait = new WebDriverWait(driver, 60);



    public void clickDownloadTemplateBtn(String filename) {
        DeleteFile(filename);
        downloadTemplateBtn.click();
    }

    public void clickSubmitUploadBtn() {
        submitUploadBtn.click();
    }

    public boolean doesFileExist(String fileName) {
        return FilesHandler.doesFileNameExist(fileName, downloadPath);
    }

    public void DeleteFile(String fileName) {
        FilesHandler.deleteFileName(fileName, downloadPath);
    }

    public ArrayList<String> getExcelHeaderData(String filePath, String filename, int sheetNo) {

        ArrayList<String> headerData = new ArrayList<>();
        try {
            Workbook workbook = null;
            workbook = WorkbookFactory.create(new File(filePath + filename));
            Sheet sheet = workbook.getSheetAt(sheetNo);
            Row row = sheet.getRow(0);
            for (Cell cell : row) {
                switch (cell.getCellType()) {
                    case NUMERIC:
                        if (HSSFDateUtil.isCellDateFormatted(cell)) {
                            DataFormatter dataFormatter = new DataFormatter();
                            headerData.add(dataFormatter.formatCellValue(cell));
                        } else {
                            headerData.add(String.valueOf(cell.getNumericCellValue()));
                        }
                        break;
                    case STRING:
                        headerData.add(cell.getStringCellValue());
                        break;
                    case BOOLEAN:
                        headerData.add(String.valueOf(cell.getBooleanCellValue()));
                        break;
                    default:
                        headerData.add("");
                        break;
                }
            }
        } catch (Exception e) {
            Log.error("Error occured in " + new Object() {
            }
                    .getClass().getName() + "." + new Object() {
            }
                    .getClass()
                    .getEnclosingMethod()
                    .getName(), e);
        }
        return headerData;
    }


    public void copyFile(String fileName) {
        try {
            FilesHandler.copyFile(new File(batchesPath + fileName), new File(uploadPath + fileName));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void uploadBatchTemplate(String fileName) {
        waitForPageToLoad();
        WebDriverWait wait = new WebDriverWait(driver, 1);
        wait.until(ExpectedConditions.elementToBeClickable(uploadFileFld));
        uploadFile(uploadFileBtn, fileName);
        try {
            wait.until(ExpectedConditions.visibilityOf(uploadIdsTab));
            wait.until(ExpectedConditions.visibilityOf(skipBtn)).click();
            wait.until(ExpectedConditions.visibilityOf(submitUploadBtn)).click();
        } catch (Exception e) {
            try {
                wait.until(ExpectedConditions.visibilityOf(payrollSheetNameFld));
            } catch (Exception exception) {
                wait.until(ExpectedConditions.visibilityOf(submitUploadBtn)).click();
            }
        }
    }

    public String getsucceedMsg() {
        String succedMsg = "";
        try {
            waitForPageToLoad();
            succedMsg = succeedMsg.getText();
            System.out.println(succedMsg);
            closeMsgBtn.click();
        } catch (Exception e) {
            Log.error("Error occured in " + new Object() {
            }.getClass().getName() + "." + new Object() {
            }.getClass().getEnclosingMethod().getName(), e);
            return GeneralConstants.FAILED;
        }
        return succedMsg;
    }

    public String getAllErrorMsgs() {
        String emptyMsg = "";
        try {
            waitForPageToLoad();
            emptyMsg = errorMsg.getText();
            System.out.println(emptyMsg);
            okBtn.click();
        } catch (Exception e) {
            Log.error("Error occured in " + new Object() {
            }.getClass().getName() + "." + new Object() {
            }.getClass().getEnclosingMethod().getName(), e);
            return GeneralConstants.FAILED;
        }
        return emptyMsg;
    }

    public void DeleteTemplateFiles(String fileName) {
        FilesHandler.deleteMultipleFileName(fileName, downloadPath);
    }

    public String downloadResultFile() {
        String downloadedFile = "";
        try {
            WebDriverWait wait = new WebDriverWait(driver, 60);
            wait.until(ExpectedConditions.visibilityOf(downloadResultsBtn)).click();
            waitForPageToLoad();
            Thread.sleep(3000);
            downloadedFile = FilesHandler.readLastModifiedFileName(downloadPath);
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
        return downloadedFile;
    }

    public String exportResultFile() {
        String downloadedFile = "";
        try {
            WebDriverWait wait = new WebDriverWait(driver, 60);
            wait.until(ExpectedConditions.visibilityOf(exportResultsBtn)).click();
            waitForPageToLoad();
            delay(3);
            downloadedFile = FilesHandler.readLastModifiedFileName(downloadPath);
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
        return downloadedFile;
    }

    public ArrayList<String> getCSVColumnData(String fileName, Integer column) {
        try {
            return FilesHandler.readColumnDataFromCSVFile(fileName, downloadPath, column);
        } catch (IOException e) {
            e.printStackTrace();
        }
        return null;
    }

    public void enrichTemplateData(CorporateDM corporateDM) {
        corporateDM.setCorpName(corporateDM.getCorpName() + randomName);
        corporateDM.setCorpCode(corporateDM.getCorpCode() + randomPhone);
        corporateDM.setCorpAddress(corporateDM.getCorpAddress() + randomName);
        corporateDM.setCorpDescription(corporateDM.getCorpDescription() + randomName);
        corporateDM.setCorpOfficialIdValue(corporateDM.getCorpOfficialIdValue() + randomName);
        corporateDM.setPoolAccNum(GeneralConstants.MOBILE_KEY + randomMobile);
        corporateDM.setVoucherPoolAccNum(GeneralConstants.MOBILE_KEY + SecondRandomMobile);
        corporateDM.setVoucherNum(randomName);
    }

    public void enrichTemplateData(AdminDM adminDM) {
        if (adminDM.getAdminName().equalsIgnoreCase(GeneralConstants.RANDOM)) {
            adminDM.setAdminName(adminDM.getAdminName() + randomPhone);
        }
        if (adminDM.getAdminEmail().equalsIgnoreCase(GeneralConstants.RANDOM)) {
            adminDM.setAdminEmail(adminDM.getAdminEmail() + timestamp + GeneralConstants.EMAIL_DOMAIN);
        }
        if (adminDM.getAdminMobileNum().equalsIgnoreCase(GeneralConstants.RANDOM)) {
            adminDM.setAdminMobileNum(GeneralConstants.MOBILE_KEY + randomMobile);
        }
    }

    public void enrichTemplateData(EmployeeDM employeeDM) {
        if (employeeDM.getFirstName().equalsIgnoreCase(GeneralConstants.RANDOM)) {
            employeeDM.setFirstName(employeeDM.getFirstName() + timestamp);
        }
        if (employeeDM.getLastName().equalsIgnoreCase(GeneralConstants.RANDOM)) {
            employeeDM.setLastName(employeeDM.getLastName() + timestamp);
        }
        if (employeeDM.getMobileNum().equalsIgnoreCase(GeneralConstants.RANDOM)) {
            employeeDM.setMobileNum(GeneralConstants.MOBILE_KEY + randomMobile);
        }
        if (employeeDM.getEmail().equalsIgnoreCase(GeneralConstants.RANDOM)) {
            employeeDM.setEmail(employeeDM.getEmail() + timestamp + GeneralConstants.EMAIL_DOMAIN);
        }
        if (employeeDM.getNationalId().equalsIgnoreCase(GeneralConstants.RANDOM)) {
            employeeDM.setNationalId(GeneralConstants.NAT_ID_KEY + GeneralConstants.MOBILE_KEY + FourthRandomMobile);
        }
    }

    public void enrichTemplateData(LoanDisbursementDM loanDisbursementDM) {
        try {
            WebDriverWait wait = new WebDriverWait(driver, 60);
            loanDisbursementDM.setBatchName(loanDisbursementDM.getBatchName() + randomPhone);
            wait.ignoring(StaleElementReferenceException.class).until(ExpectedConditions
                    .visibilityOf(payrollSheetNameFld)).sendKeys(loanDisbursementDM.getBatchName());
            wait.ignoring(StaleElementReferenceException.class).until(ExpectedConditions.elementToBeClickable(payrollFromAccountDropDownMenu));
            selectMatOptionByDisplayedText(payrollFromAccountDropDownMenu, loanDisbursementDM.getFromAccount());
            wait.until(ExpectedConditions.elementToBeClickable(submitUploadBtn)).click();
        } catch (Exception e) {
            Log.error("Error occurred in " + new Object() {
            }.getClass().getName() + "." + new Object() {
            }.getClass().getEnclosingMethod().getName(), e);

        }
    }
}
