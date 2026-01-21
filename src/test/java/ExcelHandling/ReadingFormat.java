package ExcelHandling;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ReadingFormat {

	public static void main(String[] args) throws IOException {
		
		FileInputStream fis = new FileInputStream("C:\\Users\\pc\\eclipse-workspace\\Testing_38\\ExcelFiles\\ReadingFormat.xlsx");
	    XSSFWorkbook wb = new XSSFWorkbook(fis);
	    XSSFSheet sheet = wb.getSheet("Sheet1");
	    
	    // Identify the rows and cell
	    int rows = sheet.getLastRowNum();
	  int cell =   sheet.getRow(1).getLastCellNum();
	    
	  System.out.println(rows);
	  System.out.println(cell);
	    for (int i = 0; i<=rows; i++) {
	    	XSSFRow row = sheet.getRow(i);
	    	for (int j = 0; j<cell; j++) {
	    	String value  =	row.getCell(j).toString();
				System.out.print(value + "  ");
			}
			System.out.println();
		}
	    
	}
	
}
