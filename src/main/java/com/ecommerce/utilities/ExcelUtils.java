package com.ecommerce.utilities;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;


public class ExcelUtils 
{
	  public static Object[][] getExcelData(String filePath, String sheetName) {

	        try (FileInputStream file = new FileInputStream(filePath);
	             
	        Workbook workbook = WorkbookFactory.create(file)) 
	        {
	            Sheet sheet = workbook.getSheet(sheetName);

	            if (sheet == null) 
	            {
	                throw new IllegalArgumentException("Sheet not found: " + sheetName);
	            }

	            int lastRow = sheet.getLastRowNum();

	            Object[][] data = new Object[lastRow][3];

	            DataFormatter formatter = new DataFormatter();

	            int dataIndex = 0;

	            // Start from row 1 because row 0 contains headers
	            for (int i = 1; i <= lastRow; i++) 
	            {
	                Row row = sheet.getRow(i);
	                if (row == null) 
	                {
	                    continue;
	                }

	                String username = formatter.formatCellValue(row.getCell(0)).trim();

	                String password = formatter.formatCellValue(row.getCell(1)).trim();

	                String execute = formatter.formatCellValue(row.getCell(2)).trim();

	                if (execute.equalsIgnoreCase("Y")) 
	                {
	                    data[dataIndex][0] = username;
	                    data[dataIndex][1] = password;
	                    data[dataIndex][2] = execute;
	                    dataIndex++;
	                }
	            }

	            Object[][] result = new Object[dataIndex][3];

	            for (int i = 0; i < dataIndex; i++) {
	                result[i] = data[i];
	            }

	            return result;

	        } catch (IOException e) {
	            throw new RuntimeException("Unable to read Excel file: " + filePath, e);
	        }
	    }
}
