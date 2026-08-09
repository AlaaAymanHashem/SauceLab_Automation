package tests;

import base.BaseTest;
import org.testng.annotations.Test;
import utils.DataDriven;

import java.util.List;
import java.util.Objects;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;


public class CartTests extends BaseTest {
    @Test
    public void testEmptyCart(){
        loginPage.setUserName("standard_user");
        loginPage.setPassword("secret_sauce");
        var cartPage = loginPage.clickLoginButton().clickCart();

        assertEquals(cartPage.getCartItemCount(), 0, "the cart is not empty");
    }

    @Test
    public void testAddSpecificProductsToCart() throws Exception {
        List<String> products = DataDriven.getStringList("cartProducts");

        loginPage.setUserName("standard_user");
        loginPage.setPassword("secret_sauce");
        var inventoryPage = loginPage.clickLoginButton();

        for (String product : products) {
            inventoryPage.addProductToCart(product);
        }

        var cartPage = inventoryPage.clickCart();
        List<String> cartItemNames = cartPage.getCartItemNames();

        assertEquals(cartItemNames, products,
                "Cart items do not match the products that were added, or the order is wrong");
    }

    @Test
    public void testRemoveProductFromCart() throws Exception {
        List<String> products = DataDriven.getStringList("cartProducts");
        String productToRemove = "Sauce Labs Bolt T-Shirt";

        loginPage.setUserName("standard_user");
        loginPage.setPassword("secret_sauce");
        var inventoryPage = loginPage.clickLoginButton();

        for (String product : products) {
            inventoryPage.addProductToCart(product);
        }

        var cartPage = inventoryPage.clickCart();
        cartPage.removeProductFromCart(productToRemove);
        var inventoryPageAfterRemoval = cartPage.clickContinueShopping();

        assertEquals(inventoryPageAfterRemoval.getProductButtonText(productToRemove), "Add to cart",
                "Button for the removed product should say 'Add to cart'");

        for (String product : products) {
            if (!product.equals(productToRemove)) {
                assertEquals(inventoryPageAfterRemoval.getProductButtonText(product), "Remove",
                        "Button for " + product + " should still say 'Remove'");
            }
        }
    }

    @Test
    public void testCartTotalPrice() throws Exception{
        List<String> products = DataDriven.getStringList("cartProducts");

        loginPage.setUserName("standard_user");
        loginPage.setPassword("secret_sauce");
        var inventoryPage = loginPage.clickLoginButton();

        double expectedTotal = 0;
        for (String product : products) {
            expectedTotal += inventoryPage.getProductPrice(product);
            inventoryPage.addProductToCart(product);
        }

        var checkOutStep1Page = inventoryPage.clickCart().clickCheckOut();
        checkOutStep1Page.enterFirstName("Standard");
        checkOutStep1Page.enterLastName("user");
        checkOutStep1Page.enterZipCode("1230");
        var checkOutOverView = checkOutStep1Page.clickContinue();

        double actualItemTotal = checkOutOverView.getItemTotal();

        assertEquals(actualItemTotal, expectedTotal, "Sum of individual inventory prices does not match the checkout Item total");
    }

    @Test
    public void testEmptyCartCheckOut(){
        loginPage.setUserName("standard_user");
        loginPage.setPassword("secret_sauce");
        var cartPage = loginPage.clickLoginButton().clickCart();

        assertEquals(cartPage.getCartItemCount(), 0, "the cart is not empty");

        cartPage.clickCheckOut();

        assertTrue(Objects.requireNonNull(driver.getCurrentUrl()).contains("checkout-step-one.html"), "\"Expected to reach checkout-step-one.html even with an empty cart, \"");
    }

    @Test
    public void testCartStateAfterLogoutAndLogin() throws Exception{
        List<String> products = DataDriven.getStringList("cartProducts");
        List<String> productsToAdd = products.subList(0, 1);

        loginPage.setUserName("standard_user");
        loginPage.setPassword("secret_sauce");
        var inventoryPage = loginPage.clickLoginButton();

        for (String product : productsToAdd) {
            inventoryPage.addProductToCart(product);
        }

        loginPage = inventoryPage.logout();

        loginPage.setUserName("standard_user");
        loginPage.setPassword("secret_sauce");
        var inventoryPageAfterLogin = loginPage.clickLoginButton();

        var cartPage = inventoryPageAfterLogin.clickCart();

        assertEquals(cartPage.getCartItemCount(), productsToAdd.size(),
                "Expected cart items to persist after logout/login, " +
                        "since Sauce Demo preserves cart state across sessions");
    }


}
