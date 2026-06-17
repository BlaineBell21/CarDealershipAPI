package com.pluralsight.demo.models.enums;

import java.math.BigDecimal;

public enum LeaseContractRates {

    LEASE_FEE(new BigDecimal("0.07")),
    MONTHLY_FINANCE_FEE (new BigDecimal("0")),
    EXPECTED_ENDING_PRICE_FEE (new BigDecimal("0.50"));

    private final BigDecimal rate;

    LeaseContractRates(BigDecimal rate) {
        this.rate = rate;
    }

    public BigDecimal getRate() {
        return rate;
    }
}
