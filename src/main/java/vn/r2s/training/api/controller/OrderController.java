package vn.r2s.training.api.controller;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import vn.r2s.training.api.dto.CreateOrderRequest;
import vn.r2s.training.api.dto.OrderResponse;
import vn.r2s.training.api.service.OrderService;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

  private final OrderService service;

  public OrderController(OrderService service) {
    this.service = service;
  }

  @PostMapping
  public OrderResponse create(@RequestBody @Valid CreateOrderRequest request) {
    return service.createOrder(request);
  }

  @GetMapping("/{id}")
  public OrderResponse get(@PathVariable Long id) {
    return service.getOrder(id);
  }
}