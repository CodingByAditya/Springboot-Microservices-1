package com.aditya.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.aditya.Entity.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {}
