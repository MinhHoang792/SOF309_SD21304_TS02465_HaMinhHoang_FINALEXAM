package com.demo.selenium.base;

import com.demo.AppServer;
import io.github.bonigarcia.wdm.WebDriverManager;

import org.apache.catalina.LifecycleException;
import org.apache.catalina.startup.Tomcat;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.AfterEach;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.time.Duration;

public abstract class BaseTest {

    protected static final int PORT = 18080;

    protected static final String BASE_URL =
            "http://localhost:" + PORT;

    protected static Tomcat tomcat;

    protected WebDriver driver;

    // Khởi động ứng dụng Tomcat
    @BeforeAll
    static void startApplication() throws LifecycleException {
        tomcat = AppServer.createAndStart(PORT);
    }

    // Tắt Tomcat sau khi hoàn thành tất cả test
    @AfterAll
    static void stopApplication() throws LifecycleException {
        if (tomcat != null) {
            tomcat.stop();
            tomcat.destroy();
        }
    }

    // Khởi tạo Chrome trước mỗi test
    @BeforeEach
    void setUpBrowser() {
        WebDriverManager.chromedriver().setup();

        ChromeOptions options = new ChromeOptions();

        boolean headless = Boolean.parseBoolean(
                System.getProperty("selenium.headless", "false")
        );

        if (headless) {
            options.addArguments("--headless=new");
        } else {
            options.addArguments("--start-maximized");
        }

        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");

        driver = new ChromeDriver(options);

        driver.manage().timeouts()
                .implicitlyWait(Duration.ZERO);
    }

    // Đóng Chrome sau mỗi test
    @AfterEach
    void closeBrowser() {
        if (driver != null) {
            driver.quit();
        }
    }
}