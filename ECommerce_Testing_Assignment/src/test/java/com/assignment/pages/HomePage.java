package com.assignment.pages;

import com.assignment.utils.LoggerUtil;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;

public class HomePage {
    private WebDriver driver;
    private WebDriverWait wait;
    private LoggerUtil logger = LoggerUtil.getInstance();

    private By categoryLinks = By.cssSelector("a[href*='category&path']");
    private By categoryMenu = By.cssSelector("#categorymenu, .categorymenu, nav");

    public HomePage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    public HomePage open() {
        driver.get("https://automationteststore.com/");
        wait.until(ExpectedConditions.presenceOfElementLocated(categoryMenu));
        return this;
    }

    public List<WebElement> getAllCategories() {
        wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(categoryLinks));
        return driver.findElements(categoryLinks).stream()
                .filter(e -> e.isDisplayed() && e.getText().trim().length() > 0)
                .collect(Collectors.toList());
    }

    public void navigateToRandomCategory() {
        List<WebElement> cats = getAllCategories();
        if (cats.isEmpty()) throw new RuntimeException("No categories found");
        WebElement pick = cats.get(new Random().nextInt(cats.size()));
        logger.log("Navigating to category: " + pick.getText() + " (" + pick.getAttribute("href") + ")");
        pick.click();
    }
}
