package com.eugen.rbp.base;

import com.eugen.rbp.ui.driver.DriverManager;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseUiTest {
    protected WebDriver driver;

    @BeforeMethod
    public void setUpUi() {
        driver = DriverManager.getDriver();
    }

    @AfterMethod
    public void tearDownUi() {
        DriverManager.quitDriver();
    }
}
