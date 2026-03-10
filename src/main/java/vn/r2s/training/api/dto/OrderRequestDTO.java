package vn.r2s.training.api.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class OrderRequestDTO {

    public String customerEmail;
    public String customerType;
    public String discountCode;
    public List<Item> items;

    @Getter
    @Setter
    public static class Item {
        public String sku;
        public int quantity;
    }
}