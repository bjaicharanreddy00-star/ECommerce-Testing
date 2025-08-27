package com.assignment.utils;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class TestListener implements ITestListener {
    LoggerUtil logger = LoggerUtil.getInstance();

    @Override
    public void onTestFailure(ITestResult result) {
        logger.log("Test FAILED: " + result.getName());
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        logger.log("Test PASSED: " + result.getName());
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        logger.log("Test SKIPPED: " + result.getName());
    }

    @Override
    public void onStart(ITestContext context) {
        logger.log("=== Test Suite START ===");
    }

    @Override
    public void onFinish(ITestContext context) {
        logger.log("=== Test Suite FINISH ===");
    }
}
