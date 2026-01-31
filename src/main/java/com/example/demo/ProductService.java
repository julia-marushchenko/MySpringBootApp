package com.example.demo;

import java.util.List;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;



@Service
@Transactional
public class ProductService {
	
	//Field repository.
	@Autowired
	private ProductRepository repo;

	// Method to return all products.
	public List<Product> listAll() {
		
		return repo.findAll();
		
	}
	
	// Method to save product to data base.
	public void save(Product product) {
		
		repo.save(product);
		
	}
	
	// Method to find specified product by id.
	public Product get(Integer id) {
		
		return repo.findById(id).get();
		
	}
	
	// Method to delete product from data base by id.
	public void delete(Integer id) {
		
		repo.deleteById(id);
		
	}
}
