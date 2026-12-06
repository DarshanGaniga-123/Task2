package com.example.order.adapter;
import com.example.order.application.port.OrderRepository;
import com.example.order.domain.*;
import java.util.*;

public final class InMemoryOrderRepository implements OrderRepository {
    private final Map<OrderId, Order> orders = new HashMap<>();
    public void save(Order order) { orders.put(order.id(), order); }
    public Optional<Order> findById(OrderId id) { return Optional.ofNullable(orders.get(id)); }
}
