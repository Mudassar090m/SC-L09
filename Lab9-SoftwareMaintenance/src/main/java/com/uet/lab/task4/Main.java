package com.uet.lab.task4;

import java.math.BigDecimal;

public class Main {
    public static void main(String[] args) {
        OrderService service = new OrderService(
                order -> System.out.println("Saved order for " + order.customerId()),
                new TenPercentVipDiscount());

        Order vip = new Order("C-1", new BigDecimal("200.00"), true);
        Order normal = new Order("C-2", new BigDecimal("200.00"), false);

        System.out.println("VIP total    : " + service.calculateTotal(vip));
        System.out.println("Regular total: " + service.calculateTotal(normal));
        service.placeOrder(vip);
    }
}
