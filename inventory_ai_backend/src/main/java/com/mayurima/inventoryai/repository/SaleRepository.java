package com.mayurima.inventoryai.repository;

import com.mayurima.inventoryai.entity.Sale;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SaleRepository extends JpaRepository<Sale, Long> {}
