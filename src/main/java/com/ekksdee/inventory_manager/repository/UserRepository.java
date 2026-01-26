package com.ekksdee.inventory_manager.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.ekksdee.inventory_manager.model.User;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long>{
    Optional<User> findByUsername(String username);
    // Find by ID method inherited from JpaRepository already
}
