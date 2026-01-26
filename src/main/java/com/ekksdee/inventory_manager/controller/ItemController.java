package com.ekksdee.inventory_manager.controller;

import com.ekksdee.inventory_manager.model.Item;
import com.ekksdee.inventory_manager.model.User;
import com.ekksdee.inventory_manager.repository.ItemRepository;
import com.ekksdee.inventory_manager.repository.UserRepository;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;


@RestController
@RequestMapping("/items")
public class ItemController {
	
	@Autowired
	private ItemRepository itemRepo;

	@Autowired
	private UserRepository userRepo;

	@GetMapping
	public List<Item> getAllItems(@RequestHeader("X-User-ID") Long id){
		// findByOwnerId for a List of all the items
		return itemRepo.findByOwnerId(id);
	}
	
	@PostMapping
	public Item createItem(@Valid @RequestBody Item item, @RequestHeader("X-User-ID") Long userId) {
		// findById() for a single item
		User user = userRepo.findById(userId)
				.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));

		// Safe because of the above orElseThrow()
		item.setOwner(user);
		return itemRepo.save(item);
	}
	
	@PutMapping("{id}")
	public Item updateItem(@PathVariable Long id, @RequestBody Item args, @RequestHeader("X-User-ID") Long userId) {
		// findById() for a single item
		return itemRepo.findById(id)
				.map(item -> {
					// Ensure the item being updated belongs to the user given by UserId
					if (!item.getOwner().getId().equals(userId)) {
						throw new ResponseStatusException(HttpStatus.FORBIDDEN, "You do not own this item");
					}

					// If ownership is verified, proceed with update
					item.setName(args.getName());
					item.setPrice(args.getPrice());
					item.setQuantity(args.getQuantity());
					return itemRepo.save(item);
				})
				.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Item not found"));
	}
	
	@DeleteMapping("/{id}")
	public void deleteItem(@PathVariable Long id, @RequestHeader("X-User-ID") Long userId) {
		// findById() for a single item
		Item item = itemRepo.findById(id)
				.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Item not found"));

		// Ensure the item being deleted belongs to the user given by userId
		if (!item.getOwner().getId().equals(userId)) {
			throw new ResponseStatusException(HttpStatus.FORBIDDEN, "You do not own this item");
		}

		// If ownership is verified, delete the item.
		itemRepo.deleteById(id);
	}
}
