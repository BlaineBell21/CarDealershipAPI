package com.pluralsight.demo.models.enums;

import java.math.BigDecimal;

public enum SalesContractRates {

    SALES_TAX_RATE(new BigDecimal("0.05")),
    RECORDING_FEE (new BigDecimal("100.00")),
    PROCESSING_FEE_UNDER_10000 (new BigDecimal("295.00")),
    PROCESSING_FEE_10000_OR_MORE (new BigDecimal("495.00")),
    PRICE_IS_10000_OR_MORE (new BigDecimal(".0425")),
    PRICE_IS_UNDER_10000 (new BigDecimal(".0525"));

    private final BigDecimal rate;

    SalesContractRates(BigDecimal rate){
        this.rate = rate;
    }

    public BigDecimal getRate() {
        return rate;
    }
}
