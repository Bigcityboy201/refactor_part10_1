package vn.r2s.training.api.service.impl;

import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import vn.r2s.training.api.application.loaded.OrderLoader;
import vn.r2s.training.api.domain.DiscountCalculator;
import vn.r2s.training.api.domain.DomainEventPublisher;
import vn.r2s.training.api.domain.event.OrderCreatedEvent;
import vn.r2s.training.api.dto.CreateOrderRequest;
import vn.r2s.training.api.dto.OrderItemRequest;
import vn.r2s.training.api.dto.OrderResponse;
import vn.r2s.training.api.entity.CustomerEntity;
import vn.r2s.training.api.entity.OrderEntity;
import vn.r2s.training.api.entity.OrderItemEntity;
import vn.r2s.training.api.entity.ProductEntity;
import vn.r2s.training.api.exception.BadRequestException;
import vn.r2s.training.api.exception.NotFoundException;
import vn.r2s.training.api.mapper.OrderMapper;
import vn.r2s.training.api.repository.OrderRepository;
import vn.r2s.training.api.service.Notifier;
import vn.r2s.training.api.service.OrderCommandService;
import vn.r2s.training.api.service.OrderExporter;
import vn.r2s.training.api.service.OrderQueryService;
import vn.r2s.training.api.util.MoneyUtil;
import vn.r2s.training.api.validator.Validator;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderCommandService, OrderQueryService, Notifier, OrderExporter {

  private static final Logger log = LoggerFactory.getLogger(OrderServiceImpl.class);
  private final OrderRepository orderRepo;
  private final DiscountCalculator discountCalculator;
  private final DomainEventPublisher eventPublisher;
  private final Validator<CreateOrderRequest> validator;
  private final OrderMapper orderMapper;
  private final OrderLoader orderLoader;


  @Override
  public OrderResponse createOrder(CreateOrderRequest request) {
    // Intentionally messy validations (DRY + Clean Code issues)
      validator.validate(request);

    CustomerEntity customer =orderLoader.loadCustomer(request.getCustomerEmail());

    // Build order
      OrderEntity order = OrderEntity.create(customer);

    // Items building + calculation (SRP violation)
    for (OrderItemRequest itemReq : request.items) {
      ProductEntity product = orderLoader.loadProduct(itemReq.getSku());

        OrderItemEntity item = OrderItemEntity.create(order, product, itemReq.getQuantity());
        order.addItem(item);
    }

      int discount = discountCalculator.calculate(
              order.getTotalCents(),
              request.getDiscountCode(),
              request.getCustomerType()
      );
      order.applyDiscount(discount);

    OrderEntity saved = orderRepo.save(order);
      log.info("Order created: id={}, customer={}, totalCents={}, totalFormatted={}, discountCents={}, discountFormatted={}",
              saved.getId(),
              customer.getEmail(),
              saved.getTotalCents(),
              MoneyUtil.formatCents(saved.getTotalCents()),
              saved.getDiscountCents(),
              MoneyUtil.formatCents(saved.getDiscountCents()));

      eventPublisher.publish(
              new OrderCreatedEvent(
                      saved.getId(),
                      request.getCustomerType(),
                      customer.getEmail()
              )
      );

    return orderMapper.toDTO(saved);
  }

  @Override
  public OrderResponse getOrder(Long id) {
    if (id == null || id <= 0) throw new BadRequestException("invalid id: " + id);

    OrderEntity order = orderRepo.findById(id)
        .orElseThrow(() -> new NotFoundException("Order not found: " + id));

    return orderMapper.toDTO(order);
  }

  // Intentionally not a real mail sender
  @Override
  public void sendEmail(String to, String content) {
      log.info("Sending email to {} with content: {}", to, content);
  }

  @Override
  public String exportOrderAsCsv(Long id) {
      OrderResponse order = this.getOrder(id);

      StringBuilder sb = new StringBuilder();
      sb.append("orderId,customerEmail,status,totalCents,totalFormatted,discountCents,discountFormatted\n");
      sb.append(order.getId()).append(",")
              .append(order.getCustomerEmail()).append(",")
              .append(order.getStatus()).append(",")
              .append(order.getTotalCents()).append(",")
              .append(MoneyUtil.formatCents(order.getTotalCents())).append(",")
              .append(order.getDiscountCents()).append(",")
              .append(MoneyUtil.formatCents(order.getDiscountCents())).append("\n");
      return sb.toString();
  }
}