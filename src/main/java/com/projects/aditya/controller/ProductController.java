package com.projects.aditya.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.projects.aditya.entity.Product;
import com.projects.aditya.service.ProductService;

@RestController
@RequestMapping("/products")
public class ProductController {

	@Autowired
	ProductService productService;

	@PostMapping
	public Product saveProduct(@RequestBody Product product) {
		return productService.saveProduct(product);
	}
	

	@PostMapping("/bulk")
	public List<Product> saveProduct(@RequestBody List<Product> products) {
		return productService.saveBulkProduct(products);
	}

	@GetMapping
	public List<Product> getProducts() {
		return productService.getProductList();
	}

	@GetMapping("/{id}")
	public Product getProductById(@PathVariable Long id) {
		return productService.getProductById(id);
	}

	@GetMapping("/name/{name}")
	public Product getProductByName(@PathVariable String name) {
		return productService.getProductByName(name);
	}

	@GetMapping("/type/{type}")
	public List<Product> getProductByType(@PathVariable String type) {
		return productService.getProductByType(type);
	}

	@GetMapping("/search")
	public List<Product> getProductByPriceAndType(@RequestParam double price, @RequestParam String type) {
		return productService.getProductWithPriceAndType(price, type);
	}

}
