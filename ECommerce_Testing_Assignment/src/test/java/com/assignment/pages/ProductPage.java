package com.assignment.pages;

import com.assignment.utils.LoggerUtil;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ProductPage {
    private WebDriver driver;
    private WebDriverWait wait;
    private LoggerUtil logger = LoggerUtil.getInstance();

    private By nameLoc = By.cssSelector("h1, .productname, .product-title");
    private By priceLoc = By.cssSelector(".productprice, .price, .pricenew, .price .price-new, .productprice .price");
    private By addToCartBtn = By.cssSelector("button[title*='Add to Cart'], a[title*='Add to Cart'], .productpagecart button, #product_add_cart, .cart span.add");
    private By quantity = By.cssSelector("input[name='quantity'], input[id*='qty']");

    public ProductPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    public String getUrl() {
        return driver.getCurrentUrl();
    }

    public String getName() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(nameLoc)).getText().trim();
        } catch (TimeoutException e) {
            return "(unknown name)";
        }
    }

    public double getPrice() {
        try {
            String txt = wait.until(ExpectedConditions.visibilityOfElementLocated(priceLoc)).getText();
            txt = txt.replaceAll("[^0-9.]", "");
            if (txt.isEmpty()) return 0.0;
            return Double.parseDouble(txt);
        } catch (Exception e) {
            return 0.0;
        }
    }

    public boolean isOutOfStock() {
        try {
            WebElement btn = wait.until(ExpectedConditions.presenceOfElementLocated(addToCartBtn));
            String cls = btn.getAttribute("class") + " " + btn.getText();
            return cls.toLowerCase().contains("out of stock") || !btn.isEnabled();
        } catch (Exception e) {
            return true;
        }
    }

    public void setQuantity(int qty) {
        try {
            WebElement q = driver.findElement(quantity);
            q.clear();
            q.sendKeys(String.valueOf(qty));
        } catch (NoSuchElementException ignored) {}
    }

    public void addToCart() {
        WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(addToCartBtn));
        btn.click();
        logger.log("Clicked Add to Cart");
    }
}
