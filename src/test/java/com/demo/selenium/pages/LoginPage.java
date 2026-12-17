package com.demo.selenium.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {

    private final WebDriver driver;

    private final By username = By.id("username");
    private final By password = By.id("password");
    private final By loginButton = By.id("btn-login");
    private final By errorMessage = By.id("error-msg");
    private final By successMessage = By.id("success-msg");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    public void open() {
        driver.get("http://localhost:18080/login");
    }

    public void login(String user, String pass) {
        driver.findElement(username).sendKeys(user);
        driver.findElement(password).sendKeys(pass);
        driver.findElement(loginButton).click();
    }
    
public String getErrorMessage() {
    return new org.openqa.selenium.support.ui.WebDriverWait(
            driver,
            java.time.Duration.ofSeconds(10)
    ).until(
            org.openqa.selenium.support.ui.ExpectedConditions
                    .visibilityOfElementLocated(errorMessage)
    ).getText();
}

    public String getSuccessMessage() {
        return driver.findElement(successMessage).getText();
    }
}