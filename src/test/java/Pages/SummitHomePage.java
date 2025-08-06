package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SummitHomePage {
	
	
	 WebDriver idriver;
		
		public SummitHomePage(WebDriver rdriver)
		{
			idriver = rdriver;
			PageFactory.initElements(rdriver,this);
		}

		@FindBy(xpath = "(//a[text()='Summit'])[1]")
		WebElement clickOnSummitOption;
	
		
		@FindBy(xpath = "(//a[@href='/suites/ai-and-automation'])[1]")
		WebElement ClickonAIAndAutomationOpt;
		
		
		public WebElement getClickonAndAutomationOpt() {
			return ClickonAIAndAutomationOpt;
		}

		public WebDriver getIdriver() {
			return idriver;
		}

		public WebElement getClickOnSummitOption() {
			return clickOnSummitOption;
		}

		
		
		
		
	
	
	
	

}
