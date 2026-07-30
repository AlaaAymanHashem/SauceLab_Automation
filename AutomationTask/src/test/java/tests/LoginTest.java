package tests;

import base.BaseTest;
import org.json.JSONObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import utils.DataDriven;

import static org.testng.Assert.assertTrue;

public class LoginTest extends BaseTest {

    @Test(dataProvider = "validLoginData")
    public void testSuccessfulLogin(String userName, String password){
        loginPage.setUserName(userName);
        loginPage.setPassword(password);
        loginPage.clickLoginButton();

        assertTrue(driver.getCurrentUrl().contains("/inventory.html"),"The URL is wrong");
    }

    @Test(dataProvider = "invalidLoginData")
    public void testInvalidLogin(String userName, String password){
        loginPage.setUserName(userName);
        loginPage.setPassword(password);
        loginPage.clickLoginButton();
        String errorMessage = loginPage.getErrorMessage();

        assertTrue(errorMessage.contains("Username and password do not match"), "The message does not contain Username and password do not match");
    }

    @Test(dataProvider = "missingPasswordLoginData")
    public void testLoginWithoutPassword(String userName, String password){
        loginPage.setUserName(userName);
        loginPage.setPassword(password);
        loginPage.clickLoginButton();
        String errorMessage = loginPage.getErrorMessage();

        assertTrue(errorMessage.contains("Password is required"));
    }

    @DataProvider(name = "validLoginData")
    public Object[][] validLoginData() throws Exception{
        JSONObject object = DataDriven.getObject("validLogin");
        return new Object[][]{
                {object.getString("username"), object.getString("password")}
        };
    }

    @DataProvider(name = "invalidLoginData")
    public Object[][] invalidLoginData() throws Exception{
        JSONObject object = DataDriven.getObject("invalidLogin");
        return new Object[][]{
                {object.getString("username"), object.getString("password")}
        };
    }
    @DataProvider(name = "missingPasswordLoginData")
    public Object[][] missingPasswordLoginData() throws Exception{
        JSONObject object = DataDriven.getObject("loginWithoutPassword");
        return new Object[][]{
                {object.getString("username"), object.getString("password")}
        };
    }
}
