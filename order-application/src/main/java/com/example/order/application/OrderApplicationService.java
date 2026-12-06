package com.example.order.application;
import com.example.order.application.command.*;
import com.example.order.application.port.*;
import com.example.order.domain.*;
import java.util.List;

public final class OrderApplicationService {
    private final OrderRepository repository;
    private final NotificationPort notifications;
    private final TimeProvider time;

    public OrderApplicationService(OrderRepository repository, NotificationPort notifications, TimeProvider time) {
        this.repository = repository; this.notifications = notifications; this.time = time;
    }
    public void handle(CreateOrder command) {
        repository.save(Order.create(command.orderId()));
    }
    public void handle(AddOrderLine command) {
        Order order = load(command.orderId()); order.addLine(command.line()); repository.save(order);
    }
    public void handle(ConfirmOrder command) {
        Order order = load(command.orderId()); order.confirm(time.now()); persistAndPublish(order);
    }
    public void handle(RecordOrderPayment command) {
        Order order = load(command.orderId()); order.recordPayment(time.now()); persistAndPublish(order);
    }
    public void handle(CancelOrder command) {
        Order order = load(command.orderId()); order.cancel(time.now()); persistAndPublish(order);
    }
    private Order load(OrderId id) {
        return repository.findById(id).orElseThrow(() -> new IllegalArgumentException("Order not found: " + id.value()));
    }
    private void persistAndPublish(Order order) {
        repository.save(order);
        List<DomainEvent> events = order.pullEvents();
        events.forEach(notifications::publish);
    }
}
