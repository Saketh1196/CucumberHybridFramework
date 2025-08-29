package factory;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import utils.CommonUtils;

public class DriverFactory {
	static WebDriver driver = null;
	public static WebDriver initializeBrowser(String browserName) {
		
		if (browserName.equals("chrome")) {
			driver = new ChromeDriver();	
		} else if (browserName.equals("firefox")) {
			driver = new FirefoxDriver();
		} if (browserName.equals("edge")) {
			driver = new EdgeDriver();
		}
		
		driver.manage().deleteAllCookies();
		driver.manage().window().maximize();
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(CommonUtils.page_wait_time));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(CommonUtils.implicit_wait_time));

		return driver;
	}
	
	public static WebDriver getDriver() {
		return driver;
	}
}
