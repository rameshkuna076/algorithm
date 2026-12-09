package generic_utilities;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;
import java.util.Random;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class BaseTest {

    public static void main(String[] args) throws IOException {
        
        // 1. Read common data from Properties file
        FileInputStream fis = new FileInputStream("C:\\Users\\rames\\OneDrive\\Documents\\prop.properties");
        Properties prop = new Properties();
        prop.load(fis);
        fis.close();

        String browser = prop.getProperty("browser");
        String url = prop.getProperty("url");
        String username = prop.getProperty("username");
        String password = prop.getProperty("password");

        // 2. Read test data from Excel file (orgname.xlsx)
        FileInputStream excelFis = new FileInputStream("C:\\Users\\rames\\OneDrive\\Desktop\\orgname.xlsx");
        Workbook wb = WorkbookFactory.create(excelFis);
        Sheet sheet = wb.getSheet("org");
        
        String baseOrgName = sheet.getRow(1).getCell(2).getStringCellValue();
        wb.close();
        excelFis.close();

        // Append a random number to avoid duplicate organization name errors
        Random random = new Random();
        String orgName = baseOrgName + "_" + random.nextInt(1000);

        // 3. Launch Browser
        WebDriver driver = null;
        if (browser.equalsIgnoreCase("chrome")) {
            driver = new ChromeDriver();
            System.out.println("Launching Google Chrome...");
        } else if (browser.equalsIgnoreCase("firefox")) {
            driver = new FirefoxDriver();
            System.out.println("Launching Mozilla Firefox...");
        } else {
            throw new IllegalArgumentException("Unsupported browser specified: " + browser);
        }

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        // 4. Navigate and Login
        driver.get(url);

        driver.findElement(By.name("user_name")).sendKeys(username);
        driver.findElement(By.name("user_password")).sendKeys(password);
        driver.findElement(By.id("submitButton")).click();

        System.out.println("Successfully logged in on " + browser.toUpperCase() + " using username: " + username);

        // 5. Navigate to Organizations and Create a New Organization
        driver.findElement(By.linkText("Organizations")).click();
        driver.findElement(By.xpath("//img[@title='Create Organization...']")).click();
        
        driver.findElement(By.name("accountname")).sendKeys(orgName);
        driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();

        // 6. Verify Creation
        String headerText = driver.findElement(By.xpath("//span[@class='dvHeaderText']")).getText();
        if (headerText.contains(orgName)) {
            System.out.println("PASS: Organization '" + orgName + "' created successfully.");
        } else {
            System.out.println("FAIL: Organization creation failed.");
        }

        // driver.quit();
    } // End of main method
} // End of BaseTest class