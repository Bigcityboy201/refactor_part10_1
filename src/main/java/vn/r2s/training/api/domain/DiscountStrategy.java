package vn.r2s.training.api.domain;

public interface DiscountStrategy {
    DiscountKind kind();

    /**
     * Key dùng để lookup strategy (vd: PROMO10, vip).
     * Factory sẽ normalize input/output phù hợp theo kind.
     */
    String key();

    int calculate(int totalCents);
}

