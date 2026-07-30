package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class InventoryPage {
    private final WebDriver driver;

    public InventoryPage(WebDriver driver){
        this.driver = driver;
    }

    private final By PAGE_LOGO = By.className("app_logo");
    private final By CART_ICON = By.className("shopping_cart_link");
    private final By INVENTORY_ITEMS = By.className("inventory_item");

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
}
