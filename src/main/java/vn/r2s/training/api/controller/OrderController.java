package vn.r2s.training.api.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import vn.r2s.training.api.dto.CreateOrderRequest;
import vn.r2s.training.api.dto.OrderResponse;
import vn.r2s.training.api.response.ApiResponse;
import vn.r2s.training.api.response.ResponseFactory;
import vn.r2s.training.api.service.OrderCommandService;
import vn.r2s.training.api.service.OrderQueryService;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

  private final OrderCommandService orderCommandService;
  private final OrderQueryService orderQueryService;

  @PostMapping
  public ResponseEntity<ApiResponse<OrderResponse>> create(@RequestBody @Valid CreateOrderRequest request) {
    return ResponseFactory.created(orderCommandService.createOrder(request));
  }

  @GetMapping("/{id}")
  public ResponseEntity<ApiResponse<OrderResponse>> get(@PathVariable Long id) {
    return ResponseFactory.ok(orderQueryService.getOrder(id));
  }
}