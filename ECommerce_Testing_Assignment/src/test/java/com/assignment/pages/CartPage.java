package com.assignment.pages;

import com.assignment.utils.LoggerUtil;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.util.List;
import java.util.stream.Collectors;

public class CartPage {
    private WebDriver driver;
    private WebDriverWait wait;
    private LoggerUtil logger = LoggerUtil.getInstance();

    private By cartLink = By.cssSelector("a[href*='checkout/cart'], #cart, .cart");
    private By cartRows = By.cssSelector("table tr, .cart-info tbody tr, .table.table-bordered tbody tr");
    private By totalCell = By.cssSelector("td.total, td.text-right:last-child");
    private By checkoutBtn = By.cssSelector("a[href*='checkout'], button[name='checkout'], .checkout");

    public CartPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    public void open() {
        driver.findElement(cartLink).click();
        wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(cartRows));
    }

    public int itemCount() {
        List<WebElement> rows = driver.findElements(cartRows).stream()
                .filter(WebElement::isDisplayed).collect(Collectors.toList());
        return Math.max(rows.size() - 1, 0);
    }

    public double getDisplayedTotal() {
        try {
            WebElement t = driver.findElement(totalCell);
            String txt = t.getText().replaceAll("[^0-9.]", "");
            if (txt.isEmpty()) return 0.0;
            return Double.parseDouble(txt);
        } catch (Exception e) {
            return 0.0;
        }
    }

    public void goToCheckout() {
        driver.findElement(checkoutBtn).click();
    }
}
