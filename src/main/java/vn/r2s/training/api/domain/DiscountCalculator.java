package vn.r2s.training.api.domain;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DiscountCalculator {

    private final DiscountStrategyFactory factory;

    /**
     * Tính tổng discount cho order dựa theo discountCode và customerType.
     * Không được vượt quá totalCents, không âm.
     */
    public int calculate(int totalCents, String discountCode, String customerType) {
        int discount = 0;

        // Giảm theo mã
        DiscountStrategy codeStrategy = factory.getCodeStrategy(discountCode);
        if (codeStrategy != null) {
            // Truyền totalCents vào Order "giả" nếu strategy cần
            discount += codeStrategy.calculate(totalCents);
        }

        // Giảm theo loại khách
        DiscountStrategy customerStrategy = factory.getCustomerStrategy(customerType);
        if (customerStrategy != null) {
            discount += customerStrategy.calculate(totalCents);
        }

        // Clamp: không âm và không vượt tổng tiền
        discount = Math.max(0, Math.min(discount, totalCents));

        return discount;
    }
}
