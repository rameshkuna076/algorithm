package pomPages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import generic_utilities.ActionUtility;
import generic_utilities.webdriverUtilities;


public class HomePage {

	@FindBy(linkText="Organizations")
		private WebElement orglink;
	@FindBy(linkText="Contacts")
		private WebElement contactlink;
	@FindBy(linkText="Calendar")
		private WebElement calenderlink;
	@FindBy(linkText="Opportunities")
		private WebElement opporlink;
	@FindBy(linkText="Products")
		private WebElement productlink;
	@FindBy(linkText="Documents")
		private WebElement doclink;
	@FindBy(linkText="Email")
		private WebElement emailLink;
	
	public HomePage(WebDriver driver) 
	{
		PageFactory.initElements(driver,this);
	}

	public WebElement getOrglink() {
		return orglink;
	}

	public WebElement getContactlink() {
		return contactlink;
	}

	public WebElement getCalenderlink() {
		return calenderlink;
	}

	public WebElement getOpporlink() {
		return opporlink;
	}

	public WebElement getProductlink() {
		return productlink;
	}

	public WebElement getDoclink() {
		return doclink;
	}

	public WebElement getEmailLink() {
		return emailLink;
	}
	
	public void navigateToOrg()
	{
		orglink.click();
	}
	
	public void navigateToContact()
	{
		contactlink.click();
	}
	
	public void navigateToCalender()
	{
		calenderlink.click();
	}
	
	public void navigateToOppor()
	{
		opporlink.click();
	}
	
	public void navigateToProduct()
	{
		productlink.click();
	}
	
	public void navigateToDocument()
	{
		doclink.click();
	}
	
	public void navigateToEmail()
	{
		emailLink.click();
	}
	
	public void logoutApp(WebDriver driver)
	{
		webdriverUtilities util=new webdriverUtilities();
		util.Explicictwait1("dvHeaderText");

		// 2. Locate and interact with the profile icon
		WebElement profile = driver.findElement(By.xpath("//img[@src='themes/softed/images/user.PNG']"));
		ActionUtility act = new ActionUtility();
		act.ActionUtils(driver);
		act.mouseHoverElement(profile);
		act.clickElement(profile); // Note: You may not need both hover and click depending on how the Vtiger menu triggers

		// 3. Wait for and click Sign Out
		WebElement logout = driver.findElement(By.linkText("Sign Out"));
		util.Explicictwait(logout);
		act.clickElement(logout);

	}

	
	
	
}

