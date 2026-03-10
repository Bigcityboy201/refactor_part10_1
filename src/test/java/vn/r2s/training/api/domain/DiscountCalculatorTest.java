package vn.r2s.training.api.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class DiscountCalculatorTest {

    private final DiscountStrategyFactory factory = new DiscountStrategyFactory(
            List.of(
                    new Promo10DiscountStrategy(),
                    new Promo20DiscountStrategy(),
                    new FreeShipDiscountStrategy(),
                    new VipCustomerDiscountStrategy(),
                    new NewCustomerDiscountStrategy()
            )
    );

    private final DiscountCalculator calculator = new DiscountCalculator(factory);

    @Test
    @DisplayName("PROMO10 should give 10% discount on total")
    void promo10Discount() {
        int total = 1_000_000;

        int discount = calculator.calculate(total, DiscountConstants.PROMO10, null);

        assertThat(discount).isEqualTo((int) (total * 0.10));
    }

    @Test
    @DisplayName("VIP customer should get fixed discount")
    void vipCustomerDiscount() {
        int total = 500_000;

        int discount = calculator.calculate(total, null, DiscountConstants.VIP);

        assertThat(discount).isEqualTo(50_000);
    }

    @Test
    @DisplayName("Discount should not exceed total amount")
    void discountShouldNotExceedTotal() {
        int total = 40_000; // nhỏ hơn cả freeship + vip

        int discount = calculator.calculate(total, DiscountConstants.FREESHIP, DiscountConstants.VIP);

        assertThat(discount).isEqualTo(total);
    }
}
