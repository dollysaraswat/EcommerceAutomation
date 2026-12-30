package stepDefinitions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import pages.CreateAccountPageLocators;
import pages.LoginPageLocators;
import utils.DriveFactory;
import utils.CommonUtils;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;


public class CreateAccountSteps {
	
	LoginPageLocators loginlocators = new LoginPageLocators();
	CreateAccountPageLocators createaccountlocators = new CreateAccountPageLocators();
//	CommonUtils commonutils = new CommonUtils();
	
	 WebDriver driver ;
	 
	 public CreateAccountSteps() {
	try {
		 driver = DriveFactory.getDriver();
	 } catch(Exception e)
	{
		 e.printStackTrace();}
	}
	
	 
	 
	 @And("User select gender and enter password {string}")
	    public void user_selectgender_password(String password) throws Exception{
		 
		 WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		 wait.until(ExpectedConditions.elementToBeClickable(By.xpath(createaccountlocators.Mrsradio))).click();
	    //	driver.findElement(By.xpath(createaccountlocators.Mrsradio)).click();
	    //	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15)); 
	    	driver.findElement(By.xpath(createaccountlocators.password)).sendKeys(password);		
	    }
    

	 @And("User select date")
	    public void user_selectdate() throws Exception{
	    	CommonUtils.selectDropdownByIndex(driver,By.xpath(createaccountlocators.days),8);	
	    	CommonUtils.selectDropdownByText(driver,By.xpath(createaccountlocators.month),"December");	
	    	CommonUtils.selectDropdownByValue(driver,By.xpath(createaccountlocators.year),"1998");	
	    	driver.findElement(By.xpath(createaccountlocators.newspaper)).click();
	    	driver.findElement(By.xpath(createaccountlocators.optin)).click();  	
	    }
   
	
	 @And("User enter firstname {string} , lastname {string} and company {string}")
	    public void user_enter_details(String firstname , String lastname , String company) throws Exception{
	    	driver.findElement(By.xpath(createaccountlocators.firstname)).sendKeys(firstname);	
	    	driver.findElement(By.xpath(createaccountlocators.lastname)).sendKeys(lastname);	
	    	driver.findElement(By.xpath(createaccountlocators.company)).sendKeys(company);	
	    	
	    }
	 
	 @And("User enter address {string} , address1 {string} , state {string} and city {string} and country {string}")
	    public void user_enter_addressdetails(String address1 , String address2 , String state , String city , String country) throws Exception{
	    	driver.findElement(By.xpath(createaccountlocators.address1)).sendKeys(address1);	
	    	driver.findElement(By.xpath(createaccountlocators.address2)).sendKeys(address2);	
	    	driver.findElement(By.xpath(createaccountlocators.state)).sendKeys(state);	
	    	driver.findElement(By.xpath(createaccountlocators.city)).sendKeys(city);	
	    	CommonUtils.selectDropdownByText(driver,By.xpath(createaccountlocators.country),country);	
	    }
	 
	 
	 @And("User enter zipcode {string} and mobile {string}")
	    public void user_zipcode_mobile(String zipcode , String mobile) throws Exception{
	    	driver.findElement(By.xpath(createaccountlocators.zipcode)).sendKeys(zipcode);	
	    	driver.findElement(By.xpath(createaccountlocators.mobile_number)).sendKeys(mobile);	
	    	driver.findElement(By.xpath(createaccountlocators.createaccountbutton)).click();  
	    }
	

}

