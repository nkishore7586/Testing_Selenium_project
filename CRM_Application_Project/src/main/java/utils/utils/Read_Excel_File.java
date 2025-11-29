package utils;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class Read_Excel_File {

	public static Object[][] get_excel_data(String path, String sheet_name) throws IOException {
		
	 FileInputStream file_input = new FileInputStream(path);
	 Workbook workbook = new XSSFWorkbook(file_input);//wb
	 Sheet sheet = workbook.getSheet(sheet_name);
	 
	 int num_row = sheet.getPhysicalNumberOfRows();
	 int num_col = sheet.getRow(0).getPhysicalNumberOfCells();
	 
	 System.out.println(num_col);
     System.out.println(num_row);
	 Object [][] testdata = new Object[num_row - 1][num_col];
	 for(int row = 1 ; row < num_row ; row ++) {
		 for(int col = 0 ; col < num_col ; col++) {
			  Row r = sheet.getRow(row);
			  Cell cell = r.getCell(col);
			 testdata[row - 1][col] = (cell == null) ? "" : cell.toString();
			 

		 
	 } }
	 	return testdata;
	}
	
	public static void main(String[] args) throws IOException {
		String pathString = "E:/Guru99project/TestData/test_data.xlsx";
		String nameString = "login";	
		get_excel_data(pathString, nameString);
		
		
	}
}
