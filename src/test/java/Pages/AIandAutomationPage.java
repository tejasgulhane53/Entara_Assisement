package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AIandAutomationPage {

	 WebDriver idriver;
		
		public AIandAutomationPage(WebDriver rdriver)
		{
			idriver = rdriver;
			PageFactory.initElements(rdriver,this);
		}
	
		
		@FindBy(xpath = "(//div[text()='Book a demo'])[1]" )
		WebElement clickonbookademo;
		
		
		public WebElement getclickonbookademo() {
			return clickonbookademo;
		}
		
		
		@FindBy(id = "FirstName")
		WebElement firstnameTf;
		
		@FindBy(id ="LastName")
		WebElement lastnameTf;
		
		@FindBy(id = "Email")
		WebElement emailTf;
		
		@FindBy(id = "Phone")
		WebElement phoneTf;
		
		
		@FindBy(id = "Company")
		WebElement companyTf;
		
		@FindBy(id = "Unit_Count__c")
		WebElement unitcountdropdown;
		
		@FindBy(id = "Title")
		WebElement titleTf;
		
		@FindBy(id = "demoRequest")
		WebElement submitBtn;
		
		@FindBy(id = "demoRequest")
		WebElement demoReqDropdown;
		
		@FindBy(xpath = "//button[text()='Watch Demo']")
		WebElement WatchDemoBtn;
		
		

		public WebDriver getIdriver() {
			return idriver;
		}

		public WebElement getClickonbookademo() {
			return clickonbookademo;
		}

		public WebElement getFirstnameTf() {
			return firstnameTf;
		}

		public WebElement getLastnameTf() {
			return lastnameTf;
		}

		public WebElement getEmailTf() {
			return emailTf;
		}

		public WebElement getPhoneTf() {
			return phoneTf;
		}

		public WebElement getCompanyTf() {
			return companyTf;
		}

		public WebElement getUnitcountdropdown() {
			return unitcountdropdown;
		}

		public WebElement getTitleTf() {
			return titleTf;
		}

		public WebElement getSubmitBtn() {
			return submitBtn;
		}

		public WebElement getDemoReqDropdown() {
			return demoReqDropdown;
		}

		public WebElement getWatchDemoBtn() {
			return WatchDemoBtn;
		}
		
	 
		
		
		
		
		
	   
	
}
