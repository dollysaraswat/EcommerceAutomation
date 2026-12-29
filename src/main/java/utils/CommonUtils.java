package utils;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

public class CommonUtils {
	
	
	
	public static String generateRandomString() {
		return "String" + System.currentTimeMillis();
	}
	
	
	public static String generateEmail() {
		return "String" + System.currentTimeMillis() + "@gmail.com";
	}
	
	
	
	public static void selectDropdownByIndex(WebDriver driver,By locators,int index) {
		Select dropdown = new Select(driver.findElement(locators));
		dropdown.selectByIndex(index);	
	}
	
	public static void selectDropdownByValue(WebDriver driver,By locators,String Value) {
		Select dropdown = new Select(driver.findElement(locators));
		dropdown.selectByValue(Value);	
	}
	
	public static void selectDropdownByText(WebDriver driver,By locators,String text) {
		Select dropdown = new Select(driver.findElement(locators));
		dropdown.selectByVisibleText(text);	
		}
	
	

}
