package vn.r2s.training.api.entity;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "orders")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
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

    public static OrderEntity create(CustomerEntity customer) {
        OrderEntity order = new OrderEntity();
        order.customer = customer;
        order.status = "NEW";               // trạng thái mặc định
        order.createdAt = LocalDateTime.now(); // thời gian tạo
        return order;
    }

    public void addItem(OrderItemEntity item) {
        this.items.add(item);
        this.totalCents += item.getLineTotalCents();
    }

    public void applyDiscount(int discount) {
        if (discount < 0) discount = 0;
        if (discount > totalCents) discount = totalCents;
        this.discountCents = discount;
        this.totalCents -= discount;
    }
}