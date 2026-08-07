package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class CartPage {
    private final WebDriver driver;
    private final By CART_ITEMS = By.className("cart_item");
    private final By CART_LIST = By.className("cart_list");

    public CartPage(WebDriver driver){
        this.driver = driver;
    }

    public int getCartItemCount(){
        List<WebElement> items =driver.findElements(CART_ITEMS);
        return items.size();
    }

    private final By CART_ITEM_NAMES = By.className("inventory_item_name");

    public List<String> getCartItemNames(){
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.presenceOfElementLocated(CART_LIST));

        List<WebElement> nameElements = driver.findElements(CART_ITEM_NAMES);
        List<String> names = new ArrayList<>();
        for (WebElement el : nameElements) {
            names.add(el.getText());
        }
        return names;
    }

}
