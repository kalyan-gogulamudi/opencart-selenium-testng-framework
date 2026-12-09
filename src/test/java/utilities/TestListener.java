package utilities;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.ThreadContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class TestListener implements ITestListener {

    private static final Logger logger = LogManager.getLogger(TestListener.class);

    @Override
    public void onTestStart(ITestResult result) {
        String testCaseName = result.getTestClass().getRealClass().getSimpleName() + "." + result.getName();
        ThreadContext.put("testName", testCaseName);
        logger.info("Test STARTED: {}", testCaseName);
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        logger.info("Test PASSED: {}", result.getName());
        ThreadContext.remove("testName");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        logger.error("Test FAILED: {}", result.getName(), result.getThrowable());
        ThreadContext.remove("testName");
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        logger.warn("Test SKIPPED: {}", result.getName());
        ThreadContext.remove("testName");
    }
}