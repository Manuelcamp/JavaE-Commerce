package com.manuelDev.courseJava.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.manuelDev.courseJava.entities.Product;
import com.manuelDev.courseJava.repositories.ProductRepository;

@Service
public class ProductService {
	
	@Autowired
	private ProductRepository repository;
	
	public List<Product> findAll(){
		return repository.findAll();
	}
	public Product findById(Long id) {
		 Optional<Product> obj = repository.findById(id);
		 return obj.get();
	}
}
