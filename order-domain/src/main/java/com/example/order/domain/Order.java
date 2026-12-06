package com.example.order.domain;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public final class Order {
    private final OrderId id;
    private final List<OrderLine> lines = new ArrayList<>();
    private final List<DomainEvent> events = new ArrayList<>();
    private OrderState state;

    private Order(OrderId id) { this.id = Objects.requireNonNull(id); this.state = OrderState.DRAFT; }
    public static Order create(OrderId id) { return new Order(id); }

    public void addLine(OrderLine line) {
        requireState(OrderState.DRAFT, "Lines can only be added to a draft order");
        lines.add(Objects.requireNonNull(line));
    }

    public void confirm(Instant now) {
        requireState(OrderState.DRAFT, "Only a draft order can be confirmed");
        if (lines.isEmpty()) throw new DomainException("An order must contain at least one line before confirmation");
        state = OrderState.CONFIRMED;
        events.add(new OrderConfirmed(id, Objects.requireNonNull(now)));
    }

    public void recordPayment(Instant now) {
        if (state == OrderState.CANCELLED) throw new DomainException("A cancelled order cannot be paid");
        requireState(OrderState.CONFIRMED, "Only a confirmed order can be paid");
        state = OrderState.PAID;
        events.add(new PaymentRecorded(id, total(), Objects.requireNonNull(now)));
    }

    public void cancel(Instant now) {
        if (state == OrderState.PAID) throw new DomainException("A paid order cannot be cancelled");
        requireState(OrderState.DRAFT, "Only a draft order can be cancelled");
        state = OrderState.CANCELLED;
        events.add(new OrderCancelled(id, Objects.requireNonNull(now)));
    }

    private void requireState(OrderState expected, String message) {
        if (state != expected) throw new DomainException(message + " (current state: " + state + ")");
    }

    public BigDecimal total() {
        return lines.stream().map(OrderLine::total).reduce(BigDecimal.ZERO, BigDecimal::add).setScale(2);
    }
    public OrderId id() { return id; }
    public OrderState state() { return state; }
    public List<OrderLine> lines() { return List.copyOf(lines); }
    public List<DomainEvent> pullEvents() {
        List<DomainEvent> result = List.copyOf(events);
        events.clear();
        return result;
    }
}
