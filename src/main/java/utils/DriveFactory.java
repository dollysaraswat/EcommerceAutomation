package utils;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class DriveFactory {

    public static WebDriver driver;

    public static WebDriver getDriver() throws Exception {

        if (driver == null) {

            WebDriverManager.chromedriver().setup();

            ChromeDriverService service = new ChromeDriverService.Builder()
                    .usingAnyFreePort().build();

            ChromeOptions options = new ChromeOptions();
	        options.addArguments("--remote-debugging-port=0");     
	        options.addArguments("--headless");
	        options.addArguments("--disable-gpu");
	        options.addArguments("--window-size=1920,1080");
	        options.addArguments("--no-sandbox");
	        options.addArguments("--disable-dev-shm-usage");
	          driver = new ChromeDriver(service, options);
	        ConfigReader reader = new ConfigReader();
	        String url = reader.getUrl();
	        driver.get(url);
	        driver.manage().window().maximize();
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));   
	        
		 }   return driver;
	        }
    public static void quitDriver() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }
}
