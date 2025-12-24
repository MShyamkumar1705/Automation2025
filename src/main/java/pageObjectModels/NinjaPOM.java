package pageObjectModels;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import genericUtility.webdriverUtilityClass;

public class NinjaPOM {
	
	public webdriverUtilityClass wb;
	
	@FindBy(id="input_1493283059688")
	private WebElement email;
	
	@FindBy(id="input_1494858943227")
	private WebElement pwd;

	@FindBy(className = "t-submit")
	private WebElement login;
	
	
	public NinjaPOM(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	public void ninjaLogin(String username, String password) {
		email.clear();
		email.sendKeys(username);
		pwd.sendKeys(password);
		pwd.clear();
		login.click();
		
	}
}
