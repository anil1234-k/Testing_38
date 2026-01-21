package ExcelHandling;

import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Scanner;

import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class WritingFormat {

	
	public static void main(String[] args) throws IOException {
		
		FileOutputStream fos = new FileOutputStream("C:\\Users\\pc\\eclipse-workspace\\Testing_38\\ExcelFiles\\WritingFormat1.xlsx");
		XSSFWorkbook wb = new XSSFWorkbook();
		XSSFSheet sheet = wb.createSheet();
		
		Scanner scan = new Scanner(System.in);
		for (int i = 0; i<=4; i++) {
              XSSFRow rows = sheet.createRow(i);	
              for (int j = 0; j<4; j++) {
              System.out.println("Enter the value");
              String value = scan.next();
             rows.createCell(j).setCellValue(value);
          }
       }
		wb.write(fos);
		wb.close();
		fos.close();
		System.out.println("The writing is done ");
	}
}
