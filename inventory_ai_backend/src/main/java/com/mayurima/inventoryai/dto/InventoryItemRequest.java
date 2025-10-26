package com.mayurima.inventoryai.dto;

public class InventoryItemRequest {
    private String name;
    private String sku;
    private String category;
    private Integer quantity;
    private Integer minStock;
    private Integer maxStock;
    private Double price;
    private String supplier;
    private Boolean autoRestockEnabled;

    // getters and setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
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
    public Boolean getAutoRestockEnabled() { return autoRestockEnabled; }
    public void setAutoRestockEnabled(Boolean autoRestockEnabled) { this.autoRestockEnabled = autoRestockEnabled; }
}
