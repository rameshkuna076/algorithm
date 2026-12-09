package generic_utilities;

import java.io.FileInputStream;
import java.time.Duration;
import java.util.Properties;
import java.util.Random;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class createorgtest {

    public static void main(String[] args) throws Exception {
        // 1. Load properties file (Ensure path has no hidden characters)
        FileInputStream fis = new FileInputStream("C:\\Users\\rames\\OneDrive\\Documents\\prop.properties");
        Properties pobj = new Properties();
        pobj.load(fis);
        fis.close();

        // Read data from properties file (adjusted to typical lowercase conventions, update if your file uses TitleCase)
        String BROWSER = pobj.getProperty("browser");
        String URL = pobj.getProperty("url");
        String USERNAME = pobj.getProperty("username");
        String PASSWORD = pobj.getProperty("password");

        // 2. Read test data from Excel file
        FileInputStream fis1 = new FileInputStream("C:\\Users\\rames\\OneDrive\\Desktop\\orgname.xlsx");
        Workbook wb = WorkbookFactory.create(fis1);
        Sheet sh = wb.getSheet("org");
        Row row = sh.getRow(4);

        // Reading orgname and appending a random number to prevent duplicate entry errors
        String baseOrgName = row.getCell(2).toString();
        String orgname = baseOrgName + "_" + new Random().nextInt(1000);
        
        wb.close();
        fis1.close();

        // 3. Launch the browser
        WebDriver driver = null;
        if (BROWSER.equalsIgnoreCase("chrome")) {
            driver = new ChromeDriver();
        } else if (BROWSER.equalsIgnoreCase("edge")) {
            driver = new EdgeDriver();
        } else if (BROWSER.equalsIgnoreCase("firefox")) {
            driver = new FirefoxDriver();
        } else {
            driver = new ChromeDriver();
        }

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // 4. Application Login
        driver.get(URL);
        driver.findElement(By.name("user_name")).sendKeys(USERNAME);
        driver.findElement(By.name("user_password")).sendKeys(PASSWORD);
        driver.findElement(By.id("submitButton")).click();
        
        // 5. Navigate to Organization module and create organization
        driver.findElement(By.linkText("Organizations")).click();
        driver.findElement(By.xpath("//img[@title='Create Organization...']")).click();
        
        driver.findElement(By.xpath("//input[@name='accountname']")).sendKeys(orgname);
        driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
        
        // 6. Wait for success header and logout via mouse actions
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("dvHeaderText")));

        Actions act = new Actions(driver);
        WebElement adminIcon = driver.findElement(By.xpath("//img[@src='themes/softed/images/user.PNG']"));
        act.moveToElement(adminIcon).perform();

        wait.until(ExpectedConditions.elementToBeClickable(By.linkText("Sign Out"))).click();

        System.out.println("Test Passed: Organization '" + orgname + "' created and logged out successfully.");
        
        driver.quit();
    }
}