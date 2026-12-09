package testngexample;


	import org.testng.annotations.DataProvider;
	import org.testng.annotations.Test;
	public class DataProviderPractice {
	@Test(dataProvider = "getData")
	public void sampleDataProvider(String Name, String Model, int Qty)
	{
	System.out.println(Name+"----"+Model+"----"+Qty);
	}
	@DataProvider
	public Object[][] getData()
	{
	Object[][] obj= new Object[4][3];
	obj[0][0]="xiaoMi";
	obj[0][1]="13 PRO max";
	obj[0][2]=10;
	
	obj[1][0]="iphone";
	obj[1][1]="15 pro max";
	obj[1][2]=24;
	
	obj[2][0]="Vivo";
	obj[2][1]="v27 max";
	obj[2][2]=60;
	
	obj[3][0]="Samsung";
	obj[3][1]="s25 max";
	obj[3][2]=19;
	
	return obj;
	}
	}
