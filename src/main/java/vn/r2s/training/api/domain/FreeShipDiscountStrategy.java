package vn.r2s.training.api.domain;

import org.springframework.stereotype.Component;

@Component
public class FreeShipDiscountStrategy implements DiscountStrategy {
    @Override
    public DiscountKind kind() {
        return DiscountKind.CODE;
    }

    @Override
    public String key() {
        return DiscountConstants.FREESHIP;
    }

    @Override
    public int calculate(int totalCents) {
        return 25_000;
    }
}