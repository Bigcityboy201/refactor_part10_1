package vn.r2s.training.api.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import vn.r2s.training.api.dto.CreateOrderRequest;
import vn.r2s.training.api.dto.OrderResponse;
import vn.r2s.training.api.service.OrderCommandService;
import vn.r2s.training.api.service.OrderQueryService;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

  private final OrderCommandService orderCommandService;
  private final OrderQueryService orderQueryService;

  @PostMapping
  public OrderResponse create(@RequestBody @Valid CreateOrderRequest request) {
    return orderCommandService.createOrder(request);
  }

  @GetMapping("/{id}")
  public OrderResponse get(@PathVariable Long id) {
    return orderQueryService.getOrder(id);
  }
}