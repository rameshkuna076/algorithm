package generic_utilities;

import java.io.FileInputStream;
import java.util.Properties;

import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class FileUtility {
	public String getDataFromPropertyFile(String filePath,String key) throws Throwable
	{
		FileInputStream fis=new FileInputStream(filePath);
		Properties pobj=new Properties();
		pobj.load(fis);
		String value=pobj.getProperty(key);
		return value;
	}
	
	public String getDataFromExcelFile(String filePath,String sheetName,int rowNum,int cellNum) throws Throwable{
		
		FileInputStream fis=new FileInputStream(filePath);
		Workbook wb=WorkbookFactory.create(fis);
		String value=wb.getSheet(sheetName).getRow(rowNum).getCell(cellNum).toString();
		return value;
		
	}

}
