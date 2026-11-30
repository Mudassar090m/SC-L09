package com.uet.lab.task4;

/** Represents the database dependency. */
public interface OrderRepository {
    void save(Order order);
}
