package com.example.order.domain;
import java.math.BigDecimal;
import java.util.Objects;
public record UnitPrice(BigDecimal amount) {
    public UnitPrice {
        Objects.requireNonNull(amount, "Price is required");
        if (amount.signum() < 0) throw new IllegalArgumentException("Price cannot be negative");
        amount = amount.setScale(2, java.math.RoundingMode.HALF_UP);
    }
}
