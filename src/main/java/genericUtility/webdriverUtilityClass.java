package genericUtility;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.time.Duration;
import java.util.Properties;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class webdriverUtilityClass {
public WebDriver driver;
	public String readPropertyFile(String key) throws Throwable {
		File f=new File("./TestData/redifPropertFile.properties");
		FileInputStream fis=new FileInputStream(f);
		Properties p=new Properties();
		p.load(fis);
		String data=p.getProperty(key);
		return data;
		
	}
	

	    public WebDriver launchBrowser(String browser) {
	        WebDriver driver = null;

	        if (browser.equalsIgnoreCase("chrome")) {
	            driver = new ChromeDriver();
	        }

	        return driver;
	    }
	    public void openUrl(WebDriver driver, String url) {
	        driver.get(url);
	    }
	    
	    
	public void closeBroswer() {
		if (driver != null) {
            driver.quit();
        }
	}
	
	public void maximizeWindow(WebDriver driver) {
		driver.manage().window().maximize();
	}
	
	public void implicitlyWait(WebDriver driver) {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}
}
