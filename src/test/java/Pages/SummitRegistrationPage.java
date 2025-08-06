package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SummitRegistrationPage {
	
	
	   WebDriver idriver;
		
		public SummitRegistrationPage(WebDriver rdriver)
		{
			idriver = rdriver;
			PageFactory.initElements(rdriver,this);
		}
	
	
	
	 //----------------------------------personal information---------------------------------
	
	
	
	 @FindBy(id= "56aeaca6-a0ad-4548-8afc-94d8d4361ba1")
	 WebElement FirstNameTf;
	 
	 @FindBy(id = "cfc98829-80b7-41b6-82b5-b968d43ef1c1")
	 WebElement LastNameTf;
	 
	 @FindBy(id = "227f50d0-f65b-4a72-9a4f-5060ea05f6ab")
	 WebElement CompanyTf;
	 
	 @FindBy(id = "228cc308-a4d9-4212-8454-8407dd578c3d")
	 WebElement TitleTf;
	 
	 @FindBy(id = "ff919d05-4281-4d9c-aa0d-82e3722d580d")
	 WebElement EmailTf;
	 
	 @FindBy(id ="032e80c1-f29f-44e6-af13-a89e53906422")
	 WebElement MobileTf;
	 
	 @FindBy(id = "address1.b5a8362f-91e7-46ff-a704-20bfb3ca6ce5")
	 WebElement Address1Tf;
	 
	 @FindBy(id = "countryCode.b5a8362f-91e7-46ff-a704-20bfb3ca6ce5")
	 WebElement CountryDropdown;
	 
	 @FindBy(id = "city.b5a8362f-91e7-46ff-a704-20bfb3ca6ce5")
	 WebElement CityTf;
	 
	 @FindBy(id = "stateCode.b5a8362f-91e7-46ff-a704-20bfb3ca6ce5")
	 WebElement StateTf;
	 
	 @FindBy(id = "postalCode.b5a8362f-91e7-46ff-a704-20bfb3ca6ce5")
	 WebElement postalCodeTf;
	 
	 @FindBy(xpath  = "//input[@id='adminRegSelected_0']")
	 WebElement SummitRegistrationCheckBox;
	 	 
	 @FindBy(id = "forward")
	 WebElement Nextbtn;
	 	 
	 @FindBy(id = "firstName")
	 WebElement PersonalFirstNameTf;
	 
	 @FindBy(id = "lastName")
	 WebElement PersonalLastNameTf;
	 
	 @FindBy(id = "emailAddress")
	 WebElement PersonalEmailTf;
	 
	 @FindBy(id = "6b0e8604-7ef4-4efb-9878-fa4b8b46285e")
	 WebElement DoyoucurrentlyuseEntrataDropdown;
	 
	 @FindBy(id = "react-select-10-placeholder")
	 WebElement  WhatbestdescribesyourroleDropdown;
	 
	 @FindBy(id = "react-select-11-placeholder")
	 WebElement WhichbestdescribesyourjobfunctionDropdown;
	 
	 @FindBy(xpath = "(//ul[@data-cvent-id='checkbox'])[1]")
	 WebElement PropertiesOperatecheckbox;
	 
	 @FindBy(id = "0735a49b-2a3b-494f-9d0b-c183942df77c-primary_0")
	 WebElement SelectRadiobtn;
	 
	 @FindBy(id = "0735a49b-2a3b-494f-9d0b-c183942df77c-primary_0")
	 WebElement SelectUnisexTshirt;
	 
	@FindBy(id = "cddbf4b0-13b3-4b87-bcb4-70295ffb8898")
	 WebElement UnisexJacketDropdown;
	
	@FindBy(xpath = "(//ul[@data-cvent-id='checkbox'])[2]")
	 WebElement DietaryRestrictionCgeckbox;
	 
	@FindBy(id = "d9a5d8b3-fc64-4f93-81ee-8d4bc1094e77-primary_0")
	WebElement SelectRadiobtn2;
	
	@FindBy(id = "7033f1b3-3077-4173-86f1-be9d28c17cae")
	WebElement NameTf;
	
	@FindBy(id = "314506cb-2638-4814-a1fb-df4e35e14a3b")
	WebElement PleaseSpecifyTf;
	
	@FindBy(id = "agreementText_0")
	WebElement AgreementCheckbox;
	
	@FindBy(id = "complete")
	WebElement Submitbtn;

	
	public WebElement getFirstNameTf() {
		return FirstNameTf;
	}

	public WebElement getLastNameTf() {
		return LastNameTf;
	}

	public WebElement getEmailTf() {
		return EmailTf;
	}

	public WebElement getMobileTf() {
		return MobileTf;
	}

	public WebElement getAddress1Tf() {
		return Address1Tf;
	}

	public WebElement getCountryDropdown() {
		return CountryDropdown;
	}

	public WebElement getTitleTf() {
		return TitleTf;
	}

	public WebElement getCityTf() {
		return CityTf;
	}

	public WebElement getStateTf() {
		return StateTf;
	}

	public WebElement getPostalCodeTf() {
		return postalCodeTf;
	}

	public WebElement getSummitRegistrationCheckBox() {
		return SummitRegistrationCheckBox;
	}

	public WebElement getNextbtn() {
		return Nextbtn;
	}

	public WebElement getPersonalFirstNameTf() {
		return PersonalFirstNameTf;
	}

	public WebElement getPersonalLastNameTf() {
		return PersonalLastNameTf;
	}

	public WebElement getPersonalEmailTf() {
		return PersonalEmailTf;
	}

	public WebElement getDoyoucurrentlyuseEntrataDropdown() {
		return DoyoucurrentlyuseEntrataDropdown;
	}

	public WebElement getWhatbestdescribesyourroleDropdown() {
		return WhatbestdescribesyourroleDropdown;
	}

	public WebElement getWhichbestdescribesyourjobfunctionDropdown() {
		return WhichbestdescribesyourjobfunctionDropdown;
	}

	public WebElement getPropertiesOperatecheckbox() {
		return PropertiesOperatecheckbox;
	}

	public WebElement getSelectRadiobtn() {
		return SelectRadiobtn;
	}

	public WebElement getSelectUnisexTshirt() {
		return SelectUnisexTshirt;
	}

	public WebElement getUnisexJacketDropdown() {
		return UnisexJacketDropdown;
	}

	public WebElement getDietaryRestrictionCgeckbox() {
		return DietaryRestrictionCgeckbox;
	}

	public WebElement getSelectRadiobtn2() {
		return SelectRadiobtn2;
	}

	public WebElement getNameTf() {
		return NameTf;
	}

	public WebElement getPleaseSpecifyTf() {
		return PleaseSpecifyTf;
	}

	public WebElement getAgreementCheckbox() {
		return AgreementCheckbox;
	}

	public WebElement getSubmitbtn() {
		return Submitbtn;
	}

	public WebDriver getIdriver() {
		return idriver;
	}

	public WebElement getCompanyTf() {
		return CompanyTf;
	}
	
	
	

}
