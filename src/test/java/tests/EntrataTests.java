package tests;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import Utils.ExtentListener;
import base.BaseTest;

@Listeners(ExtentListener.class)
public class EntrataTests extends BaseTest {
	
	Logger logger = LogManager.getLogger(BaseTest.class);

	@Test(priority = 1)
	public void validateAI_And_AutomationSuitePage_Navigation() {
		
		
	    logger.info("click on AI and Automation Option on Header Part");
    	wutils.waitForElement(shp.getClickonAndAutomationOpt(), 10).click();
    	
    	String AIandAutomationPageActualTitle = driver.getTitle();
		String AIandAutomationPageExpectedTitle = "AI and Automation";
		
		logger.info("AI and Automation Page Title is: " + AIandAutomationPageActualTitle);
		Assert.assertEquals(AIandAutomationPageActualTitle, AIandAutomationPageExpectedTitle,"AI and Automation Page Title is not matched");
    		
	}
	
	@Test(priority = 2)
	public void after_AIAutomationSuitePage_NavigationUserIsAbleToBookDemoBy_Invalid_Mail_OrNot() throws InterruptedException {
		
		logger.info("click on AI and Automation ");
		wutils.waitForElement(shp.getClickonAndAutomationOpt(), 20).click();
		
		logger.info("click on book a demo");
		wutils.waitForElement(aap.getclickonbookademo(), 20).click();
		
		logger.info("Enter Registration Details");
		wutils.waitForElement(aap.getFirstnameTf(), 10).sendKeys("Tejas");
		
		wutils.waitForElement(aap.getLastnameTf(), 10).sendKeys("Gulhane");
		
		wutils.waitForElement(aap.getEmailTf(), 20).sendKeys("tej-as@12gmail.com");
		
		wutils.waitForElement(aap.getCompanyTf(), 20).sendKeys("SS PVT LTD");
		
		wutils.waitForElement(aap.getPhoneTf(), 20).sendKeys("1234567890");
		
		wutils.selectByValueInDropdown(aap.getUnitcountdropdown(), "1 - 100", 10);
		
		wutils.waitForElement(aap.getTitleTf(), 20).sendKeys("Engineer");
		
		wutils.selectByValueInDropdown(aap.getDemoReqDropdown(),"an Owner/Operator or Property Manager", 10);
		
		wutils.waitForElement(aap.getWatchDemoBtn(), 20).click();
			
		Thread.sleep(1000);
		logger.info("Book Demo Info Submited and Entara Demo Page Is Displayed with this Title: " + driver.getTitle());
		String actualSuccessMsg = driver.getTitle();
		
		String expectedSuccessMsg = "Entrata Demo | Optimize Property Management with One Platform";
		
		Assert.assertEquals(actualSuccessMsg, expectedSuccessMsg, "Success Message is not matched");
		
	}
	
	
	@Test(priority = 3)
	public void after_AIAutomationSuitePage_NavigationUserIsAbleToBookDemoOrNot() throws InterruptedException {
		
		logger.info("click on AI and Automation ");
		wutils.waitForElement(shp.getClickonAndAutomationOpt(), 20).click();
		
		logger.info("click on book a demo");
		wutils.waitForElement(aap.getclickonbookademo(), 20).click();
		
		logger.info("Enter Registration Details");
		wutils.waitForElement(aap.getFirstnameTf(), 10).sendKeys("Tejas");
		
		wutils.waitForElement(aap.getLastnameTf(), 10).sendKeys("Gulhane");
		
		wutils.waitForElement(aap.getEmailTf(), 20).sendKeys("tejas@gmail.com");
		
		wutils.waitForElement(aap.getCompanyTf(), 20).sendKeys("SS PVT LTD");
		
		wutils.waitForElement(aap.getPhoneTf(), 20).sendKeys("1234567890");
		
		wutils.selectByValueInDropdown(aap.getUnitcountdropdown(), "1 - 100", 10);
		
		wutils.waitForElement(aap.getTitleTf(), 20).sendKeys("Engineer");
		
		wutils.selectByValueInDropdown(aap.getDemoReqDropdown(),"an Owner/Operator or Property Manager", 10);
		
		wutils.waitForElement(aap.getWatchDemoBtn(), 20).click();
			
		Thread.sleep(1000);
		logger.info("Book Demo Info Submited and Entara Demo Page Is Displayed with this Title: " + driver.getTitle());
		String actualSuccessMsg = driver.getTitle();
		
		String expectedSuccessMsg = "Entrata Demo | Optimize Property Management with One Platform";
		
		Assert.assertEquals(actualSuccessMsg, expectedSuccessMsg, "Success Message is not matched");
		
	}
	
}
	
	
