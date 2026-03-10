package vn.r2s.training.api.service;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;
import vn.r2s.training.api.dto.CreateOrderRequest;
import vn.r2s.training.api.dto.OrderItemRequest;
import vn.r2s.training.api.dto.OrderResponse;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@Testcontainers
@SpringBootTest
@ActiveProfiles("test")
class OrderServiceHappyPathTest {

    @Container
    static PostgreSQLContainer<?> postgres = new PostgreSQLContainer<>("postgres:16")
            .withDatabaseName("testdb")
            .withUsername("test")
            .withPassword("test");

    @Autowired
    private OrderCommandService orderCommandService;

    @Test
    @DisplayName("Create order happy path with existing customer and product")
    void createOrderHappyPath() {
        CreateOrderRequest req = new CreateOrderRequest();
        req.setCustomerEmail("alice@r2s.vn");
        req.setCustomerType("vip");
        req.setDiscountCode("PROMO10");

        OrderItemRequest item = new OrderItemRequest();
        item.setSku("SKU-IPHONE");
        item.setQuantity(1);
        req.setItems(List.of(item));

        OrderResponse res = orderCommandService.createOrder(req);

        assertThat(res).isNotNull();
        assertThat(res.getId()).isNotNull();
        assertThat(res.getCustomerEmail()).isEqualTo("alice@r2s.vn");
        assertThat(res.getItems()).hasSize(1);
        assertThat(res.getItems().get(0).getSku()).isEqualTo("SKU-IPHONE");
    }
}