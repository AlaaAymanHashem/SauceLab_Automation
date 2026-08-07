package tests;

import base.BaseTest;
import org.testng.annotations.Test;

import java.util.Objects;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

public class InventoryTest extends BaseTest {
    @Test
    public void testInventoryPageElementsAfterLogin(){
        loginPage.setUserName("standard_user");
        loginPage.setPassword("secret_sauce");
        var inventoryPage = loginPage.clickLoginButton();

        String pageTitle = inventoryPage.getPageTitle();
        boolean isCartIconDisplayed = inventoryPage.isCartIconDisplayed();
        int inventoryItemsCount = inventoryPage.getItemsCount();

        assertEquals(pageTitle,"Swag Labs", "The title is wrong");
        assertTrue(isCartIconDisplayed,"The cart icon is not displayed");
        assertEquals(inventoryItemsCount,6, "The count of inventory items is not equal to 6");
    }

}
