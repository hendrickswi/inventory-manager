package com.ekksdee.inventory_manager.model;

import java.util.List;

import jakarta.persistence.*;

public class User {
    public String name;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Item> items;

    public User(String username){
        this.name = username;
    }

    public Long getId() { return this.id; }
    public String getName() { return this.name; }
    public void setName(String username) { this.name = username; }
}
