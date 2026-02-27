package com.klef.springboot.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.klef.springboot.entity.Inventory;
import com.klef.springboot.service.InventoryService;

@RestController
@RequestMapping("inventoryapi")
public class InventoryController {
   @Autowired
	private InventoryService service;
   @GetMapping("/")
   public String view() {
	   return "SpringBoot RESTAPI";
   }
   
   @PostMapping("add")
   public ResponseEntity<String> addProduct(@RequestBody Inventory i) {
	String output=service.addProduct(i);
	return ResponseEntity.status(201).body(output);
   }
  @GetMapping("displayAll")
   public ResponseEntity<List<Inventory>> displayall() {
	  List<Inventory> list=service.displayProducts();
	  return ResponseEntity.ok().body(list);
  }
  @GetMapping("display/{id}")
  public ResponseEntity<String> displaybyid(@PathVariable int id) {
	  Inventory i=service.displayProductById(id);
	  if(i!=null) {
		  return ResponseEntity.ok().body(i.toString());
	  }else {
		  return ResponseEntity.ok().body("Id not found");
	  }
	  
  }
  @GetMapping("count")
  public ResponseEntity<String> displaycount() {
	  long a=service.displayproductcount();
	  return ResponseEntity.ok().body("total count"+a);
  }
  
   
   
}
