package Automation.WebApp;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class WriteDataToExcelNew {
	public static void main(String[] args) throws IOException {
        // Create a new workbook
        XSSFWorkbook wb = new XSSFWorkbook();
        
        // Create a new sheet
        XSSFSheet s1 = wb.createSheet("Sheet1");
        
        // Write data to specific cells
        XSSFRow r0 = s1.createRow(0);
        XSSFCell c0 = r0.createCell(0);
        c0.setCellValue("Name");
        
        XSSFCell c1 = r0.createCell(1);
        c1.setCellValue("Age");
        
        // Write multiple rows of data
        Object[][] data = {
            {"John", 25},
            {"Sarah", 30},
            {"Mike", 28}
        };
        
        int rowNum = 1;
        for (Object[] rowData : data) {
            XSSFRow row = s1.createRow(rowNum++);
            int colNum = 0;
            for (Object value : rowData) {
                XSSFCell cell = row.createCell(colNum++);
                if (value instanceof String) {
                    cell.setCellValue((String) value);
                } else if (value instanceof Integer) {
                    cell.setCellValue((Integer) value);
                } else if (value instanceof Double) {
                    cell.setCellValue((Double) value);
                } else if (value instanceof Boolean) {
                    cell.setCellValue((Boolean) value);
                }
            }
        }
        
        // Write to file
        FileOutputStream fos = new FileOutputStream("C:\\Sandhya\\Selenium Training\\SE Training Docs\\Output.xlsx");
        wb.write(fos);
        
        // Close resources
        fos.close();
        wb.close();
        
        System.out.println("Data written successfully!");
    }

}
