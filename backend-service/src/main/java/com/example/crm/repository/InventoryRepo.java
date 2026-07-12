package com.example.crm.repository;

import com.example.crm.model.Inventory;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface InventoryRepo extends JpaRepository<Inventory, Long> {
    List<Inventory> findByItemNameContainingIgnoreCase(String itemName);
}