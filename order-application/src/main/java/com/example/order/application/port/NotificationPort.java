package com.example.order.application.port;
import com.example.order.domain.DomainEvent;
public interface NotificationPort { void publish(DomainEvent event); }
