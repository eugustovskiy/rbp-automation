package com.eugen.rbp.utils;

import com.eugen.rbp.ui.driver.DriverManager;
import io.qameta.allure.Allure;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.io.ByteArrayInputStream;
public class AllureTestListener implements ITestListener {

    @Override
    public void onTestFailure(ITestResult result) {
        // Пытаемся получить драйвер из ThreadLocal
        WebDriver driver = DriverManager.getDriver();
        
        if (driver != null) {
            try {
                // Делаем скриншот
                byte[] screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
                // Прикрепляем к Allure
                Allure.addAttachment("Screenshot on Failure", "image/png", new java.io.ByteArrayInputStream(screenshot), ".png");
            } catch (Exception e) {
                System.err.println("Failed to take screenshot for Allure: " + e.getMessage());
            }
        }
    }

    // Остальные методы можно не переопределять, но оставим заглушки для чистоты
    @Override public void onTestStart(ITestResult result) {}
    @Override public void onTestSuccess(ITestResult result) {}
    @Override public void onTestSkipped(ITestResult result) {}
    @Override public void onTestFailedButWithinSuccessPercentage(ITestResult result) {}
    @Override public void onStart(org.testng.ITestContext context) {}
    @Override public void onFinish(org.testng.ITestContext context) {}
}