package com.example.order.domain;
import java.util.Objects;
import java.util.UUID;
public record OrderId(String value) {
    public OrderId { if (value == null || value.isBlank()) throw new IllegalArgumentException("Order id is required"); }
    public static OrderId newId() { return new OrderId(UUID.randomUUID().toString()); }
}
