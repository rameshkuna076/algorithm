package com.vtiger.testUsingTestNg;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import com.vtiger.baseclass.BaseClass;

import generic_utilities.ActionUtility;
import generic_utilities.JavaUtility;
import generic_utilities.UtilityClassObject;
import pomPages.HomePage;
import pomPages.OrgnaizationPage;


@Listeners(generic_utilities.ListenerImplementation.class)
public class createOrgWithNameTest extends BaseClass{
	
	@Test
	public void WithOrgName() throws Throwable 
	{
		//navigate to organization
		UtilityClassObject utilCobj=new UtilityClassObject();
		HomePage ntf=new HomePage(utilCobj.getDriver());
		ActionUtility act=new ActionUtility();
		act.ActionUtils(utilCobj.getDriver());
		//WebElement targetLink=ntf.getOrglink();
		act.clickElement(ntf.getOrglink());
				
		//click on new organiztion
		JavaUtility ju=new JavaUtility();
		int randomint=ju.randomNumber();
		String path = "C:\\Users\\rames\\OneDrive\\Desktop\\orgnames.xlsx";
		String orgname=fis.getDataFromExcelFile(path, "org", 2, 2)+randomint+"";
		OrgnaizationPage orgpage=new OrgnaizationPage(utilCobj.getDriver());
		act.clickElement(orgpage.getNewOrg());
		orgpage.getAccNameField(orgname);
			
		act.clickElement(orgpage.getSaveOrg());
	}

}