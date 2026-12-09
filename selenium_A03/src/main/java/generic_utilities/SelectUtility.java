package generic_utilities;

import java.util.List;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class SelectUtility {
	//select drop down 
			Select sel=null;
			
			//selectByVisibleText
			public void selByVisibleText(String text,WebElement DropDownEle)
			{
				sel=new Select(DropDownEle);
				sel.selectByVisibleText(text);
			}
			
			//selectByVisibleText
			public void selByIndex(int index,WebElement DropDownEle)
			{
				sel=new Select(DropDownEle);
				sel.selectByIndex(index);
			}
			
			//selectByVisibleText
			public void selByValue(String value,WebElement DropDownEle)
			{
				sel=new Select(DropDownEle);
				sel.selectByValue(value);
			}
			
			//selectByContainsVisibleText
			public void selByContainsVisibleText(String text,WebElement DropDownEle) {
				sel=new Select(DropDownEle);
				sel.selectByVisibleText(text);
			}
			
			//selectByVisibleText
			public void deSelByVisibleText(String text,WebElement DropDownEle)
			{
				sel=new Select(DropDownEle);
				sel.deselectByVisibleText(text);
			}
					
			//selectByVisibleText
			public void deSelByIndex(int index,WebElement DropDownEle)
			{
				sel=new Select(DropDownEle);
				sel.deselectByIndex(index);
			}
					
			//selectByVisibleText
			public void deSelByValue(String value,WebElement DropDownEle)
			{
				sel=new Select(DropDownEle);
				sel.deselectByValue(value);
			}
			
			//selectByContainsVisibleText
			public void deSelByContainsVisibleText(String text,WebElement DropDownEle) {
				sel=new Select(DropDownEle);
				sel.deselectByVisibleText(text);
			}
			
			//Fetch all the options in dropdown
			public List<WebElement> fetchAllOptions(WebElement DropDownEle)
			{
				sel=new Select(DropDownEle);
				List<WebElement> elements=sel.getOptions();
				return elements;
				
			}
			
			//fetch only firstSelectedOptions
			public void firstSelectedOption(WebElement DropDownEle) {
				sel=new Select(DropDownEle);
				sel.getFirstSelectedOption();
			}
			
			//fetch only all Selected Options
			public List<WebElement> allSelectedOption(WebElement DropDownEle) {
				sel=new Select(DropDownEle);
				List<WebElement> elements=sel.getAllSelectedOptions();
				return elements;
			}

}
