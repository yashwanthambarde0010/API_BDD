package com.apiframework.utilities;

import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVPrinter;
import org.apache.commons.csv.CSVRecord;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

/**
 * File Utility - Handle file read/write operations
 * Supports JSON, Excel, CSV, and plain text files
 */
public class FileUtility {

    private static ObjectMapper objectMapper = new ObjectMapper();

    /**
     * Read JSON file and return as object
     */
    public static <T> T readJsonFile(String filePath, Class<T> clazz) {
        try {
            LogUtility.info("Reading JSON file: " + filePath);
            return objectMapper.readValue(new File(filePath), clazz);
        } catch (IOException e) {
            LogUtility.error("Failed to read JSON file: " + filePath + " - " + e.getMessage(), e);
            throw new RuntimeException("JSON file read failed", e);
        }
    }

    /**
     * Write object to JSON file
     */
    public static void writeJsonFile(String filePath, Object obj) {
        try {
            LogUtility.info("Writing JSON file: " + filePath);
            objectMapper.writerWithDefaultPrettyPrinter().writeValue(new File(filePath), obj);
            LogUtility.info("JSON file written successfully");
        } catch (IOException e) {
            LogUtility.error("Failed to write JSON file: " + filePath + " - " + e.getMessage(), e);
            throw new RuntimeException("JSON file write failed", e);
        }
    }

    /**
     * Read Excel file and return as list of maps
     */
    public static List<Map<String, Object>> readExcelFile(String filePath, String sheetName) {
        List<Map<String, Object>> data = new ArrayList<>();

        try {
            LogUtility.info("Reading Excel file: " + filePath + ", Sheet: " + sheetName);
            Workbook workbook = new XSSFWorkbook(filePath);
            Sheet sheet = workbook.getSheet(sheetName);

            if (sheet == null) {
                throw new IllegalArgumentException("Sheet '" + sheetName + "' not found");
            }

            Row headerRow = sheet.getRow(0);
            int columnCount = headerRow.getLastCellNum();

            for (int i = 1; i <= sheet.getLastRowNum(); i++) {
                Row row = sheet.getRow(i);
                if (row == null) continue;

                Map<String, Object> rowData = new HashMap<>();
                for (int j = 0; j < columnCount; j++) {
                    String columnName = headerRow.getCell(j).getStringCellValue();
                    Cell cell = row.getCell(j);
                    Object value = getCellValue(cell);
                    rowData.put(columnName, value);
                }
                data.add(rowData);
            }

            workbook.close();
            LogUtility.info("Excel file read successfully. Rows: " + data.size());
        } catch (IOException e) {
            LogUtility.error("Failed to read Excel file: " + filePath + " - " + e.getMessage(), e);
            throw new RuntimeException("Excel file read failed", e);
        }

        return data;
    }

    /**
     * Get cell value
     */
    private static Object getCellValue(Cell cell) {
        if (cell == null) return null;

        switch (cell.getCellType()) {
            case STRING:
                return cell.getStringCellValue();
            case NUMERIC:
                return cell.getNumericCellValue();
            case BOOLEAN:
                return cell.getBooleanCellValue();
            case FORMULA:
                return cell.getCellFormula();
            default:
                return null;
        }
    }

    /**
     * Write data to Excel file
     */
    public static void writeExcelFile(String filePath, String sheetName, List<Map<String, String>> data) {
        try {
            LogUtility.info("Writing Excel file: " + filePath);
            Workbook workbook = new XSSFWorkbook();
            Sheet sheet = workbook.createSheet(sheetName);

            if (data.isEmpty()) {
                workbook.close();
                return;
            }

            // Write header
            Row headerRow = sheet.createRow(0);
            List<String> headers = new ArrayList<>(data.get(0).keySet());
            for (int i = 0; i < headers.size(); i++) {
                headerRow.createCell(i).setCellValue(headers.get(i));
            }

            // Write data
            for (int i = 0; i < data.size(); i++) {
                Row row = sheet.createRow(i + 1);
                Map<String, String> rowData = data.get(i);
                for (int j = 0; j < headers.size(); j++) {
                    row.createCell(j).setCellValue(rowData.get(headers.get(j)));
                }
             }

             FileOutputStream fileOutputStream = new FileOutputStream(filePath);
             workbook.write(fileOutputStream);
             fileOutputStream.close();
             workbook.close();

             LogUtility.info("Excel file written successfully");
        } catch (IOException e) {
            LogUtility.error("Failed to write Excel file: " + e.getMessage(), e);
            throw new RuntimeException("Excel file write failed", e);
        }
    }

    /**
     * Read CSV file and return as list of maps
     */
    public static List<Map<String, String>> readCSVFile(String filePath) {
        List<Map<String, String>> data = new ArrayList<>();

        try {
            LogUtility.info("Reading CSV file: " + filePath);
            FileReader reader = new FileReader(filePath);
            CSVFormat csvFormat = CSVFormat.DEFAULT.withFirstRecordAsHeader();
            org.apache.commons.csv.CSVParser csvParser = csvFormat.parse(reader);

            for (CSVRecord record : csvParser) {
                Map<String, String> rowData = record.toMap();
                data.add(rowData);
            }

            csvParser.close();
            reader.close();

            LogUtility.info("CSV file read successfully. Rows: " + data.size());
        } catch (IOException e) {
            LogUtility.error("Failed to read CSV file: " + e.getMessage(), e);
            throw new RuntimeException("CSV file read failed", e);
        }

        return data;
    }

    /**
     * Write data to CSV file
     */
    public static void writeCSVFile(String filePath, List<String> headers, List<List<String>> data) {
        try {
            LogUtility.info("Writing CSV file: " + filePath);
            FileWriter fileWriter = new FileWriter(filePath);
            CSVPrinter csvPrinter = new CSVPrinter(fileWriter, CSVFormat.DEFAULT.withHeader(headers.toArray(new String[0])));

            for (List<String> row : data) {
                csvPrinter.printRecord(row);
            }

            csvPrinter.flush();
            csvPrinter.close();
            fileWriter.close();

            LogUtility.info("CSV file written successfully");
        } catch (IOException e) {
            LogUtility.error("Failed to write CSV file: " + e.getMessage(), e);
            throw new RuntimeException("CSV file write failed", e);
        }
    }

    /**
     * Read text file
     */
    public static String readTextFile(String filePath) {
        try {
            LogUtility.info("Reading text file: " + filePath);
            return new String(Files.readAllBytes(Paths.get(filePath)));
        } catch (IOException e) {
            LogUtility.error("Failed to read text file: " + e.getMessage(), e);
            throw new RuntimeException("Text file read failed", e);
        }
    }

    /**
     * Write text file
     */
    public static void writeTextFile(String filePath, String content) {
        try {
            LogUtility.info("Writing text file: " + filePath);
            Files.write(Paths.get(filePath), content.getBytes());
            LogUtility.info("Text file written successfully");
        } catch (IOException e) {
            LogUtility.error("Failed to write text file: " + e.getMessage(), e);
            throw new RuntimeException("Text file write failed", e);
        }
    }

    /**
     * File exists check
     */
    public static boolean fileExists(String filePath) {
        return new File(filePath).exists();
    }

    /**
     * Create directory if not exists
     */
    public static void createDirectoryIfNotExists(String dirPath) {
        File dir = new File(dirPath);
        if (!dir.exists()) {
            dir.mkdirs();
            LogUtility.info("Directory created: " + dirPath);
        }
    }

    /**
     * Delete file
     */
    public static boolean deleteFile(String filePath) {
        try {
            return new File(filePath).delete();
        } catch (Exception e) {
            LogUtility.error("Failed to delete file: " + e.getMessage(), e);
            return false;
        }
    }
}

