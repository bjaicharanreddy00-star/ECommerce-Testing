package com.assignment.tests;

import com.assignment.pages.CategoryPage;
import com.assignment.pages.HomePage;
import com.assignment.utils.BaseTest;
import com.assignment.utils.LoggerUtil;
import org.testng.Assert;
import org.testng.annotations.Test;

public class HomeTest extends BaseTest {
    @Test
    public void verifyCategoriesAndNavigate() {
        LoggerUtil logger = LoggerUtil.getInstance();
        HomePage home = new HomePage(driver, wait).open();
        int categories = home.getAllCategories().size();
        logger.log("Categories found: " + categories);
        Assert.assertTrue(categories > 0, "No categories found");
        home.navigateToRandomCategory();

        CategoryPage cat = new CategoryPage(driver, wait);
        int visible = cat.visibleProducts();
        logger.log("Visible products: " + visible);
        Assert.assertTrue(visible >= 3, "Less than 3 products visible in category");
    }
}
