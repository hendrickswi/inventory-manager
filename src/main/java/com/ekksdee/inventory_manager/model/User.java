package com.ekksdee.inventory_manager.model;

import java.util.List;

import jakarta.persistence.*;

@Entity
@Table(name = "app_user")
public class User {
    public String username;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToMany(mappedBy = "owner", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Item> items;

    public User(){}

    public User(String username){
        this.username = username;
    }

    public Long getId() { return this.id; }
    public String getName() { return this.username; }
    public void setName(String username) { this.username = username; }
}
