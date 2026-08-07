package tests;

import base.BaseTest;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;


public class CartTests extends BaseTest {
    @Test
    public void testEmptyCart(){
        loginPage.setUserName("standard_user");
        loginPage.setPassword("secret_sauce");
        var cartPage = loginPage.clickLoginButton().clickCart();

        assertEquals(cartPage.getCartItemCount(), 0, "the cart is not empty");
    }
}
