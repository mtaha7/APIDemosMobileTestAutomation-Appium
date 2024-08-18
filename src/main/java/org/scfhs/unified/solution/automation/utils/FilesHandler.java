package org.scfhs.unified.solution.automation.utils;

import org.scfhs.unified.solution.automation.constants.GeneralConstants;
import com.opencsv.CSVWriter;
import org.apache.commons.io.FileUtils;
import org.apache.commons.io.FilenameUtils;
import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.*;
import java.util.*;

public class FilesHandler {

    //Reading Data from File
    public static String readLastModifiedFileName(String destinationFolder) {
        // return the last modified file on specific folder
        File dir = new File(destinationFolder);
        File[] files = dir.listFiles();
        if (files == null || files.length == 0) {
            return GeneralConstants.FAILED;
        }
        File lastModifiedFile = files[0];
        for (int i = 1; i < files.length; i++) {
            if (lastModifiedFile.lastModified() < files[i].lastModified()) {
                lastModifiedFile = files[i];
            }
        }
        return lastModifiedFile.getName();
    }

    public static boolean doesFileNameExist(String fileName, String destinationDirectory) {
        File file = new File(destinationDirectory + fileName);
        return file.exists();
    }

    public static void deleteFileName(String fileName, String directoryName) {

        File file = new File(directoryName + fileName);
        if (file.exists()) {
            file.delete();
        }
    }

    public static void deleteMultipleFileName(String fileName, String directoryName) {

        File file = new File(directoryName);
        for (File f : file.listFiles()) {
            if (f.getName().startsWith(fileName)) {
                f.delete();
            }
        }
    }

    public File getLastModified(String directoryFilePath) {
        File directory = new File(directoryFilePath);
        File[] files = directory.listFiles(File::isFile);
        long lastModifiedTime = Long.MIN_VALUE;
        File chosenFile = null;
        if (files != null) {
            for (File file : files) {
                if (file.lastModified() > lastModifiedTime) {
                    chosenFile = file;
                    lastModifiedTime = file.lastModified();
                }
            }
        }
        return chosenFile;
    }

    public File getFileWithFileName(String directoryFilePath, String fileName) {
        File directory = new File(directoryFilePath);
        File[] files = directory.listFiles(File::isFile);
        File chosenFile = null;
        if (files != null || files.length == 0) {
            for (File file : files) {
                if (file.getName().equalsIgnoreCase(fileName)) {
                    chosenFile = file;
                }
            }
        }
        return chosenFile;
    }

    public static void copyFile(File source, File dest) throws IOException {
        FileUtils.copyFile(source, dest);
    }

    public void createFile(String destinationDirectory, String fileName) throws IOException {
        File targetFile = new File(destinationDirectory + fileName);
        targetFile.createNewFile();
    }

    public void convertFileFromExcelToCsv(File inputFile, File outputFile, Integer sheetNumber, String tag, String modifier) {
        // For storing data into CSV files
        StringBuffer data = new StringBuffer();
        try {
            FileOutputStream fos = new FileOutputStream(outputFile);
            // Get the workbook object for XLSX file
            FileInputStream fis = new FileInputStream(inputFile);
            Workbook workbook = null;
            String ext = FilenameUtils.getExtension(inputFile.toString());
            if (ext.equalsIgnoreCase("xlsx")) {
                workbook = new XSSFWorkbook(fis);
            } else if (ext.equalsIgnoreCase("xls")) {
                workbook = new HSSFWorkbook(fis);
            }
            Row row;
            Cell cell;
            // Iterate through each rows from required sheet
            Sheet sheet = workbook.getSheetAt(sheetNumber);
            Iterator<Row> rowIterator = sheet.iterator();
            while (rowIterator.hasNext()) {
                row = rowIterator.next();
                // For each row, iterate through each columns
                Iterator<Cell> cellIterator = row.cellIterator();
                while (cellIterator.hasNext()) {
                    cell = cellIterator.next();
                    switch (cell.getCellType()) {
                        case BOOLEAN:
                            data.append(cell.getBooleanCellValue() + ",");
                            break;
                        case NUMERIC:
                            data.append(cell.getNumericCellValue() + ",");
                            break;
                        case STRING:
                            if (cell.getStringCellValue().equalsIgnoreCase(tag)) {
                                cell.setCellValue(cell.getStringCellValue() + modifier);
                            }
                            data.append(cell.getStringCellValue() + ",");
                            break;
                        case BLANK:
                            data.append("" + ",");
                            break;
                        default:
                            data.append(cell + ",");
                    }
                }
                data.append('\n'); // appending new line after each row
            }
            fos.write(data.toString().getBytes());
            fos.close();
        } catch (Exception ioe) {
            Log.error("Error occured in " + new Object() {
            }
                    .getClass().getName() + "." + new Object() {
            }
                    .getClass()
                    .getEnclosingMethod()
                    .getName(), ioe);
        }
    }

    public boolean filesListUpdated(String directoryFilePath) {
        File directory = new File(directoryFilePath);
        File[] files = directory.listFiles(File::isFile);
        int startValue = files.length;
        int endValue = files.length;
        if (endValue > startValue) {
            return true;
        } else {
            return false;
        }
    }

    public static Map<Integer, String> readDataFromCSVFile(String fileName, String directoryFilePath) throws FileNotFoundException {

        Map<Integer, String> adjList = new HashMap<>();
        String file = directoryFilePath + fileName;
        String line;
        int i = 0;
        try (BufferedReader br =
                     new BufferedReader(new FileReader(file))) {
            while ((line = br.readLine()) != null) {
                adjList.put(i, line);
                i++;
            }
        } catch (Exception e) {
            System.out.println(e);
        }
        return adjList;
    }

    public static ArrayList<String> readColumnDataFromCSVFile(String fileName, String directoryFilePath, Integer column) throws IOException {

        String thisLine;
        ArrayList<String> list = new ArrayList<String>();
        FileInputStream fis = new FileInputStream(directoryFilePath + fileName);
        DataInputStream myInput = new DataInputStream(fis);
        while ((thisLine = myInput.readLine()) != null) {
            String strar[] = thisLine.split(",");
            list.add(strar[column]);
        }
        return list;
    }

    public static void appendToCSV(File filepath, String[] data) throws IOException {
        CSVWriter writer = new CSVWriter(new FileWriter(filepath, true));
        writer.writeNext(data, false);
        writer.close();
    }

    public static void updateExistingExcelFile(String filepath, String filename, Object[][] inputData) {
        File xlsxFile = new File(filepath + filename);
        try {
            FileInputStream inputStream = new FileInputStream(xlsxFile);
            Workbook workbook = WorkbookFactory.create(inputStream);
            Sheet sheet = workbook.getSheetAt(0);
            int rowCount = sheet.getLastRowNum();
            for (Object[] input : inputData) {
                Row row = sheet.createRow(++rowCount);
                int columnCount = 0;
                for (Object entry : input) {
                    Cell cell = row.createCell(columnCount++);
                    if (entry instanceof String) {
                        cell.setCellValue((String) entry);
                    } else if (entry instanceof Integer) {
                        cell.setCellValue((Integer) entry);
                    }
                }
            }
            inputStream.close();
            FileOutputStream os = new FileOutputStream(xlsxFile);
            workbook.write(os);
            workbook.close();
            os.close();
            System.out.println("Excel file has been updated successfully.");
        } catch (EncryptedDocumentException | IOException e) {
            System.err.println("Exception while updating an existing excel file.");
            e.printStackTrace();
        }
    }

    public static String convertFileToString(File file) {
        String str = "";
        try {
            str = FileUtils.readFileToString(file);
        } catch (Exception e) {
            Log.error("Exception while updating an existing excel file.",e);
        }
        return str;
    }
}

