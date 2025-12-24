package pageObjectModels;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class reddifDataProvider {

    @FindBy(id = "login1")
    private WebElement loginText;

    @FindBy(id = "password")
    private WebElement passwordText;

    @FindBy(name = "proceed")
    private WebElement logButton;

    @FindBy(id = "div_login_error")
    private WebElement errorText;

    public reddifDataProvider(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }

    public void login(String username, String password) {
        loginText.clear();
        loginText.sendKeys(username);

        passwordText.clear();
        passwordText.sendKeys(password);

        logButton.click();
    }

    public String fetchError() {
        try {
            return errorText.getText();
        } catch (Exception e) {
            return "";
        }
    }
}
