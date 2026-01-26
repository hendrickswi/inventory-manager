package com.ekksdee.inventory_manager.controller;

import com.ekksdee.inventory_manager.model.User;
import com.ekksdee.inventory_manager.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserRepository repo;

    @PostMapping("/access")
    public User loginOrRegister(@RequestBody Map<String, String> body) {
        String username = body.get("username");
        return repo.findByUsername(username)
                .orElseGet(() -> repo.save(new User(username)));
    }
}
