package com.tests;

import com.base.BaseTest;
import com.pages.*;
import org.testng.Assert;
import org.testng.annotations.Test;

public class SauceDemoTests extends BaseTest {

    @Test(priority = 1)
    public void validLoginAndLogout() throws InterruptedException {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterUsername("standard_user");
        Thread.sleep(3000);
        loginPage.enterPassword("secret_sauce");
        Thread.sleep(3000);
        loginPage.clickLogin();

        InventoryPage inventoryPage = new InventoryPage(driver);
        inventoryPage.logout();

        System.out.println("Valid login + logout test PASSED");
    }


    @Test(priority = 2)
    public void invalidLoginTest() throws InterruptedException {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterUsername("wrong_user");
        Thread.sleep(3000);
        loginPage.enterPassword("wrong_pass");
        Thread.sleep(3000);
        loginPage.clickLogin();

        String error = loginPage.getErrorMessage();
        Assert.assertTrue(error.contains("Username and password do not match"),
                "Error message not displayed correctly");

        System.out.println("Invalid login test PASSED");
        Thread.sleep(3000);
    }

    @Test(priority = 3)
    public void endToEndCheckoutTest() throws InterruptedException {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterUsername("standard_user");
        Thread.sleep(2000);
        loginPage.enterPassword("secret_sauce");
        Thread.sleep(2000);
        loginPage.clickLogin();

        InventoryPage inventoryPage = new InventoryPage(driver);
        inventoryPage.addBackpackToCart();
        Thread.sleep(2000);
        inventoryPage.goToCart();
        Thread.sleep(2000);

        CartPage cartPage = new CartPage(driver);
        cartPage.clickCheckout();
        Thread.sleep(2000);

        CheckoutPage checkoutPage = new CheckoutPage(driver);
        checkoutPage.enterCheckoutInfo("Kajal", "Fresher", "422403");
        Thread.sleep(2000);
        checkoutPage.clickFinish();

        String success = checkoutPage.getSuccessMessage();
        Assert.assertEquals(success, "Thank you for your order!",
                "Checkout failed");

        System.out.println("End-to-End Checkout test PASSED");
    }
}

