package com.assignment.tests;

import com.assignment.pages.*;
import com.assignment.utils.BaseTest;
import com.assignment.utils.LoggerUtil;
import org.testng.annotations.Test;

public class CheckoutTest extends BaseTest {

    @Test
    public void simulateCheckoutWithCSVData() {
        LoggerUtil logger = LoggerUtil.getInstance();
        // Precondition: add one product to cart
        HomePage home = new HomePage(driver, wait).open();
        home.navigateToRandomCategory();
        CategoryPage cat = new CategoryPage(driver, wait);
        cat.openRandomProducts(1);
        ProductPage p = new ProductPage(driver, wait);
        if (!p.isOutOfStock()) p.addToCart();

        CartPage cart = new CartPage(driver, wait);
        cart.open();
        cart.goToCheckout();

        CheckoutPage checkout = new CheckoutPage(driver, wait);
        checkout.fillFromCSV("testdata.csv");
        logger.log("Checkout form filled (simulation). Validation of next steps is site-dependent.");
    }
}
