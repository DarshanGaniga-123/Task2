package com.example.order.adapter;
import com.example.order.application.OrderApplicationService;
import com.example.order.application.command.*;
import com.example.order.domain.*;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.time.Instant;
import static org.junit.jupiter.api.Assertions.*;

class OrderApplicationServiceTest {
    @Test void executesCommandsAndPublishesDomainEvents() {
        var repo = new InMemoryOrderRepository();
        var notifications = new InMemoryNotificationAdapter();
        var service = new OrderApplicationService(repo, notifications,
                new FixedTimeProvider(Instant.parse("2026-12-06T00:00:00Z")));
        var id = new OrderId("ORDER-100");
        service.handle(new CreateOrder(id));
        service.handle(new AddOrderLine(id, new OrderLine(new ProductId("BOOK"),
                new Quantity(2), new UnitPrice(new BigDecimal("12.50")))));
        service.handle(new ConfirmOrder(id));
        service.handle(new RecordOrderPayment(id));
        assertEquals(OrderState.PAID, repo.findById(id).orElseThrow().state());
        assertEquals(2, notifications.publishedEvents().size());
        assertInstanceOf(OrderConfirmed.class, notifications.publishedEvents().get(0));
        assertInstanceOf(PaymentRecorded.class, notifications.publishedEvents().get(1));
    }

    @Test void rejectsConfirmationOfEmptyOrderThroughApplicationBoundary() {
        var repo = new InMemoryOrderRepository();
        var service = new OrderApplicationService(repo, new InMemoryNotificationAdapter(),
                new FixedTimeProvider(Instant.EPOCH));
        var id = new OrderId("EMPTY");
        service.handle(new CreateOrder(id));
        assertThrows(DomainException.class, () -> service.handle(new ConfirmOrder(id)));
    }
}
