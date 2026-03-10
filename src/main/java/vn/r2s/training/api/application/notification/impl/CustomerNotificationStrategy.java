package vn.r2s.training.api.application.notification.impl;

import vn.r2s.training.api.domain.event.OrderCreatedEvent;

public interface CustomerNotificationStrategy {
    boolean supports(String customerType);

    void send(OrderCreatedEvent event);
}
