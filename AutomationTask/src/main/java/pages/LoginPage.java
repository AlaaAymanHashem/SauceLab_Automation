package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
    private final WebDriver driver;

    public LoginPage(WebDriver driver){
        this.driver = driver;
    }

    private final By USERNAME_FIELD = By.id("user-name");
    private final By PASSWORD_FIELD = By.id("password");
    private final By LOGIN_BUTTON = By.id("login-button");
    private final By ERROR_MESSAGE = By.tagName("h3");

    public void setUserName(String userName){
        driver.findElement(USERNAME_FIELD).sendKeys(userName);
    }

    public void setPassword(String password){
        driver.findElement(PASSWORD_FIELD).sendKeys(password);
    }

    public InventoryPage clickLoginButton(){
        driver.findElement(LOGIN_BUTTON).click();
        return new InventoryPage(driver);
    }
    public String getErrorMessage(){
        return driver.findElement(ERROR_MESSAGE).getText();

    }

}
