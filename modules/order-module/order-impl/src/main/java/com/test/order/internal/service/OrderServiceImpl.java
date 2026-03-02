package com.test.order.internal.service;

import com.test.order.api.OrderService;
import com.test.order.api.dto.CreateOrderRequest;
import com.test.order.api.dto.OrderResponse;
import com.test.order.api.event.OrderCancelledEvent;
import com.test.order.api.event.OrderCreatedEvent;
import com.test.order.internal.entity.OrderEntity;
import com.test.order.internal.mapper.OrderMapper;
import com.test.order.internal.repository.OrderRepository;
import com.test.inventory.api.InventoryService;
import com.test.payment.api.PaymentService;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;

@Service
class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;
    private final PaymentService paymentService;
    private final InventoryService inventoryService;
    private final ApplicationEventPublisher eventPublisher;

    OrderServiceImpl(OrderRepository orderRepository,
                     PaymentService paymentService,
                     InventoryService inventoryService,
                     ApplicationEventPublisher eventPublisher) {
        this.orderRepository = orderRepository;
        this.paymentService = paymentService;
        this.inventoryService = inventoryService;
        this.eventPublisher = eventPublisher;
    }

    @Override
    @Transactional
    public OrderResponse createOrder(CreateOrderRequest request) {
        // Check inventory availability
        boolean available = inventoryService.checkAvailability(
                request.getItems().stream()
                        .map(item -> new com.test.inventory.api.dto.InventoryCheckRequest(
                                item.getProductId(),
                                item.getQuantity()))
                        .toList()
        );

        if (!available) {
            throw new RuntimeException("Items not available");
        }

        // Create order entity
        OrderEntity order = OrderMapper.toEntity(request);
        order = orderRepository.save(order);

        // Reserve inventory
        inventoryService.reserveItems(order.getId(), OrderMapper.itemEntitiesToDtos(order.getItems()));

        // Publish event for other modules
        eventPublisher.publishEvent(new OrderCreatedEvent(
                order.getId(),
                order.getCustomerId(),
                order.getTotalAmount(),
                Instant.now()
        ));

        return OrderMapper.toResponse(order);
    }

    @Override
    public OrderResponse getOrder(String orderId) {
        OrderEntity order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found: " + orderId));
        return OrderMapper.toResponse(order);
    }

    @Override
    @Transactional
    public void cancelOrder(String orderId) {
        OrderEntity order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found: " + orderId));

        order.cancel();
        orderRepository.save(order);

        eventPublisher.publishEvent(new OrderCancelledEvent(orderId, Instant.now()));
    }
}
