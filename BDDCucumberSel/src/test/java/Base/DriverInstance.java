package Base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import Utilities.ConfigReader;

public class DriverInstance {
	static WebDriver driver = null;
	public static void StartDriverInstance() {
		if(ConfigReader.read_project_configuation("BrowserName").equalsIgnoreCase("Chrome")){
			System.setProperty("webdriver.chrome.driver", "Driver/chromedriver.exe");
			driver = new ChromeDriver();
		}
		else{
			System.setProperty("webdriver.chrome.driver", "Driver/chromedriver.exe");
			driver = new ChromeDriver();
		}
		driver.manage().window().maximize();
		driver.get(ConfigReader.read_project_configuation("ApplicatonuURL"));
	}
	public static WebDriver getDriverInstance() {
		if(driver != null) {
			return driver;
		}
		else {
			DriverInstance.StartDriverInstance();
			return driver;
		}
	}
	public static void setDriverInstanceToNull() {
		driver = null;
	}
}
