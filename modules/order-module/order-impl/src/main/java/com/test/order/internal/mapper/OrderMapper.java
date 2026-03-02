package com.test.order.internal.mapper;

import com.test.order.api.dto.CreateOrderRequest;
import com.test.order.api.dto.OrderItem;
import com.test.order.api.dto.OrderResponse;
import com.test.order.internal.entity.OrderEntity;
import com.test.order.internal.entity.OrderItemEntity;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

public class OrderMapper {

    public static OrderEntity toEntity(CreateOrderRequest request) {
        List<OrderItemEntity> items = request.getItems().stream()
                .map(item -> new OrderItemEntity(item.getProductId(), item.getQuantity()))
                .collect(Collectors.toList());

        BigDecimal totalAmount = BigDecimal.ZERO; // Simplified - should calculate from items

        return new OrderEntity(request.getCustomerId(), items, totalAmount);
    }

    public static OrderResponse toResponse(OrderEntity entity) {
        return new OrderResponse(
                entity.getId(),
                entity.getCustomerId(),
                entity.getStatus(),
                entity.getTotalAmount()
        );
    }

    public static List<OrderItem> itemEntitiesToDtos(List<OrderItemEntity> entities) {
        return entities.stream()
                .map(e -> new OrderItem(e.getProductId(), e.getQuantity()))
                .collect(Collectors.toList());
    }
}
