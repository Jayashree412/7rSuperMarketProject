package utilities;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import constants.Constant;

public class ExcelUtility {
	static FileInputStream f;// existing Java Class-to read the excel document(in byte form) present in the
								// path mentioned in line 18
	static XSSFWorkbook w;// reusing existing class
	static XSSFSheet sh;// reusing existing class

	public static String readStringData(int row, int col, String sheet) throws IOException// to read string data from
																							// the sheet
	{
		f = new FileInputStream(Constant.FILEPATH);// to fetch the file location saved from constant class
		w = new XSSFWorkbook(f);// object created for workbook
		sh = w.getSheet(sheet);// Passed sheet as argument
		XSSFRow r = sh.getRow(row);// to get data from particular row
		XSSFCell c = r.getCell(col);// to get data from particular column
		/*
		 * int totalRows = 5; int totalCols = 5; String[][] data = new
		 * String[totalRows][totalCols];
		 * 
		 * for (int i = 1; i <= totalRows; i++) { XSSFRow row1 = sh.getRow(i); data[i -
		 * 1][0] = row1.getCell(0).getStringCellValue(); data[i - 1][1] =
		 * row1.getCell(1).getStringCellValue(); }
		 */
		return c.getStringCellValue();// to get string data value from excel
	}

	public static String readIntegerData(int row, int col1, String sheet) throws IOException// to read Integer data from
																							// the sheet
	{
		f = new FileInputStream(Constant.FILEPATH);
		w = new XSSFWorkbook(f);
		sh = w.getSheet(sheet);
		XSSFRow r = sh.getRow(row);
		XSSFCell c = r.getCell(col1);
		int val = (int) c.getNumericCellValue();// convert the value from sheet which using typecasting.
												// C.getnumericvalue--getting the int value from the sheet and
												// converting it to string
		return String.valueOf(val);// convert int to string using valueOf() method
		// return val;
	}
}

//Testpage-username,password