package vn.r2s.training.api.application.notification;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import vn.r2s.training.api.application.notification.impl.CustomerNotificationStrategy;
import vn.r2s.training.api.domain.event.OrderCreatedEvent;
import vn.r2s.training.api.service.Notifier;

@Component
@RequiredArgsConstructor
public class VipNotificationStrategy implements CustomerNotificationStrategy {

    private final Notifier notifier;

    @Override
    public boolean supports(String customerType) {
        return customerType != null && customerType.toLowerCase().startsWith("vip");
    }

    @Override
    public void send(OrderCreatedEvent event) {
        notifier.sendEmail(
                event.getCustomerEmail(),
                "VIP Order created: " + event.getOrderId()
        );
    }
}