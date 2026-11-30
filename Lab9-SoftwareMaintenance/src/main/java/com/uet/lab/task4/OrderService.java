package com.uet.lab.task4;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Objects;

public class OrderService {

    private final OrderRepository repository;
    private final VipDiscount vipDiscount;

    public OrderService(OrderRepository repository, VipDiscount vipDiscount) {
        this.repository = Objects.requireNonNull(repository);
        this.vipDiscount = Objects.requireNonNull(vipDiscount);
    }

    /** Pure calculation - does not touch the database. */
    public BigDecimal calculateTotal(Order order) {
        Objects.requireNonNull(order, "order must not be null");
        BigDecimal total = order.vip()
                ? vipDiscount.apply(order.subtotal())
                : order.subtotal();
        return total.setScale(2, RoundingMode.HALF_UP);
    }

    /** Persists the order (this is the part that uses the database). */
    public void placeOrder(Order order) {
        calculateTotal(order);
        repository.save(order);
    }
}
