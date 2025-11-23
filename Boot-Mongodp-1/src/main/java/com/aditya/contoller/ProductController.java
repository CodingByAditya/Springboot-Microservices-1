package com.aditya.contoller;

import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.aditya.entity.Product;
import com.aditya.repository.ProductRepo;

@RestController
@RequestMapping("/product")
public class ProductController {

    @Autowired
    private ProductRepo productRepo;
    

    // Insert data into the product collection
    @PostMapping("/save")
    public ResponseEntity<Object> create(@RequestBody Product product) {
    	productRepo.save(product);
        return ResponseEntity.status(HttpStatus.CREATED).body("Product Inserted Successfully.");
    }

    // Retrieve all products
    @GetMapping("/get")
    public ResponseEntity<Object> getAllProducts() {
        return ResponseEntity.status(HttpStatus.OK).body(productRepo.findAll());
    }

    // Update product by ID
    @PutMapping("update/{id}")
    public ResponseEntity<Object> update(@PathVariable String id, @RequestBody Product product) {
        Optional<Product> prod = productRepo.findById(id);
        if (prod.isPresent()) {
            Product existProduct = prod.get();
            existProduct.setName(product.getName());
            existProduct.setColor(product.getColor());
            existProduct.setPrice(product.getPrice());
            productRepo.save(existProduct);
            return ResponseEntity.status(HttpStatus.OK).body("Product Updated Successfully for Id- " + id);
        } else {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Product Id Not available - " + id);
        }
    }

    // Delete product by ID
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Object> deleteById(@PathVariable String id) {
        if (productRepo.existsById(id)) {
        	productRepo.deleteById(id);
            return ResponseEntity.status(HttpStatus.OK).body("Product deleted successfully for id: " + id);
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Product Id Not available - " + id);
        }
    }
}
