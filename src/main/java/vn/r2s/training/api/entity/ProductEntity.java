package vn.r2s.training.api.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "products")
public class ProductEntity {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(nullable = false, unique = true)
  private String sku;

  @Column(nullable = false)
  private String name;

  @Column(name = "price_cents", nullable = false)
  private int priceCents;

  public Long getId() { return id; }
  public void setId(Long id) { this.id = id; }

  public String getSku() { return sku; }
  public void setSku(String sku) { this.sku = sku; }

  public String getName() { return name; }
  public void setName(String name) { this.name = name; }

  public int getPriceCents() { return priceCents; }
  public void setPriceCents(int priceCents) { this.priceCents = priceCents; }
}