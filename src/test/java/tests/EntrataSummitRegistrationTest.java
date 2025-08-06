package tests;



import java.io.IOException;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import Utils.ExtentListener;
import base.BaseTest;

@Listeners(ExtentListener.class)
@Test
public class EntrataSummitRegistrationTest extends BaseTest {
	
	   @Test(priority = 1)
	    public void ValidateUserIsAbleToRegister() throws IOException, InterruptedException {
	
	      Logger logger = LogManager.getLogger(BaseTest.class);
		   
	       logger.info("click on Summit Option on Header Part");
		   wutils.waitForElement(shp.getClickOnSummitOption(), 20).click();
		   
		   logger.info("Switch one tab into another tab"); 
		   wutils.SwitchtoMethod(driver);
		   
		   logger.info("click on Register on Header Part");
		   wutils.waitForElement(srnp.getClickOnRegisterNowOption(), 20).click();
		   
		   logger.info("Switch one tab into another tab"); 
		   wutils.SwitchtoMethod(driver);
		   
		   logger.info("Enter Registration Details");	
		   logger.info("Enter First Name");
		   wutils.waitForElement(regpage.getFirstNameTf(), 10).sendKeys(futils.getRegistrationDataFromPropertiesFile("FirstName"));
		   
		   logger.info("Enter Lat Name");
		   wutils.waitForElement(regpage.getLastNameTf(), 10).sendKeys(futils.getRegistrationDataFromPropertiesFile("LastName"));
		   
		   
		   logger.info("Enter Company Name");
		   wutils.waitForElement(regpage.getCompanyTf(), 10).sendKeys(futils.getRegistrationDataFromPropertiesFile("CompanyName"));
		   
		   logger.info("Enter Title Name");
		   wutils.waitForElement(regpage.getTitleTf(), 10).sendKeys(futils.getRegistrationDataFromPropertiesFile("Title"));
		   
		   wutils.waitForElement(regpage.getEmailTf(), 10).sendKeys(futils.getRegistrationDataFromPropertiesFile("Email"));
		   
		   logger.info("Enter MobileNum Name");
		   wutils.waitForElement(regpage.getMobileTf(), 10).sendKeys(futils.getRegistrationDataFromPropertiesFile("Mobilenum"));
		   
		   logger.info("Enter Address");
		   wutils.waitForElement(regpage.getAddress1Tf(), 10).sendKeys(futils.getRegistrationDataFromPropertiesFile("Address"));
		   
		   logger.info("select country");
		   wutils.waitForElement(regpage.getCountryDropdown(), 10).sendKeys("India");
		   Thread.sleep(2000);
		   regpage.getCountryDropdown().sendKeys(Keys.ARROW_DOWN);
		   regpage.getCountryDropdown().sendKeys(Keys.ARROW_DOWN);
		   regpage.getCountryDropdown().sendKeys(Keys.ENTER);
		   
		   logger.info("Enter City");
		   wutils.waitForElement(regpage.getCityTf(), 10).sendKeys(futils.getRegistrationDataFromPropertiesFile("City"));
		   
		   logger.info("Select State ");
		   wutils.waitForElement(regpage.getStateTf(), 20).sendKeys("maharashtra");
		   regpage.getStateTf().sendKeys(Keys.ARROW_DOWN);
		   regpage.getStateTf().sendKeys(Keys.ENTER);
		   
		   logger.info("Enter Pincode/PostalCode");
		   wutils.waitForElement(regpage.getPostalCodeTf(), 20).sendKeys(futils.getRegistrationDataFromPropertiesFile("zipcode"));
		   
		  
		   logger.info("click on checkbox agreement");  
		   WebElement checkbox = driver.findElement(By.xpath("//input[@id='adminRegSelected_0']"));
		   if (checkbox.isDisplayed() && checkbox.isEnabled()) {
		       checkbox.click();
		   } else {
		       System.out.println("Checkbox is not visible or interactable.");
		   }

		
		   logger.info("Enter Personal First Name");
		   wutils.waitForElement(regpage.getPersonalFirstNameTf(), 10).sendKeys(futils.getRegistrationDataFromPropertiesFile("PersonalFirstName"));
		   
		   logger.info("Enter Personal Last  Name");
		   wutils.waitForElement(regpage.getPersonalLastNameTf(), 10).sendKeys(futils.getRegistrationDataFromPropertiesFile("PersonalLastName"));
		   
		   logger.info("Enter Personal Email");
		   wutils.waitForElement(regpage.getPersonalEmailTf(), 10).sendKeys(futils.getRegistrationDataFromPropertiesFile("PersonalEmail"));
		   
		   logger.info("Click on Next Button");
		   wutils.waitForElement(regpage.getNextbtn(),10).click();
		   Thread.sleep(2000);
		   
		   logger.info("Validate After Click on next button The Next Page of Registartion is opened or not");
             
		   
			String ActualAdditionalInformationPage = driver.getTitle();
		    String ExpectedAdditionaInformationPage = "Additional Information - Summit 2025";
		    
		    if(ActualAdditionalInformationPage.equals(ExpectedAdditionaInformationPage))
		    {
		    	
		    	Assert.assertTrue(true, "Additional Information Page Title is matched");
		    	
		    }
		    else
		    {
		    	
		    	Assert.assertTrue(false, "Additional Information Page Title is not matched");
		    }
		    
		    
		    
		    
        }
	   
	   
	   //Failed Testcase For Screenshot
	   
	   @Test(priority = 2)
	    public void ValidateAfterClickonNextAdditionalPageisDisplayed() throws IOException, InterruptedException {
	
 
          Logger logger = LogManager.getLogger(BaseTest.class);
		   
	       logger.info("click on Summit Option on Header Part");
		   wutils.waitForElement(shp.getClickOnSummitOption(), 10).click();
		   
		   logger.info("Switch one tab into another tab"); 
		   wutils.SwitchtoMethod(driver);
		   
		   logger.info("click on Register on Header Part");
		   wutils.waitForElement(srnp.getClickOnRegisterNowOption(), 20).click();
		   
		   logger.info("Switch one tab into another tab"); 
		   wutils.SwitchtoMethod(driver);
		   
		   logger.info("Enter Registration Details");	
		   logger.info("Enter First Name");
		   wutils.waitForElement(regpage.getFirstNameTf(), 10).sendKeys(futils.getRegistrationDataFromPropertiesFile("FirstName"));
		   
		   logger.info("Enter Lat Name");
		   wutils.waitForElement(regpage.getLastNameTf(), 10).sendKeys(futils.getRegistrationDataFromPropertiesFile("LastName"));
		   
		   
		   logger.info("Enter Company Name");
		   wutils.waitForElement(regpage.getCompanyTf(), 10).sendKeys(futils.getRegistrationDataFromPropertiesFile("CompanyName"));
		   
		   logger.info("Enter Title Name");
		   wutils.waitForElement(regpage.getTitleTf(), 10).sendKeys(futils.getRegistrationDataFromPropertiesFile("Title"));
		   
		   wutils.waitForElement(regpage.getEmailTf(), 10).sendKeys(futils.getRegistrationDataFromPropertiesFile("Email"));
		   
		   logger.info("Enter MobileNum Name");
		   wutils.waitForElement(regpage.getMobileTf(), 10).sendKeys(futils.getRegistrationDataFromPropertiesFile("Mobilenum"));
		   
		   logger.info("Enter Address");
		   wutils.waitForElement(regpage.getAddress1Tf(), 10).sendKeys(futils.getRegistrationDataFromPropertiesFile("Address"));
		   
		   logger.info("select country");
		   wutils.waitForElement(regpage.getCountryDropdown(), 10).sendKeys("India");
		   Thread.sleep(2000);
		   regpage.getCountryDropdown().sendKeys(Keys.ARROW_DOWN);
		   regpage.getCountryDropdown().sendKeys(Keys.ARROW_DOWN);
		   regpage.getCountryDropdown().sendKeys(Keys.ENTER);
		   
		   logger.info("Enter City");
		   wutils.waitForElement(regpage.getCityTf(), 10).sendKeys(futils.getRegistrationDataFromPropertiesFile("City"));
		   
		   logger.info("Select State ");
		   wutils.waitForElement(regpage.getStateTf(), 20).sendKeys("maharashtra");
		   regpage.getStateTf().sendKeys(Keys.ARROW_DOWN);
		   regpage.getStateTf().sendKeys(Keys.ENTER);
		   
		   logger.info("Enter Pincode/PostalCode");
		   wutils.waitForElement(regpage.getPostalCodeTf(), 20).sendKeys(futils.getRegistrationDataFromPropertiesFile("zipcode"));
		   
		  
		   logger.info("click on checkbox agreement");  
		   WebElement checkbox = driver.findElement(By.xpath("//input[@id='adminRegSelected_0']"));
		   if (checkbox.isDisplayed() && checkbox.isEnabled()) {
		       checkbox.click();
		   } else {
		       System.out.println("Checkbox is not visible or interactable.");
		   }

		
		   logger.info("Enter Personal First Name");
		   wutils.waitForElement(regpage.getPersonalFirstNameTf(), 10).sendKeys(futils.getRegistrationDataFromPropertiesFile("PersonalFirstName"));
		   
		   logger.info("Enter Personal Last  Name");
		   wutils.waitForElement(regpage.getPersonalLastNameTf(), 10).sendKeys(futils.getRegistrationDataFromPropertiesFile("PersonalLastName"));
		   
		   logger.info("Enter Personal Email");
		   wutils.waitForElement(regpage.getPersonalEmailTf(), 10).sendKeys(futils.getRegistrationDataFromPropertiesFile("PersonalEmail"));
		   
		   logger.info("Click on Next Button");
		   wutils.waitForElement(regpage.getNextbtn(),10).click();
		   Thread.sleep(2000);
		   
		   logger.info("Validate After Click on next button The Next Page of Registartion is opened or not");
             
		   
			String ActualAdditionalInformationPage = driver.getTitle();
		    String ExpectedAdditionaInformationPage = "Additional Informatio - Summit 2025";
		    
		    if(ActualAdditionalInformationPage.equals(ExpectedAdditionaInformationPage))
		    {
		    	
		    	Assert.assertTrue(true, "Additional Information Page Title is matched");
		    	
		    }
		    else
		    {
		    	
		    	Assert.assertTrue(false, "Additional Information Page Title is not matched");
		    }
		      
	   }
	   
	   
}

