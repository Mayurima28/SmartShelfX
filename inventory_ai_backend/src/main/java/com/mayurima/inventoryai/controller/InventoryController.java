package com.mayurima.inventoryai.controller;

import com.mayurima.inventoryai.dto.InventoryItemRequest;
import com.mayurima.inventoryai.dto.InventoryItemResponse;
import com.mayurima.inventoryai.entity.InventoryItem;
import com.mayurima.inventoryai.repository.InventoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/inventory")
public class InventoryController {

    @Autowired
    private InventoryRepository repo;

    @GetMapping
    public List<InventoryItemResponse> getAll() {
        return repo.findAll().stream()
            .map(this::convertToResponse)
            .collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getOne(@PathVariable Long id) {
        Optional<InventoryItem> item = repo.findById(id);
        if (item.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Item not found");
        }
        return ResponseEntity.ok(convertToResponse(item.get()));
    }

    @PostMapping
    public ResponseEntity<InventoryItemResponse> create(@RequestBody InventoryItemRequest request) {
        InventoryItem item = new InventoryItem();
        item.setItemName(request.getName());
        item.setSku(request.getSku());
        item.setCategory(request.getCategory());
        item.setQuantity(request.getQuantity());
        item.setMinStock(request.getMinStock());
        item.setMaxStock(request.getMaxStock());
        item.setPrice(request.getPrice());
        item.setSupplier(request.getSupplier());
        item.setLastRestocked(LocalDate.now());
        item.setAutoRestockEnabled(request.getAutoRestockEnabled() != null ? request.getAutoRestockEnabled() : true);
        
        // Calculate status
        item.setStatus(calculateStatus(request.getQuantity(), request.getMinStock(), request.getMaxStock()));
        
        // Calculate forecast demand (simple algorithm: 20% increase)
        item.setForecastDemand((int) Math.round(request.getQuantity() * 1.2));
        
        InventoryItem saved = repo.save(item);
        return ResponseEntity.ok(convertToResponse(saved));
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody InventoryItemRequest request) {
        Optional<InventoryItem> existing = repo.findById(id);
        if (existing.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Item not found");
        }
        
        InventoryItem item = existing.get();
        item.setItemName(request.getName());
        item.setSku(request.getSku());
        item.setCategory(request.getCategory());
        item.setQuantity(request.getQuantity());
        item.setMinStock(request.getMinStock());
        item.setMaxStock(request.getMaxStock());
        item.setPrice(request.getPrice());
        item.setSupplier(request.getSupplier());
        item.setAutoRestockEnabled(request.getAutoRestockEnabled());
        item.setLastUpdated(LocalDateTime.now());
        
        // Recalculate status
        item.setStatus(calculateStatus(request.getQuantity(), request.getMinStock(), request.getMaxStock()));
        
        // Recalculate forecast demand
        item.setForecastDemand((int) Math.round(request.getQuantity() * 1.2));
        
        InventoryItem saved = repo.save(item);
        return ResponseEntity.ok(convertToResponse(saved));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        if (!repo.existsById(id)) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Item not found");
        }
        repo.deleteById(id);
        return ResponseEntity.ok("Item deleted successfully");
    }

    private String calculateStatus(Integer quantity, Integer minStock, Integer maxStock) {
        if (quantity == null || quantity == 0) return "Out of Stock";
        if (minStock != null && quantity < minStock) return "Low Stock";
        if (maxStock != null && quantity > maxStock) return "Overstocked";
        return "In Stock";
    }

    private InventoryItemResponse convertToResponse(InventoryItem item) {
        return new InventoryItemResponse(
            item.getItemId().toString(),
            item.getItemName(),
            item.getSku(),
            item.getCategory(),
            item.getQuantity(),
            item.getMinStock(),
            item.getMaxStock(),
            item.getPrice(),
            item.getSupplier(),
            item.getLastRestocked() != null ? item.getLastRestocked().toString() : null,
            item.getStatus(),
            item.getForecastDemand(),
            item.getAutoRestockEnabled()
        );
    }
}
