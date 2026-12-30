package stepDefinitions;

import io.cucumber.java.en.*;
import io.github.bonigarcia.wdm.WebDriverManager;

import java.time.Duration;
import io.cucumber.java.After;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import utils.ConfigReader;
import utils.DriveFactory;
import pages.LoginPageLocators;

import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;
import utils.DriveFactory;
import utils.CommonUtils;

import java.time.Duration;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;


public class LoginSteps {
	
	LoginPageLocators loginlocators = new LoginPageLocators();
	
	WebDriver driver;

    @Given("User is on login page")
    public void user_is_on_login_page() throws Exception {
        
    	driver = DriveFactory.getDriver();
    	
    	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    	wait.until(ExpectedConditions.elementToBeClickable(By.xpath(loginlocators.LoginSigninlink))).click();
       // driver.findElement(By.xpath(loginlocators.LoginSigninlink)).click();
        
    }
    
    
    @When("User enters name {string} and Emailaddress <mail>")
    public void user_signin_page(String name) throws Exception{
    	
    	String mail =  CommonUtils.generateEmail();	
    	driver.findElement(By.xpath(loginlocators.SignInName)).sendKeys(name);
    	driver.findElement(By.xpath(loginlocators.SignInEmail)).sendKeys(mail);		 
    	CommonUtils.generateEmail();
    }
    
    
    
    @Then("User should be navigated to create account page")
    public void user_should_be_navigated_to_create_account_page() {
    	driver.findElement(By.xpath(loginlocators.SignUpButton)).click(); 	
 }
    
    


}