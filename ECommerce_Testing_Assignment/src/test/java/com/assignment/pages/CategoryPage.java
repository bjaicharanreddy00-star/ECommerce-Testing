package com.assignment.pages;

import com.assignment.utils.LoggerUtil;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class CategoryPage {
    private WebDriver driver;
    private WebDriverWait wait;
    private LoggerUtil logger = LoggerUtil.getInstance();

    private By productTiles = By.cssSelector(".fixed_wrapper, .product-thumb, div[class*='product']");
    private By productLinks = By.cssSelector("a.prdocutname, a[href*='product'], .productname a");

    public CategoryPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    public int visibleProducts() {
        wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(productLinks));
        List<WebElement> items = driver.findElements(productLinks);
        int count = 0;
        for (WebElement e : items) if (e.isDisplayed()) count++;
        return count;
    }

    public List<String> openRandomProducts(int n) {
        wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(productLinks));
        List<WebElement> items = driver.findElements(productLinks);
        List<String> opened = new ArrayList<>();
        Random rnd = new Random();
        for (int i = 0; i < n && !items.isEmpty(); i++) {
            WebElement pick = items.get(rnd.nextInt(items.size()));
            String href = pick.getAttribute("href");
            opened.add(href);
            pick.click();
            logger.log("Opened product: " + href);
            if (i < n - 1) driver.navigate().back();
            wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(productLinks));
            items = driver.findElements(productLinks);
        }
        return opened;
    }
}
