package vn.r2s.training.api.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public class OrderItemRequest {

  @NotBlank
  public String sku;

  @Min(1)
  public int quantity;
}