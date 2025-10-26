package com.mayurima.inventoryai.repository;

import com.mayurima.inventoryai.entity.InventoryItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InventoryRepository extends JpaRepository<InventoryItem, Long> {}
