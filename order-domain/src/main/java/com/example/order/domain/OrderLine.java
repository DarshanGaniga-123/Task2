package com.example.order.domain;
import java.math.BigDecimal;
import java.util.Objects;
public record OrderLine(ProductId productId, Quantity quantity, UnitPrice unitPrice) {
    public OrderLine { Objects.requireNonNull(productId); Objects.requireNonNull(quantity); Objects.requireNonNull(unitPrice); }
    public BigDecimal total() { return unitPrice.amount().multiply(BigDecimal.valueOf(quantity.value())); }
}
