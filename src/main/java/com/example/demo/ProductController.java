package com.example.demo;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ProductController {
	
	@Autowired
	private ProductService service;
	
	// RESTful API methods for Retrieval operations.
	
	// RESTful API method for Create operation.
	
	// RESTful API method for Update operation.
	
	// RESTful API method for Delete operation.
	
	
	@GetMapping("/products")
	public List<Product> list() {
		
		return service.listAll();
		
	}

}
