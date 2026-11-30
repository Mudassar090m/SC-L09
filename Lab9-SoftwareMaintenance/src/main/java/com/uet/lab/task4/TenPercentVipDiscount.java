package com.uet.lab.task4;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class TenPercentVipDiscount implements VipDiscount {

    @Override
    public BigDecimal apply(BigDecimal amount) {
        return amount.multiply(new BigDecimal("0.90")).setScale(2, RoundingMode.HALF_UP);
    }
}
