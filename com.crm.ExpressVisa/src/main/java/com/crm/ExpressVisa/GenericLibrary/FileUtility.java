package com.crm.ExpressVisa.GenericLibrary;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class FileUtility {
	public String readDataFromProperty(String Key) throws IOException
	{
		FileInputStream fis =new FileInputStream(ipathconstants.propertypath);
	     Properties p=new Properties();
	     p.load(fis);
	    String data=p.getProperty(Key);
		return data;

}
	public String readDataFromExcel(String Sheetname,int rownum,int cellname) throws EncryptedDocumentException, IOException
	{
		FileInputStream fis=new FileInputStream(ipathconstants.excelpath);
		Workbook wb = WorkbookFactory.create(fis);
		String edata = wb.getSheet(Sheetname).getRow(rownum).getCell(cellname).getStringCellValue();
		return edata;
	}
}