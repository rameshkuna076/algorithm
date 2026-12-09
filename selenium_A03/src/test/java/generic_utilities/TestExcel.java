package generic_utilities;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class TestExcel {
	public static void main(String[] args) throws IOException {
		//location of file path
		FileInputStream fis = new FileInputStream("C:/Users/rames/OneDrive/Desktop/orgname.xlsx");

				
				//open the workbook in read mode
				Workbook wb=WorkbookFactory.create(fis);
				
				//get connect with "org"sheet
				Sheet s=wb.getSheet("org");
				
				//get connect with 1st row
				Row r=s.getRow(1);
				
				//get connect of 2nd cell and read the date in string
				
				Cell c=r.getCell(2);
				Cell c1=r.getCell(3);
				
				String data=c.getStringCellValue();//read data in form of string
				String data1=c1.getStringCellValue().toString();
				
				System.out.println(data1);
				System.out.println(data);
				
				wb.close();
	}

}
