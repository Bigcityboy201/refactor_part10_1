package vn.r2s.training.api.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "orders")
public class OrderEntity {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @ManyToOne(optional = false)
  @JoinColumn(name = "customer_id")
  private CustomerEntity customer;

  @Column(nullable = false)
  private String status;

  @Column(name = "total_cents", nullable = false)
  private int totalCents;

  @Column(name = "discount_cents", nullable = false)
  private int discountCents;

  @Column(name = "created_at", nullable = false)
  private LocalDateTime createdAt;

  @OneToMany(mappedBy = "order", cascade = CascadeType.ALL, orphanRemoval = true)
  private List<OrderItemEntity> items = new ArrayList<>();

  public Long getId() { return id; }
  public void setId(Long id) { this.id = id; }

  public CustomerEntity getCustomer() { return customer; }
  public void setCustomer(CustomerEntity customer) { this.customer = customer; }

  public String getStatus() { return status; }
  public void setStatus(String status) { this.status = status; }

  public int getTotalCents() { return totalCents; }
  public void setTotalCents(int totalCents) { this.totalCents = totalCents; }

  public int getDiscountCents() { return discountCents; }
  public void setDiscountCents(int discountCents) { this.discountCents = discountCents; }

  public LocalDateTime getCreatedAt() { return createdAt; }
  public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

  public List<OrderItemEntity> getItems() { return items; }
  public void setItems(List<OrderItemEntity> items) { this.items = items; }
}