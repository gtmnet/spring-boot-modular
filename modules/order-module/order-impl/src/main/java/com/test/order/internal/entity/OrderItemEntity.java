package com.test.order.internal.entity;

import jakarta.persistence.*;

import java.util.UUID;

@Entity
@Table(name = "order_items")
public class OrderItemEntity {

    @Id
    private String id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "order_id")
    private OrderEntity order;

    private String productId;
    private int quantity;

    protected OrderItemEntity() {
        // JPA constructor
    }

    public OrderItemEntity(String productId, int quantity) {
        this.id = UUID.randomUUID().toString();
        this.productId = productId;
        this.quantity = quantity;
    }

    void setOrder(OrderEntity order) {
        this.order = order;
    }

    String getId() {
        return id;
    }

    public String getProductId() {
        return productId;
    }

    public int getQuantity() {
        return quantity;
    }

    OrderEntity getOrder() {
        return order;
    }
}
