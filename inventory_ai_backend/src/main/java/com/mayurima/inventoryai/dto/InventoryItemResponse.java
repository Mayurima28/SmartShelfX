package com.mayurima.inventoryai.dto;

public class InventoryItemResponse {
    private String id;
    private String name;
    private String sku;
    private String category;
    private Integer quantity;
    private Integer minStock;
    private Integer maxStock;
    private Double price;
    private String supplier;
    private String lastRestocked;
    private String status;
    private Integer forecastDemand;
    private Boolean autoRestockEnabled;

    // constructor
    public InventoryItemResponse(String id, String name, String sku, String category, Integer quantity, 
                                  Integer minStock, Integer maxStock, Double price, String supplier, 
                                  String lastRestocked, String status, Integer forecastDemand, Boolean autoRestockEnabled) {
        this.id = id;
        this.name = name;
        this.sku = sku;
        this.category = category;
        this.quantity = quantity;
        this.minStock = minStock;
        this.maxStock = maxStock;
        this.price = price;
        this.supplier = supplier;
        this.lastRestocked = lastRestocked;
        this.status = status;
        this.forecastDemand = forecastDemand;
        this.autoRestockEnabled = autoRestockEnabled;
    }

    // getters and setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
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
    public String getLastRestocked() { return lastRestocked; }
    public void setLastRestocked(String lastRestocked) { this.lastRestocked = lastRestocked; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public Integer getForecastDemand() { return forecastDemand; }
    public void setForecastDemand(Integer forecastDemand) { this.forecastDemand = forecastDemand; }
    public Boolean getAutoRestockEnabled() { return autoRestockEnabled; }
    public void setAutoRestockEnabled(Boolean autoRestockEnabled) { this.autoRestockEnabled = autoRestockEnabled; }
}
