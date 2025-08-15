package com.crm.viteger.genericutility;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Date;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelUtilility 
{
	/**
	   * This method will read string data from  excel	
	   * @param sheetname
	   * @param rowindex
	   * @param colindex
	   * @return String
	   * @throws EncryptedDocumentException
	   * @throws IOException
	   */
	  public String getStringDataFromExcel(String sheetname,int rowindex,int colindex) throws EncryptedDocumentException, IOException
	  {
		  FileInputStream fis= new FileInputStream("./src/test/resources/TestData/TestScriptData.xlsx");
		  Workbook wb= WorkbookFactory.create(fis);
		  return wb.getSheet(sheetname).getRow(rowindex).getCell(colindex).getStringCellValue();
	  }
	  
	  /**
	   * This method will read boolean data from  excel	
	   * @param sheetname
	   * @param rowindex
	   * @param colindex
	   * @return boolean
	   * @throws EncryptedDocumentException
	   * @throws IOException
	   */
	  public boolean getBooleanDataFromExcel(String sheetname,int rowindex,int colindex) throws EncryptedDocumentException, IOException
	  {
		  FileInputStream fis= new FileInputStream("./src/test/resources/TestData/TestScriptData.xlsx");
		  Workbook wb= WorkbookFactory.create(fis);
		  return wb.getSheet(sheetname).getRow(rowindex).getCell(colindex).getBooleanCellValue();
	  }
	  
	  /**
	   * This method will read numeric data from  excel	
	   * @param sheetname
	   * @param rowindex
	   * @param colindex
	   * @return double
	   * @throws EncryptedDocumentException
	   * @throws IOException
	   */
	  public double getDoubleDataFromExcel(String sheetname,int rowindex,int colindex) throws EncryptedDocumentException, IOException
	  {
		  FileInputStream fis= new FileInputStream("./src/test/resources/TestData/TestScriptData.xlsx");
		  Workbook wb= WorkbookFactory.create(fis);
		  return wb.getSheet(sheetname).getRow(rowindex).getCell(colindex).getNumericCellValue();
	  }

	  /**
	   * This method will read date data from  excel	
	   * @param sheetname
	   * @param rowindex
	   * @param colindex
	   * @return date
	   * @throws EncryptedDocumentException
	   * @throws IOException
	   */
	  public Date getDateDataFromExcel(String sheetname,int rowindex,int colindex) throws EncryptedDocumentException, IOException
	  {
		  FileInputStream fis= new FileInputStream("./src/test/resources/TestData/TestScriptData.xlsx");
		  Workbook wb= WorkbookFactory.create(fis);
		  return wb.getSheet(sheetname).getRow(rowindex).getCell(colindex).getDateCellValue();
	  }

}
