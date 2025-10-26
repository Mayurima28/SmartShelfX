package com.mayurima.inventoryai.entity;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "inventory_items")
public class InventoryItem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long itemId;
    private String itemName;
    @Column(unique = true)
    private String sku;
    private String category;
    private Integer quantity = 0;
    private Integer minStock = 0;
    private Integer maxStock = 0;
    private Double price = 0.0;
    private String supplier;
    private LocalDate lastRestocked;
    private String status; // In Stock, Low Stock, Out of Stock, Overstocked
    private Integer forecastDemand;
    private Boolean autoRestockEnabled = true;

    private LocalDateTime lastUpdated = LocalDateTime.now();

    // getters and setters
    public Long getItemId() { return itemId; }
    public void setItemId(Long itemId) { this.itemId = itemId; }
    public String getItemName() { return itemName; }
    public void setItemName(String itemName) { this.itemName = itemName; }
    public String getSku() { return sku; }
    public void setSku(String sku) { this.sku = sku; }
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    public Integer getQuantity() { return quantity; }
    public void setQuantity(Integer quantity) { this.quantity = quantity; }
    public Integer getMinStock() { return minStock; }
    public void setMinStock(Integer minStock) { this.minStock = minStock; }
    public Integer getMaxStock() { return maxStock; }
    public void setMaxStock(Integer maxStock) { this.maxStock = maxStock; }
    public Double getPrice() { return price; }
    public void setPrice(Double price) { this.price = price; }
    public String getSupplier() { return supplier; }
    public void setSupplier(String supplier) { this.supplier = supplier; }
    public LocalDate getLastRestocked() { return lastRestocked; }
    public void setLastRestocked(LocalDate lastRestocked) { this.lastRestocked = lastRestocked; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public Integer getForecastDemand() { return forecastDemand; }
    public void setForecastDemand(Integer forecastDemand) { this.forecastDemand = forecastDemand; }
    public Boolean getAutoRestockEnabled() { return autoRestockEnabled; }
    public void setAutoRestockEnabled(Boolean autoRestockEnabled) { this.autoRestockEnabled = autoRestockEnabled; }
    public LocalDateTime getLastUpdated() { return lastUpdated; }
    public void setLastUpdated(LocalDateTime lastUpdated) { this.lastUpdated = lastUpdated; }
}
