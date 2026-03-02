package com.test.inventory.internal.entity;

import jakarta.persistence.*;

import java.util.UUID;

@Entity
@Table(name = "inventory")
public class InventoryEntity {

    @Id
    private String id;

    private String productId;
    private int availableQuantity;
    private int reservedQuantity;

    protected InventoryEntity() {
        // JPA constructor
    }

    public InventoryEntity(String productId, int availableQuantity) {
        this.id = UUID.randomUUID().toString();
        this.productId = productId;
        this.availableQuantity = availableQuantity;
        this.reservedQuantity = 0;
    }

    public void reserve(int quantity) {
        if (availableQuantity < quantity) {
            throw new IllegalStateException("Insufficient inventory for product: " + productId);
        }
        this.availableQuantity -= quantity;
        this.reservedQuantity += quantity;
    }

    void release(int quantity) {
        this.reservedQuantity -= quantity;
        this.availableQuantity += quantity;
    }

    String getId() {
        return id;
    }

    String getProductId() {
        return productId;
    }

    public int getAvailableQuantity() {
        return availableQuantity;
    }

    int getReservedQuantity() {
        return reservedQuantity;
    }
}
