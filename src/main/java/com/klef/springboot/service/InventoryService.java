package com.klef.springboot.service;

import java.util.List;

import com.klef.springboot.entity.Inventory;

public interface InventoryService {
public String addProduct(Inventory inventory);
public String updateProducts(Inventory inventory);
public String deleteProduct(int pid);
public  List<Inventory> displayProducts();
public Inventory displayProductById(int pid);
public long displayproductcount();

}
