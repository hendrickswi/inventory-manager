package com.ekksdee.inventory_manager.controller;

import com.ekksdee.inventory_manager.model.Item;
import com.ekksdee.inventory_manager.repository.ItemRepository;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/items")
public class ItemController {
	
	@Autowired
	private ItemRepository repo;
	
	@GetMapping
	public List<Item> getAllItems(){
		return repo.findAll();
	}
	
	@PostMapping
	public Item createItem(@Valid @RequestBody Item item) {
		return repo.save(item);
	}
	
	@PutMapping("{id}")
	public Item updateItem(@PathVariable Long id, @RequestBody Item args) {
		return repo.findById(id)
				.map(item -> {
					item.setName(args.getName());
					item.setPrice(args.getPrice());
					item.setQuantity(args.getQuantity());
					return repo.save(item);
				})
				.orElseGet(() -> {
					return repo.save(args);
				});
	}
	
	@DeleteMapping("/{id}")
	public void deleteItem(@PathVariable Long id) {
		repo.deleteById(id);
	}
}
