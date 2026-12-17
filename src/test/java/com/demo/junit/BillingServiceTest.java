
package com.demo.junit;

import com.demo.repository.DataStore;
import com.demo.service.BillingService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;

class BillingServiceTest {

    private BillingService billingService;

    @BeforeEach
    void setUp() {
        billingService = new BillingService(mock(DataStore.class));
    }

    @Test
    void testCalculateBillWithoutDiscount() {
        assertEquals(200_000,
                billingService.calculateBill(100_000, 2, null));
    }

    @Test
    void testCalculateBillBulkDiscount10Percent() {
        assertEquals(270_000,
                billingService.calculateBill(100_000, 3, null));
    }

    @Test
    void testCalculateBillBulkDiscount15Percent() {
        assertEquals(510_000,
                billingService.calculateBill(100_000, 6, null));
    }

    @Test
    void testCalculateBillInvalidFee() {
        assertThrows(IllegalArgumentException.class,
                () -> billingService.calculateBill(0, 1, null));

        assertThrows(IllegalArgumentException.class,
                () -> billingService.calculateBill(-100, 1, null));
    }

    @Test
    void testCalculateBillQuantityBoundary() {
        assertDoesNotThrow(
                () -> billingService.calculateBill(10_000, 1, null));

        assertDoesNotThrow(
                () -> billingService.calculateBill(10_000, 50, null));

        assertThrows(IllegalArgumentException.class,
                () -> billingService.calculateBill(10_000, 0, null));

        assertThrows(IllegalArgumentException.class,
                () -> billingService.calculateBill(10_000, 51, null));
    }

    @Test
    void testCalculateBillVIPCARE() {
        // 100000 * 2 = 200000
        // VIPCARE giảm 30% = 60000
        assertEquals(140_000,
                billingService.calculateBill(100_000, 2, "VIPCARE"));
    }

    @Test
    void testCalculateBillInvalidInsuranceCode() {
        assertThrows(IllegalArgumentException.class,
                () -> billingService.calculateBill(
                        100_000, 2, "INVALID"));
    }

@Test
void testBHYT20ThresholdAfterBulkDiscount() {
    // Subtotal = 1.100.000
    // Sau giảm giá số lượng 15% = 935.000
    // Không đủ ngưỡng 1.000.000 để áp dụng BHYT20
    assertEquals(935_000,
            billingService.calculateBill(1_100_000.0 / 6, 6, "BHYT20"));
}
}