
	package pomPages;

	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.support.FindBy;
	import org.openqa.selenium.support.PageFactory;

	public class LoginPage {

		@FindBy(name="user_name")
		 private WebElement usernameEle;
		
		@FindBy(name="user_password")
		 private WebElement passwordEle;
		
		@FindBy(id="submitButton")
		 private WebElement LoginBtnEle;
		
		public LoginPage(WebDriver driver) 
		{
			PageFactory.initElements(driver,this);	
		}

		public WebElement getUsername() {
			return usernameEle;
		}

		public WebElement getPassword() {
			return passwordEle;
		}

		public WebElement getLoginBtn() {
			return LoginBtnEle;
		}
		
		public void loginPage(String username,String password)
		{
			usernameEle.sendKeys(username);
			passwordEle.sendKeys(password);
			LoginBtnEle.click();
		}
		
		
		

	}


