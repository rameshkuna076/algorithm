package AfterUsingGenericUtilitys;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

import generic_utilities.ActionUtility;
import generic_utilities.FileUtility;
import generic_utilities.JavaUtility;
import generic_utilities.webdriverUtilities;
import pomPages.LoginPage;
import pomPages.NavigateToFields;
import pomPages.OrgnaizationPage;

public class CreateOrgTest1 {
	
	@Test
	public void createOrgWithUtilityOne() throws Throwable {
		FileUtility pfd=new FileUtility();
		//read data from properties file 
		String Propath="C:\\Users\\rames\\OneDrive\\Documents\\prop.properties";
		String BROWSER=pfd.getDataFromPropertyFile(Propath,"Browser");
		String URL=pfd.getDataFromPropertyFile(Propath,"url");
		String USERNAME=pfd.getDataFromPropertyFile(Propath,"username");
		String PASSWORD=pfd.getDataFromPropertyFile(Propath,"password");
		
		//read data from excel file 
		String ExcelPath="C:\\\\Users\\\\rames\\\\OneDrive\\\\Desktop\\\\orgnames.xlsx";
		JavaUtility ju=new JavaUtility();
		int randomint=ju.randomNumber();
		String orgname=pfd.getDataFromExcelFile(ExcelPath,"org",5,2)+randomint+"";
		
		webdriverUtilities util=new webdriverUtilities();
		
		// launch the browser
		WebDriver driver=util.launchTheBrowser(BROWSER);
		
		util.Implicictwait();
		
		util.maximizeTheWindow();
		
		util.Implicictwait();
		
		util.navigateToApplication(URL);
		
		//by using pom for loginpage
		LoginPage lp=new LoginPage(driver);
		lp.loginPage(USERNAME, PASSWORD);
		
		//navigate to organization
		NavigateToFields ntf=new NavigateToFields(driver);
		ActionUtility act=new ActionUtility();
		act.ActionUtils(driver);
		WebElement targetLink=ntf.getOrglink();
		act.clickElement(targetLink);
		
		//click on new organiztion
		OrgnaizationPage orgpage=new OrgnaizationPage(driver);
		WebElement tarNewSy=orgpage.getNewOrg();
		act.clickElement(tarNewSy);
		orgpage.getAccNameField(orgname);
		
		WebElement tarSave=orgpage.getSaveOrg();
		act.clickElement(tarSave);
		
		
		util.quitBrowser();
		
		
		
		
		
	
		
	
	}
}