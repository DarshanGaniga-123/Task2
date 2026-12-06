package com.example.order.adapter;
import com.example.order.application.port.TimeProvider;
import java.time.Instant;
public final class FixedTimeProvider implements TimeProvider {
    private final Instant instant;
    public FixedTimeProvider(Instant instant) { this.instant = instant; }
    public Instant now() { return instant; }
}
