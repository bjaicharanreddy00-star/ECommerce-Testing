# ECommerce_Testing_Assignment

Selenium + TestNG automation framework for https://automationteststore.com/

## Tech
- Maven
- Selenium WebDriver 4
- TestNG
- WebDriverManager
- Apache Commons CSV

## Structure
```
ECommerce_Testing_Assignment/
  src/
    test/java/com/assignment/pages/...
    test/java/com/assignment/tests/...
    test/java/com/assignment/utils/...
  testdata.csv
  screenshots/
  report.txt
  pom.xml
  testng.xml
  README.md
```
- **POM**: Page Object Model.
- **Explicit waits** via `WebDriverWait` (no `Thread.sleep`).
- **CSV externalized** test data (`testdata.csv`).
- **Screenshots on failures only** via TestNG listener/BaseTest.
- **report.txt** aggregates validations, totals, failures, and notes.

## How to run
```bash
mvn test
```
Make sure you have a recent Chrome installed. WebDriverManager will resolve the driver.

## Notes
- Locators are written to be resilient on the demo site. If the site DOM changes, adjust CSS selectors in Page Objects.
- `report.txt` is appended during the run; attach it as execution evidence.
- Failure screenshots are stored under `/screenshots` automatically.
- Bonus: You can detect hidden UI via JS like:
  ```java
  ((JavascriptExecutor)driver).executeScript("return [...document.querySelectorAll('*')].filter(e=>getComputedStyle(e).display==='none').length");
  ```
