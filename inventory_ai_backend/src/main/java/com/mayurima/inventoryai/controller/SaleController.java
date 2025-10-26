package com.mayurima.inventoryai.controller;

import com.mayurima.inventoryai.entity.Sale;
import com.mayurima.inventoryai.repository.SaleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/sales")
public class SaleController {

    @Autowired
    private SaleRepository repo;

    @GetMapping
    public List<Sale> getAll() { return repo.findAll(); }

    @PostMapping
    public Sale create(@RequestBody Sale s) { return repo.save(s); }
}
