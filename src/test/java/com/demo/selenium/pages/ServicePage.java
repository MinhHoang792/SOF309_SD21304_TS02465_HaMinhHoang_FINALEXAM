
package com.demo.selenium.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ServicePage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    // Form dịch vụ
    private final By serviceId = By.id("service-id");
    private final By codeInput = By.id("code");
    private final By nameInput = By.id("name");
    private final By feeInput = By.id("fee");
    private final By quotaInput = By.id("quota");
    private final By departmentInput = By.id("department");
    private final By saveButton = By.id("btn-save");

    // Tìm kiếm
    private final By searchInput = By.id("search-input");
    private final By searchButton = By.id("btn-search");

    // Bảng dịch vụ
    private final By serviceTable = By.id("service-table");
    private final By errorMessage = By.id("error-msg");

    public ServicePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // =========================
    // CREATE SERVICE
    // =========================

    public void createService(
            String code,
            String name,
            String fee,
            String quota,
            String department) {

        fillForm(code, name, fee, quota, department);

        // Không clear service-id vì đây là input hidden
        wait.until(ExpectedConditions.elementToBeClickable(saveButton))
                .click();

        waitForSaveResult(code);
    }

    // =========================
    // UPDATE SERVICE
    // =========================

    public void updateService(
            String oldCode,
            String newCode,
            String newName,
            String newFee,
            String newQuota,
            String newDepartment) {

        By editButton = By.xpath(
                "//tr[@data-service-code='" + oldCode + "']//button[contains(@id,'btn-edit-')]"
        );

        wait.until(ExpectedConditions.elementToBeClickable(editButton))
                .click();

        // Đợi JavaScript gán ID vào input hidden
        wait.until(driver -> {
            String value = driver.findElement(serviceId)
                    .getDomProperty("value");

            return value != null && !value.trim().isEmpty();
        });

        fillForm(
                newCode,
                newName,
                newFee,
                newQuota,
                newDepartment
        );

        wait.until(ExpectedConditions.elementToBeClickable(saveButton))
                .click();

        waitForSaveResult(newCode);
    }

    // =========================
    // DELETE SERVICE
    // =========================

    public void deleteService(String code) {

        By row = rowLocator(code);

        By deleteButton = By.xpath(
                "//tr[@data-service-code='" + code + "']//button[contains(@id,'btn-delete-')]"
        );

        wait.until(ExpectedConditions.elementToBeClickable(deleteButton))
                .click();

        wait.until(ExpectedConditions.invisibilityOfElementLocated(row));
    }

    // =========================
    // SEARCH SERVICE
    // =========================

    public void searchService(String keyword) {

        WebElement input = wait.until(
                ExpectedConditions.visibilityOfElementLocated(searchInput)
        );

        input.clear();
        input.sendKeys(keyword);

        wait.until(ExpectedConditions.elementToBeClickable(searchButton))
                .click();

        wait.until(ExpectedConditions.presenceOfElementLocated(serviceTable));

        if (!keyword.trim().isEmpty()) {
            By result = By.xpath(
                    "//tr[contains(@data-service-code,'" + keyword + "')]"
            );

            wait.until(
                    ExpectedConditions.presenceOfElementLocated(result)
            );
        }
    }

    // =========================
    // FILL FORM
    // =========================

    private void fillForm(
            String code,
            String name,
            String fee,
            String quota,
            String department) {

        fillInput(codeInput, code);
        fillInput(nameInput, name);
        fillInput(feeInput, fee);
        fillInput(quotaInput, quota);
        fillInput(departmentInput, department);
    }

    private void fillInput(By locator, String value) {

        WebElement element = wait.until(
                ExpectedConditions.visibilityOfElementLocated(locator)
        );

        element.clear();
        element.sendKeys(value);
    }

    // =========================
    // WAIT FOR SAVE RESULT
    // =========================

    private void waitForSaveResult(String code) {

        By row = rowLocator(code);

        wait.until(ExpectedConditions.or(
                ExpectedConditions.presenceOfElementLocated(row),
                ExpectedConditions.visibilityOfElementLocated(errorMessage)
        ));

        if (!driver.findElements(errorMessage).isEmpty()) {
            String error = driver.findElement(errorMessage).getText();

            if (!error.trim().isEmpty()) {
                throw new AssertionError(
                        "Không thể lưu dịch vụ. Lỗi từ ứng dụng: " + error
                );
            }
        }

        wait.until(ExpectedConditions.presenceOfElementLocated(row));
    }

    // =========================
    // GET ERROR MESSAGE
    // =========================

    public String getErrorMessage() {

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(errorMessage)
        ).getText();
    }

    // =========================
    // CHECK SERVICE EXISTS
    // =========================

    public boolean isServiceDisplayed(String code) {

        try {
            return wait.until(
                    ExpectedConditions.visibilityOfElementLocated(rowLocator(code))
            ).isDisplayed();

        } catch (Exception e) {
            return false;
        }
    }

    // =========================
    // LOCATE SERVICE ROW
    // =========================

    private By rowLocator(String code) {

        return By.cssSelector(
                "#service-table tr[data-service-code='" + code + "']"
        );
    }
}
