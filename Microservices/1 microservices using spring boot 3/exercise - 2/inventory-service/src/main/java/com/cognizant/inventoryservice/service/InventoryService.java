package com.cognizant.inventoryservice.service;

import com.cognizant.inventoryservice.client.ProductClient;
import com.cognizant.inventoryservice.dto.Product;
import com.cognizant.inventoryservice.entity.Inventory;
import com.cognizant.inventoryservice.repository.InventoryRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InventoryService {

    private final InventoryRepository repository;
    private final ProductClient productClient;

    public InventoryService(InventoryRepository repository,
                            ProductClient productClient) {
        this.repository = repository;
        this.productClient = productClient;
    }

    public Inventory save(Inventory inventory) {

        Product product = productClient.getProduct(inventory.getProductId());

        if (product == null) {
            throw new RuntimeException("Product not found");
        }

        return repository.save(inventory);
    }

    public List<Inventory> getAllInventory() {
        return repository.findAll();
    }
}