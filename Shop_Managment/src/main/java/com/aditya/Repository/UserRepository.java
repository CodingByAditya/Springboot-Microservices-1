package com.aditya.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.aditya.Entity.User;

public interface UserRepository extends JpaRepository<User, Long> {
    User findByUsername(String username);
}
