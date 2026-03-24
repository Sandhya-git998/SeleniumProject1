package Automation.WebApp;


	import java.io.FileInputStream;
	import java.io.IOException;

	import org.apache.poi.xssf.usermodel.XSSFCell;
	import org.apache.poi.xssf.usermodel.XSSFRow;
	import org.apache.poi.xssf.usermodel.XSSFSheet;
	import org.apache.poi.xssf.usermodel.XSSFWorkbook;


	public class Excel_Handling {
		public static void main(String[] args) throws IOException {
			//connection to file(also we can use File and pass that obj in below class )
			FileInputStream fs = new FileInputStream("C:\\Sandhya\\Selenium Training\\SE Training Docs\\Testxls.xlsx");
			//create workbook class obj
			//So if you are working on XLS,class name will start with HSSF And in case of xlsx class name start by XSSF.
			//we consider each excel file as a workbook as it can have multiple sheets
			XSSFWorkbook wb = new XSSFWorkbook(fs);
			XSSFSheet s1 = wb.getSheet("Sheet1");
			XSSFRow r1 = s1.getRow(0);
			XSSFCell c1 = r1.getCell(1);
			System.out.println(c1.getStringCellValue());
			System.out.println(s1.getPhysicalNumberOfRows());
			//When reading data if there any empty rows in between data rows then those are not counted
			System.out.println(s1.getLastRowNum());// gives index of the last row , also count empty rows in between
			System.out.println(r1.getPhysicalNumberOfCells());//gives no of cells in row with index 1 i.e 1st row
			//To Read complete data 
			int row_count = s1.getLastRowNum(); // safer: iterate up to last row index
			for (int i = 0; i <= row_count; i++) {
			    XSSFRow crr_row = s1.getRow(i);
			    if (crr_row == null) continue; // skip empty rows

			    int cell_count = crr_row.getLastCellNum(); // safer than getPhysicalNumberOfCells
			    for (int j = 0; j < cell_count; j++) {
			        XSSFCell crr_cell = crr_row.getCell(j);
			        if (crr_cell == null) continue; // skip empty cells

			        switch (crr_cell.getCellType()) {
			            case STRING:
			                System.out.println(crr_cell.getStringCellValue());
			                break;
			            case NUMERIC:
			                System.out.println(crr_cell.getNumericCellValue());
			                break;
			            case BOOLEAN:
			                System.out.println(crr_cell.getBooleanCellValue());
			                break;
			            default:
			                System.out.println("Other type: " + crr_cell);
			        }
			    }
			}

			wb.close();
		}

	}


