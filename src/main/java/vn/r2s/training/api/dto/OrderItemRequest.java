package vn.r2s.training.api.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class OrderItemRequest {

    @NotBlank
    private String sku;

    @Min(1)
    private int quantity;
}