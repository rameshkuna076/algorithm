package testngexample;


	

	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.chrome.ChromeDriver;
	import org.testng.annotations.Test;

	public class DemoClass {

		@Test(priority=2)
		public void secondPri() {
			System.out.println("hello");
		}
		
		@Test(priority=1)
		public void firstPri()
		{
			System.out.println("hi");
		}
		
		@Test(dependsOnMethods = "firstPri",priority=-3,invocationCount = 2,threadPoolSize = 2)
		public void createorg() throws Throwable {
		
		
		// launch the browser
		//WebDriver driver=util.launchTheBrowser(BROWSER);
		WebDriver driver=new ChromeDriver();
		Thread.sleep(3000);
		//util.quitWindow(driver);
		driver.quit();
		
		
		
		}
	}


