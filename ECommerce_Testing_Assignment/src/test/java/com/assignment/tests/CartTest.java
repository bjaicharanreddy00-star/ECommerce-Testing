package com.assignment.tests;

import com.assignment.pages.*;
import com.assignment.utils.BaseTest;
import com.assignment.utils.LoggerUtil;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CartTest extends BaseTest {

    @Test
    public void addTwoRandomProductsToCartAndValidate() {
        LoggerUtil logger = LoggerUtil.getInstance();
        HomePage home = new HomePage(driver, wait).open();
        home.navigateToRandomCategory();

        CategoryPage cat = new CategoryPage(driver, wait);
        // open first random product
        cat.openRandomProducts(1);
        ProductPage p1 = new ProductPage(driver, wait);
        String p1Name = p1.getName();
        double p1Price = p1.getPrice();
        String p1Url = p1.getUrl();
        if (p1.isOutOfStock()) {
            logger.log("OUT OF STOCK: " + p1Name + " | " + p1Url);
        } else {
            p1.setQuantity(1);
            p1.addToCart();
            logger.log("Added to cart: " + p1Name + " | Price: " + p1Price + " | Qty: 1 | URL: " + p1Url);
        }

        // go back, open another random product
        driver.navigate().back();
        cat.openRandomProducts(1);
        ProductPage p2 = new ProductPage(driver, wait);
        String p2Name = p2.getName();
        double p2Price = p2.getPrice();
        String p2Url = p2.getUrl();
        if (p2.isOutOfStock()) {
            logger.log("OUT OF STOCK: " + p2Name + " | " + p2Url);
        } else {
            p2.setQuantity(1);
            p2.addToCart();
            logger.log("Added to cart: " + p2Name + " | Price: " + p2Price + " | Qty: 1 | URL: " + p2Url);
        }

        // Validate cart
        CartPage cart = new CartPage(driver, wait);
        cart.open();
        int count = cart.itemCount();
        logger.log("Cart item rows: " + count);
        Assert.assertTrue(count >= 2, "Both products not listed in cart");

        double totalDisplayed = cart.getDisplayedTotal();
        double expectedMin = p1Price + p2Price; // taxes/shipping may add on UI later
        logger.log("Displayed cart total: " + totalDisplayed + " | Expected min (sum of prices): " + expectedMin);
        Assert.assertTrue(totalDisplayed >= expectedMin, "Cart total less than sum of product prices");
    }
}
