package com.uet.lab.task4;

import java.math.BigDecimal;

public interface VipDiscount {
    /** Returns the amount after the VIP discount has been applied. */
    BigDecimal apply(BigDecimal amount);
}
