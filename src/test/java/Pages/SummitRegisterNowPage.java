package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SummitRegisterNowPage {
	
	WebDriver idriver;
	
	public SummitRegisterNowPage(WebDriver rdriver)
	{
		idriver = rdriver;
		PageFactory.initElements(rdriver,this);
	}

		
	@FindBy(xpath = "//a[text()='Register Now']")
	WebElement clickOnRegisterNowOption;

	public WebDriver getIdriver() {
		return idriver;
	}


	public WebElement getClickOnRegisterNowOption() {
		return clickOnRegisterNowOption;
	}
	
	
}
