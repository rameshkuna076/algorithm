package generic_utilities;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class webdriverUtilities {
	
	public WebDriver driver = null;

	// Launching the browser
	UtilityClassObject utilcobj= new UtilityClassObject();
	
	public WebDriver launchTheBrowser(String browser) {
	    if (browser == null) {
	        driver = new ChromeDriver();
	        
	    } else if (browser.equalsIgnoreCase("chrome")) {
	        driver = new ChromeDriver();
	        
	    } else if (browser.equalsIgnoreCase("edge")) {
	        driver = new EdgeDriver();
	        
	    } else if (browser.equalsIgnoreCase("firefox")) {
	        driver = new FirefoxDriver();
	        
	    } else {
	        driver = new ChromeDriver();
	      
	    }
      
	    utilcobj.setDriver(driver);
	     return utilcobj.getDriver();
	     //return driver;
	    
	}

	// Maximize the window
	public void maximizeTheWindow() {
		utilcobj.getDriver().manage().window().maximize();
	}

	// navigate to an application
	public void navigateToApplication(String url) {
		utilcobj.getDriver().get(url);
	}

	// fetch the Tittle
	public String fetchTheTittle() {
		return utilcobj.getDriver().getTitle();

	}

	// fetch the page source
	public String fetchThePageSource() {
		return utilcobj.getDriver().getPageSource();

	}

	// fetch CurrentUrl
	public String fetchCurrenturl() {
		return utilcobj.getDriver().getCurrentUrl();
	}

	// Minimize the window
	public void minimizeTheWindow() {
		utilcobj.getDriver().manage().window().minimize();
	}

	// get the fill screen
	public void fullScreen() {
		utilcobj.getDriver().manage().window().fullscreen();
	}

	// get the size
	public void getSize() {
		utilcobj.getDriver().manage().window().getSize();
	}

	// set the size
	public void setSize(int width, int height) {
		utilcobj.getDriver().manage().window().setSize(new Dimension(width, height));
	}

	// get the position
	public void getPosition() {
		utilcobj.getDriver().manage().window().getPosition();

	}

	// set the position
	public void setPosition(int x, int y) {
		utilcobj.getDriver().manage().window().setPosition(new Point(x, y));

	}

	// navigate back
	public void navigateback() {
		utilcobj.getDriver().navigate().back();

	}

	// navigate forward
	public void forward() {
		utilcobj.getDriver().navigate().forward();

	}

	// navigate to url
	public void navigate_ToUrl(String url) {
		utilcobj.getDriver().navigate().to(url);
	}
	// navigate to new url

	public void navigate_ToURLUrl(String url) throws MalformedURLException {
		utilcobj.getDriver().navigate().to(new URL(url));
	}

	// navigate refresh
	public void refresh() {
		utilcobj.getDriver().navigate().refresh();

	}

	// close the browser
	public void closeBrowser() {
		utilcobj.getDriver().close();
	}
	// quit the browser
	public void quitBrowser() {
		utilcobj.getDriver().quit();
	}

	// Get Parent Window Id
	public String fetchParentWindowID() {
		return utilcobj.getDriver().getWindowHandle();
	}

	// Get All Windows Ids
	/*
	 * public Set<String> fetchAllWindowIDs() { return driver.getWindowHandles(); }
	 */

	// SwitchToWindow
	public void SwitchToWindow(String wid) {
		utilcobj.getDriver().switchTo().window(wid);
	}
		
	public void Implicictwait() {
		
		utilcobj.getDriver().manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
	}
	public void Explicictwait(WebElement element) {
		WebDriverWait wait = new WebDriverWait(utilcobj.getDriver(),Duration.ofSeconds(15) );
		wait.until(ExpectedConditions.elementToBeClickable(element));
		
		
	}
	
	
	//fetch the multiple windows by Url of the WebPage
			public void fetchMultipleWindowByUrl(String paritialWindow)
			{
				Set<String> windows=utilcobj.getDriver().getWindowHandles();
				for (String winds : windows) {
					utilcobj.getDriver().switchTo().window(winds);
					if(utilcobj.getDriver().getCurrentUrl().contains(paritialWindow)) {
						utilcobj.getDriver().switchTo().window(paritialWindow);
						break;
					}
				}
				
			}
			
			//fetch the multiple windows by Title of the WebPage
			public void fetchMultipleWindowByTitle(String paritialWindow)
			{
				Set<String> windows=utilcobj.getDriver().getWindowHandles();
				for (String winds : windows) {
					utilcobj.getDriver().switchTo().window(winds);
					if(utilcobj.getDriver().getTitle().contains(paritialWindow)) {
						utilcobj.getDriver().switchTo().window(paritialWindow);
						break;
					}
				}
						
			}
			public void Explicictwait1(String path) {
				WebDriverWait wait = new WebDriverWait(utilcobj.getDriver(),Duration.ofSeconds(15) );
				wait.until(ExpectedConditions.visibilityOfElementLocated(By.className(path)));
				
				
			}

}