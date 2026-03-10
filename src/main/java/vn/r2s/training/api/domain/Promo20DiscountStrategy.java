package vn.r2s.training.api.domain;

import org.springframework.stereotype.Component;

@Component
public class Promo20DiscountStrategy implements DiscountStrategy {
    @Override
    public DiscountKind kind() {
        return DiscountKind.CODE;
    }

    @Override
    public String key() {
        return DiscountConstants.PROMO20;
    }

    @Override
    public int calculate(int totalCents) {
        return (int)totalCents>= 10_000_000 ? (int) (totalCents* 0.20) : 0;
    }
}