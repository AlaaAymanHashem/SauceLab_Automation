package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Objects;

public class InventoryPage {
    private final WebDriver driver;

    public InventoryPage(WebDriver driver) {
        this.driver = driver;
    }

    private final By PAGE_LOGO = By.className("app_logo");
    private final By CART_ICON = By.className("shopping_cart_link");
    private final By INVENTORY_ITEMS = By.className("inventory_item");
    private final By LINKEDIN_ICON = By.className("social_linkedin");
    private final By FACEBOOK_ICON = By.className("social_facebook");
    private final By TWITTER_ICON = By.className("social_twitter");
    private final By ITEM_BUTTON = By.tagName("button");
    private final By ITEM_NAME = By.className("inventory_item_name");
    private final By ITEM_PRICE = By.className("inventory_item_price");
    private final By BURGER_MENU = By.id("react-burger-menu-btn");
    private final By LOGOUT_BUTTON = By.id("logout_sidebar_link");


    private WebElement waitFor(By locator) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    public String getPageTitle() {
        return driver.findElement(PAGE_LOGO).getText();
    }

    public boolean isCartIconDisplayed() {
        return driver.findElement(CART_ICON).isDisplayed();
    }

    public int getItemsCount() {
        List<WebElement> items = driver.findElements(INVENTORY_ITEMS);
        return items.size();
    }

    public CartPage clickCart() {
        driver.findElement(CART_ICON).click();
        return new CartPage(driver);
    }

    public String clickLinkedInAndGetUrl() {
        return clickSocialIconAndGetUrl(LINKEDIN_ICON);
    }

    public String clickFacebookAndGetUrl() {
        return clickSocialIconAndGetUrl(FACEBOOK_ICON);
    }

    public String clickTwitterAndGetUrl() {
        return clickSocialIconAndGetUrl(TWITTER_ICON);
    }

    private String clickSocialIconAndGetUrl(By icon){
        String originalWindow = driver.getWindowHandle();
        waitFor(icon).click();

        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(d -> d.getWindowHandles().size() > 1);

        for (String windowHandle : driver.getWindowHandles()) {
            if (!windowHandle.equals(originalWindow)) {
                driver.switchTo().window(windowHandle);
                break;
            }
        }

        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(d -> !Objects.equals(d.getCurrentUrl(), "about:blank"));
        String url = driver.getCurrentUrl();

        driver.close();
        driver.switchTo().window(originalWindow);
        return url;
    }

    private WebElement getItemContainer(String productName){
        List<WebElement> items = driver.findElements(INVENTORY_ITEMS);
        for (WebElement item : items) {
            if (item.findElement(ITEM_NAME).getText().equals(productName)) {
                return item;
            }
        }
        throw new NoSuchElementException("No inventory item found with name: " + productName);
    }

    public void addProductToCart(String productName){
        WebElement item = getItemContainer(productName);
        item.findElement(ITEM_BUTTON).click();
    }

    public String getProductButtonText(String productName){
        WebElement item = getItemContainer(productName);
        return item.findElement(ITEM_BUTTON).getText();
    }

    public Double getProductPrice(String productName){
        WebElement item = getItemContainer(productName);
        String priceText = item.findElement(ITEM_PRICE).getText();
        return Double.parseDouble(priceText.replace("$","").trim());
    }

    public LoginPage logout(){
        driver.findElement(BURGER_MENU).click();
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.elementToBeClickable(LOGOUT_BUTTON))
                .click();
        return new LoginPage(driver);
    }

}
