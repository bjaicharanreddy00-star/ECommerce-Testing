package com.assignment.pages;

import com.assignment.utils.CSVReaderUtil;
import com.assignment.utils.LoggerUtil;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.util.List;
import java.util.Map;

public class CheckoutPage {
    private WebDriver driver;
    private WebDriverWait wait;
    private LoggerUtil logger = LoggerUtil.getInstance();

    private By firstName = By.name("firstname");
    private By lastName = By.name("lastname");
    private By email = By.name("email");
    private By telephone = By.name("telephone");
    private By address1 = By.name("address_1");
    private By city = By.name("city");
    private By postcode = By.name("postcode");
    private By country = By.name("country_id");
    private By region = By.name("zone_id");
    private By continueBtn = By.cssSelector("input[type='button'][value*='Continue'], button[type='button'], input[value*='Continue']");

    public CheckoutPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    public void fillFromCSV(String csvPath) {
        List<Map<String, String>> rows = CSVReaderUtil.read(csvPath);
        Map<String, String> r = rows.get(0);
        type(firstName, r.getOrDefault("firstName", "John"));
        type(lastName, r.getOrDefault("lastName", "Doe"));
        type(email, r.getOrDefault("email", "john.doe@example.com"));
        type(telephone, r.getOrDefault("phone", "9999999999"));
        type(address1, r.getOrDefault("address", "221B Baker Street"));
        type(city, r.getOrDefault("city", "London"));
        type(postcode, r.getOrDefault("zip", "12345"));
        select(country, r.getOrDefault("country", "India"));
        select(region, r.getOrDefault("state", "Andhra Pradesh"));
        tryClickContinue();
        logger.log("Filled checkout form using CSV data");
    }

    private void type(By loc, String val) {
        try {
            WebElement e = wait.until(ExpectedConditions.visibilityOfElementLocated(loc));
            e.clear(); e.sendKeys(val);
        } catch (TimeoutException ignored) {}
    }

    private void select(By loc, String visibleText) {
        try {
            WebElement e = wait.until(ExpectedConditions.visibilityOfElementLocated(loc));
            new Select(e).selectByVisibleText(visibleText);
        } catch (Exception ignored) {}
    }

    private void tryClickContinue() {
        try {
            driver.findElements(continueBtn).stream().filter(WebElement::isDisplayed).findFirst().ifPresent(WebElement::click);
        } catch (Exception ignored) {}
    }
}
