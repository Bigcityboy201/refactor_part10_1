package vn.r2s.training.api.service;

import vn.r2s.training.api.dto.CreateOrderRequest;
import vn.r2s.training.api.dto.OrderResponse;

public interface OrderService {
  OrderResponse createOrder(CreateOrderRequest request);

  OrderResponse getOrder(Long id);

  // intentionally weird responsibilities for training
  void sendEmail(String to, String content);

  String exportOrderAsCsv(Long id);
}