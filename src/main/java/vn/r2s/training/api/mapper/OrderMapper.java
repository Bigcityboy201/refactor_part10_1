package vn.r2s.training.api.mapper;

import org.mapstruct.Mapper;
import vn.r2s.training.api.dto.OrderResponse;
import vn.r2s.training.api.entity.OrderEntity;
import vn.r2s.training.api.entity.OrderItemEntity;
import java.util.List;

@Mapper(componentModel = "spring")
public interface OrderMapper {

    // Map OrderEntity → OrderResponse (tự map bằng default method, không dùng @Mapping để tránh lỗi property)
    default OrderResponse toDTO(OrderEntity order) {
        if (order == null) {
            return null;
        }
        OrderResponse dto = new OrderResponse();
        dto.setId(order.getId());
        dto.setCustomerEmail(order.getCustomer().getEmail());
        dto.setStatus(order.getStatus());
        dto.setTotalCents(order.getTotalCents());
        dto.setDiscountCents(order.getDiscountCents());
        dto.setItems(toItemDTOList(order.getItems()));
        return dto;
    }

    // Map OrderItemEntity → OrderResponse.Item
    default OrderResponse.Item toItemDTO(OrderItemEntity item) {
        OrderResponse.Item dto = new OrderResponse.Item();
        dto.setSku(item.getProduct().getSku());
        dto.setQuantity(item.getQuantity());
        dto.setUnitPriceCents(item.getUnitPriceCents());
        dto.setLineTotalCents(item.getLineTotalCents());
        return dto;
    }

    // Map list of items
    default List<OrderResponse.Item> toItemDTOList(List<OrderItemEntity> items) {
        return items.stream()
                .map(this::toItemDTO)
                .toList();
    }
}