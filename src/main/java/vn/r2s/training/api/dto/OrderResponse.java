package vn.r2s.training.api.dto;

import java.util.List;

public class OrderResponse {
  public Long id;
  public String customerEmail;
  public String status;
  public int totalCents;
  public int discountCents;

  public List<Item> items;

  public static class Item {
    public String sku;
    public int quantity;
    public int unitPriceCents;
    public int lineTotalCents;
  }
}
