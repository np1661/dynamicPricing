package com.Engine.dynamicPricing.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Engine.dynamicPricing.entity.Product;
import com.Engine.dynamicPricing.repository.ProductRepository;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/products")
@RequiredArgsConstructor
public class ProductController {
	private final ProductRepository repository;
	
	@PostMapping
	public Product create(@Valid @RequestBody Product product) {
		return repository.save(product);
	}
	
	@GetMapping("/{id}")
	public Product get(@PathVariable Long id) {
		return repository.findById(id).orElseThrow();
	}
	
}
