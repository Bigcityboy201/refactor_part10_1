package vn.r2s.training.api.domain;

import org.springframework.stereotype.Component;

@Component
public class NewCustomerDiscountStrategy implements DiscountStrategy {

    @Override
    public DiscountKind kind() {
        return DiscountKind.CUSTOMER_TYPE;
    }

    @Override
    public String key() {
        return DiscountConstants.NEW;
    }

    @Override
    public int calculate(int totalCents) {
        return 10_000;
    }
}
