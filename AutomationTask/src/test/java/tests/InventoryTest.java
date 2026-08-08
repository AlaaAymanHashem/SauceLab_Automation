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

    @Test
    public void testSocialLinks(){
        loginPage.setUserName("standard_user");
        loginPage.setPassword("secret_sauce");
        var inventoryPage = loginPage.clickLoginButton();

        String linkedInUrl = inventoryPage.clickLinkedInAndGetUrl();
        assertTrue(linkedInUrl.contains("linkedin"), "LinkedIn URL is wrong: " + linkedInUrl);

        String facebookUrl = inventoryPage.clickFacebookAndGetUrl();
        assertTrue(facebookUrl.contains("facebook"), "Facebook URL is wrong: " + facebookUrl);

        String twitterUrl = inventoryPage.clickTwitterAndGetUrl();
        assertTrue(twitterUrl.contains("x.com"), "X (Twitter) URL is wrong: " + twitterUrl);
    }


}
