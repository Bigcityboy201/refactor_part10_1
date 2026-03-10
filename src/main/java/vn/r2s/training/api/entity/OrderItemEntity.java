package vn.r2s.training.api.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "order_items")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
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

    public static OrderItemEntity create(OrderEntity order, ProductEntity product, int quantity) {
        OrderItemEntity item = new OrderItemEntity();
        item.order = order; // gán 2 chiều ngay
        item.product = product;
        item.quantity = quantity;
        item.unitPriceCents = product.getPriceCents();
        item.lineTotalCents = quantity * product.getPriceCents();
        return item;
    }
}