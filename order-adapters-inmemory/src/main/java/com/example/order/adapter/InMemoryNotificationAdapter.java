package com.example.order.adapter;
import com.example.order.application.port.NotificationPort;
import com.example.order.domain.DomainEvent;
import java.util.*;

public final class InMemoryNotificationAdapter implements NotificationPort {
    private final List<DomainEvent> published = new ArrayList<>();
    public void publish(DomainEvent event) { published.add(event); }
    public List<DomainEvent> publishedEvents() { return List.copyOf(published); }
}
