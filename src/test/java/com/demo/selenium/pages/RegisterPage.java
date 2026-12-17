package com.demo.selenium.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class RegisterPage {

    private final WebDriver driver;

    private final By username = By.id("username");
    private final By email = By.id("email");
    private final By password = By.id("password");
    private final By confirmPassword = By.id("confirmPassword");
    private final By registerButton = By.id("btn-register");
    private final By errorMessage = By.id("error-msg");

    public RegisterPage(WebDriver driver) {
        this.driver = driver;
    }

    public void open() {
        driver.get("http://localhost:18080/register");
    }

    public void register(String user, String mail,
                         String pass, String confirm) {
        driver.findElement(username).sendKeys(user);
        driver.findElement(email).sendKeys(mail);
        driver.findElement(password).sendKeys(pass);
        driver.findElement(confirmPassword).sendKeys(confirm);
        driver.findElement(registerButton).click();
    }

public String getErrorMessage() {
    return driver.findElements(errorMessage).isEmpty()
            ? ""
            : driver.findElement(errorMessage).getText();
}
}