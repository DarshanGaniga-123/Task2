package com.example.order.application.command;
import com.example.order.domain.OrderId;
public record ConfirmOrder(OrderId orderId) {}
