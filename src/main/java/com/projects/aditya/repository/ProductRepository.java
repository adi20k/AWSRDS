package com.projects.aditya.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.projects.aditya.entity.Product;

@Repository
public interface ProductRepository  extends JpaRepository<Product,Long>{

	Product findByName(String name);

	List<Product> findByProductType(String productType);

	List<Product> findByPriceAndProductType(double price, String productType);

	List<Product> findByPrice(double price);

}
