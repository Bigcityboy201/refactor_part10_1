package vn.r2s.training.api.domain;

public interface DomainEventPublisher {
    void publish(Object event);
}
