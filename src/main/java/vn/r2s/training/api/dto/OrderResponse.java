package vn.r2s.training.api.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class OrderResponse {

    private Long id;
    private String customerEmail;
    private String status;
    private int totalCents;
    private int discountCents;

    private List<Item> items;

    @Getter
    @Setter
    public static class Item {
        private String sku;
        private int quantity;
        private int unitPriceCents;
        private int lineTotalCents;
    }
}
