package com.test.inventory.api;

import com.test.inventory.api.dto.InventoryCheckRequest;
import com.test.order.api.dto.OrderItem;

import java.util.List;

public interface InventoryService {
    boolean checkAvailability(List<InventoryCheckRequest> requests);
    void reserveItems(String orderId, List<OrderItem> items);
    void releaseItems(String orderId);
}
