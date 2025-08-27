package com.assignment.tests;

import com.assignment.pages.HomePage;
import com.assignment.pages.RegistrationPage;
import com.assignment.utils.BaseTest;
import com.assignment.utils.LoggerUtil;
import org.testng.Assert;
import org.testng.annotations.Test;

public class NegativeTest extends BaseTest {

    @Test
    public void registrationMissingPasswordShowsError() {
        LoggerUtil logger = LoggerUtil.getInstance();
        new HomePage(driver, wait).open();
        RegistrationPage reg = new RegistrationPage(driver, wait);
        reg.open();
        reg.registerWithMissingField();
        boolean errorShown = reg.isErrorShown();
        if (!errorShown) {
            // force a screenshot since we expected an error
            logger.log("Expected validation error not shown. Capturing screenshot...");
        }
        Assert.assertTrue(errorShown, "Expected error message not shown on missing password");
    }
}
