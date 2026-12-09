package generic_utilities;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;


public class ActionUtility {

	

	
		
		Actions actions=null;
		
		//mouse actions
		public void ActionUtils(WebDriver driver) {
	        actions = new Actions(driver);
	    }
		
		public void clickAtCurrentLocation() {
	        actions.click().perform();
	        
	    }

	    public void clickElement(WebElement target) {
	        actions.click(target).perform();
	    }

	    public void clickAndHoldAtCurrentLocation() {
	        actions.clickAndHold().perform();
	    }

	    public void clickAndHoldElement(WebElement target) {
	        actions.clickAndHold(target).perform();
	    }

	    public void releaseAtCurrentLocation() {
	        actions.release().perform();
	    }

	    public void releaseOnElement(WebElement target) {
	        actions.release(target).perform();
	    }

	    public void rightClickAtCurrentLocation() {
	        actions.contextClick().perform();
	    }

	    public void rightClickElement(WebElement target) {
	        actions.contextClick(target).perform();
	    }

	    public void doubleClickAtCurrentLocation() {
	        actions.doubleClick().perform();
	    }

	    public void doubleClickElement(WebElement target) {
	        actions.doubleClick(target).perform();
	    }
	    
	    public void mouseHoverElement(WebElement target) {
	        actions.moveToElement(target).perform();
	    }
	    
	    public void dragAndDrop(WebElement element,WebElement location) {
	    	actions.dragAndDrop(element, location);
	    }
	    
	    public void scrollToElement(WebElement element) {
	        actions.scrollToElement(element).perform();
	    }
	    
		//keyBoard Actions
	    public void pressKeyDown(CharSequence key) {
	        actions.keyDown(key).perform();
	    }

	    public void releaseKeyUp(CharSequence key) {
	        actions.keyUp(key).perform();
	    }
	    
	    public void sendKeys(String text)
	    {
	    	actions.sendKeys(text);
	    }

	}

