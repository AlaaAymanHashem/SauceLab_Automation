package tests;

import base.BaseTest;
import org.json.JSONArray;
import org.json.JSONObject;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;
import utils.DataDriven;

import java.util.List;

public class CartTests extends BaseTest {
    @Test
    public void testEmptyCart(){
        loginPage.setUserName("standard_user");
        loginPage.setPassword("secret_sauce");
        var cartPage = loginPage.clickLoginButton().clickCart();

        assertEquals(cartPage.getCartItemCount(), 0, "the cart is not empty");
    }
}
