package com.ekksdee.inventory_manager.model;

import com.ekksdee.inventory_manager.model.User;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import io.swagger.v3.oas.annotations.media.Schema;

@Entity
public class Item {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Schema(accessMode = Schema.AccessMode.READ_ONLY)
	private Long id;
	
	private String name;
	private int quantity;
	
	@Min(value = 0, message = "Price must be >= 0")
	private double price;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "user_id")
	@JsonIgnore
	private User owner;
	
	public Item() {}
	
	public Item(String name, int quantity, double price) {
		this.name = name;
		this.quantity = quantity;
		this.price = price;
	}
	
	public Long getId() { return id; }
	public String getName() { return name; }
	public void setName(String name) { this.name = name; }
	public int getQuantity() { return quantity; }
	public void setQuantity(int quantity) { this.quantity = quantity; }
	public double getPrice() { return price; }
	public void setPrice(double price) { this.price = price; }
	public User getOwner() { return this.owner; }
	public void setOwner(User owner) { this.owner = owner;}
}
