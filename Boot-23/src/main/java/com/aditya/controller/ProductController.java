package com.aditya.controller;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.aditya.entity.Product;
import com.aditya.repository.ProductRepository;

@RestController
@RequestMapping("/product")
public class ProductController {

	
	//post
	
	@Autowired
	private ProductRepository productRepository;
	
	@PostMapping("/save")
	public ResponseEntity<Object> create(@RequestBody  Product product){
		productRepository.save(product);
		return ResponseEntity.status(HttpStatus.CREATED).body("Product Table Created Successfully....");
	}
	
	//get
	
	@GetMapping("/get")
		public ResponseEntity<Object> getAllProduct(){
			return ResponseEntity.status(HttpStatus.FOUND).body(productRepository.findAll());
	}
	
	//update-put
	
	@PutMapping("/update/{id}")
	public ResponseEntity<Object> update(@PathVariable Integer id, @RequestBody Product product){
		//start time
		long startTime = System.currentTimeMillis();
		Optional<Product> product1 = productRepository.findById(id);
		if(product1.isPresent()) {
			Product existingProduct1=product1.get();
			existingProduct1.setPname(product.getPname());
			existingProduct1.setPmfd(product.getPmfd());
			existingProduct1.setPexpd(product.getPexpd());
			existingProduct1.setPrice(product.getPrice());
			productRepository.save(existingProduct1);
			//end time 
			  long endTime = System.currentTimeMillis();

		      System.out.println("Program took " +
		         (endTime - startTime) + " ms") ;
		      
			return ResponseEntity.status(HttpStatus.OK).body("Product Table Updated Successfully...."+id);
	}else {
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Product Not Found..."+id);

	}
	}
	//delete
	@DeleteMapping("/delete/{id}")
	public ResponseEntity<Object> delete(@PathVariable Integer id){
		productRepository.deleteById(id);
		return ResponseEntity.status(HttpStatus.OK).body("Product Deleted Successfully...."+id);

	}
}

