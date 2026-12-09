package generic_utilities;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class MulData {
	public static void main(String[] args) throws IOException {
		
		String Expecteddata = "tc_02";
		String data1 = " ";
		String data2 = " ";
		String data3 = " ";
	    Boolean flag = false;	
		
		//location of file path
		FileInputStream fis = new FileInputStream("C:/Users/rames/OneDrive/Desktop/orgname.xlsx");

				
				//open the workbook in read mode
				Workbook wb=WorkbookFactory.create(fis);
				
				//get connect with "org"sheet
				Sheet s=wb.getSheet("org");
				int rowcount=s.getLastRowNum();
				
				for(int i=0;i<=rowcount;i++) {
					
					String data = " ";
					try {
						data = s.getRow(i).getCell(0).toString();
						
						if (data.equals(Expecteddata)) {
							flag=true;
							data1  = s.getRow(i).getCell(1).toString();
							data2= s.getRow(i).getCell(2).toString();
							data3 = s.getRow(i).getCell(3).toString();
							
							
						}
					} catch (Exception e) {
						// TODO: handle exception
					}
				}
					
					if (flag==true) {
						System.out.println(data1);

						System.out.println(data2);

						System.out.println(data3);
					
						
					} else {
						System.out.println(Expecteddata+"details not available");

					}
						

				
						
					
					
				
				
			
				
				wb.close();
	}

}
