package utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class DriverFactory {

    static WebDriver driver;

    public static WebDriver getDriver() {
    	
    	ChromeOptions options = new ChromeOptions();
    	options.addArguments("--headless=new");
    	
        if (driver == null) {
            driver = new ChromeDriver(options);
            driver.manage().window().maximize();
        }
        return driver;
    }
}