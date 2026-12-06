package com.example.order.domain;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.time.Instant;
import static org.junit.jupiter.api.Assertions.*;

class OrderTest {
    private final Instant now = Instant.parse("2026-12-06T00:00:00Z");
    private Order newOrder() { return Order.create(new OrderId("O-1")); }
    private OrderLine line(int qty, String price) {
        return new OrderLine(new ProductId("P-1"), new Quantity(qty), new UnitPrice(new BigDecimal(price)));
    }

    @Test void confirmsOnlyWhenAtLeastOneLineExists() {
        Order order = newOrder();
        assertThrows(DomainException.class, () -> order.confirm(now));
        order.addLine(line(2, "10.50"));
        order.confirm(now);
        assertEquals(OrderState.CONFIRMED, order.state());
        assertInstanceOf(OrderConfirmed.class, order.pullEvents().get(0));
    }
    @Test void rejectsZeroOrNegativeQuantity() {
        assertThrows(IllegalArgumentException.class, () -> new Quantity(0));
        assertThrows(IllegalArgumentException.class, () -> new Quantity(-1));
    }
    @Test void derivesTotalFromImmutableLineValues() {
        Order order = newOrder();
        order.addLine(line(2, "10.50"));
        order.addLine(line(1, "5.00"));
        assertEquals(new BigDecimal("26.00"), order.total());
    }
    @Test void recordsPaymentForConfirmedOrder() {
        Order order = newOrder(); order.addLine(line(1, "25.00")); order.confirm(now); order.recordPayment(now);
        assertEquals(OrderState.PAID, order.state());
        assertInstanceOf(PaymentRecorded.class, order.pullEvents().get(1));
    }
    @Test void cancelledOrderCannotBePaid() {
        Order order = newOrder(); order.cancel(now);
        assertThrows(DomainException.class, () -> order.recordPayment(now));
    }
    @Test void paidOrderCannotBeCancelledOrMovedBackToDraft() {
        Order order = newOrder(); order.addLine(line(1, "10")); order.confirm(now); order.recordPayment(now);
        assertThrows(DomainException.class, () -> order.cancel(now));
        assertEquals(OrderState.PAID, order.state());
    }
    @Test void cannotAddLinesAfterConfirmation() {
        Order order = newOrder(); order.addLine(line(1, "10")); order.confirm(now);
        assertThrows(DomainException.class, () -> order.addLine(line(1, "2")));
    }
}
