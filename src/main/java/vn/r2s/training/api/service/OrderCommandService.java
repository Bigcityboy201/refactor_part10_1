package vn.r2s.training.api.service;

import vn.r2s.training.api.dto.CreateOrderRequest;
import vn.r2s.training.api.dto.OrderResponse;

public interface OrderCommandService {
    OrderResponse createOrder(CreateOrderRequest request);
}
