package com.aditya.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.aditya.entity.Product;

@Repository
public interface ProductRepository extends CrudRepository<Product, Integer> {

}
