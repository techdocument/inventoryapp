package com.example.crm.controller;

import com.example.crm.model.Inventory;
import com.example.crm.model.Route53Resource;
import com.example.crm.repository.InventoryRepo;
import com.example.crm.repository.Route53Repo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class BackendCtrl {

    @Autowired
    private InventoryRepo inventoryRepo;

    @Autowired
    private Route53Repo route53Repo;

    // Endpoint: /api/inventory/search?query=xxx
    @GetMapping("/inventory/search")
    public List<Inventory> searchInventory(@RequestParam(required = false, defaultValue = "") String query) {
        if (query.trim().isEmpty()) {
            return inventoryRepo.findAll();
        }
        return inventoryRepo.findByItemNameContainingIgnoreCase(query);
    }

    // Endpoint: /api/route53/search?query=xxx
    @GetMapping("/route53/search")
    public List<Route53Resource> searchRoute53(@RequestParam(required = false, defaultValue = "") String query) {
        if (query.trim().isEmpty()) {
            return route53Repo.findAll();
        }
        return route53Repo.findByDomainNameContainingIgnoreCase(query);
    }
}