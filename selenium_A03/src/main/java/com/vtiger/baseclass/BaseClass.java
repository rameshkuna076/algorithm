package com.vtiger.baseclass;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

import generic_utilities.DataBaseUtility;
import generic_utilities.FileUtility;
import generic_utilities.UtilityClassObject;
import generic_utilities.webdriverUtilities;
import pomPages.HomePage;
import pomPages.LoginPage;

public class BaseClass {
	
	 public DataBaseUtility dlib = new DataBaseUtility();
	 public FileUtility fis=new FileUtility();
	 public webdriverUtilities wblib=new webdriverUtilities();
	 UtilityClassObject utilCobj=new UtilityClassObject();
	 //public WebDriver driver=null;
	
	    
		@BeforeSuite(alwaysRun = true)
		public void configBS() throws Throwable {
			/* dlib.createToDatabase("jdbc:mysql://localhost:3306/mydb","root","root"); */
			System.out.println("===connected to database===");
		}
		
		@Parameters("BROWSER")
		@BeforeClass(alwaysRun = true)
		public void configBC(@Optional String BROWSER) throws Throwable {
			String path="C:\\Users\\rames\\OneDrive\\Documents\\prop.properties";
			if(BROWSER ==null || BROWSER.isEmpty()) {
			BROWSER=fis.getDataFromPropertyFile(path, "browser");
			}
			String URL=fis.getDataFromPropertyFile(path, "url");
			wblib.launchTheBrowser(BROWSER);
			System.out.println("===launched the browser===");
			wblib.maximizeTheWindow();
			wblib.navigate_ToUrl(URL);
		
		}
		
		@BeforeMethod(alwaysRun = true)
		public void configBM() throws Throwable {
			String path="C:\\Users\\rames\\OneDrive\\Documents\\prop.properties";
			String USERNAME=fis.getDataFromPropertyFile(path, "username");
			String PASSWORD=fis.getDataFromPropertyFile(path, "password");
			LoginPage lp=new LoginPage(utilCobj.getDriver());
			lp.loginPage(USERNAME, PASSWORD);
		}
		
		@AfterMethod(alwaysRun = true)
		public void configAM() {
			HomePage hp=new HomePage(utilCobj.getDriver());
			hp.logoutApp(utilCobj.getDriver());
			System.out.println("====logged out====");
		}
		

		@AfterClass(alwaysRun = true)
		public void configAclass() {
			wblib.quitBrowser();
			System.out.println("====Browser closed====");
		}
		

		@AfterSuite(alwaysRun = true)
		public void configAS() throws Throwable {
			/*
			 * dlib.closeConnection();
			 */		
			System.out.println("connction close");
			
		}
	

}