package vn.r2s.training.api.domain.event;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Getter
public class OrderCreatedEvent {
    private final Long orderId;
    private final String customerType;
    private final String customerEmail;
}