package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class InventoryPage {
    private final WebDriver driver;

    public InventoryPage(WebDriver driver){
        this.driver = driver;
    }

    private final By PAGE_LOGO = By.className("app_logo");
    private final By CART_ICON = By.className("shopping_cart_link");
    private final By INVENTORY_ITEMS = By.className("inventory_item");

    private WebElement waitFor(By locator){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    public String getPageTitle(){
        return driver.findElement(PAGE_LOGO).getText();
    }

    public boolean isCartIconDisplayed(){
        return driver.findElement(CART_ICON).isDisplayed();
    }

    public int getItemsCount(){
        List<WebElement> items = driver.findElements(INVENTORY_ITEMS);
        return items.size();
    }


    public CartPage clickCart(){
        driver.findElement(CART_ICON).click();
        return new CartPage(driver);
    }

}
