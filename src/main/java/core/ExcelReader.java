package core;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.List;

public class ExcelReader {

    public static class Step {
        public String keyword;
        public String argument;

        public Step(String keyword, String argument) {
            this.keyword = keyword;
            this.argument = argument;
        }
    }

    // ----------------------------------------------
    // Read Steps from Excel
    // ----------------------------------------------
    public static List<Step> readSteps(String excelPath, String sheetName) {
        List<Step> steps = new ArrayList<>();

        try (FileInputStream fis = new FileInputStream(excelPath);
             Workbook wb = new XSSFWorkbook(fis)) {

            Sheet sheet = wb.getSheet(sheetName);

            if (sheet == null) {
                throw new RuntimeException("Sheet NOT found: " + sheetName);
            }

            // Skip header row (start from row 1)
            for (int i = 1; i <= sheet.getLastRowNum(); i++) {

                Row row = sheet.getRow(i);
                if (row == null) continue;

                String keyword = getCellValue(row.getCell(0));
                String argument = getCellValue(row.getCell(1));

                if (keyword == null || keyword.trim().isEmpty()) continue;

                steps.add(new Step(keyword.trim(), argument.trim()));
            }

        } catch (Exception e) {
            throw new RuntimeException("Error reading Excel: " + e.getMessage(), e);
        }

        return steps;
    }

    // ----------------------------------------------
    // Safe Cell Value Reader (Fixes your errors)
    // ----------------------------------------------
    private static String getCellValue(Cell cell) {

        if (cell == null) return "";

        switch (cell.getCellType()) {

            case STRING:
                return cell.getStringCellValue().trim();

            case NUMERIC:
                // Remove decimal (.0)
                if (DateUtil.isCellDateFormatted(cell)) {
                    return cell.getDateCellValue().toString();
                }
                return String.valueOf((long) cell.getNumericCellValue()).trim();

            case BOOLEAN:
                return String.valueOf(cell.getBooleanCellValue()).trim();

            case FORMULA:
                try {
                    return cell.getStringCellValue().trim();
                } catch (IllegalStateException ex) {
                    return String.valueOf(cell.getNumericCellValue()).trim();
                }

            case BLANK:
            default:
                return "";
        }
    }
}
