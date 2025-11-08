package com.inventory.service;

import com.inventory.model.InventoryItem;
import com.inventory.repository.InventoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class InventoryService {
    
    private final InventoryRepository inventoryRepository;

    @Autowired
    public InventoryService(InventoryRepository inventoryRepository) {
        this.inventoryRepository = inventoryRepository;
    }

    public List<InventoryItem> getAllItems() {
        return inventoryRepository.findAll();
    }

    public Optional<InventoryItem> getItemById(Long id) {
        return inventoryRepository.findById(id);
    }

    @Transactional
    public InventoryItem createItem(InventoryItem item) {
        if (inventoryRepository.existsBySku(item.getSku())) {
            throw new RuntimeException("Item with SKU " + item.getSku() + " already exists");
        }
        return inventoryRepository.save(item);
    }

    @Transactional
    public InventoryItem updateItem(Long id, InventoryItem item) {
        if (!inventoryRepository.existsById(id)) {
            throw new RuntimeException("Item with ID " + id + " not found");
        }
        item.setId(id);
        return inventoryRepository.save(item);
    }

    @Transactional
    public void deleteItem(Long id) {
        if (!inventoryRepository.existsById(id)) {
            throw new RuntimeException("Item with ID " + id + " not found");
        }
        inventoryRepository.deleteById(id);
    }
}