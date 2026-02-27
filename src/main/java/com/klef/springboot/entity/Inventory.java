package com.klef.springboot.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="Inventrory_table")
public class Inventory {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
private int id;
	@Column(name="quantity",nullable=false)
private int qunatity;
	@Column(name="lastupdate",nullable=false,length=50)
private String lastUpdated;
	@Column(name="available",nullable=false)
private boolean available;
public int getId() {
	return id;
}
public void setId(int id) {
	this.id = id;
}
public int getQunatity() {
	return qunatity;
}
public void setQunatity(int qunatity) {
	this.qunatity = qunatity;
}
public String getLastUpdated() {
	return lastUpdated;
}
public void setLastUpdated(String lastUpdated) {
	this.lastUpdated = lastUpdated;
}
public boolean isAvailable() {
	return available;
}
public void setAvailable(boolean available) {
	this.available = available;
}
@Override
public String toString() {
	return "Inventory [id=" + id + ", qunatity=" + qunatity + ", lastUpdated=" + lastUpdated + ", available="
			+ available + "]";
}
}
