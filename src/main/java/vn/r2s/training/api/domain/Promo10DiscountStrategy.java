package vn.r2s.training.api.domain;

import org.springframework.stereotype.Component;

@Component
public class Promo10DiscountStrategy implements DiscountStrategy {

    @Override
    public DiscountKind kind() {
        return DiscountKind.CODE;
    }

    @Override
    public String key() {
        return DiscountConstants.PROMO10;
    }

    @Override
    public int calculate(int totalCents) {
        return (int) (totalCents * 0.10);
    }
}