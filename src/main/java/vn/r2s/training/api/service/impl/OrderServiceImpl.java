package vn.r2s.training.api.service.impl;

import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import vn.r2s.training.api.dto.CreateOrderRequest;
import vn.r2s.training.api.dto.OrderItemRequest;
import vn.r2s.training.api.dto.OrderResponse;
import vn.r2s.training.api.entity.CustomerEntity;
import vn.r2s.training.api.entity.OrderEntity;
import vn.r2s.training.api.entity.OrderItemEntity;
import vn.r2s.training.api.entity.ProductEntity;
import vn.r2s.training.api.exception.BadRequestException;
import vn.r2s.training.api.exception.NotFoundException;
import vn.r2s.training.api.repository.CustomerRepository;
import vn.r2s.training.api.repository.OrderRepository;
import vn.r2s.training.api.repository.ProductRepository;
import vn.r2s.training.api.service.Notifier;
import vn.r2s.training.api.service.OrderCommandService;
import vn.r2s.training.api.service.OrderExporter;
import vn.r2s.training.api.service.OrderQueryService;
import vn.r2s.training.api.util.MoneyUtil;
import vn.r2s.training.api.util.StringUtil;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderCommandService, OrderQueryService, Notifier, OrderExporter {

  private static final Logger log = LoggerFactory.getLogger(OrderServiceImpl.class);

  private final CustomerRepository customerRepo;
  private final ProductRepository productRepo;
  private final OrderRepository orderRepo;


  @Override
  public OrderResponse createOrder(CreateOrderRequest request) {
    // Intentionally messy validations (DRY + Clean Code issues)
    if (request == null) throw new BadRequestException("request is null");
    if (StringUtil.isBlank(request.customerEmail)) throw new BadRequestException("email is blank");
    if (request.items == null || request.items.isEmpty()) throw new BadRequestException("items empty");

    CustomerEntity customer = customerRepo.findByEmail(request.customerEmail)
        .orElseThrow(() -> new NotFoundException("Customer not found: " + request.customerEmail));

    // Build order
    OrderEntity order = new OrderEntity();
    order.setCustomer(customer);
    order.setStatus("NEW"); // magic string
    order.setCreatedAt(LocalDateTime.now());

    // Items building + calculation (SRP violation)
    List<OrderItemEntity> orderItems = new ArrayList<>();
    int total = 0;

    for (OrderItemRequest itemReq : request.items) {
      if (itemReq == null) throw new BadRequestException("item is null");
      if (StringUtil.isBlank(itemReq.sku)) throw new BadRequestException("sku blank");
      if (itemReq.quantity <= 0) throw new BadRequestException("quantity must be > 0");

      ProductEntity product = productRepo.findBySku(itemReq.sku)
          .orElseThrow(() -> new NotFoundException("Product not found: " + itemReq.sku));

      OrderItemEntity item = new OrderItemEntity();
      item.setOrder(order);
      item.setProduct(product);
      item.setQuantity(itemReq.quantity);
      item.setUnitPriceCents(product.getPriceCents());

      int lineTotal = product.getPriceCents() * itemReq.quantity;
      item.setLineTotalCents(lineTotal);

      total += lineTotal;
      orderItems.add(item);
    }

    int discount = 0;
    String code = request.discountCode;

    if (!StringUtil.isBlank(code)) {
      if ("PROMO10".equalsIgnoreCase(code)) {
        discount = (int) (total * 0.10);
      } else if ("PROMO20".equalsIgnoreCase(code) && total >= 10_000_000) {
        discount = (int) (total * 0.20);
      } else if ("FREESHIP".equalsIgnoreCase(code)) {
        discount = 25_000; // nonsense in cents, intentional smell
      } else {
        // bad: silently ignore unknown code
        log.warn("Unknown discount code: {}", code);
      }
    }

    // customerType influences discount - again long if-else
    if (!StringUtil.isBlank(request.customerType)) {
      if ("vip".equalsIgnoreCase(request.customerType)) {
        discount += 50_000;
      } else if ("new".equalsIgnoreCase(request.customerType)) {
        discount += 10_000;
      }
    }

    // ensure not negative
    if (discount < 0) discount = 0;

    // clamp discount
    if (discount > total) discount = total;

    order.setDiscountCents(discount);
    order.setTotalCents(total - discount);
    order.setItems(orderItems);

    OrderEntity saved = orderRepo.save(order);

    if ("vip".equalsIgnoreCase(request.customerType)) {
      sendEmail(customer.getEmail(), "Thanks VIP! Your order id = " + saved.getId());
    }

    return mapToResponse(saved);
  }

  @Override
  public OrderResponse getOrder(Long id) {
    if (id == null || id <= 0) throw new BadRequestException("invalid id: " + id);

    OrderEntity order = orderRepo.findById(id)
        .orElseThrow(() -> new NotFoundException("Order not found: " + id));

    return mapToResponse(order);
  }

  // Intentionally not a real mail sender
  @Override
  public void sendEmail(String to, String content) {
    System.out.println("SENDING EMAIL TO " + to + " with content = " + content);
  }

  @Override
  public String exportOrderAsCsv(Long id) {
    OrderResponse order = getOrder(id);

    StringBuilder sb = new StringBuilder();
    sb.append("orderId,customerEmail,status,totalCents,discountCents\n");
    sb.append(order.id).append(",")
        .append(order.customerEmail).append(",")
        .append(order.status).append(",")
        .append(order.totalCents).append(",")
        .append(order.discountCents).append("\n");
    return sb.toString();
  }

  private OrderResponse mapToResponse(OrderEntity order) {
    OrderResponse res = new OrderResponse();
    res.id = order.getId();
    res.customerEmail = order.getCustomer().getEmail();
    res.status = order.getStatus();
    res.totalCents = order.getTotalCents();
    res.discountCents = order.getDiscountCents();

    res.items = new ArrayList<>();
    for (OrderItemEntity it : order.getItems()) {
      OrderResponse.Item i = new OrderResponse.Item();
      i.sku = it.getProduct().getSku();
      i.quantity = it.getQuantity();
      i.unitPriceCents = it.getUnitPriceCents();
      i.lineTotalCents = it.getLineTotalCents();
      res.items.add(i);
    }

    MoneyUtil.formatCents(res.totalCents);

    return res;
  }
}