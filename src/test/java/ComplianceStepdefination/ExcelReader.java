package ComplianceStepdefination;

import java.io.FileInputStream;
import java.util.HashMap;
import java.util.Map;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelReader {

    public static Map<String, String> getRowData(
            String filePath, String sheetName, String testCaseId) throws Exception {

        Map<String, String> dataMap = new HashMap<>();

        FileInputStream fis = new FileInputStream("E:\\Razorsignautomation\\CSBDD\\Datafile");
        Workbook workbook = new XSSFWorkbook(fis);
        Sheet sheet = workbook.getSheet(sheetName);

        Row headerRow = sheet.getRow(0);

        for (int i = 1; i <= sheet.getLastRowNum(); i++) {
            Row row = sheet.getRow(i);

            if (row.getCell(0).toString().equalsIgnoreCase(testCaseId)) {

                for (int j = 1; j < row.getLastCellNum(); j++) {
                    String key = headerRow.getCell(j).toString();
                    String value = row.getCell(j).toString();
                    dataMap.put(key, value);
                }
                break;
            }
        }
        workbook.close();
        return dataMap;
    }
}