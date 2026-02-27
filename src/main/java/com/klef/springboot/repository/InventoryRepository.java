package com.klef.springboot.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.klef.springboot.entity.Inventory;

public interface InventoryRepository extends JpaRepository<Inventory, Integer> {

}