package com.example.ecommerce;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.ecommerce.model.Product;

// My repo will get all the functions from JpaRepository
// The first argument inside <> will be your Entity name
// The second argument inside <> will be the ID data type
// The theory term is Generic
public interface ProductRepository extends JpaRepository<Product,Long> {

	//It knows I want to open up SELECT * FROM PRODUCT WHERE name LIKE ''
	List<Product> findByName(String name);
	
	//It will be mapped to SELECT * FROM PRODUCT WHERE price <= 100
	List<Product> findByPriceLessThanEqual(double price);
}
