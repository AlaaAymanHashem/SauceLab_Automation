package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckOutStep1Page {
    private WebDriver driver;

    private final By FIRST_NAME_FIELD = By.id("first-name");
    private final By LAST_NAME_FIELD = By.id("last-name");
    private final By ZIP_CODE_FIELD = By.id("postal-code");
    private final By CONTINUE_BUTTON = By.id("continue");

    public CheckOutStep1Page(WebDriver driver){
        this.driver = driver;
    }

    public void enterFirstName(String firstName){
        driver.findElement(FIRST_NAME_FIELD).sendKeys(firstName);
    }

    public void enterLastName(String lastName){
        driver.findElement(LAST_NAME_FIELD).sendKeys(lastName);
    }

    public void enterZipCode(String zipCode){
        driver.findElement(ZIP_CODE_FIELD).sendKeys(zipCode);
    }

    public CheckOutOverView clickContinue(){
        driver.findElement(CONTINUE_BUTTON).click();
        return new CheckOutOverView(driver);
    }
}
