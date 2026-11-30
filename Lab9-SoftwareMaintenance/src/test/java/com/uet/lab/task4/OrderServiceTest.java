package com.uet.lab.task4;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.math.BigDecimal;
import org.junit.jupiter.api.Test;

class OrderServiceTest {

    /** Fake repository that fails the test if the database is ever touched. */
    private static final OrderRepository NO_DATABASE = order -> {
        throw new AssertionError("Database must not be touched by calculateTotal");
    };

    @Test
    void calculateTotal_appliesVipDiscount_withoutTouchingDatabase() {
        // Arrange
        VipDiscount tenPercent = new TenPercentVipDiscount();
        OrderService service = new OrderService(NO_DATABASE, tenPercent);
        Order vipOrder = new Order("C-1", new BigDecimal("200.00"), true);

        // Act
        BigDecimal total = service.calculateTotal(vipOrder);

        // Assert
        assertEquals(new BigDecimal("180.00"), total);
    }

    @Test
    void calculateTotal_nonVip_paysFullPrice() {
        // Arrange
        OrderService service = new OrderService(NO_DATABASE, new TenPercentVipDiscount());
        Order regularOrder = new Order("C-2", new BigDecimal("200.00"), false);

        // Act
        BigDecimal total = service.calculateTotal(regularOrder);

        // Assert
        assertEquals(new BigDecimal("200.00"), total);
    }
}
