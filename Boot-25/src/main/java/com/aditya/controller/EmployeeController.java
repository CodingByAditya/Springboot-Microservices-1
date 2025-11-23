package com.aditya.controller;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.context.config.ConfigDataLocationNotFoundException;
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

import com.aditya.entity.Employee;
import com.aditya.exceptionhandler.DataNotFoundException;
import com.aditya.repository.EmployeeRepository;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/emp")
public class EmployeeController {

	//post
	@Autowired
	private EmployeeRepository employeeRepository;
	@PostMapping("/post")
	public ResponseEntity<Object> create(@RequestBody @Valid Employee employee){
		employeeRepository.save(employee);
		return ResponseEntity.status(HttpStatus.CREATED).body("Employee Created Sucessfully...");
	}
	//get
	@GetMapping("/get")
	public ResponseEntity<Object> getAllEmployees(){
		return ResponseEntity.status(HttpStatus.FOUND).body(employeeRepository.findAll());
	}
	//update-put
	@PutMapping("/update/{id}")
	public ResponseEntity<Object> update(@PathVariable Integer id, @RequestBody Employee employee){
		
		Optional<Employee> emp = employeeRepository.findById(id);
		if(emp.isPresent()) {
			Employee existingEmp=emp.get();
			existingEmp.setName(employee.getName());
			existingEmp.setCity(employee.getCity());
			existingEmp.setAge(employee.getAge());
			employeeRepository.save(existingEmp);
			return ResponseEntity.status(HttpStatus.OK).body("Product Table Updated Successfully...."+id);
	}else {
		throw new DataNotFoundException("Employee id is not found...."+id);
	}
	}
	//delete
	@DeleteMapping("/delete/{id}")
	public ResponseEntity<Object> delete(@PathVariable Integer id){
		employeeRepository.deleteById(id);
		return ResponseEntity.status(HttpStatus.OK).body("Employee Deleted Successfully...."+id);
		
	}
}
