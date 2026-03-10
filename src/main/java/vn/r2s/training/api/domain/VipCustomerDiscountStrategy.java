package vn.r2s.training.api.domain;

import org.springframework.stereotype.Component;

@Component
public class VipCustomerDiscountStrategy implements DiscountStrategy {

    @Override
    public DiscountKind kind() {
        return DiscountKind.CUSTOMER_TYPE;
    }

    @Override
    public String key() {
        return DiscountConstants.VIP;
    }

    @Override
    public int calculate(int totalCents) {
        return 50_000;
    }
}
