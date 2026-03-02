package com.test.inventory.internal.service;

import com.test.inventory.api.InventoryService;
import com.test.inventory.api.dto.InventoryCheckRequest;
import com.test.inventory.internal.entity.InventoryEntity;
import com.test.inventory.internal.repository.InventoryRepository;
import com.test.order.api.dto.OrderItem;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
class InventoryServiceImpl implements InventoryService {

    private final InventoryRepository inventoryRepository;

    InventoryServiceImpl(InventoryRepository inventoryRepository) {
        this.inventoryRepository = inventoryRepository;
    }

    @Override
    public boolean checkAvailability(List<InventoryCheckRequest> requests) {
        return requests.stream().allMatch(request -> {
            InventoryEntity inventory = inventoryRepository.findByProductId(request.getProductId())
                    .orElse(null);
            return inventory != null && inventory.getAvailableQuantity() >= request.getQuantity();
        });
    }

    @Override
    @Transactional
    public void reserveItems(String orderId, List<OrderItem> items) {
        items.forEach(item -> {
            InventoryEntity inventory = inventoryRepository.findByProductId(item.getProductId())
                    .orElseThrow(() -> new RuntimeException("Product not found: " + item.getProductId()));

            inventory.reserve(item.getQuantity());
            inventoryRepository.save(inventory);
        });
    }

    @Override
    @Transactional
    public void releaseItems(String orderId) {
        // In a real implementation, you would track reservations and release them
        // For now, this is a simplified version
    }
}
