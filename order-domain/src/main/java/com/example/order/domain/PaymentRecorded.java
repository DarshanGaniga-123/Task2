package com.example.order.domain;
import java.time.Instant;
import java.math.BigDecimal;
public record PaymentRecorded(OrderId orderId, BigDecimal amount, Instant occurredAt) implements DomainEvent {}
