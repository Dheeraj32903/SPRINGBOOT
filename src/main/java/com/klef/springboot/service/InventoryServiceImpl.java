package com.klef.springboot.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klef.springboot.entity.Inventory;
import com.klef.springboot.repository.InventoryRepository;

@Service
public class InventoryServiceImpl implements InventoryService{
	@Autowired
	private InventoryRepository repository;

	@Override
	public String addProduct(Inventory inventory) {
		repository.save(inventory);	
		return "Product added Successfully";
	}

	@Override
	public String updateProducts(Inventory inventory) {
		return null;
	}

	@Override
	public String deleteProduct(int pid) {
		return null;
	}

	@Override
	public List<Inventory> displayProducts() {
		return repository.findAll();
	}

	@Override
	public Inventory displayProductById(int pid) {
		
		return repository.findById(pid).orElse(null);
	}

	@Override
	public long displayproductcount() {
	return repository.count();
	}
}
