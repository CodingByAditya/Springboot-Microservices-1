package com.aditya.repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.aditya.entity.Product;

public interface ProductRepo extends MongoRepository<Product, String>{

	
	
}
