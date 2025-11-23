package com.aditya.controller;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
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

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/product")
@Tag(name = "EmployeeContoller",
     description = "This contoller is use to maintain the employee procedure like add,delete,update,get")
public class ProductController {

	
	//post

	@Autowired
	private ProductRepository productRepository;
	@Operation(
			summary = "POST operations on employee",
			description = "This Method is used to insert employee data inside db"
			)
	@PostMapping("/save")
	public ResponseEntity<Object> create(@RequestBody  Product product){
		productRepository.save(product);
		return ResponseEntity.status(HttpStatus.CREATED).body("Product Table Created Successfully....");
	}
	
	//get
	@Operation(
			summary = "GET operations on employee",
			description = "This Method is used to FETCH employee data inside db"
			)
	@GetMapping("/get")
		public ResponseEntity<Object> getAllProduct(){
			return ResponseEntity.status(HttpStatus.FOUND).body(productRepository.findAll());
	}
	
	//update-put
	@Operation(
			summary = "PUT/Update operations on employee",
			description = "This Method is used to Update employee data inside db"
			)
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
	@Operation(
			summary = "Delete operations on employee",
			description = "This Method is used to delete employee data inside db"
			)
	@DeleteMapping("/delete/{id}")
	public ResponseEntity<Object> delete(@PathVariable Integer id){
		productRepository.deleteById(id);
		return ResponseEntity.status(HttpStatus.OK).body("Product Deleted Successfully...."+id);

	}
}

