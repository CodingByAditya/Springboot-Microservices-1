package com.aditya.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name="productdetails")
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class Product {

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name="Product-Id")
	private Integer pid;

	@Column(name="Product-Name")
	private String pname;
	@Column(name="Product-ManufacturingDate")
	private String pmfd;
	@Column(name="Product-ExpairyDate")
	private String pexpd;
	@Column(name="Product-Price")
	private double price;

}
