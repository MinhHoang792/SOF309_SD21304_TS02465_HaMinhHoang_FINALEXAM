
package com.demo.selenium.tests;

import com.demo.selenium.base.BaseTest;
import com.demo.selenium.pages.LoginPage;
import com.demo.selenium.pages.RegisterPage;
import com.demo.selenium.pages.ServicePage;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.MethodOrderer;

import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.*;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class ClinicE2ETest extends BaseTest {

    // =========================
    // TEST DATA
    // =========================

    private static final String USERNAME =
            "clinic" + System.currentTimeMillis();

    private static final String EMAIL =
            USERNAME + "@test.com";

    private static final String PASSWORD = "Clinic123";

    // Mã dịch vụ không vượt quá 15 ký tự
    private static final String SERVICE_CODE =
            "DV" + (System.currentTimeMillis() % 1000000);

    private static final String UPDATED_CODE =
            "UP" + (System.currentTimeMillis() % 1000000);

    // =========================
    // WAIT FOR URL
    // =========================

    private void waitForUrl(String expected) {
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(d -> d.getCurrentUrl().contains(expected));
    }

    // =========================
    // TC_SE_01: REGISTER INVALID
    // =========================

    @Test
    @Order(1)
    void testRegisterInvalidUsername() {

        RegisterPage page = new RegisterPage(driver);

        page.open();

        page.register(
                "x",
                "invalid@test.com",
                PASSWORD,
                PASSWORD
        );

        String error = page.getErrorMessage();

        assertNotNull(error);
        assertFalse(
                error.trim().isEmpty(),
                "Phải hiển thị lỗi khi username không hợp lệ"
        );
    }

    // =========================
    // TC_SE_02: REGISTER SUCCESS
    // =========================

    @Test
    @Order(2)
    void testRegisterSuccess() {

        RegisterPage page = new RegisterPage(driver);

        page.open();

        page.register(
                USERNAME,
                EMAIL,
                PASSWORD,
                PASSWORD
        );

        waitForUrl("/login");

        assertTrue(
                driver.getCurrentUrl().contains("registered=true"),
                "Đăng ký thành công phải chuyển đến trang đăng nhập"
        );
    }

    // =========================
    // TC_SE_03: LOGIN WRONG PASSWORD
    // =========================

    @Test
    @Order(3)
    void testLoginWrongPassword() {

        LoginPage page = new LoginPage(driver);

        page.open();

        page.login(
                USERNAME,
                "WrongPassword123"
        );

        String error = page.getErrorMessage();

        assertNotNull(error);
        assertFalse(
                error.trim().isEmpty(),
                "Phải hiển thị lỗi khi nhập sai mật khẩu"
        );
    }

    // =========================
    // TC_SE_04: LOGIN SUCCESS
    // =========================

    @Test
    @Order(4)
    void testLoginSuccess() {

        LoginPage page = new LoginPage(driver);

        page.open();

        page.login(USERNAME, PASSWORD);

        waitForUrl("/services");

        assertTrue(
                driver.getCurrentUrl().contains("/services"),
                "Đăng nhập thành công phải chuyển đến trang dịch vụ"
        );
    }

    // =========================
    // TC_SE_05: CREATE SERVICE
    // =========================

    @Test
    @Order(5)
    void testCreateService() {

        LoginPage loginPage = new LoginPage(driver);

        loginPage.open();
        loginPage.login(USERNAME, PASSWORD);

        waitForUrl("/services");

        ServicePage page = new ServicePage(driver);

        page.createService(
                SERVICE_CODE,
                "Dich vu Selenium",
                "150000",
                "20",
                "Kham benh"
        );

        assertTrue(
                page.isServiceDisplayed(SERVICE_CODE),
                "Dịch vụ mới phải xuất hiện trong bảng"
        );
    }

    // =========================
    // TC_SE_06: UPDATE SERVICE
    // =========================

    @Test
    @Order(6)
    void testUpdateService() {

        LoginPage loginPage = new LoginPage(driver);

        loginPage.open();
        loginPage.login(USERNAME, PASSWORD);

        waitForUrl("/services");

        ServicePage page = new ServicePage(driver);

        page.updateService(
                SERVICE_CODE,
                UPDATED_CODE,
                "Dich vu Selenium Updated",
                "200000",
                "30",
                "Kham tong quat"
        );

        assertTrue(
                page.isServiceDisplayed(UPDATED_CODE),
                "Dịch vụ sau khi cập nhật phải xuất hiện trong bảng"
        );
    }

    // =========================
    // TC_SE_07: SEARCH SERVICE
    // =========================

    @Test
    @Order(7)
    void testSearchService() {

        LoginPage loginPage = new LoginPage(driver);

        loginPage.open();
        loginPage.login(USERNAME, PASSWORD);

        waitForUrl("/services");

        ServicePage page = new ServicePage(driver);

        page.searchService(UPDATED_CODE);

        assertTrue(
                page.isServiceDisplayed(UPDATED_CODE),
                "Kết quả tìm kiếm phải chứa dịch vụ cần tìm"
        );
    }

    // =========================
    // TC_SE_08: DELETE SERVICE
    // =========================

    @Test
    @Order(8)
    void testDeleteService() {

        LoginPage loginPage = new LoginPage(driver);

        loginPage.open();
        loginPage.login(USERNAME, PASSWORD);

        waitForUrl("/services");

        ServicePage page = new ServicePage(driver);

        page.deleteService(UPDATED_CODE);

        assertFalse(
                page.isServiceDisplayed(UPDATED_CODE),
                "Dịch vụ đã xóa không được còn trong bảng"
        );
    }
}
