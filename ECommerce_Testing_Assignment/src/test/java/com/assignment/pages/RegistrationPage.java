package com.assignment.pages;

import com.assignment.utils.LoggerUtil;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class RegistrationPage {
    private WebDriver driver;
    private WebDriverWait wait;
    private LoggerUtil logger = LoggerUtil.getInstance();

    private By registerLink = By.cssSelector("a[href*='account/create'], a[href*='account/register']");
    private By firstname = By.name("firstname");
    private By lastname = By.name("lastname");
    private By email = By.name("email");
    private By password = By.name("password");
    private By continueBtn = By.cssSelector("input[type='submit'], button[type='submit']");
    private By errorMsg = By.cssSelector(".alert, .error, .has-error");

    public RegistrationPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    public void open() {
        driver.findElement(registerLink).click();
    }

    public void registerWithMissingField() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(firstname)).sendKeys("Test");
        wait.until(ExpectedConditions.visibilityOfElementLocated(lastname)).sendKeys("User");
        wait.until(ExpectedConditions.visibilityOfElementLocated(email)).sendKeys("testuser+" + System.currentTimeMillis() + "@example.com");
        // Intentionally NOT filling password
        wait.until(ExpectedConditions.elementToBeClickable(continueBtn)).click();
    }

    public boolean isErrorShown() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(errorMsg)).isDisplayed();
        } catch (TimeoutException e) {
            return false;
        }
    }
}
