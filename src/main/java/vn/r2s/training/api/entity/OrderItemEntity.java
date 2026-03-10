package vn.r2s.training.api.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "order_items")
public class OrderItemEntity {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @ManyToOne(optional = false)
  @JoinColumn(name = "order_id")
  private OrderEntity order;

  @ManyToOne(optional = false)
  @JoinColumn(name = "product_id")
  private ProductEntity product;

  @Column(nullable = false)
  private int quantity;

  @Column(name = "unit_price_cents", nullable = false)
  private int unitPriceCents;

  @Column(name = "line_total_cents", nullable = false)
  private int lineTotalCents;

  public Long getId() { return id; }
  public void setId(Long id) { this.id = id; }

  public OrderEntity getOrder() { return order; }
  public void setOrder(OrderEntity order) { this.order = order; }

  public ProductEntity getProduct() { return product; }
  public void setProduct(ProductEntity product) { this.product = product; }

  public int getQuantity() { return quantity; }
  public void setQuantity(int quantity) { this.quantity = quantity; }

  public int getUnitPriceCents() { return unitPriceCents; }
  public void setUnitPriceCents(int unitPriceCents) { this.unitPriceCents = unitPriceCents; }

  public int getLineTotalCents() { return lineTotalCents; }
  public void setLineTotalCents(int lineTotalCents) { this.lineTotalCents = lineTotalCents; }
}
