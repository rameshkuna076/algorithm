package generic_utilities;



	import java.io.FileInputStream;
	import java.io.FileNotFoundException;
	import java.io.FileReader;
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
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.chrome.ChromeDriver;
	import org.openqa.selenium.edge.EdgeDriver;
	import org.openqa.selenium.firefox.FirefoxDriver;
	import org.openqa.selenium.interactions.Actions;
	import org.openqa.selenium.support.ui.ExpectedConditions;
	import org.openqa.selenium.support.ui.Select;
	import org.openqa.selenium.support.ui.WebDriverWait;
	import org.testng.annotations.Test;

	public class CreateOrganizationWithIndustryType {

		@Test
		public void orgWithIndustry() throws Throwable{
			
			JSONParser parser=new JSONParser();
			/*
			 * FileReader fis=new FileReader(
			 * "C:\\Users\\sdhan\\OneDrive\\Documents\\SeleniumHTMLFiles\\commonDATA.json");
			 */
			Object obj = parser.parse(new FileReader("C:\\Users\\rames\\OneDrive\\Documents\\cd.json")); 
			//convert object java into JSONObject using dowcasting 
			JSONObject map=(JSONObject)obj; //reading the key using JsonObject
			String BROWSER=map.get("browser").toString(); 
			String URL=map.get("url").toString(); 
			String USERNAME=map.get("username").toString(); 
			String PASSWORD=map.get("password").toString();
				 			 
			// location of file path of excel
			FileInputStream fis1 = new FileInputStream("C:\\Users\\rames\\OneDrive\\Desktop\\orgnames.xlsx");

			// open the workbook in read mode(apachi-poi)
			Workbook wb = WorkbookFactory.create(fis1);

			// get connect with "org"sheet
			Sheet sh = wb.getSheet("org");

			Row row = sh.getRow(5);

			// adding random to the excel orgname in last index
			Random random = new Random();

			int randomInt = random.nextInt(1000);// 1000 is limit

			// reading orgname from excel
			String orgname = row.getCell(2).toString() + randomInt + "";
			String InduName=row.getCell(4).toString();
			String TypeName=row.getCell(5).toString();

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
			driver.findElement(By.linkText("Organizations")).click();

			// click on "create organization"
			driver.findElement(By.xpath("//img[@title='Create Organization...']")).click();

			// enter all the deatils and create new organization by clicking save
			driver.findElement(By.xpath("//input[@name='accountname']")).sendKeys(orgname);
			WebElement Industry=driver.findElement(By.name("industry"));
			Select dropdown1=new Select(Industry);
			dropdown1.selectByVisibleText(InduName);
			
			WebElement Type=driver.findElement(By.name("accounttype"));
			Select dropdown2=new Select(Type);
			dropdown2.selectByVisibleText(TypeName);
			
			driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
			
			//verify the industry info by Excepted result
			String IndustryInfo=driver.findElement(By.id("dtlview_Industry")).getText();
			if(IndustryInfo.equals(InduName))
			{
				System.out.println(InduName+" Industry is created==PASS");
			}
			else
			{
				System.out.println(InduName+" Industry is not created==FAIL");
			}
			
			//verify the Type after it created
			String TypeInfo=driver.findElement(By.id("dtlview_Type")).getText();
			if(TypeInfo.equals(TypeName))
			{
				System.out.println(TypeName+" Type is created==PASS");
			}
			else
			{
				System.out.println(TypeName+" Type is not created==FAIL");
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


