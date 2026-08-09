package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckOutOverView {
    private final WebDriver driver;
    private final By ITEM_TOTAL = By.className("summary_subtotal_label");

    public CheckOutOverView(WebDriver driver){
        this.driver = driver;
    }

    public double getItemTotal(){
        String text = driver.findElement(ITEM_TOTAL).getText();
        String priceText = text.replaceAll("[^0-9.]","");
        return Double.parseDouble(priceText);
    }
}
