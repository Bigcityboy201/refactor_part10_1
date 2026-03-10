package vn.r2s.training.api.application.notification;

import lombok.RequiredArgsConstructor;
import org.springframework.context.event.EventListener;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;
import vn.r2s.training.api.application.notification.impl.CustomerNotificationStrategy;
import vn.r2s.training.api.domain.event.OrderCreatedEvent;

import java.util.List;

@Component
@RequiredArgsConstructor
public class VipNotificationListener {

    private final List<CustomerNotificationStrategy> strategies;

    @Async
    @EventListener
    public void handleOrderCreated(OrderCreatedEvent event) {

        strategies.stream()
                .filter(s -> s.supports(event.getCustomerType()))
                .forEach(s -> s.send(event));
    }
}

