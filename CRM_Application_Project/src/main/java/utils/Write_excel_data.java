package utils;

import org.apache.poi.ss.usermodel.*;
import java.io.*;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class Write_excel_data {
	public static void writeData(String filePath,String sheetName,Object[][] data) {
		
		File file = new File(filePath);//create file object 
		Workbook workbook = null;  //wb
		Sheet sheet;//sheet 

		try {
			if (file.exists()) {
				FileInputStream fis = new FileInputStream(file);
				workbook = new XSSFWorkbook(fis);
				fis.close();
			} else {
				workbook = new XSSFWorkbook();
			}

			sheet = workbook.getSheet(sheetName); //login
			if (sheet == null) {
				sheet = workbook.createSheet(sheetName);
			}

			int rowCount = sheet.getLastRowNum(); // 3

			for (Object[] rowData : data) { //array[12,true,5.56,null]
				Row row = sheet.createRow(++rowCount);//
				
				for (int i = 0; i < rowData.length; i++) {
					Cell cell = row.createCell(i);

					// Type handling
					if (rowData[i] instanceof String) {
						cell.setCellValue((String) rowData[i]);
					} else if (rowData[i] instanceof Integer) {
						cell.setCellValue((Integer) rowData[i]);
					} else if (rowData[i] instanceof Double) {
						cell.setCellValue((Double) rowData[i]);
					} else if (rowData[i] instanceof Boolean) {
						cell.setCellValue((Boolean) rowData[i]);
					} else {
						cell.setCellValue(rowData[i] != null ? rowData[i].toString() : ""); // Default case
					}
				}
			}

			// Write output to file
			FileOutputStream fos = new FileOutputStream(file); //write 
			workbook.write(fos);
			fos.close();
			workbook.close();

			System.out.println("Data written successfully to " + filePath);

		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	public static void main(String[] args) {
		
	}

}
