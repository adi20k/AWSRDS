package com.projects.aditya.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.projects.aditya.entity.Product;
import com.projects.aditya.repository.ProductRepository;

@Service
public class ProductService {

	@Autowired
	ProductRepository productRepo;
	
	
	
	
	 public Product saveProduct(Product product) {
	        if (product.getPrice() < 1000) {
	            throw new RuntimeException("Price should be greater than 1000");
	        }
	        return productRepo.save(product);
	    }

	    public List<Product> getProductList() {
	        return (List<Product>) productRepo.findAll();
	    }

	    public Product getProductById(Long id) {
	        return productRepo.findById(id)
	                .orElseThrow(() -> new IllegalArgumentException("Product not found"));
	    }

	    public Product getProductByName(String name) {
	        return productRepo.findByName(name);
	    }

	    public List<Product> getProductByType(String productType) {
	        return productRepo.findByProductType(productType);
	    }

	    public List<Product> getProductWithPriceAndType(double price, String productType) {
	        return productRepo.findByPriceAndProductType(price, productType);
	    }

	    public List<Product> getProductByPrice(double price) {
	        return productRepo.findByPrice(price);
	    }

		public List<Product> saveBulkProduct(List<Product> products) {
			return productRepo.saveAll(products);
		}
	
}
