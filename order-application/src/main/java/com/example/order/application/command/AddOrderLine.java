package com.example.order.application.command;
import com.example.order.domain.OrderId;
import com.example.order.domain.OrderLine;
public record AddOrderLine(OrderId orderId, OrderLine line) {}
