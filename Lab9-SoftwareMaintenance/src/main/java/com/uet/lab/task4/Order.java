package com.uet.lab.task4;

import java.math.BigDecimal;

public record Order(String customerId, BigDecimal subtotal, boolean vip) { }
