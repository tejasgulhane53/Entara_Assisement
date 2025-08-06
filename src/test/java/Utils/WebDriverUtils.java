package Utils;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import org.apache.commons.io.FileUtils;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WebDriverUtils {
	
	
		public WebDriver driver;
		
		public WebDriverUtils(WebDriver driver) {
			this.driver = driver;
		}
		public WebDriverUtils() {
	        // No-arg constructor
	    }
		//Wait For Element
	    public WebElement waitForElement(WebElement element,long durationInSeconds ) {
			
			WebElement webelement=null;
			
			try {
			      WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(durationInSeconds));
			      webelement= wait.until(ExpectedConditions.elementToBeClickable(element));
			      
			 }catch(Throwable e){
				
				e.printStackTrace();	
			}
			
			return webelement;
	   }
	    
		
	    
	 // Wait For Elements
	    public List<WebElement> waitForElements(List<WebElement> elements, long durationInSeconds) {
	        List<WebElement> visibleElements = new ArrayList();

	        try {
	            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(durationInSeconds));
	            for (WebElement element : elements) {
	                visibleElements.add(wait.until(ExpectedConditions.visibilityOf(element)));
	            }
	        } catch (Throwable e) {
	            e.printStackTrace();
	        }

	        return visibleElements;
	    }

	    
	    
	    
		//Click On Element
		public void clickOnElement(WebElement element, long durationInSeconds) {
			
			WebElement webElement = waitForElement(element,durationInSeconds);
			webElement.click();
		}
		
		
		//Type Text Into Element
		public void typeTextIntoElement(WebElement element, String textToBeType, long durationInSeconds) {
			
			
			WebElement webElement = waitForElement(element,durationInSeconds);
			webElement.click();
			webElement.clear();
			
			webElement.sendKeys(textToBeType);
			
		}
		
		
		//Selecting The Options In  select
		public void selectOptionInDropdown(WebElement element, String dropDownOption,long durationInSeconds) {
			
			WebElement webElement = waitForElement(element,durationInSeconds);
			
			Select select = new Select(webElement);
			select.selectByVisibleText(dropDownOption);
			
		}
		
		  
		//Selecting The Select by value  Options In  select
		 public void selectByValueInDropdown(WebElement element, String dropDownOption,long durationInSeconds) {
				
				WebElement webElement = waitForElement(element,durationInSeconds);
				
				Select select = new Select(webElement);
				select.selectByValue(dropDownOption);
				
			}
		 
			
		//Alert Wait
		 public Alert waitForAlert(long durationInSeconds) {
			Alert alert = null;
			
			try {
				
			     WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(durationInSeconds));
		         alert = wait.until(ExpectedConditions.alertIsPresent());
		         
		     	}
			
			catch(Throwable e) {
				
				e.printStackTrace();
				
			    }
			
			return alert;
		 }
		 
		 
		 //Accept Alert
		 public void aceptAlert( long durationInSeconds) {
				
				
			  Alert alert = waitForAlert(durationInSeconds);
			  alert.accept();
			  
		 }
		 
		 
		 //Dismiss Alert
		 public void dismissAlert( long durationInSeconds) {
				
				
			  Alert alert = waitForAlert(durationInSeconds);
			  alert.dismiss();
			  
		  }
		 
		 
		 //visibilityofElement
		 public WebElement visibilityOfElement(WebElement element, long durationInSeconds) {
			 
			 WebElement webElement = null;
			 
			 try {
				 
			      WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(durationInSeconds));
			      webElement = wait.until(ExpectedConditions.visibilityOf(element));
			      
			 }catch(Throwable e){
				 
				 e.printStackTrace();
			 }

			 return webElement;
		 }
		 
		 
		 //Mouse Hover And Click
		 public void mouseHoverAndClick(WebElement element, long durationInSeconds) {
			 
			
			 WebElement webElement = visibilityOfElement(element, durationInSeconds);
			
			 Actions action = new Actions(driver);
			 action.moveToElement(webElement).click().build().perform();
				
		 }
		 
		 
		 //JavaScript 
		 public void javaScriptClick(WebElement element,long durationInSeconds) {
			 
			   WebElement webElement = visibilityOfElement(element,durationInSeconds);
			   
			   JavascriptExecutor jse = ((JavascriptExecutor)driver);
			   jse.executeScript("arguments[0].click();", webElement); 
			  
		 }
		 
		 
		//JavaScript 
		 public void javaScriptType(WebElement element,long durationInSeconds,String text) {
			 
			 WebElement webElement = visibilityOfElement(element,durationInSeconds);
			   
			   JavascriptExecutor jse = ((JavascriptExecutor)driver);
			   jse.executeScript("arguments[0].value=' " + text +"' ", webElement);
		 }
		 
		 
		 //Get Text
		 public String getTextFromElement(WebElement element, long durationInSeconds) {
			 
			   WebElement webElement = waitForElement(element,durationInSeconds);
			   return webElement.getText();
		 }
		 
		 
		 //isDisplayed
		 public boolean ElementIsDisplayed(WebElement element,long durationInSecong){
			 
			 WebElement wait = waitForElement(element,durationInSecong);
			 return wait.isDisplayed();
		 }
		 
		 
		 //Find Cell in Row
		 public String cellValue(WebDriver driver, String rowNumber, String columnNumber) {
			 
			 String cellvalue = driver.findElement(By.xpath("//table[@class='table table-striped table-bordered']//tr["+rowNumber+"]//td["+columnNumber+"]")).getText();
			 System.out.println(cellvalue);
			 return cellvalue;
		 }
		
	
		 
		 public void ActionClick(WebDriver driver, WebElement webelementname)
			{
				Actions act = new Actions(driver);
				act.click(webelementname).perform();
			}
			
		 
		 
		    //parents to child
			public void SwitchtoMethod(WebDriver driver)
			{
				 
		        Set<String> ids = driver.getWindowHandles();
				
			    for(String ids1 : ids)
			   {
				  String title =  driver.switchTo().window(ids1).getTitle();
				  
			   } 
		 
			}
			
			
//			//this is for take a ss of failed testscript 
//			public String screenshotwebpage1(WebDriver driver,String Screenshotname) throws IOException
//			{
//				//-----to take screenshot of webpage screenshot-------->
//			       TakesScreenshot ss = (TakesScreenshot)driver;
//			       File temp = ss.getScreenshotAs(OutputType.FILE);
//			       
//			       File Destination = new File("./Screenshots" + Screenshotname+".jpg");
//			   	   temp.renameTo(Destination);
//			   	   //FileUtils.copyFile(temp, Destination);
//			   	  return Destination.getAbsolutePath(); //where ur ss is there to get the location destination
//				  //return Screenshotname;
//			}

			
			public String screenshotwebpage1(WebDriver driver, String screenshotName) throws IOException {
		        // Take screenshot
		        TakesScreenshot ss = (TakesScreenshot) driver;
		        File tempFile = ss.getScreenshotAs(OutputType.FILE);

		        // Define the path: ./Screenshot/screenshotName.jpg
		        String folderPath = System.getProperty("user.dir") + File.separator + "Screenshot";
		        File screenshotFolder = new File(folderPath);
		        if (!screenshotFolder.exists()) {
		            screenshotFolder.mkdirs(); // Create folder if it doesn't exist
		        }

		        File destinationFile = new File(screenshotFolder, screenshotName + ".jpg");

		       
		        Files.copy(tempFile.toPath(), destinationFile.toPath(), StandardCopyOption.REPLACE_EXISTING);

		        
		        return destinationFile.getAbsolutePath();
		    }
	
	

}
