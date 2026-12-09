package generic_utilities;
 


import java.io.FileInputStream;
import java.io.FileReader;
import java.io.IOException;
import java.time.Duration;
import java.util.Random;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class CreateOrgWithPNAndExistingOrgName {

	@Test
	public void OrgWithPNAndExistingOrgName() throws Throwable, IOException
	{
		JSONParser parser=new JSONParser();
		/*
		 * FileReader fis=new FileReader(
		 * "C:\\Users\\sdhan\\OneDrive\\Documents\\SeleniumHTMLFiles\\commonDATA.json");
		 */
		Object obj = parser.parse(new FileReader("C:\\Users\\rames\\OneDrive\\Documents\\cd.json")); 
		//convert object java into JSONObject using dowcasting 
		JSONObject map=(JSONObject)obj; 
		//reading the key using JsonObject
		String BROWSER=map.get("browser").toString(); 
		String URL=map.get("url").toString(); 
		String USERNAME=map.get("username").toString(); 
		String PASSWORD=map.get("password").toString();
			 			 
		// location of file path of excel
		FileInputStream fis1 = new FileInputStream("C:\\Users\\rames\\OneDrive\\Desktop\\orgnames.xlsx");

		// open the workbook in read mode(apachi-poi)
		Workbook wb = WorkbookFactory.create(fis1);

		// get connect with "org"sheet
		Sheet sh = wb.getSheet("contact");

		Row row = sh.getRow(1);

		// adding random to the excel orgname in last index
		Random random = new Random();

		int randomInt = random.nextInt(1000);// 1000 is limit

		// reading orgname from excel
		String lastname = row.getCell(3).toString()+randomInt+"";
		
		wb.close();
		fis1.close();

		// launch the browser
		WebDriver driver = null;

		if (BROWSER.equals("chrome")) {
			driver = new ChromeDriver();
		} else if (BROWSER.equals("Edge")) {
			driver = new EdgeDriver();
		} else if (BROWSER.equals("FireFox")) {
			driver = new FirefoxDriver();
		} else {
			driver = new ChromeDriver();
		}

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		driver.get(URL);

		driver.findElement(By.name("user_name")).sendKeys(USERNAME);
		driver.findElement(By.name("user_password")).sendKeys(PASSWORD);
		driver.findElement(By.id("submitButton")).click();

		// naviagte to organization module
		driver.findElement(By.linkText("Contacts")).click();

		// click on "create organization"
		driver.findElement(By.xpath("//img[@title='Create Contact...']")).click();

		// enter all the deatils and create new organization by clicking save
		driver.findElement(By.xpath("//input[@name='lastname']")).sendKeys(lastname);
		driver.findElement(By.xpath("//img[@title='Select']")).click();
		String actpopup=driver.getWindowHandle();
		driver.findElement(By.xpath("//body[@class='small']"));
		for (String handle : driver.getWindowHandles()) {
		    if (!handle.equals(actpopup)) {
		        driver.switchTo().window(handle);
		        break;
		    }
		}
		
		driver.findElement(By.linkText("Qspider194")).click();
		driver.switchTo().window(actpopup);
		driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
		
		//verify the industry info by Excepted result
		String actLastName=driver.findElement(By.xpath("//span[@class='dvHeaderText']")).getText();
		if(actLastName.contains(lastname))
		{
			System.out.println(actLastName+" Contact is created==PASS");
		}
		else
		{
			System.out.println(actLastName+" contact is not created==FAIL");
		}
		
		// logout of the appln by mouseactions
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("dvHeaderText")));

		// Hover over the user icon
		Actions act = new Actions(driver);
		act.moveToElement(driver.findElement(By.xpath("//img[@src='themes/softed/images/user.PNG']"))).perform();

		// Wait for Sign Out to become clickable, then click
		wait.until(ExpectedConditions.elementToBeClickable(By.linkText("Sign Out"))).click();

		// driver.findElement(By.linkText("Sign Out")).click();

		driver.quit();

		

	}

}
