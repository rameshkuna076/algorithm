package pomPages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class OrgnaizationPage {

	@FindBy(xpath="//img[@title='Create Organization...']")
	private WebElement newOrg;
	
	@FindBy(xpath="//input[@name='accountname']")
	private WebElement accNameField;
	
	@FindBy(name="industry")
	private WebElement industryDD;
	
	@FindBy(name="accounttype")
	private WebElement typeDD;
	
	@FindBy(xpath="//input[@title='Save [Alt+S]']")
	private WebElement saveOrg;
	
	public OrgnaizationPage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}

	public WebElement getNewOrg() {
		return newOrg;
	}

	public WebElement getAccNameField() {
		return accNameField;
	}

	public WebElement getIndustryDD() {
		return industryDD;
	}

	public WebElement getTypeDD() {
		return typeDD;
	}

	public WebElement getSaveOrg() {
		return saveOrg;
	}
	
	public void getAccNameField(String orgname)
	{
		accNameField.sendKeys(orgname);
	}

	public void getIndustryDD(String industryName) {
		industryDD.sendKeys(industryName);
		
	}
	
	
}